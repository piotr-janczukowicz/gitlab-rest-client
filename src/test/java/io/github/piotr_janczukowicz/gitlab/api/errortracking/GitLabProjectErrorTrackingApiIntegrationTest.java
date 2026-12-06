package io.github.piotr_janczukowicz.gitlab.api.errortracking;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.PATCH;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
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
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitLabProjectErrorTrackingApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabProjectErrorTrackingApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabProjectErrorTrackingApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void get_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/error_tracking/settings",
                GitLabApiStubSupport.okJson(FileUtils.readString(
                        GitLabErrorTrackingProjectSetting.class, "error-tracking-project-setting.json")));

        final GitLabErrorTrackingProjectSetting result = call(api -> api.get("group/sub/project"));

        assertThat(result).isEqualTo(ErrorTrackingCatalogFixtures.errorTrackingProjectSetting());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/error_tracking/settings");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/error_tracking/settings");
    }

    @Test
    void get_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/error_tracking/settings", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectErrorTrackingApi, Object> request = api -> api.get("group/sub/project");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/error_tracking/settings");
    }

    @Test
    void update_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/error_tracking/settings",
                GitLabApiStubSupport.okJson(FileUtils.readString(
                        GitLabErrorTrackingProjectSetting.class, "error-tracking-project-setting.json")));

        final GitLabErrorTrackingProjectSetting result = call(api ->
                api.update("group/sub/project", ErrorTrackingCatalogFixtures.projectErrorTrackingUpdatePayload()));

        assertThat(result).isEqualTo(ErrorTrackingCatalogFixtures.errorTrackingProjectSetting());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/error_tracking/settings");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/error_tracking/settings",
                GitLabApiStubSupport.json(ErrorTrackingCatalogFixtures.projectErrorTrackingUpdatePayload()));
        HTTP.verifyHeader(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/error_tracking/settings",
                "Content-Type",
                "application/json");
    }

    @Test
    void update_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT, "/api/v4/projects/group%2Fsub%2Fproject/error_tracking/settings", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectErrorTrackingApi, Object> request = api ->
                api.update("group/sub/project", ErrorTrackingCatalogFixtures.projectErrorTrackingUpdatePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/error_tracking/settings");
    }

    @Test
    void patch_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/api/v4/projects/group%2Fsub%2Fproject/error_tracking/settings",
                GitLabApiStubSupport.okJson(FileUtils.readString(
                        GitLabErrorTrackingProjectSetting.class, "error-tracking-project-setting.json")));

        final GitLabErrorTrackingProjectSetting result = call(
                api -> api.patch("group/sub/project", ErrorTrackingCatalogFixtures.projectErrorTrackingPatchPayload()));

        assertThat(result).isEqualTo(ErrorTrackingCatalogFixtures.errorTrackingProjectSetting());
        HTTP.verifyRequested(PATCH, "/api/v4/projects/group%2Fsub%2Fproject/error_tracking/settings");
        HTTP.verifyBody(
                PATCH,
                "/api/v4/projects/group%2Fsub%2Fproject/error_tracking/settings",
                GitLabApiStubSupport.json(ErrorTrackingCatalogFixtures.projectErrorTrackingPatchPayload()));
        HTTP.verifyHeader(
                PATCH,
                "/api/v4/projects/group%2Fsub%2Fproject/error_tracking/settings",
                "Content-Type",
                "application/json");
    }

    @Test
    void patch_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PATCH,
                "/api/v4/projects/group%2Fsub%2Fproject/error_tracking/settings",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectErrorTrackingApi, Object> request =
                api -> api.patch("group/sub/project", ErrorTrackingCatalogFixtures.projectErrorTrackingPatchPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/api/v4/projects/group%2Fsub%2Fproject/error_tracking/settings");
    }

    @Test
    void listClientKeys_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/error_tracking/client_keys",
                GitLabApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitLabErrorTrackingClientKey.class, "error-tracking-client-key.json")
                                + "]"));

        final List<GitLabErrorTrackingClientKey> result = call(api -> api.listClientKeys("group/sub/project"));

        assertThat(result).containsExactly(ErrorTrackingCatalogFixtures.errorTrackingClientKey());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/error_tracking/client_keys");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/error_tracking/client_keys");
    }

    @Test
    void createClientKey_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/error_tracking/client_keys",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabErrorTrackingClientKey.class, "error-tracking-client-key.json")));

        final GitLabErrorTrackingClientKey result = call(api -> api.createClientKey("group/sub/project"));

        assertThat(result).isEqualTo(ErrorTrackingCatalogFixtures.errorTrackingClientKey());
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/error_tracking/client_keys");
        HTTP.verifyAbsentBody(POST, "/api/v4/projects/group%2Fsub%2Fproject/error_tracking/client_keys");
    }

    @Test
    void createClientKey_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/error_tracking/client_keys",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectErrorTrackingApi, Object> request =
                api -> api.createClientKey("group/sub/project");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/error_tracking/client_keys");
    }

    @Test
    void deleteClientKey_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/error_tracking/client_keys/3000000000",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabErrorTrackingClientKey.class, "error-tracking-client-key.json")));

        final Optional<GitLabErrorTrackingClientKey> result =
                call(api -> api.deleteClientKey("group/sub/project", 3_000_000_000L));

        assertThat(result).contains(ErrorTrackingCatalogFixtures.errorTrackingClientKey());
        HTTP.verifyRequested(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/error_tracking/client_keys/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/error_tracking/client_keys/3000000000");
    }

    @Test
    void deleteClientKey_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/error_tracking/client_keys/3000000000",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectErrorTrackingApi, Object> request =
                api -> api.deleteClientKey("group/sub/project", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/error_tracking/client_keys/3000000000");
    }

    @Test
    void deleteClientKey_shouldReturnEmpty_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/error_tracking/client_keys/3000000000",
                GitLabApiStubSupport.noContent());

        final Optional<GitLabErrorTrackingClientKey> result =
                call(api -> api.deleteClientKey("group/sub/project", 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/error_tracking/client_keys/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/error_tracking/client_keys/3000000000");
    }
}
