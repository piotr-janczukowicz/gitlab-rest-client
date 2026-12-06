package io.github.piotr_janczukowicz.gitlab.api.members;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static io.github.piotr_janczukowicz.http.HttpMethod.PUT;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.gitlab.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabMember;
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
class GitLabProjectMembersApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabProjectMembersApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabProjectMembersApi(GitLabCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitLabProjectMembersApi> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            request.accept(new GitLabProjectMembersApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void list_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/members",
                GitLabApiStubSupport.okJson("[" + FileUtils.readString(GitLabMember.class, "member.json") + "]")
                        .header(
                                "Link",
                                "<" + base + "/api/v4/projects/group%2Fsub%2Fproject/members?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson("[" + FileUtils.readString(GitLabMember.class, "member.json") + "]"));

        final List<GitLabMember> items =
                call(api -> api.list("group/sub/project").all());

        assertThat(items).containsExactly(CommonCatalogFixtures.member(), CommonCatalogFixtures.member());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/members", 2);
    }

    @Test
    void create_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/members",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabMember.class, "member.json")));

        final GitLabMember result =
                call(api -> api.create("group/sub/project", MembersCatalogFixtures.projectMembersCreatePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.member());
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/members");
        HTTP.verifyBody(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/members",
                GitLabApiStubSupport.json(MembersCatalogFixtures.projectMembersCreatePayload()));
        HTTP.verifyHeader(POST, "/api/v4/projects/group%2Fsub%2Fproject/members", "Content-Type", "application/json");
    }

    @Test
    void create_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/projects/group%2Fsub%2Fproject/members", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectMembersApi, Object> request =
                api -> api.create("group/sub/project", MembersCatalogFixtures.projectMembersCreatePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/members");
    }

    @Test
    void listAll_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/members/all",
                GitLabApiStubSupport.okJson("[" + FileUtils.readString(GitLabMember.class, "member.json") + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/api/v4/projects/group%2Fsub%2Fproject/members/all?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson("[" + FileUtils.readString(GitLabMember.class, "member.json") + "]"));

        final List<GitLabMember> items =
                call(api -> api.listAll("group/sub/project").all());

        assertThat(items).containsExactly(CommonCatalogFixtures.member(), CommonCatalogFixtures.member());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/members/all", 2);
    }

    @Test
    void get_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/members/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabMember.class, "member.json")));

        final Optional<GitLabMember> result = call(api -> api.get("group/sub/project", 3_000_000_000L));

        assertThat(result).contains(CommonCatalogFixtures.member());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/members/3000000000");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/members/3000000000");
    }

    @Test
    void get_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/api/v4/projects/group%2Fsub%2Fproject/members/3000000000", GitLabApiStubSupport.notFound());

        final Optional<GitLabMember> result = call(api -> api.get("group/sub/project", 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/members/3000000000");
    }

    @Test
    void update_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/members/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabMember.class, "member.json")));

        final GitLabMember result = call(api ->
                api.update("group/sub/project", 3_000_000_000L, MembersCatalogFixtures.projectMembersUpdatePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.member());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/members/3000000000");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/members/3000000000",
                GitLabApiStubSupport.json(MembersCatalogFixtures.projectMembersUpdatePayload()));
        HTTP.verifyHeader(
                PUT, "/api/v4/projects/group%2Fsub%2Fproject/members/3000000000", "Content-Type", "application/json");
    }

    @Test
    void update_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/projects/group%2Fsub%2Fproject/members/3000000000", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectMembersApi, Object> request = api ->
                api.update("group/sub/project", 3_000_000_000L, MembersCatalogFixtures.projectMembersUpdatePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/members/3000000000");
    }

    @Test
    void delete_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE, "/api/v4/projects/group%2Fsub%2Fproject/members/3000000000", GitLabApiStubSupport.noContent());

        run(api -> api.delete("group/sub/project", 3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/members/3000000000");
        HTTP.verifyNoQueryParam(
                DELETE, "/api/v4/projects/group%2Fsub%2Fproject/members/3000000000", "skip_subresources");
        HTTP.verifyNoQueryParam(
                DELETE, "/api/v4/projects/group%2Fsub%2Fproject/members/3000000000", "unassign_issuables");
        HTTP.verifyAbsentBody(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/members/3000000000");
    }

    @Test
    void delete_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/members/3000000000", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectMembersApi> request = api -> api.delete("group/sub/project", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/members/3000000000");
    }

    @Test
    void getAll_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/members/all/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabMember.class, "member.json")));

        final Optional<GitLabMember> result = call(api -> api.getAll("group/sub/project", 3_000_000_000L));

        assertThat(result).contains(CommonCatalogFixtures.member());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/members/all/3000000000");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/members/all/3000000000");
    }

    @Test
    void getAll_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/members/all/3000000000", GitLabApiStubSupport.notFound());

        final Optional<GitLabMember> result = call(api -> api.getAll("group/sub/project", 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/members/all/3000000000");
    }
}
