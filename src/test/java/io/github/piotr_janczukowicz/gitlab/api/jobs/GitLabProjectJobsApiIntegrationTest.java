package io.github.piotr_janczukowicz.gitlab.api.jobs;

import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.gitlab.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabCiJob;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabProjectJobsPlayVariants;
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
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;
import org.junit.jupiter.api.io.TempDir;

@IntegrationTest
class GitLabProjectJobsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabProjectJobsApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabProjectJobsApi(GitLabCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitLabProjectJobsApi> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            request.accept(new GitLabProjectJobsApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void listPipelinesJobs_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/pipelines/3000000000/jobs",
                GitLabApiStubSupport.okJson("[" + FileUtils.readString(GitLabCiJob.class, "ci-job.json") + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/api/v4/projects/group%2Fsub%2Fproject/pipelines/3000000000/jobs?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson("[" + FileUtils.readString(GitLabCiJob.class, "ci-job.json") + "]"));

        final List<GitLabCiJob> items = call(api ->
                api.listPipelinesJobs("group/sub/project", 3_000_000_000L).all());

        assertThat(items).containsExactly(CommonCatalogFixtures.ciJob(), CommonCatalogFixtures.ciJob());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/pipelines/3000000000/jobs", 2);
    }

    @Test
    void listJobs_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/jobs",
                GitLabApiStubSupport.okJson("[" + FileUtils.readString(GitLabCiJob.class, "ci-job.json") + "]")
                        .header(
                                "Link",
                                "<" + base + "/api/v4/projects/group%2Fsub%2Fproject/jobs?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson("[" + FileUtils.readString(GitLabCiJob.class, "ci-job.json") + "]"));

        final List<GitLabCiJob> items =
                call(api -> api.listJobs("group/sub/project").all());

        assertThat(items).containsExactly(CommonCatalogFixtures.ciJob(), CommonCatalogFixtures.ciJob());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/jobs", 2);
    }

    @Test
    void get_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/jobs/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabCiJob.class, "ci-job.json")));

        final Optional<GitLabCiJob> result = call(api -> api.get("group/sub/project", 3_000_000_000L));

        assertThat(result).contains(CommonCatalogFixtures.ciJob());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/jobs/3000000000");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/jobs/3000000000");
    }

    @Test
    void get_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/api/v4/projects/group%2Fsub%2Fproject/jobs/3000000000", GitLabApiStubSupport.notFound());

        final Optional<GitLabCiJob> result = call(api -> api.get("group/sub/project", 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/jobs/3000000000");
    }

    @Test
    void getTrace_shouldReturnTheText_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/jobs/3000000000/trace",
                GitLabApiStubSupport.okJson("echo hi"));

        final String text = call(api -> api.getTrace("group/sub/project", 3_000_000_000L));

        assertThat(text).isEqualTo("echo hi");
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/jobs/3000000000/trace");
        HTTP.verifyNoQueryParam(GET, "/api/v4/projects/group%2Fsub%2Fproject/jobs/3000000000/trace", "byte_offset");
        HTTP.verifyNoQueryParam(GET, "/api/v4/projects/group%2Fsub%2Fproject/jobs/3000000000/trace", "byte_limit");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/jobs/3000000000/trace");
        HTTP.verifyHeader(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/jobs/3000000000/trace", "Accept", "text/plain, */*;q=0.1");
    }

    @Test
    void cancel_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/jobs/3000000000/cancel",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabCiJob.class, "ci-job.json")));

        final GitLabCiJob result = call(
                api -> api.cancel("group/sub/project", 3_000_000_000L, JobsCatalogFixtures.projectJobsCancelPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.ciJob());
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/jobs/3000000000/cancel");
        HTTP.verifyBody(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/jobs/3000000000/cancel",
                GitLabApiStubSupport.json(JobsCatalogFixtures.projectJobsCancelPayload()));
        HTTP.verifyHeader(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/jobs/3000000000/cancel",
                "Content-Type",
                "application/json");
    }

    @Test
    void cancel_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST, "/api/v4/projects/group%2Fsub%2Fproject/jobs/3000000000/cancel", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectJobsApi, Object> request =
                api -> api.cancel("group/sub/project", 3_000_000_000L, JobsCatalogFixtures.projectJobsCancelPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/jobs/3000000000/cancel");
    }

    @Test
    void cancelWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/jobs/3000000000/cancel",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabCiJob.class, "ci-job.json")));

        final GitLabCiJob result = call(api -> api.cancel("group/sub/project", 3_000_000_000L));

        assertThat(result).isEqualTo(CommonCatalogFixtures.ciJob());
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/jobs/3000000000/cancel");
        HTTP.verifyAbsentBody(POST, "/api/v4/projects/group%2Fsub%2Fproject/jobs/3000000000/cancel");
    }

    @Test
    void cancelWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST, "/api/v4/projects/group%2Fsub%2Fproject/jobs/3000000000/cancel", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectJobsApi, Object> request = api -> api.cancel("group/sub/project", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/jobs/3000000000/cancel");
    }

    @Test
    void retry_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/jobs/3000000000/retry",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabCiJob.class, "ci-job.json")));

        final GitLabCiJob result = call(
                api -> api.retry("group/sub/project", 3_000_000_000L, JobsCatalogFixtures.projectJobsRetryPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.ciJob());
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/jobs/3000000000/retry");
        HTTP.verifyBody(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/jobs/3000000000/retry",
                GitLabApiStubSupport.json(JobsCatalogFixtures.projectJobsRetryPayload()));
        HTTP.verifyHeader(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/jobs/3000000000/retry",
                "Content-Type",
                "application/json");
    }

    @Test
    void retry_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST, "/api/v4/projects/group%2Fsub%2Fproject/jobs/3000000000/retry", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectJobsApi, Object> request =
                api -> api.retry("group/sub/project", 3_000_000_000L, JobsCatalogFixtures.projectJobsRetryPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/jobs/3000000000/retry");
    }

    @Test
    void retryWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/jobs/3000000000/retry",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabCiJob.class, "ci-job.json")));

        final GitLabCiJob result = call(api -> api.retry("group/sub/project", 3_000_000_000L));

        assertThat(result).isEqualTo(CommonCatalogFixtures.ciJob());
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/jobs/3000000000/retry");
        HTTP.verifyAbsentBody(POST, "/api/v4/projects/group%2Fsub%2Fproject/jobs/3000000000/retry");
    }

    @Test
    void retryWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST, "/api/v4/projects/group%2Fsub%2Fproject/jobs/3000000000/retry", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectJobsApi, Object> request = api -> api.retry("group/sub/project", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/jobs/3000000000/retry");
    }

    @Test
    void erase_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/jobs/3000000000/erase",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabCiJob.class, "ci-job.json")));

        final GitLabCiJob result = call(api -> api.erase("group/sub/project", 3_000_000_000L));

        assertThat(result).isEqualTo(CommonCatalogFixtures.ciJob());
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/jobs/3000000000/erase");
        HTTP.verifyAbsentBody(POST, "/api/v4/projects/group%2Fsub%2Fproject/jobs/3000000000/erase");
    }

    @Test
    void erase_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST, "/api/v4/projects/group%2Fsub%2Fproject/jobs/3000000000/erase", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectJobsApi, Object> request = api -> api.erase("group/sub/project", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/jobs/3000000000/erase");
    }

    @Test
    void play_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/jobs/3000000000/play",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabProjectJobsPlayVariants.class, "ci-job.json")));

        final GitLabProjectJobsPlayVariants result = call(
                api -> api.play("group/sub/project", 3_000_000_000L, JobsCatalogFixtures.projectJobsPlayPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.ciJob());
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/jobs/3000000000/play");
        HTTP.verifyBody(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/jobs/3000000000/play",
                GitLabApiStubSupport.json(JobsCatalogFixtures.projectJobsPlayPayload()));
        HTTP.verifyHeader(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/jobs/3000000000/play",
                "Content-Type",
                "application/json");
    }

    @Test
    void play_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/projects/group%2Fsub%2Fproject/jobs/3000000000/play", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectJobsApi, Object> request =
                api -> api.play("group/sub/project", 3_000_000_000L, JobsCatalogFixtures.projectJobsPlayPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/jobs/3000000000/play");
    }

    @Test
    void playWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/jobs/3000000000/play",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabProjectJobsPlayVariants.class, "ci-job.json")));

        final GitLabProjectJobsPlayVariants result = call(api -> api.play("group/sub/project", 3_000_000_000L));

        assertThat(result).isEqualTo(CommonCatalogFixtures.ciJob());
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/jobs/3000000000/play");
        HTTP.verifyAbsentBody(POST, "/api/v4/projects/group%2Fsub%2Fproject/jobs/3000000000/play");
    }

    @Test
    void playWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/projects/group%2Fsub%2Fproject/jobs/3000000000/play", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectJobsApi, Object> request = api -> api.play("group/sub/project", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/jobs/3000000000/play");
    }

    @Test
    void getArtifactsDownload_shouldWriteTheBytes_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/jobs/artifacts/ref_name/download",
                StubHttpServer.status(200).body(new byte[] {1, 2, 3}));
        final ByteArrayOutputStream out = new ByteArrayOutputStream();

        run(api -> api.getArtifactsDownload(
                "group/sub/project", "ref_name", GitLabProjectJobsGetArtifactsDownloadFilter.of("job"), out));

        assertThat(out.toByteArray()).containsExactly(1, 2, 3);
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/jobs/artifacts/ref_name/download");
        HTTP.verifyQueryParam(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/jobs/artifacts/ref_name/download", "job", "job");
        HTTP.verifyNoQueryParam(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/jobs/artifacts/ref_name/download", "job_token");
        HTTP.verifyNoQueryParam(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/jobs/artifacts/ref_name/download",
                "search_recent_successful_pipelines");
        HTTP.verifyNoQueryParam(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/jobs/artifacts/ref_name/download", "download_mode");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/jobs/artifacts/ref_name/download");
        HTTP.verifyHeader(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/jobs/artifacts/ref_name/download",
                "Accept",
                "application/octet-stream, */*;q=0.1");
    }

    @Test
    void getArtifactsDownload_shouldWriteTheFile_whenTheTargetIsAPath(@TempDir final Path directory) throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/jobs/artifacts/ref_name/download",
                StubHttpServer.status(200).body(new byte[] {1, 2, 3}));
        final Path target = directory.resolve("download.bin");

        final Path written = call(api -> api.getArtifactsDownload(
                "group/sub/project", "ref_name", GitLabProjectJobsGetArtifactsDownloadFilter.of("job"), target));

        assertThat(written).hasBinaryContent(new byte[] {1, 2, 3});
    }

    @Test
    void callArtifactsRaw_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/jobs/artifacts/ref_name/raw/artifact_path",
                GitLabApiStubSupport.noContent());

        run(api -> api.callArtifactsRaw(
                "group/sub/project", "ref_name", "artifact_path", GitLabProjectJobsCallArtifactsRawFilter.of("job")));

        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/jobs/artifacts/ref_name/raw/artifact_path");
        HTTP.verifyQueryParam(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/jobs/artifacts/ref_name/raw/artifact_path", "job", "job");
        HTTP.verifyNoQueryParam(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/jobs/artifacts/ref_name/raw/artifact_path", "job_token");
        HTTP.verifyNoQueryParam(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/jobs/artifacts/ref_name/raw/artifact_path",
                "search_recent_successful_pipelines");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/jobs/artifacts/ref_name/raw/artifact_path");
    }

    @Test
    void callArtifactsRaw_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/jobs/artifacts/ref_name/raw/artifact_path",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectJobsApi> request = api -> api.callArtifactsRaw(
                "group/sub/project", "ref_name", "artifact_path", GitLabProjectJobsCallArtifactsRawFilter.of("job"));

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/jobs/artifacts/ref_name/raw/artifact_path");
    }
}
