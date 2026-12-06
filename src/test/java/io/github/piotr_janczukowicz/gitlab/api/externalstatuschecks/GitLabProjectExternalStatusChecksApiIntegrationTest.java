package io.github.piotr_janczukowicz.gitlab.api.externalstatuschecks;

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
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitLabProjectExternalStatusChecksApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabProjectExternalStatusChecksApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabProjectExternalStatusChecksApi(GitLabCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitLabProjectExternalStatusChecksApi> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            request.accept(new GitLabProjectExternalStatusChecksApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void list_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/external_status_checks",
                GitLabApiStubSupport.okJson("["
                                + FileUtils.readString(GitLabExternalStatusCheck.class, "external-status-check.json")
                                + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/api/v4/projects/group%2Fsub%2Fproject/external_status_checks?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson("["
                        + FileUtils.readString(GitLabExternalStatusCheck.class, "external-status-check.json") + "]"));

        final List<GitLabExternalStatusCheck> items =
                call(api -> api.list("group/sub/project").all());

        assertThat(items)
                .containsExactly(
                        ExternalStatusChecksCatalogFixtures.externalStatusCheck(),
                        ExternalStatusChecksCatalogFixtures.externalStatusCheck());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/external_status_checks", 2);
    }

    @Test
    void create_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/external_status_checks",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabExternalStatusCheck.class, "external-status-check.json")));

        final GitLabExternalStatusCheck result = call(api -> api.create(
                "group/sub/project", ExternalStatusChecksCatalogFixtures.projectExternalStatusChecksCreatePayload()));

        assertThat(result).isEqualTo(ExternalStatusChecksCatalogFixtures.externalStatusCheck());
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/external_status_checks");
        HTTP.verifyBody(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/external_status_checks",
                GitLabApiStubSupport.json(
                        ExternalStatusChecksCatalogFixtures.projectExternalStatusChecksCreatePayload()));
        HTTP.verifyHeader(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/external_status_checks",
                "Content-Type",
                "application/json");
    }

    @Test
    void create_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST, "/api/v4/projects/group%2Fsub%2Fproject/external_status_checks", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectExternalStatusChecksApi, Object> request = api -> api.create(
                "group/sub/project", ExternalStatusChecksCatalogFixtures.projectExternalStatusChecksCreatePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/external_status_checks");
    }

    @Test
    void update_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/external_status_checks/3000000000",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabExternalStatusCheck.class, "external-status-check.json")));

        final GitLabExternalStatusCheck result = call(api -> api.update(
                "group/sub/project",
                3_000_000_000L,
                ExternalStatusChecksCatalogFixtures.projectExternalStatusChecksUpdatePayload()));

        assertThat(result).isEqualTo(ExternalStatusChecksCatalogFixtures.externalStatusCheck());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/external_status_checks/3000000000");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/external_status_checks/3000000000",
                GitLabApiStubSupport.json(
                        ExternalStatusChecksCatalogFixtures.projectExternalStatusChecksUpdatePayload()));
        HTTP.verifyHeader(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/external_status_checks/3000000000",
                "Content-Type",
                "application/json");
    }

    @Test
    void update_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/external_status_checks/3000000000",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectExternalStatusChecksApi, Object> request = api -> api.update(
                "group/sub/project",
                3_000_000_000L,
                ExternalStatusChecksCatalogFixtures.projectExternalStatusChecksUpdatePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/external_status_checks/3000000000");
    }

    @Test
    void updateWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/external_status_checks/3000000000",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabExternalStatusCheck.class, "external-status-check.json")));

        final GitLabExternalStatusCheck result = call(api -> api.update("group/sub/project", 3_000_000_000L));

        assertThat(result).isEqualTo(ExternalStatusChecksCatalogFixtures.externalStatusCheck());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/external_status_checks/3000000000");
        HTTP.verifyAbsentBody(PUT, "/api/v4/projects/group%2Fsub%2Fproject/external_status_checks/3000000000");
    }

    @Test
    void updateWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/external_status_checks/3000000000",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectExternalStatusChecksApi, Object> request =
                api -> api.update("group/sub/project", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/external_status_checks/3000000000");
    }

    @Test
    void delete_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/external_status_checks/3000000000",
                GitLabApiStubSupport.noContent());

        run(api -> api.delete("group/sub/project", 3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/external_status_checks/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/external_status_checks/3000000000");
    }

    @Test
    void delete_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/external_status_checks/3000000000",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectExternalStatusChecksApi> request =
                api -> api.delete("group/sub/project", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/external_status_checks/3000000000");
    }

    @Test
    void listMergeRequestsStatusChecks_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/status_checks",
                GitLabApiStubSupport.okJson("["
                        + FileUtils.readString(GitLabMergeRequestsStatusCheck.class, "merge-requests-status-check.json")
                        + "]"));

        final List<GitLabMergeRequestsStatusCheck> result =
                call(api -> api.listMergeRequestsStatusChecks("group/sub/project", 3_000_000_000L));

        assertThat(result).containsExactly(ExternalStatusChecksCatalogFixtures.mergeRequestsStatusCheck());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/status_checks");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/status_checks");
    }

    @Test
    void retryMergeRequestsStatusCheck_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/status_checks/3000000000/retry",
                GitLabApiStubSupport.noContent());

        run(api -> api.retryMergeRequestsStatusCheck("group/sub/project", 3_000_000_000L, 3_000_000_000L));

        HTTP.verifyRequested(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/status_checks/3000000000/retry");
        HTTP.verifyAbsentBody(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/status_checks/3000000000/retry");
    }

    @Test
    void retryMergeRequestsStatusCheck_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/status_checks/3000000000/retry",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectExternalStatusChecksApi> request =
                api -> api.retryMergeRequestsStatusCheck("group/sub/project", 3_000_000_000L, 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/status_checks/3000000000/retry");
    }
}
