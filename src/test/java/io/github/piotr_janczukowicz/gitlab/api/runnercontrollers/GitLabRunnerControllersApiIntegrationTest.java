package io.github.piotr_janczukowicz.gitlab.api.runnercontrollers;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static io.github.piotr_janczukowicz.http.HttpMethod.PUT;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.gitlab.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabCiRunnerController;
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
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitLabRunnerControllersApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabRunnerControllersApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabRunnerControllersApi(GitLabCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitLabRunnerControllersApi> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            request.accept(new GitLabRunnerControllersApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void callScopes_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(GET, "/api/v4/runner_controllers/3000000000/scopes", GitLabApiStubSupport.noContent());

        run(api -> api.callScopes(3_000_000_000L));

        HTTP.verifyRequested(GET, "/api/v4/runner_controllers/3000000000/scopes");
        HTTP.verifyAbsentBody(GET, "/api/v4/runner_controllers/3000000000/scopes");
    }

    @Test
    void callScopes_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/api/v4/runner_controllers/3000000000/scopes", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabRunnerControllersApi> request = api -> api.callScopes(3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(GET, "/api/v4/runner_controllers/3000000000/scopes");
    }

    @Test
    void createScopesInstance_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/runner_controllers/3000000000/scopes/instance",
                GitLabApiStubSupport.okJson(FileUtils.readString(
                        GitLabCiRunnerControllerInstanceLevelScoping.class,
                        "ci-runner-controller-instance-level-scoping.json")));

        final GitLabCiRunnerControllerInstanceLevelScoping result =
                call(api -> api.createScopesInstance(3_000_000_000L));

        assertThat(result).isEqualTo(RunnerControllersCatalogFixtures.ciRunnerControllerInstanceLevelScoping());
        HTTP.verifyRequested(POST, "/api/v4/runner_controllers/3000000000/scopes/instance");
        HTTP.verifyAbsentBody(POST, "/api/v4/runner_controllers/3000000000/scopes/instance");
    }

    @Test
    void createScopesInstance_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/runner_controllers/3000000000/scopes/instance", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabRunnerControllersApi, Object> request = api -> api.createScopesInstance(3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/runner_controllers/3000000000/scopes/instance");
    }

    @Test
    void deleteScopesInstance_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/api/v4/runner_controllers/3000000000/scopes/instance", GitLabApiStubSupport.noContent());

        run(api -> api.deleteScopesInstance(3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/api/v4/runner_controllers/3000000000/scopes/instance");
        HTTP.verifyAbsentBody(DELETE, "/api/v4/runner_controllers/3000000000/scopes/instance");
    }

    @Test
    void deleteScopesInstance_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/api/v4/runner_controllers/3000000000/scopes/instance", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabRunnerControllersApi> request = api -> api.deleteScopesInstance(3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/api/v4/runner_controllers/3000000000/scopes/instance");
    }

    @Test
    void createScopesRunner_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/runner_controllers/3000000000/scopes/runners/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(
                        GitLabCiRunnerControllerRunnerLevelScoping.class,
                        "ci-runner-controller-runner-level-scoping.json")));

        final GitLabCiRunnerControllerRunnerLevelScoping result =
                call(api -> api.createScopesRunner(3_000_000_000L, 3_000_000_000L));

        assertThat(result).isEqualTo(RunnerControllersCatalogFixtures.ciRunnerControllerRunnerLevelScoping());
        HTTP.verifyRequested(POST, "/api/v4/runner_controllers/3000000000/scopes/runners/3000000000");
        HTTP.verifyAbsentBody(POST, "/api/v4/runner_controllers/3000000000/scopes/runners/3000000000");
    }

    @Test
    void createScopesRunner_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/runner_controllers/3000000000/scopes/runners/3000000000",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabRunnerControllersApi, Object> request =
                api -> api.createScopesRunner(3_000_000_000L, 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/runner_controllers/3000000000/scopes/runners/3000000000");
    }

    @Test
    void deleteScopesRunner_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/api/v4/runner_controllers/3000000000/scopes/runners/3000000000",
                GitLabApiStubSupport.noContent());

        run(api -> api.deleteScopesRunner(3_000_000_000L, 3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/api/v4/runner_controllers/3000000000/scopes/runners/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/api/v4/runner_controllers/3000000000/scopes/runners/3000000000");
    }

    @Test
    void deleteScopesRunner_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/api/v4/runner_controllers/3000000000/scopes/runners/3000000000",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabRunnerControllersApi> request =
                api -> api.deleteScopesRunner(3_000_000_000L, 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/api/v4/runner_controllers/3000000000/scopes/runners/3000000000");
    }

    @Test
    void create_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/runner_controllers",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabCiRunnerController.class, "ci-runner-controller.json")));

        final GitLabCiRunnerController result =
                call(api -> api.create(RunnerControllersCatalogFixtures.runnerControllersCreatePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.ciRunnerController());
        HTTP.verifyRequested(POST, "/api/v4/runner_controllers");
        HTTP.verifyBody(
                POST,
                "/api/v4/runner_controllers",
                GitLabApiStubSupport.json(RunnerControllersCatalogFixtures.runnerControllersCreatePayload()));
        HTTP.verifyHeader(POST, "/api/v4/runner_controllers", "Content-Type", "application/json");
    }

    @Test
    void create_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/runner_controllers", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabRunnerControllersApi, Object> request =
                api -> api.create(RunnerControllersCatalogFixtures.runnerControllersCreatePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/runner_controllers");
    }

    @Test
    void createWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/runner_controllers",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabCiRunnerController.class, "ci-runner-controller.json")));

        final GitLabCiRunnerController result = call(GitLabRunnerControllersApi::create);

        assertThat(result).isEqualTo(CommonCatalogFixtures.ciRunnerController());
        HTTP.verifyRequested(POST, "/api/v4/runner_controllers");
        HTTP.verifyAbsentBody(POST, "/api/v4/runner_controllers");
    }

    @Test
    void createWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/runner_controllers", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabRunnerControllersApi, Object> request = GitLabRunnerControllersApi::create;

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/runner_controllers");
    }

    @Test
    void get_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/runner_controllers/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(
                        GitLabCiRunnerControllerDetail.class, "ci-runner-controller-detail.json")));

        final Optional<GitLabCiRunnerControllerDetail> result = call(api -> api.get(3_000_000_000L));

        assertThat(result).contains(RunnerControllersCatalogFixtures.ciRunnerControllerDetail());
        HTTP.verifyRequested(GET, "/api/v4/runner_controllers/3000000000");
        HTTP.verifyAbsentBody(GET, "/api/v4/runner_controllers/3000000000");
    }

    @Test
    void get_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/api/v4/runner_controllers/3000000000", GitLabApiStubSupport.notFound());

        final Optional<GitLabCiRunnerControllerDetail> result = call(api -> api.get(3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/api/v4/runner_controllers/3000000000");
    }

    @Test
    void update_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/runner_controllers/3000000000",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabCiRunnerController.class, "ci-runner-controller.json")));

        final GitLabCiRunnerController result = call(
                api -> api.update(3_000_000_000L, RunnerControllersCatalogFixtures.runnerControllersUpdatePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.ciRunnerController());
        HTTP.verifyRequested(PUT, "/api/v4/runner_controllers/3000000000");
        HTTP.verifyBody(
                PUT,
                "/api/v4/runner_controllers/3000000000",
                GitLabApiStubSupport.json(RunnerControllersCatalogFixtures.runnerControllersUpdatePayload()));
        HTTP.verifyHeader(PUT, "/api/v4/runner_controllers/3000000000", "Content-Type", "application/json");
    }

    @Test
    void update_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/runner_controllers/3000000000", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabRunnerControllersApi, Object> request =
                api -> api.update(3_000_000_000L, RunnerControllersCatalogFixtures.runnerControllersUpdatePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/runner_controllers/3000000000");
    }

    @Test
    void updateWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/runner_controllers/3000000000",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabCiRunnerController.class, "ci-runner-controller.json")));

        final GitLabCiRunnerController result = call(api -> api.update(3_000_000_000L));

        assertThat(result).isEqualTo(CommonCatalogFixtures.ciRunnerController());
        HTTP.verifyRequested(PUT, "/api/v4/runner_controllers/3000000000");
        HTTP.verifyAbsentBody(PUT, "/api/v4/runner_controllers/3000000000");
    }

    @Test
    void updateWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/runner_controllers/3000000000", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabRunnerControllersApi, Object> request = api -> api.update(3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/runner_controllers/3000000000");
    }

    @Test
    void delete_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                DELETE,
                "/api/v4/runner_controllers/3000000000",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabCiRunnerController.class, "ci-runner-controller.json")));

        final Optional<GitLabCiRunnerController> result = call(api -> api.delete(3_000_000_000L));

        assertThat(result).contains(CommonCatalogFixtures.ciRunnerController());
        HTTP.verifyRequested(DELETE, "/api/v4/runner_controllers/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/api/v4/runner_controllers/3000000000");
    }

    @Test
    void delete_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/api/v4/runner_controllers/3000000000", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabRunnerControllersApi, Object> request = api -> api.delete(3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/api/v4/runner_controllers/3000000000");
    }

    @Test
    void delete_shouldReturnEmpty_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/api/v4/runner_controllers/3000000000", GitLabApiStubSupport.noContent());

        final Optional<GitLabCiRunnerController> result = call(api -> api.delete(3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(DELETE, "/api/v4/runner_controllers/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/api/v4/runner_controllers/3000000000");
    }
}
