package io.github.piotr_janczukowicz.gitlab.api.runnercontrollertokens;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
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
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitLabRunnerControllerTokensApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabRunnerControllerTokensApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabRunnerControllerTokensApi(GitLabCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitLabRunnerControllerTokensApi> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            request.accept(new GitLabRunnerControllerTokensApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void list_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/runner_controllers/3000000000/tokens",
                GitLabApiStubSupport.okJson("["
                                + FileUtils.readString(
                                        GitLabCiRunnerControllerToken.class, "ci-runner-controller-token.json")
                                + "]")
                        .header(
                                "Link",
                                "<" + base + "/api/v4/runner_controllers/3000000000/tokens?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson("["
                        + FileUtils.readString(GitLabCiRunnerControllerToken.class, "ci-runner-controller-token.json")
                        + "]"));

        final List<GitLabCiRunnerControllerToken> items =
                call(api -> api.list(3_000_000_000L).all());

        assertThat(items)
                .containsExactly(
                        RunnerControllerTokensCatalogFixtures.ciRunnerControllerToken(),
                        RunnerControllerTokensCatalogFixtures.ciRunnerControllerToken());
        HTTP.verifyRequested(GET, "/api/v4/runner_controllers/3000000000/tokens", 2);
    }

    @Test
    void create_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/runner_controllers/3000000000/tokens",
                GitLabApiStubSupport.okJson(FileUtils.readString(
                        GitLabCiRunnerControllerTokenWithToken.class, "ci-runner-controller-token-with-token.json")));

        final GitLabCiRunnerControllerTokenWithToken result = call(api -> api.create(
                3_000_000_000L, RunnerControllerTokensCatalogFixtures.runnerControllerTokensCreatePayload()));

        assertThat(result).isEqualTo(RunnerControllerTokensCatalogFixtures.ciRunnerControllerTokenWithToken());
        HTTP.verifyRequested(POST, "/api/v4/runner_controllers/3000000000/tokens");
        HTTP.verifyBody(
                POST,
                "/api/v4/runner_controllers/3000000000/tokens",
                GitLabApiStubSupport.json(RunnerControllerTokensCatalogFixtures.runnerControllerTokensCreatePayload()));
        HTTP.verifyHeader(POST, "/api/v4/runner_controllers/3000000000/tokens", "Content-Type", "application/json");
    }

    @Test
    void create_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/runner_controllers/3000000000/tokens", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabRunnerControllerTokensApi, Object> request = api ->
                api.create(3_000_000_000L, RunnerControllerTokensCatalogFixtures.runnerControllerTokensCreatePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/runner_controllers/3000000000/tokens");
    }

    @Test
    void createWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/runner_controllers/3000000000/tokens",
                GitLabApiStubSupport.okJson(FileUtils.readString(
                        GitLabCiRunnerControllerTokenWithToken.class, "ci-runner-controller-token-with-token.json")));

        final GitLabCiRunnerControllerTokenWithToken result = call(api -> api.create(3_000_000_000L));

        assertThat(result).isEqualTo(RunnerControllerTokensCatalogFixtures.ciRunnerControllerTokenWithToken());
        HTTP.verifyRequested(POST, "/api/v4/runner_controllers/3000000000/tokens");
        HTTP.verifyAbsentBody(POST, "/api/v4/runner_controllers/3000000000/tokens");
    }

    @Test
    void createWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/runner_controllers/3000000000/tokens", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabRunnerControllerTokensApi, Object> request = api -> api.create(3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/runner_controllers/3000000000/tokens");
    }

    @Test
    void get_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/runner_controllers/3000000000/tokens/3000000000",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabCiRunnerControllerToken.class, "ci-runner-controller-token.json")));

        final Optional<GitLabCiRunnerControllerToken> result = call(api -> api.get(3_000_000_000L, 3_000_000_000L));

        assertThat(result).contains(RunnerControllerTokensCatalogFixtures.ciRunnerControllerToken());
        HTTP.verifyRequested(GET, "/api/v4/runner_controllers/3000000000/tokens/3000000000");
        HTTP.verifyAbsentBody(GET, "/api/v4/runner_controllers/3000000000/tokens/3000000000");
    }

    @Test
    void get_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/api/v4/runner_controllers/3000000000/tokens/3000000000", GitLabApiStubSupport.notFound());

        final Optional<GitLabCiRunnerControllerToken> result = call(api -> api.get(3_000_000_000L, 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/api/v4/runner_controllers/3000000000/tokens/3000000000");
    }

    @Test
    void delete_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/api/v4/runner_controllers/3000000000/tokens/3000000000", GitLabApiStubSupport.noContent());

        run(api -> api.delete(3_000_000_000L, 3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/api/v4/runner_controllers/3000000000/tokens/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/api/v4/runner_controllers/3000000000/tokens/3000000000");
    }

    @Test
    void delete_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/api/v4/runner_controllers/3000000000/tokens/3000000000", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabRunnerControllerTokensApi> request = api -> api.delete(3_000_000_000L, 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/api/v4/runner_controllers/3000000000/tokens/3000000000");
    }

    @Test
    void rotate_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/runner_controllers/3000000000/tokens/3000000000/rotate",
                GitLabApiStubSupport.okJson(FileUtils.readString(
                        GitLabCiRunnerControllerTokenWithToken.class, "ci-runner-controller-token-with-token.json")));

        final GitLabCiRunnerControllerTokenWithToken result = call(api -> api.rotate(3_000_000_000L, 3_000_000_000L));

        assertThat(result).isEqualTo(RunnerControllerTokensCatalogFixtures.ciRunnerControllerTokenWithToken());
        HTTP.verifyRequested(POST, "/api/v4/runner_controllers/3000000000/tokens/3000000000/rotate");
        HTTP.verifyAbsentBody(POST, "/api/v4/runner_controllers/3000000000/tokens/3000000000/rotate");
    }

    @Test
    void rotate_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/runner_controllers/3000000000/tokens/3000000000/rotate",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabRunnerControllerTokensApi, Object> request =
                api -> api.rotate(3_000_000_000L, 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/runner_controllers/3000000000/tokens/3000000000/rotate");
    }
}
