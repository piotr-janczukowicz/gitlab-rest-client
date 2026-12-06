package io.github.piotr_janczukowicz.gitlab.api.experiments;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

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
class GitLabExperimentsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabExperimentsApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabExperimentsApi(GitLabCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitLabExperimentsApi> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            request.accept(new GitLabExperimentsApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void list_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/experiments",
                GitLabApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitLabExperiment.class, "experiment.json") + "]"));

        final List<GitLabExperiment> result = call(GitLabExperimentsApi::list);

        assertThat(result).containsExactly(ExperimentsCatalogFixtures.experiment());
        HTTP.verifyRequested(GET, "/api/v4/experiments");
        HTTP.verifyAbsentBody(GET, "/api/v4/experiments");
    }

    @Test
    void deleteCache_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/api/v4/experiments/name/cache", GitLabApiStubSupport.noContent());

        run(api -> api.deleteCache("name"));

        HTTP.verifyRequested(DELETE, "/api/v4/experiments/name/cache");
        HTTP.verifyAbsentBody(DELETE, "/api/v4/experiments/name/cache");
    }

    @Test
    void deleteCache_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/api/v4/experiments/name/cache", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabExperimentsApi> request = api -> api.deleteCache("name");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/api/v4/experiments/name/cache");
    }

    @Test
    void getAssignments_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/experiments/experiment_name/assignments",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabExperimentAssignment.class, "experiment-assignment.json")));

        final Optional<GitLabExperimentAssignment> result = call(api -> api.getAssignments("experiment_name"));

        assertThat(result).contains(ExperimentsCatalogFixtures.experimentAssignment());
        HTTP.verifyRequested(GET, "/api/v4/experiments/experiment_name/assignments");
        HTTP.verifyNoQueryParam(GET, "/api/v4/experiments/experiment_name/assignments", "context");
        HTTP.verifyAbsentBody(GET, "/api/v4/experiments/experiment_name/assignments");
    }

    @Test
    void getAssignments_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/api/v4/experiments/experiment_name/assignments", GitLabApiStubSupport.notFound());

        final Optional<GitLabExperimentAssignment> result = call(api -> api.getAssignments("experiment_name"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/api/v4/experiments/experiment_name/assignments");
    }

    @Test
    void createAssignment_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/experiments/experiment_name/assignments",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabExperimentAssignment.class, "experiment-assignment.json")));

        final GitLabExperimentAssignment result = call(api -> api.createAssignment(
                "experiment_name", ExperimentsCatalogFixtures.experimentsCreateAssignmentPayload()));

        assertThat(result).isEqualTo(ExperimentsCatalogFixtures.experimentAssignment());
        HTTP.verifyRequested(POST, "/api/v4/experiments/experiment_name/assignments");
        HTTP.verifyBody(
                POST,
                "/api/v4/experiments/experiment_name/assignments",
                GitLabApiStubSupport.json(ExperimentsCatalogFixtures.experimentsCreateAssignmentPayload()));
        HTTP.verifyHeader(POST, "/api/v4/experiments/experiment_name/assignments", "Content-Type", "application/json");
    }

    @Test
    void createAssignment_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/experiments/experiment_name/assignments", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabExperimentsApi, Object> request = api -> api.createAssignment(
                "experiment_name", ExperimentsCatalogFixtures.experimentsCreateAssignmentPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/experiments/experiment_name/assignments");
    }

    @Test
    void deleteAssignment_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/api/v4/experiments/experiment_name/assignments", GitLabApiStubSupport.noContent());

        run(api -> api.deleteAssignment("experiment_name"));

        HTTP.verifyRequested(DELETE, "/api/v4/experiments/experiment_name/assignments");
        HTTP.verifyNoQueryParam(DELETE, "/api/v4/experiments/experiment_name/assignments", "context");
        HTTP.verifyAbsentBody(DELETE, "/api/v4/experiments/experiment_name/assignments");
    }

    @Test
    void deleteAssignment_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/api/v4/experiments/experiment_name/assignments", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabExperimentsApi> request = api -> api.deleteAssignment("experiment_name");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/api/v4/experiments/experiment_name/assignments");
    }
}
