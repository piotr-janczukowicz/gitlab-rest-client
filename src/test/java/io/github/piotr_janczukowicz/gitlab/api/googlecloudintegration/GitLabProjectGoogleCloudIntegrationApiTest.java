package io.github.piotr_janczukowicz.gitlab.api.googlecloudintegration;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.gitlab.test.GitLabApiTestClients;
import io.github.piotr_janczukowicz.http.HttpRequest;
import io.github.piotr_janczukowicz.http.transport.HttpTransport;
import io.github.piotr_janczukowicz.test.http.HttpTransportMocks;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

@UnitTest
class GitLabProjectGoogleCloudIntegrationApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitLabProjectGoogleCloudIntegrationApi api() {
        return new GitLabProjectGoogleCloudIntegrationApi(GitLabApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitLabProjectGoogleCloudIntegrationApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void getIntegrationsSh_shouldReturnTheText_whenResponseIsOk() throws Exception {
        when(transport.execute(any())).thenReturn(response(200, "echo hi"));

        final String text = api().getIntegrationsSh("group/sub/project");
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(text).isEqualTo("echo hi");
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/google_cloud/setup/integrations.sh");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
            softly.assertThat(request.headers().get("Accept")).contains("text/plain, */*;q=0.1");
        });
    }

    @Test
    void getIntegrationsSh_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitLabProjectGoogleCloudIntegrationApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getIntegrationsSh("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getIntegrationsSh_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectGoogleCloudIntegrationApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getIntegrationsSh(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getRunnerDeploymentProjectSh_shouldReturnTheText_whenResponseIsOk() throws Exception {
        when(transport.execute(any())).thenReturn(response(200, "echo hi"));

        final String text = api().getRunnerDeploymentProjectSh(
                        "group/sub/project",
                        GitLabProjectGoogleCloudIntegrationGetRunnerDeploymentProjectShFilter.of("my-project-123"));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(text).isEqualTo("echo hi");
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "GET /api/v4/projects/group%2Fsub%2Fproject/google_cloud/setup/runner_deployment_project.sh");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
            softly.assertThat(request.headers().get("Accept")).contains("text/plain, */*;q=0.1");
        });
    }

    @Test
    void getRunnerDeploymentProjectSh_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitLabProjectGoogleCloudIntegrationApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getRunnerDeploymentProjectSh("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getRunnerDeploymentProjectSh_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectGoogleCloudIntegrationApi api = api();
        final GitLabProjectGoogleCloudIntegrationGetRunnerDeploymentProjectShFilter filter =
                GitLabProjectGoogleCloudIntegrationGetRunnerDeploymentProjectShFilter.of("my-project-123");

        final Throwable thrown = catchThrowable(() -> api.getRunnerDeploymentProjectSh(value, filter));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }
}
