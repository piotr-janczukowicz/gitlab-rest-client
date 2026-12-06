package io.github.piotr_janczukowicz.gitlab.api.groupenterpriseusers;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.PATCH;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.gitlab.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabUserPublic;
import io.github.piotr_janczukowicz.gitlab.client.GitLabCaller;
import io.github.piotr_janczukowicz.gitlab.client.GitLabClient;
import io.github.piotr_janczukowicz.gitlab.client.exception.GitLabNotFoundException;
import io.github.piotr_janczukowicz.gitlab.test.GitLabApiStubSupport;
import io.github.piotr_janczukowicz.test.http.StubHttpServer;
import io.github.piotr_janczukowicz.testsupport.IntegrationTest;
import io.github.piotr_janczukowicz.testsupport.IoConsumer;
import io.github.piotr_janczukowicz.testsupport.IoFunction;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.io.IOException;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitLabGroupEnterpriseUsersApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabGroupEnterpriseUsersApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabGroupEnterpriseUsersApi(GitLabCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitLabGroupEnterpriseUsersApi> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            request.accept(new GitLabGroupEnterpriseUsersApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void list_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/groups/group%2Fsub%2Fproject/enterprise_users",
                GitLabApiStubSupport.okJson(
                                "[" + FileUtils.readString(GitLabUserPublic.class, "user-public.json") + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/api/v4/groups/group%2Fsub%2Fproject/enterprise_users?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitLabUserPublic.class, "user-public.json") + "]"));

        final List<GitLabUserPublic> items =
                call(api -> api.list("group/sub/project").all());

        assertThat(items).containsExactly(CommonCatalogFixtures.userPublic(), CommonCatalogFixtures.userPublic());
        HTTP.verifyRequested(GET, "/api/v4/groups/group%2Fsub%2Fproject/enterprise_users", 2);
    }

    @Test
    void get_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/groups/group%2Fsub%2Fproject/enterprise_users/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabUserPublic.class, "user-public.json")));

        final Optional<GitLabUserPublic> result = call(api -> api.get("group/sub/project", 3_000_000_000L));

        assertThat(result).contains(CommonCatalogFixtures.userPublic());
        HTTP.verifyRequested(GET, "/api/v4/groups/group%2Fsub%2Fproject/enterprise_users/3000000000");
        HTTP.verifyAbsentBody(GET, "/api/v4/groups/group%2Fsub%2Fproject/enterprise_users/3000000000");
    }

    @Test
    void get_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/groups/group%2Fsub%2Fproject/enterprise_users/3000000000",
                GitLabApiStubSupport.notFound());

        final Optional<GitLabUserPublic> result = call(api -> api.get("group/sub/project", 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/api/v4/groups/group%2Fsub%2Fproject/enterprise_users/3000000000");
    }

    @Test
    void update_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/api/v4/groups/group%2Fsub%2Fproject/enterprise_users/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabUserPublic.class, "user-public.json")));

        final GitLabUserPublic result = call(api -> api.update(
                "group/sub/project",
                3_000_000_000L,
                GroupEnterpriseUsersCatalogFixtures.groupEnterpriseUsersUpdatePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.userPublic());
        HTTP.verifyRequested(PATCH, "/api/v4/groups/group%2Fsub%2Fproject/enterprise_users/3000000000");
        HTTP.verifyBody(
                PATCH,
                "/api/v4/groups/group%2Fsub%2Fproject/enterprise_users/3000000000",
                GitLabApiStubSupport.json(GroupEnterpriseUsersCatalogFixtures.groupEnterpriseUsersUpdatePayload()));
        HTTP.verifyHeader(
                PATCH,
                "/api/v4/groups/group%2Fsub%2Fproject/enterprise_users/3000000000",
                "Content-Type",
                "application/json");
    }

    @Test
    void update_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PATCH,
                "/api/v4/groups/group%2Fsub%2Fproject/enterprise_users/3000000000",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabGroupEnterpriseUsersApi, Object> request = api -> api.update(
                "group/sub/project",
                3_000_000_000L,
                GroupEnterpriseUsersCatalogFixtures.groupEnterpriseUsersUpdatePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/api/v4/groups/group%2Fsub%2Fproject/enterprise_users/3000000000");
    }

    @Test
    void updateWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/api/v4/groups/group%2Fsub%2Fproject/enterprise_users/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabUserPublic.class, "user-public.json")));

        final GitLabUserPublic result = call(api -> api.update("group/sub/project", 3_000_000_000L));

        assertThat(result).isEqualTo(CommonCatalogFixtures.userPublic());
        HTTP.verifyRequested(PATCH, "/api/v4/groups/group%2Fsub%2Fproject/enterprise_users/3000000000");
        HTTP.verifyAbsentBody(PATCH, "/api/v4/groups/group%2Fsub%2Fproject/enterprise_users/3000000000");
    }

    @Test
    void updateWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PATCH,
                "/api/v4/groups/group%2Fsub%2Fproject/enterprise_users/3000000000",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabGroupEnterpriseUsersApi, Object> request =
                api -> api.update("group/sub/project", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/api/v4/groups/group%2Fsub%2Fproject/enterprise_users/3000000000");
    }

    @Test
    void delete_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/api/v4/groups/group%2Fsub%2Fproject/enterprise_users/3000000000",
                GitLabApiStubSupport.noContent());

        run(api -> api.delete("group/sub/project", 3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/api/v4/groups/group%2Fsub%2Fproject/enterprise_users/3000000000");
        HTTP.verifyNoQueryParam(
                DELETE, "/api/v4/groups/group%2Fsub%2Fproject/enterprise_users/3000000000", "hard_delete");
        HTTP.verifyAbsentBody(DELETE, "/api/v4/groups/group%2Fsub%2Fproject/enterprise_users/3000000000");
    }

    @Test
    void delete_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/api/v4/groups/group%2Fsub%2Fproject/enterprise_users/3000000000",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabGroupEnterpriseUsersApi> request =
                api -> api.delete("group/sub/project", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/api/v4/groups/group%2Fsub%2Fproject/enterprise_users/3000000000");
    }

    @Test
    void disableTwoFactor_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                PATCH,
                "/api/v4/groups/group%2Fsub%2Fproject/enterprise_users/3000000000/disable_two_factor",
                GitLabApiStubSupport.noContent());

        run(api -> api.disableTwoFactor("group/sub/project", 3_000_000_000L));

        HTTP.verifyRequested(
                PATCH, "/api/v4/groups/group%2Fsub%2Fproject/enterprise_users/3000000000/disable_two_factor");
        HTTP.verifyAbsentBody(
                PATCH, "/api/v4/groups/group%2Fsub%2Fproject/enterprise_users/3000000000/disable_two_factor");
    }

    @Test
    void disableTwoFactor_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PATCH,
                "/api/v4/groups/group%2Fsub%2Fproject/enterprise_users/3000000000/disable_two_factor",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabGroupEnterpriseUsersApi> request =
                api -> api.disableTwoFactor("group/sub/project", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                PATCH, "/api/v4/groups/group%2Fsub%2Fproject/enterprise_users/3000000000/disable_two_factor");
    }
}
