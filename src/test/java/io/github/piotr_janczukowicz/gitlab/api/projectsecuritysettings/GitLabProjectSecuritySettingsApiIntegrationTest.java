package io.github.piotr_janczukowicz.gitlab.api.projectsecuritysettings;

import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.PUT;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.gitlab.client.GitLabCaller;
import io.github.piotr_janczukowicz.gitlab.client.GitLabClient;
import io.github.piotr_janczukowicz.gitlab.client.exception.GitLabNotFoundException;
import io.github.piotr_janczukowicz.gitlab.test.GitLabApiStubSupport;
import io.github.piotr_janczukowicz.test.http.StubHttpServer;
import io.github.piotr_janczukowicz.testsupport.IntegrationTest;
import io.github.piotr_janczukowicz.testsupport.IoConsumer;
import java.io.IOException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitLabProjectSecuritySettingsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static void run(final IoConsumer<GitLabProjectSecuritySettingsApi> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            request.accept(new GitLabProjectSecuritySettingsApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void call_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(GET, "/api/v4/projects/group%2Fsub%2Fproject/security_settings", GitLabApiStubSupport.noContent());

        run(api -> api.call("group/sub/project"));

        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/security_settings");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/security_settings");
    }

    @Test
    void call_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/api/v4/projects/group%2Fsub%2Fproject/security_settings", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectSecuritySettingsApi> request = api -> api.call("group/sub/project");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/security_settings");
    }

    @Test
    void update_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(PUT, "/api/v4/projects/group%2Fsub%2Fproject/security_settings", GitLabApiStubSupport.noContent());

        run(api -> api.update(
                "group/sub/project", ProjectSecuritySettingsCatalogFixtures.projectSecuritySettingsUpdatePayload()));

        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/security_settings");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/security_settings",
                GitLabApiStubSupport.json(
                        ProjectSecuritySettingsCatalogFixtures.projectSecuritySettingsUpdatePayload()));
        HTTP.verifyHeader(
                PUT, "/api/v4/projects/group%2Fsub%2Fproject/security_settings", "Content-Type", "application/json");
    }

    @Test
    void update_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/projects/group%2Fsub%2Fproject/security_settings", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectSecuritySettingsApi> request = api -> api.update(
                "group/sub/project", ProjectSecuritySettingsCatalogFixtures.projectSecuritySettingsUpdatePayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/security_settings");
    }

    @Test
    void updateWithoutBody_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(PUT, "/api/v4/projects/group%2Fsub%2Fproject/security_settings", GitLabApiStubSupport.noContent());

        run(api -> api.update("group/sub/project"));

        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/security_settings");
        HTTP.verifyAbsentBody(PUT, "/api/v4/projects/group%2Fsub%2Fproject/security_settings");
    }

    @Test
    void updateWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/projects/group%2Fsub%2Fproject/security_settings", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectSecuritySettingsApi> request = api -> api.update("group/sub/project");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/security_settings");
    }
}
