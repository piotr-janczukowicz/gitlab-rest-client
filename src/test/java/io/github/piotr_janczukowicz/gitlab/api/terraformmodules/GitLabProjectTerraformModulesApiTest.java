package io.github.piotr_janczukowicz.gitlab.api.terraformmodules;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.gitlab.client.exception.GitLabNotFoundException;
import io.github.piotr_janczukowicz.gitlab.test.GitLabApiTestClients;
import io.github.piotr_janczukowicz.http.HttpRequest;
import io.github.piotr_janczukowicz.http.HttpStreamResponse;
import io.github.piotr_janczukowicz.http.MultipartFormData;
import io.github.piotr_janczukowicz.http.transport.HttpTransport;
import io.github.piotr_janczukowicz.test.http.HttpTransportMocks;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.io.ByteArrayOutputStream;
import java.io.OutputStream;
import java.net.URI;
import java.nio.file.Path;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.mockito.ArgumentCaptor;

@UnitTest
class GitLabProjectTerraformModulesApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitLabProjectTerraformModulesApi api() {
        return new GitLabProjectTerraformModulesApi(GitLabApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitLabProjectTerraformModulesApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void call_shouldReturnTrue_whenTheResourceExists() throws Exception {
        when(transport.execute(any())).thenReturn(response(200, null));

        final boolean exists = api().call("group/sub/project", "module_name", "module_system");

        assertThat(exists).isTrue();
    }

    @Test
    void call_shouldReturnFalse_whenTheResourceIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final boolean exists = api().call("group/sub/project", "module_name", "module_system");

        assertThat(exists).isFalse();
    }

