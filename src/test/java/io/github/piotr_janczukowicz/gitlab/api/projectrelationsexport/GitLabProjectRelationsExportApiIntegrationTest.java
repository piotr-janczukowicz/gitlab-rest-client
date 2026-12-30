package io.github.piotr_janczukowicz.gitlab.api.projectrelationsexport;

import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.gitlab.api.common.GitLabProjectRelationsExportGetStatusVariants;
import io.github.piotr_janczukowicz.gitlab.client.GitLabCaller;
import io.github.piotr_janczukowicz.gitlab.client.GitLabClient;
import io.github.piotr_janczukowicz.gitlab.client.exception.GitLabNotFoundException;
import io.github.piotr_janczukowicz.gitlab.test.GitLabApiSamples;
import io.github.piotr_janczukowicz.gitlab.test.GitLabApiStubSupport;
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
class GitLabProjectRelationsExportApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabProjectRelationsExportApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabProjectRelationsExportApi(GitLabCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitLabProjectRelationsExportApi> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            request.accept(new GitLabProjectRelationsExportApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void create_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(POST, "/api/v4/projects/group%2Fsub%2Fproject/export_relations", GitLabApiStubSupport.noContent());

        run(api -> api.create(
                "group/sub/project", ProjectRelationsExportCatalogFixtures.projectRelationsExportCreatePayload()));

        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/export_relations");
        HTTP.verifyBody(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/export_relations",
                GitLabApiStubSupport.json(ProjectRelationsExportCatalogFixtures.projectRelationsExportCreatePayload()));
        HTTP.verifyHeader(
                POST, "/api/v4/projects/group%2Fsub%2Fproject/export_relations", "Content-Type", "application/json");
    }

    @Test
    void create_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/projects/group%2Fsub%2Fproject/export_relations", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectRelationsExportApi> request = api -> api.create(
                "group/sub/project", ProjectRelationsExportCatalogFixtures.projectRelationsExportCreatePayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/export_relations");
    }

    @Test
    void createWithoutBody_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(POST, "/api/v4/projects/group%2Fsub%2Fproject/export_relations", GitLabApiStubSupport.noContent());

        run(api -> api.create("group/sub/project"));

        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/export_relations");
        HTTP.verifyAbsentBody(POST, "/api/v4/projects/group%2Fsub%2Fproject/export_relations");
    }

    @Test
    void createWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/projects/group%2Fsub%2Fproject/export_relations", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectRelationsExportApi> request = api -> api.create("group/sub/project");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/export_relations");
    }

    @Test
    void getDownloadOctetStream_shouldWriteTheBytes_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/export_relations/download",
                StubHttpServer.status(200).body(new byte[] {1, 2, 3}));
        final ByteArrayOutputStream out = new ByteArrayOutputStream();

        run(api -> api.getDownloadOctetStream(
                "group/sub/project", GitLabProjectRelationsExportGetDownloadFilter.of("relation"), out));

        assertThat(out.toByteArray()).containsExactly(1, 2, 3);
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/export_relations/download");
        HTTP.verifyQueryParam(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/export_relations/download", "relation", "relation");
        HTTP.verifyNoQueryParam(GET, "/api/v4/projects/group%2Fsub%2Fproject/export_relations/download", "batched");
        HTTP.verifyNoQueryParam(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/export_relations/download", "batch_number");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/export_relations/download");
    }

    @Test
    void getDownloadOctetStream_shouldWriteTheFile_whenTheTargetIsAPath(@TempDir final Path directory)
            throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/export_relations/download",
                StubHttpServer.status(200).body(new byte[] {1, 2, 3}));
        final Path target = directory.resolve("download.bin");

        final Path written = call(api -> api.getDownloadOctetStream(
                "group/sub/project", GitLabProjectRelationsExportGetDownloadFilter.of("relation"), target));

        assertThat(written).hasBinaryContent(new byte[] {1, 2, 3});
    }

    @Test
    void getDownloadGzip_shouldWriteTheBytes_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/export_relations/download",
                StubHttpServer.status(200).body(new byte[] {1, 2, 3}));
        final ByteArrayOutputStream out = new ByteArrayOutputStream();

        run(api -> api.getDownloadGzip(
                "group/sub/project", GitLabProjectRelationsExportGetDownloadFilter.of("relation"), out));

        assertThat(out.toByteArray()).containsExactly(1, 2, 3);
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/export_relations/download");
        HTTP.verifyQueryParam(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/export_relations/download", "relation", "relation");
        HTTP.verifyNoQueryParam(GET, "/api/v4/projects/group%2Fsub%2Fproject/export_relations/download", "batched");
        HTTP.verifyNoQueryParam(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/export_relations/download", "batch_number");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/export_relations/download");
    }

    @Test
    void getDownloadGzip_shouldWriteTheFile_whenTheTargetIsAPath(@TempDir final Path directory) throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/export_relations/download",
                StubHttpServer.status(200).body(new byte[] {1, 2, 3}));
        final Path target = directory.resolve("download.bin");

        final Path written = call(api -> api.getDownloadGzip(
                "group/sub/project", GitLabProjectRelationsExportGetDownloadFilter.of("relation"), target));

        assertThat(written).hasBinaryContent(new byte[] {1, 2, 3});
    }

    @Test
    void getStatus_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/export_relations/status",
                GitLabApiStubSupport.okJson(FileUtils.readString(
                        GitLabProjectRelationsExportGetStatusVariants.class,
                        "project-relations-export-get-status-variants-as-objects.json")));

        final GitLabProjectRelationsExportGetStatusVariants result = call(api -> api.getStatus("group/sub/project"));

        assertThat(result).isEqualTo(GitLabApiSamples.gitLabProjectRelationsExportGetStatusVariants());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/export_relations/status");
        HTTP.verifyNoQueryParam(GET, "/api/v4/projects/group%2Fsub%2Fproject/export_relations/status", "relation");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/export_relations/status");
    }

    @Test
    void getStatus_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/export_relations/status", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectRelationsExportApi, Object> request = api -> api.getStatus("group/sub/project");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/export_relations/status");
    }
}
