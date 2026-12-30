package io.github.piotr_janczukowicz.gitlab.api.jobsartifacts;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.gitlab.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabCiJob;
import io.github.piotr_janczukowicz.gitlab.client.GitLabCaller;
import io.github.piotr_janczukowicz.gitlab.client.GitLabClient;
import io.github.piotr_janczukowicz.gitlab.client.exception.GitLabNotFoundException;
import io.github.piotr_janczukowicz.gitlab.test.GitLabApiStubSupport;
import io.github.piotr_janczukowicz.test.http.StubHttpServer;
import io.github.piotr_janczukowicz.testsupport.IntegrationTest;
import io.github.piotr_janczukowicz.testsupport.IoConsumer;
import io.github.piotr_janczukowicz.testsupport.IoFunction;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.file.Path;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;
import org.junit.jupiter.api.io.TempDir;

@IntegrationTest
class GitLabProjectJobsArtifactsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabProjectJobsArtifactsApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabProjectJobsArtifactsApi(GitLabCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitLabProjectJobsArtifactsApi> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            request.accept(new GitLabProjectJobsArtifactsApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void get_shouldWriteTheBytes_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/jobs/3000000000/artifacts",
                StubHttpServer.status(200).body(new byte[] {1, 2, 3}));
        final ByteArrayOutputStream out = new ByteArrayOutputStream();

        run(api -> api.get("group/sub/project", 3_000_000_000L, out));

        assertThat(out.toByteArray()).containsExactly(1, 2, 3);
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/jobs/3000000000/artifacts");
        HTTP.verifyNoQueryParam(GET, "/api/v4/projects/group%2Fsub%2Fproject/jobs/3000000000/artifacts", "file_type");
        HTTP.verifyNoQueryParam(GET, "/api/v4/projects/group%2Fsub%2Fproject/jobs/3000000000/artifacts", "job_token");
        HTTP.verifyNoQueryParam(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/jobs/3000000000/artifacts", "download_mode");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/jobs/3000000000/artifacts");
        HTTP.verifyHeader(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/jobs/3000000000/artifacts",
                "Accept",
                "application/octet-stream, */*;q=0.1");
    }

    @Test
    void get_shouldWriteTheFile_whenTheTargetIsAPath(@TempDir final Path directory) throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/jobs/3000000000/artifacts",
                StubHttpServer.status(200).body(new byte[] {1, 2, 3}));
        final Path target = directory.resolve("download.bin");

        final Path written = call(api -> api.get("group/sub/project", 3_000_000_000L, target));

        assertThat(written).hasBinaryContent(new byte[] {1, 2, 3});
    }

    @Test
    void delete_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/jobs/3000000000/artifacts",
                GitLabApiStubSupport.noContent());

        run(api -> api.delete("group/sub/project", 3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/jobs/3000000000/artifacts");
        HTTP.verifyAbsentBody(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/jobs/3000000000/artifacts");
    }

    @Test
    void delete_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/jobs/3000000000/artifacts",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectJobsArtifactsApi> request =
                api -> api.delete("group/sub/project", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/jobs/3000000000/artifacts");
    }

    @Test
    void listTree_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/jobs/3000000000/artifacts/tree",
                GitLabApiStubSupport.okJson(
                                "[" + FileUtils.readString(GitLabCiJobArtifactEntry.class, "ci-job-artifact-entry.json")
                                        + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/api/v4/projects/group%2Fsub%2Fproject/jobs/3000000000/artifacts/tree?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson("["
                        + FileUtils.readString(GitLabCiJobArtifactEntry.class, "ci-job-artifact-entry.json") + "]"));

        final List<GitLabCiJobArtifactEntry> items =
                call(api -> api.listTree("group/sub/project", 3_000_000_000L).all());

        assertThat(items)
                .containsExactly(
                        JobsArtifactsCatalogFixtures.ciJobArtifactEntry(),
                        JobsArtifactsCatalogFixtures.ciJobArtifactEntry());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/jobs/3000000000/artifacts/tree", 2);
    }

    @Test
    void call_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/jobs/3000000000/artifacts/artifact_path",
                GitLabApiStubSupport.noContent());

        run(api -> api.call("group/sub/project", 3_000_000_000L, "artifact_path"));

        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/jobs/3000000000/artifacts/artifact_path");
        HTTP.verifyNoQueryParam(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/jobs/3000000000/artifacts/artifact_path", "job_token");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/jobs/3000000000/artifacts/artifact_path");
    }

    @Test
    void call_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/jobs/3000000000/artifacts/artifact_path",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectJobsArtifactsApi> request =
                api -> api.call("group/sub/project", 3_000_000_000L, "artifact_path");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/jobs/3000000000/artifacts/artifact_path");
    }

    @Test
    void keep_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/jobs/3000000000/artifacts/keep",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabCiJob.class, "ci-job.json")));

        final GitLabCiJob result = call(api -> api.keep("group/sub/project", 3_000_000_000L));

        assertThat(result).isEqualTo(CommonCatalogFixtures.ciJob());
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/jobs/3000000000/artifacts/keep");
        HTTP.verifyAbsentBody(POST, "/api/v4/projects/group%2Fsub%2Fproject/jobs/3000000000/artifacts/keep");
    }

    @Test
    void keep_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/jobs/3000000000/artifacts/keep",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectJobsArtifactsApi, Object> request =
                api -> api.keep("group/sub/project", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/jobs/3000000000/artifacts/keep");
    }
}
