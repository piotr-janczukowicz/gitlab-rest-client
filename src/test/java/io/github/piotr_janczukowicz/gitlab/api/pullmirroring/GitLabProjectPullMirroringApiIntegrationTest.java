package io.github.piotr_janczukowicz.gitlab.api.pullmirroring;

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
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitLabProjectPullMirroringApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabProjectPullMirroringApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabProjectPullMirroringApi(GitLabCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitLabProjectPullMirroringApi> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            request.accept(new GitLabProjectPullMirroringApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void get_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/mirror/pull",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabPullMirror.class, "pull-mirror.json")));

        final GitLabPullMirror result = call(api -> api.get("group/sub/project"));

        assertThat(result).isEqualTo(PullMirroringCatalogFixtures.pullMirror());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/mirror/pull");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/mirror/pull");
    }

    @Test
    void get_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/api/v4/projects/group%2Fsub%2Fproject/mirror/pull", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectPullMirroringApi, Object> request = api -> api.get("group/sub/project");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/mirror/pull");
    }

    @Test
    void create_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(POST, "/api/v4/projects/group%2Fsub%2Fproject/mirror/pull", GitLabApiStubSupport.noContent());

        run(api -> api.create("group/sub/project", PullMirroringCatalogFixtures.projectPullMirroringCreatePayload()));

        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/mirror/pull");
        HTTP.verifyBody(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/mirror/pull",
                GitLabApiStubSupport.json(PullMirroringCatalogFixtures.projectPullMirroringCreatePayload()));
        HTTP.verifyHeader(
                POST, "/api/v4/projects/group%2Fsub%2Fproject/mirror/pull", "Content-Type", "application/json");
    }

    @Test
    void create_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/projects/group%2Fsub%2Fproject/mirror/pull", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectPullMirroringApi> request = api ->
                api.create("group/sub/project", PullMirroringCatalogFixtures.projectPullMirroringCreatePayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/mirror/pull");
    }

    @Test
    void createWithoutBody_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(POST, "/api/v4/projects/group%2Fsub%2Fproject/mirror/pull", GitLabApiStubSupport.noContent());

        run(api -> api.create("group/sub/project"));

        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/mirror/pull");
        HTTP.verifyAbsentBody(POST, "/api/v4/projects/group%2Fsub%2Fproject/mirror/pull");
    }

    @Test
    void createWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/projects/group%2Fsub%2Fproject/mirror/pull", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectPullMirroringApi> request = api -> api.create("group/sub/project");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/mirror/pull");
    }

    @Test
    void update_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/mirror/pull",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabPullMirror.class, "pull-mirror.json")));

        final GitLabPullMirror result = call(api ->
                api.update("group/sub/project", PullMirroringCatalogFixtures.projectPullMirroringUpdatePayload()));

        assertThat(result).isEqualTo(PullMirroringCatalogFixtures.pullMirror());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/mirror/pull");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/mirror/pull",
                GitLabApiStubSupport.json(PullMirroringCatalogFixtures.projectPullMirroringUpdatePayload()));
        HTTP.verifyHeader(
                PUT, "/api/v4/projects/group%2Fsub%2Fproject/mirror/pull", "Content-Type", "application/json");
    }

    @Test
    void update_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/projects/group%2Fsub%2Fproject/mirror/pull", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectPullMirroringApi, Object> request = api ->
                api.update("group/sub/project", PullMirroringCatalogFixtures.projectPullMirroringUpdatePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/mirror/pull");
    }

    @Test
    void updateWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/mirror/pull",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabPullMirror.class, "pull-mirror.json")));

        final GitLabPullMirror result = call(api -> api.update("group/sub/project"));

        assertThat(result).isEqualTo(PullMirroringCatalogFixtures.pullMirror());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/mirror/pull");
        HTTP.verifyAbsentBody(PUT, "/api/v4/projects/group%2Fsub%2Fproject/mirror/pull");
    }

    @Test
    void updateWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/projects/group%2Fsub%2Fproject/mirror/pull", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectPullMirroringApi, Object> request = api -> api.update("group/sub/project");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/mirror/pull");
    }
}
