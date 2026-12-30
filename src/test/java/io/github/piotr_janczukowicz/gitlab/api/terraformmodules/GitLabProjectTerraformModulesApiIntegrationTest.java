package io.github.piotr_janczukowicz.gitlab.api.terraformmodules;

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
import io.github.piotr_janczukowicz.testsupport.IoFunction;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.net.URI;
import java.nio.file.Path;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;
import org.junit.jupiter.api.io.TempDir;

@IntegrationTest
class GitLabProjectTerraformModulesApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabProjectTerraformModulesApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabProjectTerraformModulesApi(GitLabCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitLabProjectTerraformModulesApi> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            request.accept(new GitLabProjectTerraformModulesApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void call_shouldReturnTrue_whenTheResourceExists() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/terraform/modules/module_name/module_system",
                200);

        final boolean exists = call(api -> api.call("group/sub/project", "module_name", "module_system"));

        assertThat(exists).isTrue();
    }

    @Test
    void callByModuleVersion_shouldReturnTrue_whenTheResourceExists() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/terraform/modules/module_name/module_system/module_version",
                200);

        final boolean exists = call(
                api -> api.callByModuleVersion("group/sub/project", "module_name", "module_system", "module_version"));

        assertThat(exists).isTrue();
    }

    @Test
    void authorizeFile_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/terraform/modules/module_name/module_system/module_version/file/authorize",
                GitLabApiStubSupport.noContent());

        run(api -> api.authorizeFile("group/sub/project", "module_name", "module_system", "module_version"));

        HTTP.verifyRequested(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/terraform/modules/module_name/module_system/module_version/file/authorize");
        HTTP.verifyAbsentBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/terraform/modules/module_name/module_system/module_version/file/authorize");
    }

    @Test
    void authorizeFile_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/terraform/modules/module_name/module_system/module_version/file/authorize",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectTerraformModulesApi> request =
                api -> api.authorizeFile("group/sub/project", "module_name", "module_system", "module_version");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/terraform/modules/module_name/module_system/module_version/file/authorize");
    }

    @Test
    void file_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/terraform/modules/module_name/module_system/module_version/file",
                GitLabApiStubSupport.noContent());

        run(api -> api.file(
                "group/sub/project",
                "module_name",
                "module_system",
                "module_version",
                MultipartFormData.builder().text("field", "value").build()));

        HTTP.verifyRequested(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/terraform/modules/module_name/module_system/module_version/file");
    }

    @Test
    void file_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/terraform/modules/module_name/module_system/module_version/file",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectTerraformModulesApi> request = api -> api.file(
                "group/sub/project",
                "module_name",
                "module_system",
                "module_version",
                MultipartFormData.builder().text("field", "value").build());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/terraform/modules/module_name/module_system/module_version/file");
    }

    @Test
    void getV1Versions_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/packages/terraform/modules/v1/module_namespace/module_name/module_system/versions",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabTerraformModuleVersions.class, "terraform-module-versions.json")));

        final Optional<GitLabTerraformModuleVersions> result =
                call(api -> api.getV1Versions("module_namespace", "module_name", "module_system"));

        assertThat(result).contains(TerraformModulesCatalogFixtures.terraformModuleVersions());
        HTTP.verifyRequested(
                GET, "/api/v4/packages/terraform/modules/v1/module_namespace/module_name/module_system/versions");
        HTTP.verifyAbsentBody(
                GET, "/api/v4/packages/terraform/modules/v1/module_namespace/module_name/module_system/versions");
    }

    @Test
    void getV1Versions_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/packages/terraform/modules/v1/module_namespace/module_name/module_system/versions",
                GitLabApiStubSupport.notFound());

        final Optional<GitLabTerraformModuleVersions> result =
                call(api -> api.getV1Versions("module_namespace", "module_name", "module_system"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(
                GET, "/api/v4/packages/terraform/modules/v1/module_namespace/module_name/module_system/versions");
    }

    @Test
    void getV1Download_shouldReturnTheLocation_whenResponseIsARedirect() throws Exception {
        HTTP.stubRedirect(
                "/api/v4/packages/terraform/modules/v1/module_namespace/module_name/module_system/download",
                "https://gitlab.example.test/files/1",
                302);

        final URI location = call(api -> api.getV1Download("module_namespace", "module_name", "module_system"));

        assertThat(location).hasToString("https://gitlab.example.test/files/1");
    }

    @Test
    void getV1Download_shouldWriteTheBytes_whenTheRedirectLeadsToAFile() throws Exception {
        HTTP.stubRedirect(
                "/api/v4/packages/terraform/modules/v1/module_namespace/module_name/module_system/download",
                HTTP.uri("/redirected.bin").toString(),
                302);
        HTTP.stub(GET, "/redirected.bin", StubHttpServer.status(200).body(new byte[] {1, 2, 3}));
        final ByteArrayOutputStream out = new ByteArrayOutputStream();

        run(api -> api.getV1Download("module_namespace", "module_name", "module_system", out));

        assertThat(out.toByteArray()).containsExactly(1, 2, 3);
        HTTP.verifyRequested(GET, "/redirected.bin");
        HTTP.verifyHeader(GET, "/redirected.bin", "Accept", "*/*");
    }

    @Test
    void getV1_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/packages/terraform/modules/v1/module_namespace/module_name/module_system",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabTerraformModuleVersion.class, "terraform-module-version.json")));

        final Optional<GitLabTerraformModuleVersion> result =
                call(api -> api.getV1("module_namespace", "module_name", "module_system"));

        assertThat(result).contains(TerraformModulesCatalogFixtures.terraformModuleVersion());
        HTTP.verifyRequested(GET, "/api/v4/packages/terraform/modules/v1/module_namespace/module_name/module_system");
        HTTP.verifyAbsentBody(GET, "/api/v4/packages/terraform/modules/v1/module_namespace/module_name/module_system");
    }

    @Test
    void getV1_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/packages/terraform/modules/v1/module_namespace/module_name/module_system",
                GitLabApiStubSupport.notFound());

        final Optional<GitLabTerraformModuleVersion> result =
                call(api -> api.getV1("module_namespace", "module_name", "module_system"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/api/v4/packages/terraform/modules/v1/module_namespace/module_name/module_system");
    }

    @Test
    void callV1Download_shouldReturnTrue_whenTheResourceExists() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/packages/terraform/modules/v1/module_namespace/module_name/module_system/module_version/download",
                200);

        final boolean exists =
                call(api -> api.callV1Download("module_namespace", "module_name", "module_system", "module_version"));

        assertThat(exists).isTrue();
    }

    @Test
    void getV1File_shouldWriteTheBytes_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/packages/terraform/modules/v1/module_namespace/module_name/module_system/module_version/file",
                StubHttpServer.status(200).body(new byte[] {1, 2, 3}));
        final ByteArrayOutputStream out = new ByteArrayOutputStream();

        run(api -> api.getV1File("module_namespace", "module_name", "module_system", "module_version", out));

        assertThat(out.toByteArray()).containsExactly(1, 2, 3);
        HTTP.verifyRequested(
                GET,
                "/api/v4/packages/terraform/modules/v1/module_namespace/module_name/module_system/module_version/file");
        HTTP.verifyAbsentBody(
                GET,
                "/api/v4/packages/terraform/modules/v1/module_namespace/module_name/module_system/module_version/file");
        HTTP.verifyHeader(
                GET,
                "/api/v4/packages/terraform/modules/v1/module_namespace/module_name/module_system/module_version/file",
                "Accept",
                "application/octet-stream, */*;q=0.1");
    }

    @Test
    void getV1File_shouldWriteTheFile_whenTheTargetIsAPath(@TempDir final Path directory) throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/packages/terraform/modules/v1/module_namespace/module_name/module_system/module_version/file",
                StubHttpServer.status(200).body(new byte[] {1, 2, 3}));
        final Path target = directory.resolve("download.bin");

        final Path written = call(
                api -> api.getV1File("module_namespace", "module_name", "module_system", "module_version", target));

        assertThat(written).hasBinaryContent(new byte[] {1, 2, 3});
    }

    @Test
    void getV1ByModuleVersion_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/packages/terraform/modules/v1/module_namespace/module_name/module_system/module_version",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabTerraformModuleVersion.class, "terraform-module-version.json")));

        final Optional<GitLabTerraformModuleVersion> result = call(
                api -> api.getV1ByModuleVersion("module_namespace", "module_name", "module_system", "module_version"));

        assertThat(result).contains(TerraformModulesCatalogFixtures.terraformModuleVersion());
        HTTP.verifyRequested(
                GET, "/api/v4/packages/terraform/modules/v1/module_namespace/module_name/module_system/module_version");
        HTTP.verifyAbsentBody(
                GET, "/api/v4/packages/terraform/modules/v1/module_namespace/module_name/module_system/module_version");
    }

    @Test
    void getV1ByModuleVersion_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/packages/terraform/modules/v1/module_namespace/module_name/module_system/module_version",
                GitLabApiStubSupport.notFound());

        final Optional<GitLabTerraformModuleVersion> result = call(
                api -> api.getV1ByModuleVersion("module_namespace", "module_name", "module_system", "module_version"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(
                GET, "/api/v4/packages/terraform/modules/v1/module_namespace/module_name/module_system/module_version");
    }
}
