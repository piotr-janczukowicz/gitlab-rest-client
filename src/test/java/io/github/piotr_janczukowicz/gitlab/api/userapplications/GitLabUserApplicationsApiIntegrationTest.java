package io.github.piotr_janczukowicz.gitlab.api.userapplications;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static io.github.piotr_janczukowicz.http.HttpMethod.PUT;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.gitlab.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabApplication;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabApplicationWithSecret;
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
class GitLabUserApplicationsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabUserApplicationsApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabUserApplicationsApi(GitLabCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitLabUserApplicationsApi> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            request.accept(new GitLabUserApplicationsApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void list_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/user/applications",
                GitLabApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitLabApplication.class, "application.json") + "]"));

        final List<GitLabApplication> result = call(GitLabUserApplicationsApi::list);

        assertThat(result).containsExactly(CommonCatalogFixtures.application());
        HTTP.verifyRequested(GET, "/api/v4/user/applications");
        HTTP.verifyAbsentBody(GET, "/api/v4/user/applications");
    }

    @Test
    void create_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/user/applications",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabApplicationWithSecret.class, "application-with-secret.json")));

        final GitLabApplicationWithSecret result =
                call(api -> api.create(UserApplicationsCatalogFixtures.userApplicationsCreatePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.applicationWithSecret());
        HTTP.verifyRequested(POST, "/api/v4/user/applications");
        HTTP.verifyBody(
                POST,
                "/api/v4/user/applications",
                GitLabApiStubSupport.json(UserApplicationsCatalogFixtures.userApplicationsCreatePayload()));
        HTTP.verifyHeader(POST, "/api/v4/user/applications", "Content-Type", "application/json");
    }

    @Test
    void create_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/user/applications", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabUserApplicationsApi, Object> request =
                api -> api.create(UserApplicationsCatalogFixtures.userApplicationsCreatePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/user/applications");
    }

    @Test
    void get_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/user/applications/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabApplication.class, "application.json")));

        final Optional<GitLabApplication> result = call(api -> api.get(3_000_000_000L));

        assertThat(result).contains(CommonCatalogFixtures.application());
        HTTP.verifyRequested(GET, "/api/v4/user/applications/3000000000");
        HTTP.verifyAbsentBody(GET, "/api/v4/user/applications/3000000000");
    }

    @Test
    void get_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/api/v4/user/applications/3000000000", GitLabApiStubSupport.notFound());

        final Optional<GitLabApplication> result = call(api -> api.get(3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/api/v4/user/applications/3000000000");
    }

    @Test
    void update_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/user/applications/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabApplication.class, "application.json")));

        final GitLabApplication result = call(
                api -> api.update(3_000_000_000L, UserApplicationsCatalogFixtures.userApplicationsUpdatePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.application());
        HTTP.verifyRequested(PUT, "/api/v4/user/applications/3000000000");
        HTTP.verifyBody(
                PUT,
                "/api/v4/user/applications/3000000000",
                GitLabApiStubSupport.json(UserApplicationsCatalogFixtures.userApplicationsUpdatePayload()));
        HTTP.verifyHeader(PUT, "/api/v4/user/applications/3000000000", "Content-Type", "application/json");
    }

    @Test
    void update_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/user/applications/3000000000", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabUserApplicationsApi, Object> request =
                api -> api.update(3_000_000_000L, UserApplicationsCatalogFixtures.userApplicationsUpdatePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/user/applications/3000000000");
    }

    @Test
    void updateWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/user/applications/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabApplication.class, "application.json")));

        final GitLabApplication result = call(api -> api.update(3_000_000_000L));

        assertThat(result).isEqualTo(CommonCatalogFixtures.application());
        HTTP.verifyRequested(PUT, "/api/v4/user/applications/3000000000");
        HTTP.verifyAbsentBody(PUT, "/api/v4/user/applications/3000000000");
    }

    @Test
    void updateWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/user/applications/3000000000", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabUserApplicationsApi, Object> request = api -> api.update(3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/user/applications/3000000000");
    }

    @Test
    void delete_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/api/v4/user/applications/3000000000", GitLabApiStubSupport.noContent());

        run(api -> api.delete(3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/api/v4/user/applications/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/api/v4/user/applications/3000000000");
    }

    @Test
    void delete_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/api/v4/user/applications/3000000000", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabUserApplicationsApi> request = api -> api.delete(3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/api/v4/user/applications/3000000000");
    }
}
