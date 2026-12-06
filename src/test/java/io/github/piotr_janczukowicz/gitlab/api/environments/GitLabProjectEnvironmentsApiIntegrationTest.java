package io.github.piotr_janczukowicz.gitlab.api.environments;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static io.github.piotr_janczukowicz.http.HttpMethod.PUT;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.gitlab.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabEnvironmentBasic;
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
class GitLabProjectEnvironmentsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabProjectEnvironmentsApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabProjectEnvironmentsApi(GitLabCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitLabProjectEnvironmentsApi> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            request.accept(new GitLabProjectEnvironmentsApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void list_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/environments",
                GitLabApiStubSupport.okJson(
                                "[" + FileUtils.readString(GitLabEnvironment.class, "environment.json") + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/api/v4/projects/group%2Fsub%2Fproject/environments?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitLabEnvironment.class, "environment.json") + "]"));

        final List<GitLabEnvironment> items =
                call(api -> api.list("group/sub/project").all());

        assertThat(items)
                .containsExactly(EnvironmentsCatalogFixtures.environment(), EnvironmentsCatalogFixtures.environment());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/environments", 2);
    }

    @Test
    void create_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/environments",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabEnvironment.class, "environment.json")));

        final GitLabEnvironment result = call(
                api -> api.create("group/sub/project", EnvironmentsCatalogFixtures.projectEnvironmentsCreatePayload()));

        assertThat(result).isEqualTo(EnvironmentsCatalogFixtures.environment());
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/environments");
        HTTP.verifyBody(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/environments",
                GitLabApiStubSupport.json(EnvironmentsCatalogFixtures.projectEnvironmentsCreatePayload()));
        HTTP.verifyHeader(
                POST, "/api/v4/projects/group%2Fsub%2Fproject/environments", "Content-Type", "application/json");
    }

    @Test
    void create_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/projects/group%2Fsub%2Fproject/environments", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectEnvironmentsApi, Object> request =
                api -> api.create("group/sub/project", EnvironmentsCatalogFixtures.projectEnvironmentsCreatePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/environments");
    }

    @Test
    void get_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/environments/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabEnvironment.class, "environment.json")));

        final Optional<GitLabEnvironment> result = call(api -> api.get("group/sub/project", 3_000_000_000L));

        assertThat(result).contains(EnvironmentsCatalogFixtures.environment());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/environments/3000000000");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/environments/3000000000");
    }

    @Test
    void get_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/environments/3000000000", GitLabApiStubSupport.notFound());

        final Optional<GitLabEnvironment> result = call(api -> api.get("group/sub/project", 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/environments/3000000000");
    }

    @Test
    void update_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/environments/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabEnvironment.class, "environment.json")));

        final GitLabEnvironment result = call(api -> api.update(
                "group/sub/project", 3_000_000_000L, EnvironmentsCatalogFixtures.projectEnvironmentsUpdatePayload()));

        assertThat(result).isEqualTo(EnvironmentsCatalogFixtures.environment());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/environments/3000000000");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/environments/3000000000",
                GitLabApiStubSupport.json(EnvironmentsCatalogFixtures.projectEnvironmentsUpdatePayload()));
        HTTP.verifyHeader(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/environments/3000000000",
                "Content-Type",
                "application/json");
    }

    @Test
    void update_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT, "/api/v4/projects/group%2Fsub%2Fproject/environments/3000000000", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectEnvironmentsApi, Object> request = api -> api.update(
                "group/sub/project", 3_000_000_000L, EnvironmentsCatalogFixtures.projectEnvironmentsUpdatePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/environments/3000000000");
    }

    @Test
    void updateWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/environments/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabEnvironment.class, "environment.json")));

        final GitLabEnvironment result = call(api -> api.update("group/sub/project", 3_000_000_000L));

        assertThat(result).isEqualTo(EnvironmentsCatalogFixtures.environment());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/environments/3000000000");
        HTTP.verifyAbsentBody(PUT, "/api/v4/projects/group%2Fsub%2Fproject/environments/3000000000");
    }

    @Test
    void updateWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT, "/api/v4/projects/group%2Fsub%2Fproject/environments/3000000000", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectEnvironmentsApi, Object> request =
                api -> api.update("group/sub/project", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/environments/3000000000");
    }

    @Test
    void delete_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/environments/3000000000",
                GitLabApiStubSupport.noContent());

        run(api -> api.delete("group/sub/project", 3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/environments/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/environments/3000000000");
    }

    @Test
    void delete_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/environments/3000000000",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectEnvironmentsApi> request = api -> api.delete("group/sub/project", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/environments/3000000000");
    }

    @Test
    void deleteReviewApp_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/environments/review_apps",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabEnvironmentBasic.class, "environment-basic.json")));

        final Optional<GitLabEnvironmentBasic> result = call(api -> api.deleteReviewApp("group/sub/project"));

        assertThat(result).contains(CommonCatalogFixtures.environmentBasic());
        HTTP.verifyRequested(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/environments/review_apps");
        HTTP.verifyNoQueryParam(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/environments/review_apps", "before");
        HTTP.verifyNoQueryParam(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/environments/review_apps", "limit");
        HTTP.verifyNoQueryParam(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/environments/review_apps", "dry_run");
        HTTP.verifyAbsentBody(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/environments/review_apps");
    }

    @Test
    void deleteReviewApp_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/environments/review_apps",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectEnvironmentsApi, Object> request =
                api -> api.deleteReviewApp("group/sub/project");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/environments/review_apps");
    }

    @Test
    void deleteReviewApp_shouldReturnEmpty_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/environments/review_apps",
                GitLabApiStubSupport.noContent());

        final Optional<GitLabEnvironmentBasic> result = call(api -> api.deleteReviewApp("group/sub/project"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/environments/review_apps");
        HTTP.verifyNoQueryParam(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/environments/review_apps", "before");
        HTTP.verifyNoQueryParam(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/environments/review_apps", "limit");
        HTTP.verifyNoQueryParam(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/environments/review_apps", "dry_run");
        HTTP.verifyAbsentBody(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/environments/review_apps");
    }

    @Test
    void stop_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/environments/3000000000/stop",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabEnvironment.class, "environment.json")));

        final GitLabEnvironment result = call(api -> api.stop(
                "group/sub/project", 3_000_000_000L, EnvironmentsCatalogFixtures.projectEnvironmentsStopPayload()));

        assertThat(result).isEqualTo(EnvironmentsCatalogFixtures.environment());
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/environments/3000000000/stop");
        HTTP.verifyBody(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/environments/3000000000/stop",
                GitLabApiStubSupport.json(EnvironmentsCatalogFixtures.projectEnvironmentsStopPayload()));
        HTTP.verifyHeader(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/environments/3000000000/stop",
                "Content-Type",
                "application/json");
    }

    @Test
    void stop_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/environments/3000000000/stop",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectEnvironmentsApi, Object> request = api -> api.stop(
                "group/sub/project", 3_000_000_000L, EnvironmentsCatalogFixtures.projectEnvironmentsStopPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/environments/3000000000/stop");
    }

    @Test
    void stopWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/environments/3000000000/stop",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabEnvironment.class, "environment.json")));

        final GitLabEnvironment result = call(api -> api.stop("group/sub/project", 3_000_000_000L));

        assertThat(result).isEqualTo(EnvironmentsCatalogFixtures.environment());
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/environments/3000000000/stop");
        HTTP.verifyAbsentBody(POST, "/api/v4/projects/group%2Fsub%2Fproject/environments/3000000000/stop");
    }

    @Test
    void stopWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/environments/3000000000/stop",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectEnvironmentsApi, Object> request =
                api -> api.stop("group/sub/project", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/environments/3000000000/stop");
    }

    @Test
    void stopStale_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/environments/stop_stale",
                GitLabApiStubSupport.noContent());

        run(api ->
                api.stopStale("group/sub/project", EnvironmentsCatalogFixtures.projectEnvironmentsStopStalePayload()));

        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/environments/stop_stale");
        HTTP.verifyBody(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/environments/stop_stale",
                GitLabApiStubSupport.json(EnvironmentsCatalogFixtures.projectEnvironmentsStopStalePayload()));
        HTTP.verifyHeader(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/environments/stop_stale",
                "Content-Type",
                "application/json");
    }

    @Test
    void stopStale_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/environments/stop_stale",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectEnvironmentsApi> request = api ->
                api.stopStale("group/sub/project", EnvironmentsCatalogFixtures.projectEnvironmentsStopStalePayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/environments/stop_stale");
    }
}
