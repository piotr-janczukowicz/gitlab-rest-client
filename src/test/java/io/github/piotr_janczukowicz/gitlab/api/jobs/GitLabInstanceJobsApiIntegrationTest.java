package io.github.piotr_janczukowicz.gitlab.api.jobs;

import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.PATCH;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static io.github.piotr_janczukowicz.http.HttpMethod.PUT;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.gitlab.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabCiJob;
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
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;
import org.junit.jupiter.api.io.TempDir;

@SuppressWarnings("PMD.GuardLogStatement")
@IntegrationTest
class GitLabInstanceJobsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabInstanceJobsApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabInstanceJobsApi(GitLabCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitLabInstanceJobsApi> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            request.accept(new GitLabInstanceJobsApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void request_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/jobs/request",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabCiJobRequestResponse.class, "ci-job-request-response.json")));

        final Optional<GitLabCiJobRequestResponse> result =
                call(api -> api.request(JobsCatalogFixtures.instanceJobsRequestPayload()));

        assertThat(result).contains(JobsCatalogFixtures.ciJobRequestResponse());
        HTTP.verifyRequested(POST, "/api/v4/jobs/request");
        HTTP.verifyBody(
                POST,
                "/api/v4/jobs/request",
                GitLabApiStubSupport.json(JobsCatalogFixtures.instanceJobsRequestPayload()));
        HTTP.verifyHeader(POST, "/api/v4/jobs/request", "Content-Type", "application/json");
    }

    @Test
    void request_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/jobs/request", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabInstanceJobsApi, Object> request =
                api -> api.request(JobsCatalogFixtures.instanceJobsRequestPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/jobs/request");
    }

    @Test
    void request_shouldReturnEmpty_whenResponseIsNoContent() throws Exception {
        HTTP.stub(POST, "/api/v4/jobs/request", GitLabApiStubSupport.noContent());

        final Optional<GitLabCiJobRequestResponse> result =
                call(api -> api.request(JobsCatalogFixtures.instanceJobsRequestPayload()));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(POST, "/api/v4/jobs/request");
        HTTP.verifyBody(
                POST,
                "/api/v4/jobs/request",
                GitLabApiStubSupport.json(JobsCatalogFixtures.instanceJobsRequestPayload()));
        HTTP.verifyHeader(POST, "/api/v4/jobs/request", "Content-Type", "application/json");
    }

    @Test
    void update_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(PUT, "/api/v4/jobs/3000000000", GitLabApiStubSupport.noContent());

        run(api -> api.update(3_000_000_000L, JobsCatalogFixtures.instanceJobsUpdatePayload()));

        HTTP.verifyRequested(PUT, "/api/v4/jobs/3000000000");
        HTTP.verifyBody(
                PUT,
                "/api/v4/jobs/3000000000",
                GitLabApiStubSupport.json(JobsCatalogFixtures.instanceJobsUpdatePayload()));
        HTTP.verifyHeader(PUT, "/api/v4/jobs/3000000000", "Content-Type", "application/json");
    }

    @Test
    void update_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/jobs/3000000000", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabInstanceJobsApi> request =
                api -> api.update(3_000_000_000L, JobsCatalogFixtures.instanceJobsUpdatePayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/jobs/3000000000");
    }

    @Test
    void updateWithoutBody_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(PUT, "/api/v4/jobs/3000000000", GitLabApiStubSupport.noContent());

        run(api -> api.update(3_000_000_000L));

        HTTP.verifyRequested(PUT, "/api/v4/jobs/3000000000");
        HTTP.verifyAbsentBody(PUT, "/api/v4/jobs/3000000000");
    }

    @Test
    void updateWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/jobs/3000000000", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabInstanceJobsApi> request = api -> api.update(3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/jobs/3000000000");
    }

    @Test
    void getRuntimeEnvironmentKey_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/jobs/3000000000/runtime_environment_key",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabCiRuntimeEnvironmentKey.class, "ci-runtime-environment-key.json")));

        final Optional<GitLabCiRuntimeEnvironmentKey> result =
                call(api -> api.getRuntimeEnvironmentKey(3_000_000_000L));

        assertThat(result).contains(JobsCatalogFixtures.ciRuntimeEnvironmentKey());
        HTTP.verifyRequested(GET, "/api/v4/jobs/3000000000/runtime_environment_key");
        HTTP.verifyNoQueryParam(GET, "/api/v4/jobs/3000000000/runtime_environment_key", "token");
        HTTP.verifyAbsentBody(GET, "/api/v4/jobs/3000000000/runtime_environment_key");
    }

    @Test
    void getRuntimeEnvironmentKey_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/api/v4/jobs/3000000000/runtime_environment_key", GitLabApiStubSupport.notFound());

        final Optional<GitLabCiRuntimeEnvironmentKey> result =
                call(api -> api.getRuntimeEnvironmentKey(3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/api/v4/jobs/3000000000/runtime_environment_key");
    }

    @Test
    void trace_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(PATCH, "/api/v4/jobs/3000000000/trace", GitLabApiStubSupport.noContent());

        run(api -> api.trace(3_000_000_000L, JobsCatalogFixtures.instanceJobsTracePayload()));

        HTTP.verifyRequested(PATCH, "/api/v4/jobs/3000000000/trace");
        HTTP.verifyBody(
                PATCH,
                "/api/v4/jobs/3000000000/trace",
                GitLabApiStubSupport.json(JobsCatalogFixtures.instanceJobsTracePayload()));
        HTTP.verifyHeader(PATCH, "/api/v4/jobs/3000000000/trace", "Content-Type", "application/json");
    }

    @Test
    void trace_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PATCH, "/api/v4/jobs/3000000000/trace", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabInstanceJobsApi> request =
                api -> api.trace(3_000_000_000L, JobsCatalogFixtures.instanceJobsTracePayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/api/v4/jobs/3000000000/trace");
    }

    @Test
    void traceWithoutBody_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(PATCH, "/api/v4/jobs/3000000000/trace", GitLabApiStubSupport.noContent());

        run(api -> api.trace(3_000_000_000L));

        HTTP.verifyRequested(PATCH, "/api/v4/jobs/3000000000/trace");
        HTTP.verifyAbsentBody(PATCH, "/api/v4/jobs/3000000000/trace");
    }

    @Test
    void traceWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PATCH, "/api/v4/jobs/3000000000/trace", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabInstanceJobsApi> request = api -> api.trace(3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/api/v4/jobs/3000000000/trace");
    }

    @Test
    void authorizeArtifact_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(POST, "/api/v4/jobs/3000000000/artifacts/authorize", GitLabApiStubSupport.noContent());

        run(api -> api.authorizeArtifact(3_000_000_000L, JobsCatalogFixtures.instanceJobsAuthorizeArtifactPayload()));

        HTTP.verifyRequested(POST, "/api/v4/jobs/3000000000/artifacts/authorize");
        HTTP.verifyBody(
                POST,
                "/api/v4/jobs/3000000000/artifacts/authorize",
                GitLabApiStubSupport.json(JobsCatalogFixtures.instanceJobsAuthorizeArtifactPayload()));
        HTTP.verifyHeader(POST, "/api/v4/jobs/3000000000/artifacts/authorize", "Content-Type", "application/json");
    }

    @Test
    void authorizeArtifact_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/jobs/3000000000/artifacts/authorize", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabInstanceJobsApi> request = api ->
                api.authorizeArtifact(3_000_000_000L, JobsCatalogFixtures.instanceJobsAuthorizeArtifactPayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/jobs/3000000000/artifacts/authorize");
    }

    @Test
    void authorizeArtifactWithoutBody_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(POST, "/api/v4/jobs/3000000000/artifacts/authorize", GitLabApiStubSupport.noContent());

        run(api -> api.authorizeArtifact(3_000_000_000L));

        HTTP.verifyRequested(POST, "/api/v4/jobs/3000000000/artifacts/authorize");
        HTTP.verifyAbsentBody(POST, "/api/v4/jobs/3000000000/artifacts/authorize");
    }

    @Test
    void authorizeArtifactWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/jobs/3000000000/artifacts/authorize", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabInstanceJobsApi> request = api -> api.authorizeArtifact(3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/jobs/3000000000/artifacts/authorize");
    }

    @Test
    void getArtifacts_shouldWriteTheBytes_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/jobs/3000000000/artifacts",
                StubHttpServer.status(200).body(new byte[] {1, 2, 3}));
        final ByteArrayOutputStream out = new ByteArrayOutputStream();

        run(api -> api.getArtifacts(3_000_000_000L, out));

        assertThat(out.toByteArray()).containsExactly(1, 2, 3);
        HTTP.verifyRequested(GET, "/api/v4/jobs/3000000000/artifacts");
        HTTP.verifyNoQueryParam(GET, "/api/v4/jobs/3000000000/artifacts", "token");
        HTTP.verifyNoQueryParam(GET, "/api/v4/jobs/3000000000/artifacts", "direct_download");
        HTTP.verifyNoQueryParam(GET, "/api/v4/jobs/3000000000/artifacts", "download_mode");
        HTTP.verifyAbsentBody(GET, "/api/v4/jobs/3000000000/artifacts");
        HTTP.verifyHeader(GET, "/api/v4/jobs/3000000000/artifacts", "Accept", "application/octet-stream, */*;q=0.1");
    }

    @Test
    void getArtifacts_shouldWriteTheFile_whenTheTargetIsAPath(@TempDir final Path directory) throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/jobs/3000000000/artifacts",
                StubHttpServer.status(200).body(new byte[] {1, 2, 3}));
        final Path target = directory.resolve("download.bin");

        final Path written = call(api -> api.getArtifacts(3_000_000_000L, target));

        assertThat(written).hasBinaryContent(new byte[] {1, 2, 3});
    }

    @Test
    void createArtifact_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(POST, "/api/v4/jobs/3000000000/artifacts", GitLabApiStubSupport.noContent());

        run(api -> api.createArtifact(
                3_000_000_000L,
                MultipartFormData.builder().text("field", "value").build()));

        HTTP.verifyRequested(POST, "/api/v4/jobs/3000000000/artifacts");
    }

    @Test
    void createArtifact_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/jobs/3000000000/artifacts", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabInstanceJobsApi> request = api -> api.createArtifact(
                3_000_000_000L,
                MultipartFormData.builder().text("field", "value").build());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/jobs/3000000000/artifacts");
    }

    @Test
    void get_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/job",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabCiJob.class, "ci-job.json")));

        final GitLabCiJob result = call(GitLabInstanceJobsApi::get);

        assertThat(result).isEqualTo(CommonCatalogFixtures.ciJob());
        HTTP.verifyRequested(GET, "/api/v4/job");
        HTTP.verifyAbsentBody(GET, "/api/v4/job");
    }

    @Test
    void get_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/api/v4/job", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabInstanceJobsApi, Object> request = GitLabInstanceJobsApi::get;

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(GET, "/api/v4/job");
    }

    @Test
    void getAllowedAgents_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/job/allowed_agents",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabCiAllowedAgents.class, "ci-allowed-agents.json")));

        final GitLabCiAllowedAgents result = call(GitLabInstanceJobsApi::getAllowedAgents);

        assertThat(result).isEqualTo(JobsCatalogFixtures.ciAllowedAgents());
        HTTP.verifyRequested(GET, "/api/v4/job/allowed_agents");
        HTTP.verifyAbsentBody(GET, "/api/v4/job/allowed_agents");
    }

    @Test
    void getAllowedAgents_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/api/v4/job/allowed_agents", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabInstanceJobsApi, Object> request = GitLabInstanceJobsApi::getAllowedAgents;

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(GET, "/api/v4/job/allowed_agents");
    }
}
