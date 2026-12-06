package io.github.piotr_janczukowicz.gitlab.api.pipelineschedules;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static io.github.piotr_janczukowicz.http.HttpMethod.PUT;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.gitlab.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabCiPipelineBasic;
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
class GitLabProjectPipelineSchedulesApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabProjectPipelineSchedulesApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabProjectPipelineSchedulesApi(GitLabCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitLabProjectPipelineSchedulesApi> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            request.accept(new GitLabProjectPipelineSchedulesApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void list_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/pipeline_schedules",
                GitLabApiStubSupport.okJson(
                                "[" + FileUtils.readString(GitLabCiPipelineSchedule.class, "ci-pipeline-schedule.json")
                                        + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/api/v4/projects/group%2Fsub%2Fproject/pipeline_schedules?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitLabCiPipelineSchedule.class, "ci-pipeline-schedule.json") + "]"));

        final List<GitLabCiPipelineSchedule> items =
                call(api -> api.list("group/sub/project").all());

        assertThat(items)
                .containsExactly(
                        PipelineSchedulesCatalogFixtures.ciPipelineSchedule(),
                        PipelineSchedulesCatalogFixtures.ciPipelineSchedule());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/pipeline_schedules", 2);
    }

    @Test
    void create_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/pipeline_schedules",
                GitLabApiStubSupport.okJson(FileUtils.readString(
                        GitLabCiPipelineScheduleDetails.class, "ci-pipeline-schedule-details.json")));

        final GitLabCiPipelineScheduleDetails result = call(api -> api.create(
                "group/sub/project", PipelineSchedulesCatalogFixtures.projectPipelineSchedulesCreatePayload()));

        assertThat(result).isEqualTo(PipelineSchedulesCatalogFixtures.ciPipelineScheduleDetails());
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/pipeline_schedules");
        HTTP.verifyBody(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/pipeline_schedules",
                GitLabApiStubSupport.json(PipelineSchedulesCatalogFixtures.projectPipelineSchedulesCreatePayload()));
        HTTP.verifyHeader(
                POST, "/api/v4/projects/group%2Fsub%2Fproject/pipeline_schedules", "Content-Type", "application/json");
    }

    @Test
    void create_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/projects/group%2Fsub%2Fproject/pipeline_schedules", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectPipelineSchedulesApi, Object> request = api -> api.create(
                "group/sub/project", PipelineSchedulesCatalogFixtures.projectPipelineSchedulesCreatePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/pipeline_schedules");
    }

    @Test
    void get_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/pipeline_schedules/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(
                        GitLabCiPipelineScheduleDetails.class, "ci-pipeline-schedule-details.json")));

        final Optional<GitLabCiPipelineScheduleDetails> result =
                call(api -> api.get("group/sub/project", 3_000_000_000L));

        assertThat(result).contains(PipelineSchedulesCatalogFixtures.ciPipelineScheduleDetails());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/pipeline_schedules/3000000000");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/pipeline_schedules/3000000000");
    }

    @Test
    void get_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/pipeline_schedules/3000000000",
                GitLabApiStubSupport.notFound());

        final Optional<GitLabCiPipelineScheduleDetails> result =
                call(api -> api.get("group/sub/project", 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/pipeline_schedules/3000000000");
    }

    @Test
    void update_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/pipeline_schedules/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(
                        GitLabCiPipelineScheduleDetails.class, "ci-pipeline-schedule-details.json")));

        final GitLabCiPipelineScheduleDetails result = call(api -> api.update(
                "group/sub/project",
                3_000_000_000L,
                PipelineSchedulesCatalogFixtures.projectPipelineSchedulesUpdatePayload()));

        assertThat(result).isEqualTo(PipelineSchedulesCatalogFixtures.ciPipelineScheduleDetails());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/pipeline_schedules/3000000000");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/pipeline_schedules/3000000000",
                GitLabApiStubSupport.json(PipelineSchedulesCatalogFixtures.projectPipelineSchedulesUpdatePayload()));
        HTTP.verifyHeader(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/pipeline_schedules/3000000000",
                "Content-Type",
                "application/json");
    }

    @Test
    void update_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/pipeline_schedules/3000000000",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectPipelineSchedulesApi, Object> request = api -> api.update(
                "group/sub/project",
                3_000_000_000L,
                PipelineSchedulesCatalogFixtures.projectPipelineSchedulesUpdatePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/pipeline_schedules/3000000000");
    }

    @Test
    void updateWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/pipeline_schedules/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(
                        GitLabCiPipelineScheduleDetails.class, "ci-pipeline-schedule-details.json")));

        final GitLabCiPipelineScheduleDetails result = call(api -> api.update("group/sub/project", 3_000_000_000L));

        assertThat(result).isEqualTo(PipelineSchedulesCatalogFixtures.ciPipelineScheduleDetails());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/pipeline_schedules/3000000000");
        HTTP.verifyAbsentBody(PUT, "/api/v4/projects/group%2Fsub%2Fproject/pipeline_schedules/3000000000");
    }

    @Test
    void updateWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/pipeline_schedules/3000000000",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectPipelineSchedulesApi, Object> request =
                api -> api.update("group/sub/project", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/pipeline_schedules/3000000000");
    }

    @Test
    void delete_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/pipeline_schedules/3000000000",
                GitLabApiStubSupport.noContent());

        run(api -> api.delete("group/sub/project", 3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/pipeline_schedules/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/pipeline_schedules/3000000000");
    }

    @Test
    void delete_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/pipeline_schedules/3000000000",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectPipelineSchedulesApi> request =
                api -> api.delete("group/sub/project", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/pipeline_schedules/3000000000");
    }

    @Test
    void listPipelines_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/pipeline_schedules/3000000000/pipelines",
                GitLabApiStubSupport.okJson(
                                "[" + FileUtils.readString(GitLabCiPipelineBasic.class, "ci-pipeline-basic.json") + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/api/v4/projects/group%2Fsub%2Fproject/pipeline_schedules/3000000000/pipelines?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitLabCiPipelineBasic.class, "ci-pipeline-basic.json") + "]"));

        final List<GitLabCiPipelineBasic> items = call(
                api -> api.listPipelines("group/sub/project", 3_000_000_000L).all());

        assertThat(items)
                .containsExactly(CommonCatalogFixtures.ciPipelineBasic(), CommonCatalogFixtures.ciPipelineBasic());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/pipeline_schedules/3000000000/pipelines", 2);
    }

    @Test
    void takeOwnership_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/pipeline_schedules/3000000000/take_ownership",
                GitLabApiStubSupport.okJson(FileUtils.readString(
                        GitLabCiPipelineScheduleDetails.class, "ci-pipeline-schedule-details.json")));

        final GitLabCiPipelineScheduleDetails result =
                call(api -> api.takeOwnership("group/sub/project", 3_000_000_000L));

        assertThat(result).isEqualTo(PipelineSchedulesCatalogFixtures.ciPipelineScheduleDetails());
        HTTP.verifyRequested(
                POST, "/api/v4/projects/group%2Fsub%2Fproject/pipeline_schedules/3000000000/take_ownership");
        HTTP.verifyAbsentBody(
                POST, "/api/v4/projects/group%2Fsub%2Fproject/pipeline_schedules/3000000000/take_ownership");
    }

    @Test
    void takeOwnership_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/pipeline_schedules/3000000000/take_ownership",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectPipelineSchedulesApi, Object> request =
                api -> api.takeOwnership("group/sub/project", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                POST, "/api/v4/projects/group%2Fsub%2Fproject/pipeline_schedules/3000000000/take_ownership");
    }

    @Test
    void play_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/pipeline_schedules/3000000000/play",
                GitLabApiStubSupport.noContent());

        run(api -> api.play("group/sub/project", 3_000_000_000L));

        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/pipeline_schedules/3000000000/play");
        HTTP.verifyAbsentBody(POST, "/api/v4/projects/group%2Fsub%2Fproject/pipeline_schedules/3000000000/play");
    }

    @Test
    void play_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/pipeline_schedules/3000000000/play",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectPipelineSchedulesApi> request =
                api -> api.play("group/sub/project", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/pipeline_schedules/3000000000/play");
    }

    @Test
    void createVariable_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/pipeline_schedules/3000000000/variables",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabCiVariable.class, "ci-variable.json")));

        final GitLabCiVariable result = call(api -> api.createVariable(
                "group/sub/project",
                3_000_000_000L,
                PipelineSchedulesCatalogFixtures.projectPipelineSchedulesCreateVariablePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.ciVariable());
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/pipeline_schedules/3000000000/variables");
        HTTP.verifyBody(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/pipeline_schedules/3000000000/variables",
                GitLabApiStubSupport.json(
                        PipelineSchedulesCatalogFixtures.projectPipelineSchedulesCreateVariablePayload()));
        HTTP.verifyHeader(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/pipeline_schedules/3000000000/variables",
                "Content-Type",
                "application/json");
    }

    @Test
    void createVariable_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/pipeline_schedules/3000000000/variables",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectPipelineSchedulesApi, Object> request = api -> api.createVariable(
                "group/sub/project",
                3_000_000_000L,
                PipelineSchedulesCatalogFixtures.projectPipelineSchedulesCreateVariablePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/pipeline_schedules/3000000000/variables");
    }

    @Test
    void getVariable_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/pipeline_schedules/3000000000/variables/key",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabCiVariable.class, "ci-variable.json")));

        final Optional<GitLabCiVariable> result =
                call(api -> api.getVariable("group/sub/project", 3_000_000_000L, "key"));

        assertThat(result).contains(CommonCatalogFixtures.ciVariable());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/pipeline_schedules/3000000000/variables/key");
        HTTP.verifyAbsentBody(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/pipeline_schedules/3000000000/variables/key");
    }

    @Test
    void getVariable_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/pipeline_schedules/3000000000/variables/key",
                GitLabApiStubSupport.notFound());

        final Optional<GitLabCiVariable> result =
                call(api -> api.getVariable("group/sub/project", 3_000_000_000L, "key"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/pipeline_schedules/3000000000/variables/key");
    }

    @Test
    void updateVariable_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/pipeline_schedules/3000000000/variables/key",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabCiVariable.class, "ci-variable.json")));

        final GitLabCiVariable result = call(api -> api.updateVariable(
                "group/sub/project",
                3_000_000_000L,
                "key",
                PipelineSchedulesCatalogFixtures.projectPipelineSchedulesUpdateVariablePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.ciVariable());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/pipeline_schedules/3000000000/variables/key");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/pipeline_schedules/3000000000/variables/key",
                GitLabApiStubSupport.json(
                        PipelineSchedulesCatalogFixtures.projectPipelineSchedulesUpdateVariablePayload()));
        HTTP.verifyHeader(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/pipeline_schedules/3000000000/variables/key",
                "Content-Type",
                "application/json");
    }

    @Test
    void updateVariable_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/pipeline_schedules/3000000000/variables/key",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectPipelineSchedulesApi, Object> request = api -> api.updateVariable(
                "group/sub/project",
                3_000_000_000L,
                "key",
                PipelineSchedulesCatalogFixtures.projectPipelineSchedulesUpdateVariablePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/pipeline_schedules/3000000000/variables/key");
    }

    @Test
    void updateVariableWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/pipeline_schedules/3000000000/variables/key",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabCiVariable.class, "ci-variable.json")));

        final GitLabCiVariable result = call(api -> api.updateVariable("group/sub/project", 3_000_000_000L, "key"));

        assertThat(result).isEqualTo(CommonCatalogFixtures.ciVariable());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/pipeline_schedules/3000000000/variables/key");
        HTTP.verifyAbsentBody(
                PUT, "/api/v4/projects/group%2Fsub%2Fproject/pipeline_schedules/3000000000/variables/key");
    }

    @Test
    void updateVariableWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/pipeline_schedules/3000000000/variables/key",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectPipelineSchedulesApi, Object> request =
                api -> api.updateVariable("group/sub/project", 3_000_000_000L, "key");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/pipeline_schedules/3000000000/variables/key");
    }

    @Test
    void deleteVariable_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/pipeline_schedules/3000000000/variables/key",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabCiVariable.class, "ci-variable.json")));

        final Optional<GitLabCiVariable> result =
                call(api -> api.deleteVariable("group/sub/project", 3_000_000_000L, "key"));

        assertThat(result).contains(CommonCatalogFixtures.ciVariable());
        HTTP.verifyRequested(
                DELETE, "/api/v4/projects/group%2Fsub%2Fproject/pipeline_schedules/3000000000/variables/key");
        HTTP.verifyAbsentBody(
                DELETE, "/api/v4/projects/group%2Fsub%2Fproject/pipeline_schedules/3000000000/variables/key");
    }

    @Test
    void deleteVariable_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/pipeline_schedules/3000000000/variables/key",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectPipelineSchedulesApi, Object> request =
                api -> api.deleteVariable("group/sub/project", 3_000_000_000L, "key");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                DELETE, "/api/v4/projects/group%2Fsub%2Fproject/pipeline_schedules/3000000000/variables/key");
    }

    @Test
    void deleteVariable_shouldReturnEmpty_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/pipeline_schedules/3000000000/variables/key",
                GitLabApiStubSupport.noContent());

        final Optional<GitLabCiVariable> result =
                call(api -> api.deleteVariable("group/sub/project", 3_000_000_000L, "key"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(
                DELETE, "/api/v4/projects/group%2Fsub%2Fproject/pipeline_schedules/3000000000/variables/key");
        HTTP.verifyAbsentBody(
                DELETE, "/api/v4/projects/group%2Fsub%2Fproject/pipeline_schedules/3000000000/variables/key");
    }
}
