package io.github.piotr_janczukowicz.gitlab.api.pipelines;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static io.github.piotr_janczukowicz.http.HttpMethod.PUT;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.gitlab.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabCiBridge;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabCiPipeline;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabCiVariable;
import io.github.piotr_janczukowicz.gitlab.client.GitLabCaller;
import io.github.piotr_janczukowicz.gitlab.client.GitLabClient;
import io.github.piotr_janczukowicz.gitlab.client.exception.GitLabNotFoundException;
import io.github.piotr_janczukowicz.gitlab.test.GitLabApiStubSupport;
import io.github.piotr_janczukowicz.test.http.StubHttpServer;
import io.github.piotr_janczukowicz.testsupport.IntegrationTest;
import io.github.piotr_janczukowicz.testsupport.IoConsumer;
import io.github.piotr_janczukowicz.testsupport.IoFunction;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.io.IOException;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitLabProjectPipelinesApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabProjectPipelinesApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabProjectPipelinesApi(GitLabCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitLabProjectPipelinesApi> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            request.accept(new GitLabProjectPipelinesApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void list_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/pipelines",
                GitLabApiStubSupport.okJson(
                                "[" + FileUtils.readString(GitLabCiUserPipeline.class, "ci-user-pipeline.json") + "]")
                        .header("Link", "<" + base + "/api/v4/pipelines?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitLabCiUserPipeline.class, "ci-user-pipeline.json") + "]"));

        final List<GitLabCiUserPipeline> items = call(api -> api.list().all());

        assertThat(items)
                .containsExactly(PipelinesCatalogFixtures.ciUserPipeline(), PipelinesCatalogFixtures.ciUserPipeline());
        HTTP.verifyRequested(GET, "/api/v4/pipelines", 2);
    }

    @Test
    void listProject_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/pipelines",
                GitLabApiStubSupport.okJson("["
                                + FileUtils.readString(
                                        GitLabCiPipelineBasicWithMetadata.class, "ci-pipeline-basic-with-metadata.json")
                                + "]")
                        .header(
                                "Link",
                                "<" + base + "/api/v4/projects/group%2Fsub%2Fproject/pipelines?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson("["
                        + FileUtils.readString(
                                GitLabCiPipelineBasicWithMetadata.class, "ci-pipeline-basic-with-metadata.json")
                        + "]"));

        final List<GitLabCiPipelineBasicWithMetadata> items =
                call(api -> api.listProject("group/sub/project").all());

        assertThat(items)
                .containsExactly(
                        PipelinesCatalogFixtures.ciPipelineBasicWithMetadata(),
                        PipelinesCatalogFixtures.ciPipelineBasicWithMetadata());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/pipelines", 2);
    }

    @Test
    void create_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/pipeline",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabCiPipeline.class, "ci-pipeline.json")));

        final GitLabCiPipeline result =
                call(api -> api.create("group/sub/project", PipelinesCatalogFixtures.projectPipelinesCreatePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.ciPipeline());
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/pipeline");
        HTTP.verifyBody(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/pipeline",
                GitLabApiStubSupport.json(PipelinesCatalogFixtures.projectPipelinesCreatePayload()));
        HTTP.verifyHeader(POST, "/api/v4/projects/group%2Fsub%2Fproject/pipeline", "Content-Type", "application/json");
    }

    @Test
    void create_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/projects/group%2Fsub%2Fproject/pipeline", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectPipelinesApi, Object> request =
                api -> api.create("group/sub/project", PipelinesCatalogFixtures.projectPipelinesCreatePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/pipeline");
    }

    @Test
    void getLatest_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/pipelines/latest",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabCiPipelineWithMetadata.class, "ci-pipeline-with-metadata.json")));

        final GitLabCiPipelineWithMetadata result = call(api -> api.getLatest("group/sub/project"));

        assertThat(result).isEqualTo(PipelinesCatalogFixtures.ciPipelineWithMetadata());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/pipelines/latest");
        HTTP.verifyNoQueryParam(GET, "/api/v4/projects/group%2Fsub%2Fproject/pipelines/latest", "ref");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/pipelines/latest");
    }

    @Test
    void getLatest_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/api/v4/projects/group%2Fsub%2Fproject/pipelines/latest", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectPipelinesApi, Object> request = api -> api.getLatest("group/sub/project");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/pipelines/latest");
    }

    @Test
    void get_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/pipelines/3000000000",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabCiPipelineWithMetadata.class, "ci-pipeline-with-metadata.json")));

        final Optional<GitLabCiPipelineWithMetadata> result = call(api -> api.get("group/sub/project", 3_000_000_000L));

        assertThat(result).contains(PipelinesCatalogFixtures.ciPipelineWithMetadata());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/pipelines/3000000000");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/pipelines/3000000000");
    }

    @Test
    void get_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/api/v4/projects/group%2Fsub%2Fproject/pipelines/3000000000", GitLabApiStubSupport.notFound());

        final Optional<GitLabCiPipelineWithMetadata> result = call(api -> api.get("group/sub/project", 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/pipelines/3000000000");
    }

    @Test
    void delete_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/pipelines/3000000000",
                GitLabApiStubSupport.noContent());

        run(api -> api.delete("group/sub/project", 3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/pipelines/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/pipelines/3000000000");
    }

    @Test
    void delete_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE, "/api/v4/projects/group%2Fsub%2Fproject/pipelines/3000000000", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectPipelinesApi> request = api -> api.delete("group/sub/project", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/pipelines/3000000000");
    }

    @Test
    void listBridges_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/pipelines/3000000000/bridges",
                GitLabApiStubSupport.okJson("[" + FileUtils.readString(GitLabCiBridge.class, "ci-bridge.json") + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/api/v4/projects/group%2Fsub%2Fproject/pipelines/3000000000/bridges?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson("[" + FileUtils.readString(GitLabCiBridge.class, "ci-bridge.json") + "]"));

        final List<GitLabCiBridge> items =
                call(api -> api.listBridges("group/sub/project", 3_000_000_000L).all());

        assertThat(items).containsExactly(CommonCatalogFixtures.ciBridge(), CommonCatalogFixtures.ciBridge());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/pipelines/3000000000/bridges", 2);
    }

    @Test
    void listTriggerJobs_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/pipelines/3000000000/trigger_jobs",
                GitLabApiStubSupport.okJson("[" + FileUtils.readString(GitLabCiBridge.class, "ci-bridge.json") + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/api/v4/projects/group%2Fsub%2Fproject/pipelines/3000000000/trigger_jobs?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson("[" + FileUtils.readString(GitLabCiBridge.class, "ci-bridge.json") + "]"));

        final List<GitLabCiBridge> items = call(
                api -> api.listTriggerJobs("group/sub/project", 3_000_000_000L).all());

        assertThat(items).containsExactly(CommonCatalogFixtures.ciBridge(), CommonCatalogFixtures.ciBridge());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/pipelines/3000000000/trigger_jobs", 2);
    }

    @Test
    void listVariables_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/pipelines/3000000000/variables",
                GitLabApiStubSupport.okJson(
                                "[" + FileUtils.readString(GitLabCiVariable.class, "ci-variable.json") + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/api/v4/projects/group%2Fsub%2Fproject/pipelines/3000000000/variables?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitLabCiVariable.class, "ci-variable.json") + "]"));

        final List<GitLabCiVariable> items = call(
                api -> api.listVariables("group/sub/project", 3_000_000_000L).all());

        assertThat(items).containsExactly(CommonCatalogFixtures.ciVariable(), CommonCatalogFixtures.ciVariable());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/pipelines/3000000000/variables", 2);
    }

    @Test
    void getTestReport_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/pipelines/3000000000/test_report",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabTestReportEntity.class, "test-report-entity.json")));

        final Optional<GitLabTestReportEntity> result =
                call(api -> api.getTestReport("group/sub/project", 3_000_000_000L));

        assertThat(result).contains(PipelinesCatalogFixtures.testReportEntity());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/pipelines/3000000000/test_report");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/pipelines/3000000000/test_report");
    }

    @Test
    void getTestReport_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/pipelines/3000000000/test_report",
                GitLabApiStubSupport.notFound());

        final Optional<GitLabTestReportEntity> result =
                call(api -> api.getTestReport("group/sub/project", 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/pipelines/3000000000/test_report");
    }

    @Test
    void getTestReportSummary_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/pipelines/3000000000/test_report_summary",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabTestReportSummaryEntity.class, "test-report-summary-entity.json")));

        final Optional<GitLabTestReportSummaryEntity> result =
                call(api -> api.getTestReportSummary("group/sub/project", 3_000_000_000L));

        assertThat(result).contains(PipelinesCatalogFixtures.testReportSummaryEntity());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/pipelines/3000000000/test_report_summary");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/pipelines/3000000000/test_report_summary");
    }

    @Test
    void getTestReportSummary_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/pipelines/3000000000/test_report_summary",
                GitLabApiStubSupport.notFound());

        final Optional<GitLabTestReportSummaryEntity> result =
                call(api -> api.getTestReportSummary("group/sub/project", 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/pipelines/3000000000/test_report_summary");
    }

    @Test
    void metadata_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/pipelines/3000000000/metadata",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabCiPipelineWithMetadata.class, "ci-pipeline-with-metadata.json")));

        final GitLabCiPipelineWithMetadata result = call(api -> api.metadata(
                "group/sub/project", 3_000_000_000L, PipelinesCatalogFixtures.projectPipelinesMetadataPayload()));

        assertThat(result).isEqualTo(PipelinesCatalogFixtures.ciPipelineWithMetadata());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/pipelines/3000000000/metadata");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/pipelines/3000000000/metadata",
                GitLabApiStubSupport.json(PipelinesCatalogFixtures.projectPipelinesMetadataPayload()));
        HTTP.verifyHeader(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/pipelines/3000000000/metadata",
                "Content-Type",
                "application/json");
    }

    @Test
    void metadata_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/pipelines/3000000000/metadata",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectPipelinesApi, Object> request = api -> api.metadata(
                "group/sub/project", 3_000_000_000L, PipelinesCatalogFixtures.projectPipelinesMetadataPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/pipelines/3000000000/metadata");
    }

    @Test
    void retry_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/pipelines/3000000000/retry",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabCiPipeline.class, "ci-pipeline.json")));

        final GitLabCiPipeline result = call(api -> api.retry("group/sub/project", 3_000_000_000L));

        assertThat(result).isEqualTo(CommonCatalogFixtures.ciPipeline());
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/pipelines/3000000000/retry");
        HTTP.verifyAbsentBody(POST, "/api/v4/projects/group%2Fsub%2Fproject/pipelines/3000000000/retry");
    }

    @Test
    void retry_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/pipelines/3000000000/retry",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectPipelinesApi, Object> request =
                api -> api.retry("group/sub/project", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/pipelines/3000000000/retry");
    }

    @Test
    void cancel_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/pipelines/3000000000/cancel",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabCiPipeline.class, "ci-pipeline.json")));

        final GitLabCiPipeline result = call(api -> api.cancel("group/sub/project", 3_000_000_000L));

        assertThat(result).isEqualTo(CommonCatalogFixtures.ciPipeline());
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/pipelines/3000000000/cancel");
        HTTP.verifyAbsentBody(POST, "/api/v4/projects/group%2Fsub%2Fproject/pipelines/3000000000/cancel");
    }

    @Test
    void cancel_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/pipelines/3000000000/cancel",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectPipelinesApi, Object> request =
                api -> api.cancel("group/sub/project", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/pipelines/3000000000/cancel");
    }
}
