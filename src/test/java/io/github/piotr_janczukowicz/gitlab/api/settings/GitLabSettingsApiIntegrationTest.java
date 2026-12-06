package io.github.piotr_janczukowicz.gitlab.api.settings;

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
class GitLabSettingsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabSettingsApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabSettingsApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void get_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/application/settings",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabApplicationSetting.class, "application-setting.json")));

        final GitLabApplicationSetting result = call(GitLabSettingsApi::get);

        assertThat(result).isEqualTo(SettingsCatalogFixtures.applicationSetting());
        HTTP.verifyRequested(GET, "/api/v4/application/settings");
        HTTP.verifyAbsentBody(GET, "/api/v4/application/settings");
    }

    @Test
    void get_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/api/v4/application/settings", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabSettingsApi, Object> request = GitLabSettingsApi::get;

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(GET, "/api/v4/application/settings");
    }

    @Test
    void update_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/application/settings",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabApplicationSetting.class, "application-setting.json")));

        final GitLabApplicationSetting result =
                call(api -> api.update(SettingsCatalogFixtures.settingsUpdatePayload()));

        assertThat(result).isEqualTo(SettingsCatalogFixtures.applicationSetting());
        HTTP.verifyRequested(PUT, "/api/v4/application/settings");
        HTTP.verifyBody(
                PUT,
                "/api/v4/application/settings",
                GitLabApiStubSupport.json(SettingsCatalogFixtures.settingsUpdatePayload()));
        HTTP.verifyHeader(PUT, "/api/v4/application/settings", "Content-Type", "application/json");
    }

    @Test
    void update_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/application/settings", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabSettingsApi, Object> request =
                api -> api.update(SettingsCatalogFixtures.settingsUpdatePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/application/settings");
    }

    @Test
    void updateWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/application/settings",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabApplicationSetting.class, "application-setting.json")));

        final GitLabApplicationSetting result = call(GitLabSettingsApi::update);

        assertThat(result).isEqualTo(SettingsCatalogFixtures.applicationSetting());
        HTTP.verifyRequested(PUT, "/api/v4/application/settings");
        HTTP.verifyAbsentBody(PUT, "/api/v4/application/settings");
    }

    @Test
    void updateWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/application/settings", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabSettingsApi, Object> request = GitLabSettingsApi::update;

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/application/settings");
    }
}
