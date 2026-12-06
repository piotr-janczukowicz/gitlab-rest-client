package io.github.piotr_janczukowicz.gitlab.api.modelregistry;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.gitlab.client.exception.GitLabNotFoundException;
import io.github.piotr_janczukowicz.gitlab.test.GitLabApiTestClients;
import io.github.piotr_janczukowicz.http.HttpRequest;
import io.github.piotr_janczukowicz.http.MultipartFormData;
import io.github.piotr_janczukowicz.http.transport.HttpTransport;
import io.github.piotr_janczukowicz.test.http.HttpTransportMocks;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

@UnitTest
class GitLabProjectModelRegistryApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitLabProjectModelRegistryApi api() {
        return new GitLabProjectModelRegistryApi(GitLabApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitLabProjectModelRegistryApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void authorizeFile_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().authorizeFile(
                        "group/sub/project",
                        "model_version_id",
                        "file_name",
                        ModelRegistryCatalogFixtures.projectModelRegistryAuthorizeFilePayload());

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "PUT /api/v4/projects/group%2Fsub%2Fproject/packages/ml_models/model_version_id/files/file_name/authorize");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"status\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void authorizeFile_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().authorizeFile(
                        "group/sub/project",
                        "model_version_id",
                        "file_name",
                        ModelRegistryCatalogFixtures.projectModelRegistryAuthorizeFilePayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void authorizeFile_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectModelRegistryApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.authorizeFile("group/sub/project", "model_version_id", "file_name", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void authorizeFile_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectModelRegistryApi api = api();
        final GitLabProjectModelRegistryAuthorizeFilePayload payload =
                ModelRegistryCatalogFixtures.projectModelRegistryAuthorizeFilePayload();

        final Throwable thrown =
                catchThrowable(() -> api.authorizeFile(value, "model_version_id", "file_name", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void authorizeFileWithoutBody_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().authorizeFile("group/sub/project", "model_version_id", "file_name");

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "PUT /api/v4/projects/group%2Fsub%2Fproject/packages/ml_models/model_version_id/files/file_name/authorize");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void authorizeFileWithoutBody_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().authorizeFile("group/sub/project", "model_version_id", "file_name"));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void authorizeFileWithoutBody_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectModelRegistryApi api = api();

        final Throwable thrown = catchThrowable(() -> api.authorizeFile(value, "model_version_id", "file_name"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void authorizeFileByPath_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().authorizeFileByPath(
                        "group/sub/project",
                        "model_version_id",
                        "path",
                        "file_name",
                        ModelRegistryCatalogFixtures.projectModelRegistryAuthorizeFileByPathPayload());

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "PUT /api/v4/projects/group%2Fsub%2Fproject/packages/ml_models/model_version_id/files/path/file_name/authorize");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"status\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void authorizeFileByPath_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().authorizeFileByPath(
                        "group/sub/project",
                        "model_version_id",
                        "path",
                        "file_name",
                        ModelRegistryCatalogFixtures.projectModelRegistryAuthorizeFileByPathPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void authorizeFileByPath_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectModelRegistryApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.authorizeFileByPath("group/sub/project", "model_version_id", "path", "file_name", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void authorizeFileByPath_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectModelRegistryApi api = api();
        final GitLabProjectModelRegistryAuthorizeFileByPathPayload payload =
                ModelRegistryCatalogFixtures.projectModelRegistryAuthorizeFileByPathPayload();

        final Throwable thrown =
                catchThrowable(() -> api.authorizeFileByPath(value, "model_version_id", "path", "file_name", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void authorizeFileByPathWithoutBody_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().authorizeFileByPath("group/sub/project", "model_version_id", "path", "file_name");

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "PUT /api/v4/projects/group%2Fsub%2Fproject/packages/ml_models/model_version_id/files/path/file_name/authorize");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void authorizeFileByPathWithoutBody_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().authorizeFileByPath("group/sub/project", "model_version_id", "path", "file_name"));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void authorizeFileByPathWithoutBody_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectModelRegistryApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.authorizeFileByPath(value, "model_version_id", "path", "file_name"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void callFile_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().callFile("group/sub/project", "model_version_id", "file_name");

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "GET /api/v4/projects/group%2Fsub%2Fproject/packages/ml_models/model_version_id/files/file_name");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void callFile_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().callFile("group/sub/project", "model_version_id", "file_name"));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void callFile_shouldSendTheFilter_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().callFile(
                        "group/sub/project",
                        "model_version_id",
                        "file_name",
                        ModelRegistryCatalogFixtures.projectModelRegistryCallFileFilter());

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertThat(request.uri()).hasParameter("status", "default");
    }

    @Test
    void callFile_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitLabProjectModelRegistryApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.callFile("group/sub/project", "model_version_id", "file_name", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void callFile_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectModelRegistryApi api = api();

        final Throwable thrown = catchThrowable(() -> api.callFile(value, "model_version_id", "file_name"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateFile_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().updateFile(
                        "group/sub/project",
                        "model_version_id",
                        "file_name",
                        MultipartFormData.builder().text("field", "value").build());

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "PUT /api/v4/projects/group%2Fsub%2Fproject/packages/ml_models/model_version_id/files/file_name");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("name=\"field\"");
        });
    }

    @Test
    void updateFile_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updateFile(
                        "group/sub/project",
                        "model_version_id",
                        "file_name",
                        MultipartFormData.builder().text("field", "value").build()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateFile_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectModelRegistryApi api = api();
        final MultipartFormData form =
                MultipartFormData.builder().text("field", "value").build();

        final Throwable thrown = catchThrowable(() -> api.updateFile(value, "model_version_id", "file_name", form));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void callFileByPath_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().callFileByPath("group/sub/project", "model_version_id", "path", "file_name");

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "GET /api/v4/projects/group%2Fsub%2Fproject/packages/ml_models/model_version_id/files/path/file_name");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void callFileByPath_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().callFileByPath("group/sub/project", "model_version_id", "path", "file_name"));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void callFileByPath_shouldSendTheFilter_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().callFileByPath(
                        "group/sub/project",
                        "model_version_id",
                        "path",
                        "file_name",
                        ModelRegistryCatalogFixtures.projectModelRegistryCallFileByPathFilter());

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertThat(request.uri()).hasParameter("status", "default");
    }

    @Test
    void callFileByPath_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitLabProjectModelRegistryApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.callFileByPath("group/sub/project", "model_version_id", "path", "file_name", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void callFileByPath_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectModelRegistryApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.callFileByPath(value, "model_version_id", "path", "file_name"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateFileByPath_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().updateFileByPath(
                        "group/sub/project",
                        "model_version_id",
                        "path",
                        "file_name",
                        MultipartFormData.builder().text("field", "value").build());

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "PUT /api/v4/projects/group%2Fsub%2Fproject/packages/ml_models/model_version_id/files/path/file_name");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("name=\"field\"");
        });
    }

    @Test
    void updateFileByPath_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updateFileByPath(
                        "group/sub/project",
                        "model_version_id",
                        "path",
                        "file_name",
                        MultipartFormData.builder().text("field", "value").build()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateFileByPath_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectModelRegistryApi api = api();
        final MultipartFormData form =
                MultipartFormData.builder().text("field", "value").build();

        final Throwable thrown =
                catchThrowable(() -> api.updateFileByPath(value, "model_version_id", "path", "file_name", form));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }
}
