package io.github.piotr_janczukowicz.gitlab.api.groupimportandexport;

import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.gitlab.api.common.GitLabGroupImportAndExportGetExportRelationsStatusVariants;
import io.github.piotr_janczukowicz.gitlab.client.GitLabCaller;
import io.github.piotr_janczukowicz.gitlab.client.GitLabClient;
import io.github.piotr_janczukowicz.gitlab.client.exception.GitLabNotFoundException;
import io.github.piotr_janczukowicz.gitlab.test.GitLabApiSamples;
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
class GitLabGroupImportAndExportApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabGroupImportAndExportApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabGroupImportAndExportApi(GitLabCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitLabGroupImportAndExportApi> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            request.accept(new GitLabGroupImportAndExportApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void authorize_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(POST, "/api/v4/groups/import/authorize", GitLabApiStubSupport.noContent());

        run(GitLabGroupImportAndExportApi::authorize);

        HTTP.verifyRequested(POST, "/api/v4/groups/import/authorize");
        HTTP.verifyAbsentBody(POST, "/api/v4/groups/import/authorize");
    }

    @Test
    void authorize_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/groups/import/authorize", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabGroupImportAndExportApi> request = GitLabGroupImportAndExportApi::authorize;

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/groups/import/authorize");
    }

    @Test
    void create_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(POST, "/api/v4/groups/import", GitLabApiStubSupport.noContent());

        run(api -> api.create(MultipartFormData.builder().text("field", "value").build()));

        HTTP.verifyRequested(POST, "/api/v4/groups/import");
    }

    @Test
    void create_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/groups/import", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabGroupImportAndExportApi> request = api ->
                api.create(MultipartFormData.builder().text("field", "value").build());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/groups/import");
    }

    @Test
    void getDownload_shouldWriteTheBytes_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/groups/group%2Fsub%2Fproject/export/download",
                StubHttpServer.status(200).body(new byte[] {1, 2, 3}));
        final ByteArrayOutputStream out = new ByteArrayOutputStream();

        run(api -> api.getDownload("group/sub/project", out));

        assertThat(out.toByteArray()).containsExactly(1, 2, 3);
        HTTP.verifyRequested(GET, "/api/v4/groups/group%2Fsub%2Fproject/export/download");
        HTTP.verifyAbsentBody(GET, "/api/v4/groups/group%2Fsub%2Fproject/export/download");
        HTTP.verifyHeader(
                GET,
                "/api/v4/groups/group%2Fsub%2Fproject/export/download",
                "Accept",
                "application/octet-stream, */*;q=0.1");
    }

    @Test
    void getDownload_shouldWriteTheFile_whenTheTargetIsAPath(@TempDir final Path directory) throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/groups/group%2Fsub%2Fproject/export/download",
                StubHttpServer.status(200).body(new byte[] {1, 2, 3}));
        final Path target = directory.resolve("download.bin");

        final Path written = call(api -> api.getDownload("group/sub/project", target));

        assertThat(written).hasBinaryContent(new byte[] {1, 2, 3});
    }

    @Test
    void createGroup_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(POST, "/api/v4/groups/group%2Fsub%2Fproject/export", GitLabApiStubSupport.noContent());

        run(api -> api.createGroup("group/sub/project"));

        HTTP.verifyRequested(POST, "/api/v4/groups/group%2Fsub%2Fproject/export");
        HTTP.verifyAbsentBody(POST, "/api/v4/groups/group%2Fsub%2Fproject/export");
    }

    @Test
    void createGroup_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/groups/group%2Fsub%2Fproject/export", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabGroupImportAndExportApi> request = api -> api.createGroup("group/sub/project");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/groups/group%2Fsub%2Fproject/export");
    }

    @Test
    void createExportRelation_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(POST, "/api/v4/groups/group%2Fsub%2Fproject/export_relations", GitLabApiStubSupport.noContent());

        run(api -> api.createExportRelation(
                "group/sub/project",
                GroupImportAndExportCatalogFixtures.groupImportAndExportCreateExportRelationPayload()));

        HTTP.verifyRequested(POST, "/api/v4/groups/group%2Fsub%2Fproject/export_relations");
        HTTP.verifyBody(
                POST,
                "/api/v4/groups/group%2Fsub%2Fproject/export_relations",
                GitLabApiStubSupport.json(
                        GroupImportAndExportCatalogFixtures.groupImportAndExportCreateExportRelationPayload()));
        HTTP.verifyHeader(
                POST, "/api/v4/groups/group%2Fsub%2Fproject/export_relations", "Content-Type", "application/json");
    }

    @Test
    void createExportRelation_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/groups/group%2Fsub%2Fproject/export_relations", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabGroupImportAndExportApi> request = api -> api.createExportRelation(
                "group/sub/project",
                GroupImportAndExportCatalogFixtures.groupImportAndExportCreateExportRelationPayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/groups/group%2Fsub%2Fproject/export_relations");
    }

    @Test
    void createExportRelationWithoutBody_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(POST, "/api/v4/groups/group%2Fsub%2Fproject/export_relations", GitLabApiStubSupport.noContent());

        run(api -> api.createExportRelation("group/sub/project"));

        HTTP.verifyRequested(POST, "/api/v4/groups/group%2Fsub%2Fproject/export_relations");
        HTTP.verifyAbsentBody(POST, "/api/v4/groups/group%2Fsub%2Fproject/export_relations");
    }

    @Test
    void createExportRelationWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/groups/group%2Fsub%2Fproject/export_relations", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabGroupImportAndExportApi> request = api -> api.createExportRelation("group/sub/project");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/groups/group%2Fsub%2Fproject/export_relations");
    }

    @Test
    void getExportRelationsDownload_shouldWriteTheBytes_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/groups/group%2Fsub%2Fproject/export_relations/download",
                StubHttpServer.status(200).body(new byte[] {1, 2, 3}));
        final ByteArrayOutputStream out = new ByteArrayOutputStream();

        run(api -> api.getExportRelationsDownload(
                "group/sub/project", GitLabGroupImportAndExportGetExportRelationsDownloadFilter.of("relation"), out));

        assertThat(out.toByteArray()).containsExactly(1, 2, 3);
        HTTP.verifyRequested(GET, "/api/v4/groups/group%2Fsub%2Fproject/export_relations/download");
        HTTP.verifyQueryParam(
                GET, "/api/v4/groups/group%2Fsub%2Fproject/export_relations/download", "relation", "relation");
        HTTP.verifyNoQueryParam(GET, "/api/v4/groups/group%2Fsub%2Fproject/export_relations/download", "batched");
        HTTP.verifyNoQueryParam(GET, "/api/v4/groups/group%2Fsub%2Fproject/export_relations/download", "batch_number");
        HTTP.verifyAbsentBody(GET, "/api/v4/groups/group%2Fsub%2Fproject/export_relations/download");
        HTTP.verifyHeader(
                GET,
                "/api/v4/groups/group%2Fsub%2Fproject/export_relations/download",
                "Accept",
                "application/octet-stream, */*;q=0.1");
    }

    @Test
    void getExportRelationsDownload_shouldWriteTheFile_whenTheTargetIsAPath(@TempDir final Path directory)
            throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/groups/group%2Fsub%2Fproject/export_relations/download",
                StubHttpServer.status(200).body(new byte[] {1, 2, 3}));
        final Path target = directory.resolve("download.bin");

        final Path written = call(api -> api.getExportRelationsDownload(
                "group/sub/project",
                GitLabGroupImportAndExportGetExportRelationsDownloadFilter.of("relation"),
                target));

        assertThat(written).hasBinaryContent(new byte[] {1, 2, 3});
    }

    @Test
    void getExportRelationsStatus_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/groups/group%2Fsub%2Fproject/export_relations/status",
                GitLabApiStubSupport.okJson(FileUtils.readString(
                        GitLabGroupImportAndExportGetExportRelationsStatusVariants.class,
                        "group-import-and-export-get-export-relations-status-variants-as-objects.json")));

        final GitLabGroupImportAndExportGetExportRelationsStatusVariants result =
                call(api -> api.getExportRelationsStatus("group/sub/project"));

        assertThat(result).isEqualTo(GitLabApiSamples.gitLabGroupImportAndExportGetExportRelationsStatusVariants());
        HTTP.verifyRequested(GET, "/api/v4/groups/group%2Fsub%2Fproject/export_relations/status");
        HTTP.verifyNoQueryParam(GET, "/api/v4/groups/group%2Fsub%2Fproject/export_relations/status", "relation");
        HTTP.verifyAbsentBody(GET, "/api/v4/groups/group%2Fsub%2Fproject/export_relations/status");
    }

    @Test
    void getExportRelationsStatus_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/api/v4/groups/group%2Fsub%2Fproject/export_relations/status", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabGroupImportAndExportApi, Object> request =
                api -> api.getExportRelationsStatus("group/sub/project");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(GET, "/api/v4/groups/group%2Fsub%2Fproject/export_relations/status");
    }
}
