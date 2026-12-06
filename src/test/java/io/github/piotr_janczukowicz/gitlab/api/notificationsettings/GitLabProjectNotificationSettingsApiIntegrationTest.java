package io.github.piotr_janczukowicz.gitlab.api.notificationsettings;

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
import io.github.piotr_janczukowicz.testsupport.IoFunction;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.io.IOException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitLabProjectNotificationSettingsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabProjectNotificationSettingsApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabProjectNotificationSettingsApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void get_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/notification_settings",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabNotificationSetting.class, "notification-setting.json")));

        final GitLabNotificationSetting result = call(api -> api.get("group/sub/project"));

        assertThat(result).isEqualTo(NotificationSettingsCatalogFixtures.notificationSetting());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/notification_settings");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/notification_settings");
    }

    @Test
    void get_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/api/v4/projects/group%2Fsub%2Fproject/notification_settings", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectNotificationSettingsApi, Object> request = api -> api.get("group/sub/project");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/notification_settings");
    }

    @Test
    void update_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/notification_settings",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabNotificationSetting.class, "notification-setting.json")));

        final GitLabNotificationSetting result = call(api -> api.update(
                "group/sub/project", NotificationSettingsCatalogFixtures.projectNotificationSettingsUpdatePayload()));

        assertThat(result).isEqualTo(NotificationSettingsCatalogFixtures.notificationSetting());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/notification_settings");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/notification_settings",
                GitLabApiStubSupport.json(
                        NotificationSettingsCatalogFixtures.projectNotificationSettingsUpdatePayload()));
        HTTP.verifyHeader(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/notification_settings",
                "Content-Type",
                "application/json");
    }

    @Test
    void update_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/projects/group%2Fsub%2Fproject/notification_settings", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectNotificationSettingsApi, Object> request = api -> api.update(
                "group/sub/project", NotificationSettingsCatalogFixtures.projectNotificationSettingsUpdatePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/notification_settings");
    }

    @Test
    void updateWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/notification_settings",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabNotificationSetting.class, "notification-setting.json")));

        final GitLabNotificationSetting result = call(api -> api.update("group/sub/project"));

        assertThat(result).isEqualTo(NotificationSettingsCatalogFixtures.notificationSetting());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/notification_settings");
        HTTP.verifyAbsentBody(PUT, "/api/v4/projects/group%2Fsub%2Fproject/notification_settings");
    }

    @Test
    void updateWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/projects/group%2Fsub%2Fproject/notification_settings", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectNotificationSettingsApi, Object> request = api -> api.update("group/sub/project");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/notification_settings");
    }
}
