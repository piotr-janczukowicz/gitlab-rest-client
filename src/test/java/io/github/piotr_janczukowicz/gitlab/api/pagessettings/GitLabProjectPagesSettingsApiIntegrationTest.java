package io.github.piotr_janczukowicz.gitlab.api.pagessettings;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.PATCH;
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
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitLabProjectPagesSettingsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabProjectPagesSettingsApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabProjectPagesSettingsApi(GitLabCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitLabProjectPagesSettingsApi> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            request.accept(new GitLabProjectPagesSettingsApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void get_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/pages",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabPagesProjectSettings.class, "pages-project-settings.json")));

        final GitLabPagesProjectSettings result = call(api -> api.get("group/sub/project"));

        assertThat(result).isEqualTo(PagesSettingsCatalogFixtures.pagesProjectSettings());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/pages");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/pages");
    }

    @Test
    void get_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/api/v4/projects/group%2Fsub%2Fproject/pages", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectPagesSettingsApi, Object> request = api -> api.get("group/sub/project");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/pages");
    }

    @Test
    void update_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/api/v4/projects/group%2Fsub%2Fproject/pages",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabPagesProjectSettings.class, "pages-project-settings.json")));

        final GitLabPagesProjectSettings result = call(api ->
                api.update("group/sub/project", PagesSettingsCatalogFixtures.projectPagesSettingsUpdatePayload()));

        assertThat(result).isEqualTo(PagesSettingsCatalogFixtures.pagesProjectSettings());
        HTTP.verifyRequested(PATCH, "/api/v4/projects/group%2Fsub%2Fproject/pages");
        HTTP.verifyBody(
                PATCH,
                "/api/v4/projects/group%2Fsub%2Fproject/pages",
                GitLabApiStubSupport.json(PagesSettingsCatalogFixtures.projectPagesSettingsUpdatePayload()));
        HTTP.verifyHeader(PATCH, "/api/v4/projects/group%2Fsub%2Fproject/pages", "Content-Type", "application/json");
    }

    @Test
    void update_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PATCH, "/api/v4/projects/group%2Fsub%2Fproject/pages", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectPagesSettingsApi, Object> request = api ->
                api.update("group/sub/project", PagesSettingsCatalogFixtures.projectPagesSettingsUpdatePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/api/v4/projects/group%2Fsub%2Fproject/pages");
    }

    @Test
    void updateWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/api/v4/projects/group%2Fsub%2Fproject/pages",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabPagesProjectSettings.class, "pages-project-settings.json")));

        final GitLabPagesProjectSettings result = call(api -> api.update("group/sub/project"));

        assertThat(result).isEqualTo(PagesSettingsCatalogFixtures.pagesProjectSettings());
        HTTP.verifyRequested(PATCH, "/api/v4/projects/group%2Fsub%2Fproject/pages");
        HTTP.verifyAbsentBody(PATCH, "/api/v4/projects/group%2Fsub%2Fproject/pages");
    }

    @Test
    void updateWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PATCH, "/api/v4/projects/group%2Fsub%2Fproject/pages", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectPagesSettingsApi, Object> request = api -> api.update("group/sub/project");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/api/v4/projects/group%2Fsub%2Fproject/pages");
    }

    @Test
    void delete_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/pages", GitLabApiStubSupport.noContent());

        run(api -> api.delete("group/sub/project"));

        HTTP.verifyRequested(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/pages");
        HTTP.verifyAbsentBody(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/pages");
    }

    @Test
    void delete_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/pages", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectPagesSettingsApi> request = api -> api.delete("group/sub/project");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/pages");
    }
}
