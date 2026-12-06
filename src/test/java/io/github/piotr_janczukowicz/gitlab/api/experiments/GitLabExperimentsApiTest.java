package io.github.piotr_janczukowicz.gitlab.api.experiments;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.gitlab.client.exception.GitLabNotFoundException;
import io.github.piotr_janczukowicz.gitlab.test.GitLabApiTestClients;
import io.github.piotr_janczukowicz.http.HttpRequest;
import io.github.piotr_janczukowicz.http.transport.HttpTransport;
import io.github.piotr_janczukowicz.test.http.HttpTransportMocks;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

@UnitTest
class GitLabExperimentsApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitLabExperimentsApi api() {
        return new GitLabExperimentsApi(GitLabApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitLabExperimentsApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void list_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitLabExperiment.class, "experiment.json") + "]"));

        final List<GitLabExperiment> result = api().list();
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).containsExactly(ExperimentsCatalogFixtures.experiment());
            softly.assertThat(GitLabApiTestClients.line(request)).isEqualTo("GET /api/v4/experiments");
        });
    }

    @Test
    void deleteCache_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteCache("name");

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request)).isEqualTo("DELETE /api/v4/experiments/name/cache");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteCache_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().deleteCache("name"));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deleteCache_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabExperimentsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.deleteCache(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("name");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getAssignments_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitLabExperimentAssignment.class, "experiment-assignment.json")));

        final Optional<GitLabExperimentAssignment> result = api().getAssignments("experiment_name");
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(ExperimentsCatalogFixtures.experimentAssignment());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/experiments/experiment_name/assignments");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getAssignments_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitLabExperimentAssignment> result = api().getAssignments("experiment_name");

        assertThat(result).isEmpty();
    }

    @Test
    void getAssignments_shouldSendTheFilter_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitLabExperimentAssignment.class, "experiment-assignment.json")));

        api().getAssignments("experiment_name", ExperimentsCatalogFixtures.experimentsGetAssignmentsFilter());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertThat(request.uri()).hasParameter("context[key]", "value");
    }

    @Test
    void getAssignments_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitLabExperimentsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getAssignments("experiment_name", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getAssignments_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabExperimentsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getAssignments(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("experimentName");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createAssignment_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitLabExperimentAssignment.class, "experiment-assignment.json")));

        final GitLabExperimentAssignment result = api().createAssignment(
                        "experiment_name", ExperimentsCatalogFixtures.experimentsCreateAssignmentPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ExperimentsCatalogFixtures.experimentAssignment());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("POST /api/v4/experiments/experiment_name/assignments");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"variant\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createAssignment_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createAssignment(
                        "experiment_name", ExperimentsCatalogFixtures.experimentsCreateAssignmentPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void createAssignment_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabExperimentsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createAssignment("experiment_name", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createAssignment_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabExperimentsApi api = api();
        final GitLabExperimentsCreateAssignmentPayload payload =
                ExperimentsCatalogFixtures.experimentsCreateAssignmentPayload();

        final Throwable thrown = catchThrowable(() -> api.createAssignment(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("experimentName");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteAssignment_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteAssignment("experiment_name");

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("DELETE /api/v4/experiments/experiment_name/assignments");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteAssignment_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().deleteAssignment("experiment_name"));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void deleteAssignment_shouldSendTheFilter_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteAssignment("experiment_name", ExperimentsCatalogFixtures.experimentsDeleteAssignmentFilter());

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertThat(request.uri()).hasParameter("context[key]", "value");
    }

    @Test
    void deleteAssignment_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitLabExperimentsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.deleteAssignment("experiment_name", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deleteAssignment_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabExperimentsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.deleteAssignment(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("experimentName");
        GitLabApiTestClients.verifyNoRequest(transport);
    }
}
