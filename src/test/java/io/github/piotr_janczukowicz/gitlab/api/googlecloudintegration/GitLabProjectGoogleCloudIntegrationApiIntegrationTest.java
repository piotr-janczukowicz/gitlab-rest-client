package io.github.piotr_janczukowicz.gitlab.api.googlecloudintegration;

import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.client.GitLabCaller;
import io.github.piotr_janczukowicz.gitlab.client.GitLabClient;
import io.github.piotr_janczukowicz.gitlab.test.GitLabApiStubSupport;
import io.github.piotr_janczukowicz.test.http.StubHttpServer;
import io.github.piotr_janczukowicz.testsupport.IntegrationTest;
import io.github.piotr_janczukowicz.testsupport.IoFunction;
import java.io.IOException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitLabProjectGoogleCloudIntegrationApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabProjectGoogleCloudIntegrationApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabProjectGoogleCloudIntegrationApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void getIntegrationsSh_shouldReturnTheText_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/google_cloud/setup/integrations.sh",
                GitLabApiStubSupport.okJson("echo hi"));

        final String text = call(api -> api.getIntegrationsSh("group/sub/project"));

        assertThat(text).isEqualTo("echo hi");
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/google_cloud/setup/integrations.sh");
        HTTP.verifyNoQueryParam(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/google_cloud/setup/integrations.sh",
                "enable_google_cloud_artifact_registry");
        HTTP.verifyNoQueryParam(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/google_cloud/setup/integrations.sh",
                "google_cloud_artifact_registry_project_id");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/google_cloud/setup/integrations.sh");
        HTTP.verifyHeader(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/google_cloud/setup/integrations.sh",
                "Accept",
                "text/plain, */*;q=0.1");
    }

    @Test
    void getRunnerDeploymentProjectSh_shouldReturnTheText_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/google_cloud/setup/runner_deployment_project.sh",
                GitLabApiStubSupport.okJson("echo hi"));

        final String text = call(api -> api.getRunnerDeploymentProjectSh(
                "group/sub/project",
                GitLabProjectGoogleCloudIntegrationGetRunnerDeploymentProjectShFilter.of("my-project-123")));

        assertThat(text).isEqualTo("echo hi");
        HTTP.verifyRequested(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/google_cloud/setup/runner_deployment_project.sh");
        HTTP.verifyQueryParam(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/google_cloud/setup/runner_deployment_project.sh",
                "google_cloud_project_id",
                "my-project-123");
        HTTP.verifyAbsentBody(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/google_cloud/setup/runner_deployment_project.sh");
        HTTP.verifyHeader(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/google_cloud/setup/runner_deployment_project.sh",
                "Accept",
                "text/plain, */*;q=0.1");
    }
}
