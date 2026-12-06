package io.github.piotr_janczukowicz.gitlab.api.modelregistry;

import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.PUT;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.gitlab.client.GitLabCaller;
import io.github.piotr_janczukowicz.gitlab.client.GitLabClient;
import io.github.piotr_janczukowicz.gitlab.client.exception.GitLabNotFoundException;
import io.github.piotr_janczukowicz.gitlab.test.GitLabApiStubSupport;
import io.github.piotr_janczukowicz.http.MultipartFormData;
import io.github.piotr_janczukowicz.test.http.StubHttpServer;
import io.github.piotr_janczukowicz.testsupport.IntegrationTest;
import io.github.piotr_janczukowicz.testsupport.IoConsumer;
import java.io.IOException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitLabProjectModelRegistryApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static void run(final IoConsumer<GitLabProjectModelRegistryApi> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            request.accept(new GitLabProjectModelRegistryApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void authorizeFile_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/ml_models/model_version_id/files/file_name/authorize",
                GitLabApiStubSupport.noContent());

        run(api -> api.authorizeFile(
                "group/sub/project",
                "model_version_id",
                "file_name",
                ModelRegistryCatalogFixtures.projectModelRegistryAuthorizeFilePayload()));

        HTTP.verifyRequested(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/ml_models/model_version_id/files/file_name/authorize");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/ml_models/model_version_id/files/file_name/authorize",
                GitLabApiStubSupport.json(ModelRegistryCatalogFixtures.projectModelRegistryAuthorizeFilePayload()));
        HTTP.verifyHeader(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/ml_models/model_version_id/files/file_name/authorize",
                "Content-Type",
                "application/json");
    }

    @Test
    void authorizeFile_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/ml_models/model_version_id/files/file_name/authorize",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectModelRegistryApi> request = api -> api.authorizeFile(
                "group/sub/project",
                "model_version_id",
                "file_name",
                ModelRegistryCatalogFixtures.projectModelRegistryAuthorizeFilePayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/ml_models/model_version_id/files/file_name/authorize");
    }

    @Test
    void authorizeFileWithoutBody_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/ml_models/model_version_id/files/file_name/authorize",
                GitLabApiStubSupport.noContent());

        run(api -> api.authorizeFile("group/sub/project", "model_version_id", "file_name"));

        HTTP.verifyRequested(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/ml_models/model_version_id/files/file_name/authorize");
        HTTP.verifyAbsentBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/ml_models/model_version_id/files/file_name/authorize");
    }

    @Test
    void authorizeFileWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/ml_models/model_version_id/files/file_name/authorize",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectModelRegistryApi> request =
                api -> api.authorizeFile("group/sub/project", "model_version_id", "file_name");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/ml_models/model_version_id/files/file_name/authorize");
    }

    @Test
    void authorizeFileByPath_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/ml_models/model_version_id/files/path/file_name/authorize",
                GitLabApiStubSupport.noContent());

        run(api -> api.authorizeFileByPath(
                "group/sub/project",
                "model_version_id",
                "path",
                "file_name",
                ModelRegistryCatalogFixtures.projectModelRegistryAuthorizeFileByPathPayload()));

        HTTP.verifyRequested(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/ml_models/model_version_id/files/path/file_name/authorize");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/ml_models/model_version_id/files/path/file_name/authorize",
                GitLabApiStubSupport.json(
                        ModelRegistryCatalogFixtures.projectModelRegistryAuthorizeFileByPathPayload()));
        HTTP.verifyHeader(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/ml_models/model_version_id/files/path/file_name/authorize",
                "Content-Type",
                "application/json");
    }

    @Test
    void authorizeFileByPath_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/ml_models/model_version_id/files/path/file_name/authorize",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectModelRegistryApi> request = api -> api.authorizeFileByPath(
                "group/sub/project",
                "model_version_id",
                "path",
                "file_name",
                ModelRegistryCatalogFixtures.projectModelRegistryAuthorizeFileByPathPayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/ml_models/model_version_id/files/path/file_name/authorize");
    }

    @Test
    void authorizeFileByPathWithoutBody_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/ml_models/model_version_id/files/path/file_name/authorize",
                GitLabApiStubSupport.noContent());

        run(api -> api.authorizeFileByPath("group/sub/project", "model_version_id", "path", "file_name"));

        HTTP.verifyRequested(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/ml_models/model_version_id/files/path/file_name/authorize");
        HTTP.verifyAbsentBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/ml_models/model_version_id/files/path/file_name/authorize");
    }

    @Test
    void authorizeFileByPathWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/ml_models/model_version_id/files/path/file_name/authorize",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectModelRegistryApi> request =
                api -> api.authorizeFileByPath("group/sub/project", "model_version_id", "path", "file_name");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/ml_models/model_version_id/files/path/file_name/authorize");
    }

    @Test
    void callFile_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/ml_models/model_version_id/files/file_name",
                GitLabApiStubSupport.noContent());

        run(api -> api.callFile("group/sub/project", "model_version_id", "file_name"));

        HTTP.verifyRequested(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/packages/ml_models/model_version_id/files/file_name");
        HTTP.verifyNoQueryParam(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/ml_models/model_version_id/files/file_name",
                "status");
        HTTP.verifyAbsentBody(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/packages/ml_models/model_version_id/files/file_name");
    }

    @Test
    void callFile_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/ml_models/model_version_id/files/file_name",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectModelRegistryApi> request =
                api -> api.callFile("group/sub/project", "model_version_id", "file_name");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/packages/ml_models/model_version_id/files/file_name");
    }

    @Test
    void updateFile_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/ml_models/model_version_id/files/file_name",
                GitLabApiStubSupport.noContent());

        run(api -> api.updateFile(
                "group/sub/project",
                "model_version_id",
                "file_name",
                MultipartFormData.builder().text("field", "value").build()));

        HTTP.verifyRequested(
                PUT, "/api/v4/projects/group%2Fsub%2Fproject/packages/ml_models/model_version_id/files/file_name");
    }

    @Test
    void updateFile_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/ml_models/model_version_id/files/file_name",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectModelRegistryApi> request = api -> api.updateFile(
                "group/sub/project",
                "model_version_id",
                "file_name",
                MultipartFormData.builder().text("field", "value").build());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                PUT, "/api/v4/projects/group%2Fsub%2Fproject/packages/ml_models/model_version_id/files/file_name");
    }

    @Test
    void callFileByPath_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/ml_models/model_version_id/files/path/file_name",
                GitLabApiStubSupport.noContent());

        run(api -> api.callFileByPath("group/sub/project", "model_version_id", "path", "file_name"));

        HTTP.verifyRequested(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/packages/ml_models/model_version_id/files/path/file_name");
        HTTP.verifyNoQueryParam(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/ml_models/model_version_id/files/path/file_name",
                "status");
        HTTP.verifyAbsentBody(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/packages/ml_models/model_version_id/files/path/file_name");
    }

    @Test
    void callFileByPath_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/ml_models/model_version_id/files/path/file_name",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectModelRegistryApi> request =
                api -> api.callFileByPath("group/sub/project", "model_version_id", "path", "file_name");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/packages/ml_models/model_version_id/files/path/file_name");
    }

    @Test
    void updateFileByPath_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/ml_models/model_version_id/files/path/file_name",
                GitLabApiStubSupport.noContent());

        run(api -> api.updateFileByPath(
                "group/sub/project",
                "model_version_id",
                "path",
                "file_name",
                MultipartFormData.builder().text("field", "value").build()));

        HTTP.verifyRequested(
                PUT, "/api/v4/projects/group%2Fsub%2Fproject/packages/ml_models/model_version_id/files/path/file_name");
    }

    @Test
    void updateFileByPath_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/ml_models/model_version_id/files/path/file_name",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectModelRegistryApi> request = api -> api.updateFileByPath(
                "group/sub/project",
                "model_version_id",
                "path",
                "file_name",
                MultipartFormData.builder().text("field", "value").build());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                PUT, "/api/v4/projects/group%2Fsub%2Fproject/packages/ml_models/model_version_id/files/path/file_name");
    }
}
