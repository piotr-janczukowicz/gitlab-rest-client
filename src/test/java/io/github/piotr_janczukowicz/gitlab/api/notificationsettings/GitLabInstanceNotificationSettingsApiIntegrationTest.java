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
class GitLabInstanceNotificationSettingsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabInstanceNotificationSettingsApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabInstanceNotificationSettingsApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void get_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/notification_settings",
                GitLabApiStubSupport.okJson(FileUtils.readString(
                        GitLabGlobalNotificationSetting.class, "global-notification-setting.json")));

        final GitLabGlobalNotificationSetting result = call(GitLabInstanceNotificationSettingsApi::get);

        assertThat(result).isEqualTo(NotificationSettingsCatalogFixtures.globalNotificationSetting());
        HTTP.verifyRequested(GET, "/api/v4/notification_settings");
        HTTP.verifyAbsentBody(GET, "/api/v4/notification_settings");
    }

    @Test
    void get_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/api/v4/notification_settings", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabInstanceNotificationSettingsApi, Object> request =
                GitLabInstanceNotificationSettingsApi::get;

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(GET, "/api/v4/notification_settings");
    }

    @Test
    void update_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/notification_settings",
                GitLabApiStubSupport.okJson(FileUtils.readString(
                        GitLabGlobalNotificationSetting.class, "global-notification-setting.json")));

        final GitLabGlobalNotificationSetting result = call(
                api -> api.update(NotificationSettingsCatalogFixtures.instanceNotificationSettingsUpdatePayload()));

        assertThat(result).isEqualTo(NotificationSettingsCatalogFixtures.globalNotificationSetting());
        HTTP.verifyRequested(PUT, "/api/v4/notification_settings");
        HTTP.verifyBody(
                PUT,
                "/api/v4/notification_settings",
                GitLabApiStubSupport.json(
                        NotificationSettingsCatalogFixtures.instanceNotificationSettingsUpdatePayload()));
        HTTP.verifyHeader(PUT, "/api/v4/notification_settings", "Content-Type", "application/json");
    }

    @Test
    void update_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/notification_settings", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabInstanceNotificationSettingsApi, Object> request =
                api -> api.update(NotificationSettingsCatalogFixtures.instanceNotificationSettingsUpdatePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/notification_settings");
    }

    @Test
    void updateWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/notification_settings",
                GitLabApiStubSupport.okJson(FileUtils.readString(
                        GitLabGlobalNotificationSetting.class, "global-notification-setting.json")));

        final GitLabGlobalNotificationSetting result = call(GitLabInstanceNotificationSettingsApi::update);

        assertThat(result).isEqualTo(NotificationSettingsCatalogFixtures.globalNotificationSetting());
        HTTP.verifyRequested(PUT, "/api/v4/notification_settings");
        HTTP.verifyAbsentBody(PUT, "/api/v4/notification_settings");
    }

    @Test
    void updateWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/notification_settings", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabInstanceNotificationSettingsApi, Object> request =
                GitLabInstanceNotificationSettingsApi::update;

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/notification_settings");
    }
}
