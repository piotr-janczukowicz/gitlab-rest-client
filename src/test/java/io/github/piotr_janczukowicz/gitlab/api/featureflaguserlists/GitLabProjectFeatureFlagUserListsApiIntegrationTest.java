package io.github.piotr_janczukowicz.gitlab.api.featureflaguserlists;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static io.github.piotr_janczukowicz.http.HttpMethod.PUT;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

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
class GitLabProjectFeatureFlagUserListsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabProjectFeatureFlagUserListsApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabProjectFeatureFlagUserListsApi(GitLabCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitLabProjectFeatureFlagUserListsApi> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            request.accept(new GitLabProjectFeatureFlagUserListsApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void list_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/feature_flags_user_lists",
                GitLabApiStubSupport.okJson("["
                                + FileUtils.readString(GitLabFeatureFlagUserList.class, "feature-flag-user-list.json")
                                + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/api/v4/projects/group%2Fsub%2Fproject/feature_flags_user_lists?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson("["
                        + FileUtils.readString(GitLabFeatureFlagUserList.class, "feature-flag-user-list.json") + "]"));

        final List<GitLabFeatureFlagUserList> items =
                call(api -> api.list("group/sub/project").all());

        assertThat(items)
                .containsExactly(
                        FeatureFlagUserListsCatalogFixtures.featureFlagUserList(),
                        FeatureFlagUserListsCatalogFixtures.featureFlagUserList());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/feature_flags_user_lists", 2);
    }

    @Test
    void create_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/feature_flags_user_lists",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabFeatureFlagUserList.class, "feature-flag-user-list.json")));

        final GitLabFeatureFlagUserList result = call(api -> api.create(
                "group/sub/project", FeatureFlagUserListsCatalogFixtures.projectFeatureFlagUserListsCreatePayload()));

        assertThat(result).isEqualTo(FeatureFlagUserListsCatalogFixtures.featureFlagUserList());
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/feature_flags_user_lists");
        HTTP.verifyBody(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/feature_flags_user_lists",
                GitLabApiStubSupport.json(
                        FeatureFlagUserListsCatalogFixtures.projectFeatureFlagUserListsCreatePayload()));
        HTTP.verifyHeader(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/feature_flags_user_lists",
                "Content-Type",
                "application/json");
    }

    @Test
    void create_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/feature_flags_user_lists",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectFeatureFlagUserListsApi, Object> request = api -> api.create(
                "group/sub/project", FeatureFlagUserListsCatalogFixtures.projectFeatureFlagUserListsCreatePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/feature_flags_user_lists");
    }

    @Test
    void get_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/feature_flags_user_lists/iid",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabFeatureFlagUserList.class, "feature-flag-user-list.json")));

        final Optional<GitLabFeatureFlagUserList> result = call(api -> api.get("group/sub/project", "iid"));

        assertThat(result).contains(FeatureFlagUserListsCatalogFixtures.featureFlagUserList());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/feature_flags_user_lists/iid");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/feature_flags_user_lists/iid");
    }

    @Test
    void get_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/feature_flags_user_lists/iid",
                GitLabApiStubSupport.notFound());

        final Optional<GitLabFeatureFlagUserList> result = call(api -> api.get("group/sub/project", "iid"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/feature_flags_user_lists/iid");
    }

    @Test
    void update_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/feature_flags_user_lists/iid",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabFeatureFlagUserList.class, "feature-flag-user-list.json")));

        final GitLabFeatureFlagUserList result = call(api -> api.update(
                "group/sub/project",
                "iid",
                FeatureFlagUserListsCatalogFixtures.projectFeatureFlagUserListsUpdatePayload()));

        assertThat(result).isEqualTo(FeatureFlagUserListsCatalogFixtures.featureFlagUserList());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/feature_flags_user_lists/iid");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/feature_flags_user_lists/iid",
                GitLabApiStubSupport.json(
                        FeatureFlagUserListsCatalogFixtures.projectFeatureFlagUserListsUpdatePayload()));
        HTTP.verifyHeader(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/feature_flags_user_lists/iid",
                "Content-Type",
                "application/json");
    }

    @Test
    void update_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/feature_flags_user_lists/iid",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectFeatureFlagUserListsApi, Object> request = api -> api.update(
                "group/sub/project",
                "iid",
                FeatureFlagUserListsCatalogFixtures.projectFeatureFlagUserListsUpdatePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/feature_flags_user_lists/iid");
    }

    @Test
    void updateWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/feature_flags_user_lists/iid",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabFeatureFlagUserList.class, "feature-flag-user-list.json")));

        final GitLabFeatureFlagUserList result = call(api -> api.update("group/sub/project", "iid"));

        assertThat(result).isEqualTo(FeatureFlagUserListsCatalogFixtures.featureFlagUserList());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/feature_flags_user_lists/iid");
        HTTP.verifyAbsentBody(PUT, "/api/v4/projects/group%2Fsub%2Fproject/feature_flags_user_lists/iid");
    }

    @Test
    void updateWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/feature_flags_user_lists/iid",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectFeatureFlagUserListsApi, Object> request =
                api -> api.update("group/sub/project", "iid");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/feature_flags_user_lists/iid");
    }

    @Test
    void delete_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/feature_flags_user_lists/iid",
                GitLabApiStubSupport.noContent());

        run(api -> api.delete("group/sub/project", "iid"));

        HTTP.verifyRequested(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/feature_flags_user_lists/iid");
        HTTP.verifyAbsentBody(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/feature_flags_user_lists/iid");
    }

    @Test
    void delete_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/feature_flags_user_lists/iid",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectFeatureFlagUserListsApi> request = api -> api.delete("group/sub/project", "iid");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/feature_flags_user_lists/iid");
    }
}
