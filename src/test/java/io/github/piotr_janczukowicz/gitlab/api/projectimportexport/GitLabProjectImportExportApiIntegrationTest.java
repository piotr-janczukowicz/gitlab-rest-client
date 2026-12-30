package io.github.piotr_janczukowicz.gitlab.api.projectimportexport;

import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.gitlab.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabProjectImportStatus;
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
import java.nio.file.Path;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;
import org.junit.jupiter.api.io.TempDir;

@IntegrationTest
class GitLabProjectImportExportApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabProjectImportExportApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabProjectImportExportApi(GitLabCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitLabProjectImportExportApi> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            request.accept(new GitLabProjectImportExportApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void authorize_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(POST, "/api/v4/projects/import/authorize", GitLabApiStubSupport.noContent());

        run(GitLabProjectImportExportApi::authorize);

        HTTP.verifyRequested(POST, "/api/v4/projects/import/authorize");
        HTTP.verifyAbsentBody(POST, "/api/v4/projects/import/authorize");
    }

    @Test
    void authorize_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/projects/import/authorize", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectImportExportApi> request = GitLabProjectImportExportApi::authorize;

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/import/authorize");
    }

    @Test
    void create_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/import",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabProjectImportStatus.class, "project-import-status.json")));

        final GitLabProjectImportStatus result = call(api ->
                api.create(MultipartFormData.builder().text("field", "value").build()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.projectImportStatus());
        HTTP.verifyRequested(POST, "/api/v4/projects/import");
    }

    @Test
    void create_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/projects/import", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectImportExportApi, Object> request = api ->
                api.create(MultipartFormData.builder().text("field", "value").build());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/import");
    }

    @Test
    void getImport_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/import",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabProjectImportStatus.class, "project-import-status.json")));

        final GitLabProjectImportStatus result = call(api -> api.getImport("group/sub/project"));

        assertThat(result).isEqualTo(CommonCatalogFixtures.projectImportStatus());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/import");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/import");
    }

    @Test
    void getImport_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/api/v4/projects/group%2Fsub%2Fproject/import", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectImportExportApi, Object> request = api -> api.getImport("group/sub/project");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/import");
    }

    @Test
    void git_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/import/git",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabProjectImportStatus.class, "project-import-status.json")));

        final GitLabProjectImportStatus result = call(api ->
                api.git("group/sub/project", ProjectImportExportCatalogFixtures.projectImportExportGitPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.projectImportStatus());
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/import/git");
        HTTP.verifyBody(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/import/git",
                GitLabApiStubSupport.json(ProjectImportExportCatalogFixtures.projectImportExportGitPayload()));
        HTTP.verifyHeader(
                POST, "/api/v4/projects/group%2Fsub%2Fproject/import/git", "Content-Type", "application/json");
    }

    @Test
    void git_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/projects/group%2Fsub%2Fproject/import/git", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectImportExportApi, Object> request =
                api -> api.git("group/sub/project", ProjectImportExportCatalogFixtures.projectImportExportGitPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/import/git");
    }

    @Test
    void getExport_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/export",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabProjectExportStatus.class, "project-export-status.json")));

        final GitLabProjectExportStatus result = call(api -> api.getExport("group/sub/project"));

        assertThat(result).isEqualTo(ProjectImportExportCatalogFixtures.projectExportStatus());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/export");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/export");
    }

    @Test
    void getExport_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/api/v4/projects/group%2Fsub%2Fproject/export", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectImportExportApi, Object> request = api -> api.getExport("group/sub/project");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/export");
    }

    @Test
    void createProject_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(POST, "/api/v4/projects/group%2Fsub%2Fproject/export", GitLabApiStubSupport.noContent());

        run(api -> api.createProject(
                "group/sub/project", ProjectImportExportCatalogFixtures.projectImportExportCreateProjectPayload()));

        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/export");
        HTTP.verifyBody(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/export",
                GitLabApiStubSupport.json(
                        ProjectImportExportCatalogFixtures.projectImportExportCreateProjectPayload()));
        HTTP.verifyHeader(POST, "/api/v4/projects/group%2Fsub%2Fproject/export", "Content-Type", "application/json");
    }

    @Test
    void createProject_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/projects/group%2Fsub%2Fproject/export", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectImportExportApi> request = api -> api.createProject(
                "group/sub/project", ProjectImportExportCatalogFixtures.projectImportExportCreateProjectPayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/export");
    }

    @Test
    void createProjectWithoutBody_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(POST, "/api/v4/projects/group%2Fsub%2Fproject/export", GitLabApiStubSupport.noContent());

        run(api -> api.createProject("group/sub/project"));

        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/export");
        HTTP.verifyAbsentBody(POST, "/api/v4/projects/group%2Fsub%2Fproject/export");
    }

    @Test
    void createProjectWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/projects/group%2Fsub%2Fproject/export", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectImportExportApi> request = api -> api.createProject("group/sub/project");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/export");
    }

    @Test
    void getDownload_shouldWriteTheBytes_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/export/download",
                StubHttpServer.status(200).body(new byte[] {1, 2, 3}));
        final ByteArrayOutputStream out = new ByteArrayOutputStream();

        run(api -> api.getDownload("group/sub/project", out));

        assertThat(out.toByteArray()).containsExactly(1, 2, 3);
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/export/download");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/export/download");
        HTTP.verifyHeader(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/export/download",
                "Accept",
                "application/octet-stream, */*;q=0.1");
    }

    @Test
    void getDownload_shouldWriteTheFile_whenTheTargetIsAPath(@TempDir final Path directory) throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/export/download",
                StubHttpServer.status(200).body(new byte[] {1, 2, 3}));
        final Path target = directory.resolve("download.bin");

        final Path written = call(api -> api.getDownload("group/sub/project", target));

        assertThat(written).hasBinaryContent(new byte[] {1, 2, 3});
    }

    @Test
    void restoreGithubSync_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/import/github/sync/restore",
                GitLabApiStubSupport.noContent());

        run(api -> api.restoreGithubSync(
                "group/sub/project", ProjectImportExportCatalogFixtures.projectImportExportRestoreGithubSyncPayload()));

        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/import/github/sync/restore");
        HTTP.verifyBody(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/import/github/sync/restore",
                GitLabApiStubSupport.json(
                        ProjectImportExportCatalogFixtures.projectImportExportRestoreGithubSyncPayload()));
        HTTP.verifyHeader(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/import/github/sync/restore",
                "Content-Type",
                "application/json");
    }

    @Test
    void restoreGithubSync_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/import/github/sync/restore",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectImportExportApi> request = api -> api.restoreGithubSync(
                "group/sub/project", ProjectImportExportCatalogFixtures.projectImportExportRestoreGithubSyncPayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/import/github/sync/restore");
    }
}