    @Test
    void call_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitLabProjectTerraformModulesApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.call("group/sub/project", "module_name", "module_system", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void call_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectTerraformModulesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.call(value, "module_name", "module_system"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void callByModuleVersion_shouldReturnTrue_whenTheResourceExists() throws Exception {
        when(transport.execute(any())).thenReturn(response(200, null));

        final boolean exists =
                api().callByModuleVersion("group/sub/project", "module_name", "module_system", "module_version");

        assertThat(exists).isTrue();
    }

    @Test
    void callByModuleVersion_shouldReturnFalse_whenTheResourceIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final boolean exists =
                api().callByModuleVersion("group/sub/project", "module_name", "module_system", "module_version");

        assertThat(exists).isFalse();
    }

    @Test
    void callByModuleVersion_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitLabProjectTerraformModulesApi api = api();

        final Throwable thrown = catchThrowable(() ->
                api.callByModuleVersion("group/sub/project", "module_name", "module_system", "module_version", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void callByModuleVersion_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectTerraformModulesApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.callByModuleVersion(value, "module_name", "module_system", "module_version"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void authorizeFile_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().authorizeFile("group/sub/project", "module_name", "module_system", "module_version");

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "PUT /api/v4/projects/group%2Fsub%2Fproject/packages/terraform/modules/module_name/module_system/module_version/file/authorize");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void authorizeFile_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().authorizeFile("group/sub/project", "module_name", "module_system", "module_version"));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void authorizeFile_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectTerraformModulesApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.authorizeFile(value, "module_name", "module_system", "module_version"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void file_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().file(
                        "group/sub/project",
                        "module_name",
                        "module_system",
                        "module_version",
                        MultipartFormData.builder().text("field", "value").build());

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "PUT /api/v4/projects/group%2Fsub%2Fproject/packages/terraform/modules/module_name/module_system/module_version/file");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("name=\"field\"");
        });
    }

    @Test
    void file_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().file(
                        "group/sub/project",
                        "module_name",
                        "module_system",
                        "module_version",
                        MultipartFormData.builder().text("field", "value").build()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void file_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectTerraformModulesApi api = api();
        final MultipartFormData form =
                MultipartFormData.builder().text("field", "value").build();

        final Throwable thrown =
                catchThrowable(() -> api.file(value, "module_name", "module_system", "module_version", form));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getV1Versions_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(GitLabTerraformModuleVersions.class, "terraform-module-versions.json")));

        final Optional<GitLabTerraformModuleVersions> result =
                api().getV1Versions("module_namespace", "module_name", "module_system");
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(TerraformModulesCatalogFixtures.terraformModuleVersions());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "GET /api/v4/packages/terraform/modules/v1/module_namespace/module_name/module_system/versions");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getV1Versions_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitLabTerraformModuleVersions> result =
                api().getV1Versions("module_namespace", "module_name", "module_system");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getV1Versions_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectTerraformModulesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getV1Versions(value, "module_name", "module_system"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("moduleNamespace");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getV1Download_shouldReturnTheLocation_whenResponseIsARedirect() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(302, null, "Location", "https://gitlab.example.test/files/1"));

        final URI location = api().getV1Download("module_namespace", "module_name", "module_system");

        assertThat(location).hasToString("https://gitlab.example.test/files/1");
    }

    @Test
    void getV1Download_shouldWriteTheBytes_whenResponseIsOk() throws Exception {
        when(transport.stream(any())).thenReturn(HttpStreamResponse.buffered(response(200, "abc")));
        final ByteArrayOutputStream out = new ByteArrayOutputStream();

        final long written = api().getV1Download("module_namespace", "module_name", "module_system", out);

        final ArgumentCaptor<HttpRequest> captured = ArgumentCaptor.forClass(HttpRequest.class);
        verify(transport).stream(captured.capture());

        assertSoftly(softly -> {
            softly.assertThat(written).isEqualTo(3L);
            softly.assertThat(out).hasToString("abc");
            softly.assertThat(captured.getValue().headers().get("Accept")).contains("*/*");
        });
    }

    @Test
    void getV1Download_shouldWriteTheFile_whenTheTargetIsAPath(@TempDir final Path directory) throws Exception {
        when(transport.stream(any())).thenReturn(HttpStreamResponse.buffered(response(200, "abc")));
        final Path target = directory.resolve("download.bin");

        final Path written = api().getV1Download("module_namespace", "module_name", "module_system", target);

        final ArgumentCaptor<HttpRequest> captured = ArgumentCaptor.forClass(HttpRequest.class);
        verify(transport).stream(captured.capture());

        assertSoftly(softly -> {
            softly.assertThat(written).hasContent("abc");
            softly.assertThat(captured.getValue().headers().get("Accept")).contains("*/*");
        });
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getV1Download_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectTerraformModulesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getV1Download(value, "module_name", "module_system"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("moduleNamespace");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getV1_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(GitLabTerraformModuleVersion.class, "terraform-module-version.json")));

        final Optional<GitLabTerraformModuleVersion> result =
                api().getV1("module_namespace", "module_name", "module_system");
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(TerraformModulesCatalogFixtures.terraformModuleVersion());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/packages/terraform/modules/v1/module_namespace/module_name/module_system");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getV1_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitLabTerraformModuleVersion> result =
                api().getV1("module_namespace", "module_name", "module_system");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getV1_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectTerraformModulesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getV1(value, "module_name", "module_system"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("moduleNamespace");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void callV1Download_shouldReturnTrue_whenTheResourceExists() throws Exception {
        when(transport.execute(any())).thenReturn(response(200, null));

        final boolean exists =
                api().callV1Download("module_namespace", "module_name", "module_system", "module_version");

        assertThat(exists).isTrue();
    }

    @Test
    void callV1Download_shouldReturnFalse_whenTheResourceIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final boolean exists =
                api().callV1Download("module_namespace", "module_name", "module_system", "module_version");

        assertThat(exists).isFalse();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void callV1Download_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectTerraformModulesApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.callV1Download(value, "module_name", "module_system", "module_version"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("moduleNamespace");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getV1File_shouldWriteTheBytes_whenResponseIsOk() throws Exception {
        when(transport.stream(any())).thenReturn(HttpStreamResponse.buffered(response(200, "abc")));
        final ByteArrayOutputStream out = new ByteArrayOutputStream();

        final long written = api().getV1File("module_namespace", "module_name", "module_system", "module_version", out);

        final ArgumentCaptor<HttpRequest> captured = ArgumentCaptor.forClass(HttpRequest.class);
        verify(transport).stream(captured.capture());

        assertSoftly(softly -> {
            softly.assertThat(written).isEqualTo(3L);
            softly.assertThat(out).hasToString("abc");
            softly.assertThat(captured.getValue().headers().get("Accept"))
                    .contains("application/octet-stream, */*;q=0.1");
        });
    }

    @Test
    void getV1File_shouldWriteTheFile_whenTheTargetIsAPath(@TempDir final Path directory) throws Exception {
        when(transport.stream(any())).thenReturn(HttpStreamResponse.buffered(response(200, "abc")));
        final Path target = directory.resolve("download.bin");

        final Path written =
                api().getV1File("module_namespace", "module_name", "module_system", "module_version", target);

        final ArgumentCaptor<HttpRequest> captured = ArgumentCaptor.forClass(HttpRequest.class);
        verify(transport).stream(captured.capture());

        assertSoftly(softly -> {
            softly.assertThat(written).hasContent("abc");
            softly.assertThat(captured.getValue().headers().get("Accept"))
                    .contains("application/octet-stream, */*;q=0.1");
        });
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getV1File_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectTerraformModulesApi api = api();
        final OutputStream out = OutputStream.nullOutputStream();

        final Throwable thrown =
                catchThrowable(() -> api.getV1File(value, "module_name", "module_system", "module_version", out));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("moduleNamespace");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getV1ByModuleVersion_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(GitLabTerraformModuleVersion.class, "terraform-module-version.json")));

        final Optional<GitLabTerraformModuleVersion> result =
                api().getV1ByModuleVersion("module_namespace", "module_name", "module_system", "module_version");
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(TerraformModulesCatalogFixtures.terraformModuleVersion());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "GET /api/v4/packages/terraform/modules/v1/module_namespace/module_name/module_system/module_version");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getV1ByModuleVersion_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitLabTerraformModuleVersion> result =
                api().getV1ByModuleVersion("module_namespace", "module_name", "module_system", "module_version");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getV1ByModuleVersion_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectTerraformModulesApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.getV1ByModuleVersion(value, "module_name", "module_system", "module_version"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("moduleNamespace");
        GitLabApiTestClients.verifyNoRequest(transport);
    }
}
