package io.github.piotr_janczukowicz.gitlab.api.runners;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static io.github.piotr_janczukowicz.http.HttpMethod.PUT;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.gitlab.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabBasicProjectDetails;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabCiResetTokenResult;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabCiRunner;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabCiRunnerController;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabCiRunnerManager;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabCiRunnerRegistrationDetails;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabCiRunnerWithUuid;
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
class GitLabInstanceRunnersApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabInstanceRunnersApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabInstanceRunnersApi(GitLabCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitLabInstanceRunnersApi> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            request.accept(new GitLabInstanceRunnersApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void listRunnerControllers_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/runner_controllers",
                GitLabApiStubSupport.okJson(
                                "[" + FileUtils.readString(GitLabCiRunnerController.class, "ci-runner-controller.json")
                                        + "]")
                        .header("Link", "<" + base + "/api/v4/runner_controllers?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitLabCiRunnerController.class, "ci-runner-controller.json") + "]"));

        final List<GitLabCiRunnerController> items =
                call(api -> api.listRunnerControllers().all());

        assertThat(items)
                .containsExactly(
                        CommonCatalogFixtures.ciRunnerController(), CommonCatalogFixtures.ciRunnerController());
        HTTP.verifyRequested(GET, "/api/v4/runner_controllers", 2);
    }

    @Test
    void list_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/runners",
                GitLabApiStubSupport.okJson("["
                                + FileUtils.readString(GitLabCiRunnerWithUuid.class, "ci-runner-with-uuid.json") + "]")
                        .header("Link", "<" + base + "/api/v4/runners?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitLabCiRunnerWithUuid.class, "ci-runner-with-uuid.json") + "]"));

        final List<GitLabCiRunnerWithUuid> items = call(api -> api.list().all());

        assertThat(items)
                .containsExactly(CommonCatalogFixtures.ciRunnerWithUuid(), CommonCatalogFixtures.ciRunnerWithUuid());
        HTTP.verifyRequested(GET, "/api/v4/runners", 2);
    }

    @Test
    void create_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/runners",
                GitLabApiStubSupport.okJson(FileUtils.readString(
                        GitLabCiRunnerRegistrationDetails.class, "ci-runner-registration-details.json")));

        final GitLabCiRunnerRegistrationDetails result =
                call(api -> api.create(RunnersCatalogFixtures.instanceRunnersCreatePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.ciRunnerRegistrationDetails());
        HTTP.verifyRequested(POST, "/api/v4/runners");
        HTTP.verifyBody(
                POST,
                "/api/v4/runners",
                GitLabApiStubSupport.json(RunnersCatalogFixtures.instanceRunnersCreatePayload()));
        HTTP.verifyHeader(POST, "/api/v4/runners", "Content-Type", "application/json");
    }

    @Test
    void create_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/runners", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabInstanceRunnersApi, Object> request =
                api -> api.create(RunnersCatalogFixtures.instanceRunnersCreatePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/runners");
    }

    @Test
    void delete_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/api/v4/runners", GitLabApiStubSupport.noContent());

        run(api -> api.delete(GitLabInstanceRunnersDeleteFilter.of("token")));

        HTTP.verifyRequested(DELETE, "/api/v4/runners");
        HTTP.verifyQueryParam(DELETE, "/api/v4/runners", "token", "token");
        HTTP.verifyAbsentBody(DELETE, "/api/v4/runners");
    }

    @Test
    void delete_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/api/v4/runners", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabInstanceRunnersApi> request =
                api -> api.delete(GitLabInstanceRunnersDeleteFilter.of("token"));

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/api/v4/runners");
    }

    @Test
    void listAll_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/runners/all",
                GitLabApiStubSupport.okJson("["
                                + FileUtils.readString(GitLabCiRunnerWithUuid.class, "ci-runner-with-uuid.json") + "]")
                        .header("Link", "<" + base + "/api/v4/runners/all?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitLabCiRunnerWithUuid.class, "ci-runner-with-uuid.json") + "]"));

        final List<GitLabCiRunnerWithUuid> items = call(api -> api.listAll().all());

        assertThat(items)
                .containsExactly(CommonCatalogFixtures.ciRunnerWithUuid(), CommonCatalogFixtures.ciRunnerWithUuid());
        HTTP.verifyRequested(GET, "/api/v4/runners/all", 2);
    }

    @Test
    void get_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/runners/3000000000",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabCiRunnerDetails.class, "ci-runner-details.json")));

        final Optional<GitLabCiRunnerDetails> result = call(api -> api.get(3_000_000_000L));

        assertThat(result).contains(RunnersCatalogFixtures.ciRunnerDetails());
        HTTP.verifyRequested(GET, "/api/v4/runners/3000000000");
        HTTP.verifyNoQueryParam(GET, "/api/v4/runners/3000000000", "include_projects");
        HTTP.verifyAbsentBody(GET, "/api/v4/runners/3000000000");
    }

    @Test
    void get_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/api/v4/runners/3000000000", GitLabApiStubSupport.notFound());

        final Optional<GitLabCiRunnerDetails> result = call(api -> api.get(3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/api/v4/runners/3000000000");
    }

    @Test
    void update_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/runners/3000000000",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabCiRunnerDetails.class, "ci-runner-details.json")));

        final GitLabCiRunnerDetails result =
                call(api -> api.update(3_000_000_000L, RunnersCatalogFixtures.instanceRunnersUpdatePayload()));

        assertThat(result).isEqualTo(RunnersCatalogFixtures.ciRunnerDetails());
        HTTP.verifyRequested(PUT, "/api/v4/runners/3000000000");
        HTTP.verifyBody(
                PUT,
                "/api/v4/runners/3000000000",
                GitLabApiStubSupport.json(RunnersCatalogFixtures.instanceRunnersUpdatePayload()));
        HTTP.verifyHeader(PUT, "/api/v4/runners/3000000000", "Content-Type", "application/json");
    }

    @Test
    void update_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/runners/3000000000", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabInstanceRunnersApi, Object> request =
                api -> api.update(3_000_000_000L, RunnersCatalogFixtures.instanceRunnersUpdatePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/runners/3000000000");
    }

    @Test
    void updateWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/runners/3000000000",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabCiRunnerDetails.class, "ci-runner-details.json")));

        final GitLabCiRunnerDetails result = call(api -> api.update(3_000_000_000L));

        assertThat(result).isEqualTo(RunnersCatalogFixtures.ciRunnerDetails());
        HTTP.verifyRequested(PUT, "/api/v4/runners/3000000000");
        HTTP.verifyAbsentBody(PUT, "/api/v4/runners/3000000000");
    }

    @Test
    void updateWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/runners/3000000000", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabInstanceRunnersApi, Object> request = api -> api.update(3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/runners/3000000000");
    }

    @Test
    void deleteById_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                DELETE,
                "/api/v4/runners/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabCiRunner.class, "ci-runner.json")));

        final Optional<GitLabCiRunner> result = call(api -> api.deleteById(3_000_000_000L));

        assertThat(result).contains(CommonCatalogFixtures.ciRunner());
        HTTP.verifyRequested(DELETE, "/api/v4/runners/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/api/v4/runners/3000000000");
    }

    @Test
    void deleteById_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/api/v4/runners/3000000000", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabInstanceRunnersApi, Object> request = api -> api.deleteById(3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/api/v4/runners/3000000000");
    }

    @Test
    void deleteById_shouldReturnEmpty_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/api/v4/runners/3000000000", GitLabApiStubSupport.noContent());

        final Optional<GitLabCiRunner> result = call(api -> api.deleteById(3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(DELETE, "/api/v4/runners/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/api/v4/runners/3000000000");
    }

    @Test
    void listManagers_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/runners/3000000000/managers",
                GitLabApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitLabCiRunnerManager.class, "ci-runner-manager.json") + "]"));

        final List<GitLabCiRunnerManager> result = call(api -> api.listManagers(3_000_000_000L));

        assertThat(result).containsExactly(CommonCatalogFixtures.ciRunnerManager());
        HTTP.verifyRequested(GET, "/api/v4/runners/3000000000/managers");
        HTTP.verifyAbsentBody(GET, "/api/v4/runners/3000000000/managers");
    }

    @Test
    void listProjects_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/runners/3000000000/projects",
                GitLabApiStubSupport.okJson("["
                                + FileUtils.readString(GitLabBasicProjectDetails.class, "basic-project-details.json")
                                + "]")
                        .header("Link", "<" + base + "/api/v4/runners/3000000000/projects?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson("["
                        + FileUtils.readString(GitLabBasicProjectDetails.class, "basic-project-details.json") + "]"));

        final List<GitLabBasicProjectDetails> items =
                call(api -> api.listProjects(3_000_000_000L).all());

        assertThat(items)
                .containsExactly(
                        CommonCatalogFixtures.basicProjectDetails(), CommonCatalogFixtures.basicProjectDetails());
        HTTP.verifyRequested(GET, "/api/v4/runners/3000000000/projects", 2);
    }

    @Test
    void listJobs_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/runners/3000000000/jobs",
                GitLabApiStubSupport.okJson("["
                                + FileUtils.readString(
                                        GitLabCiJobBasicWithProject.class, "ci-job-basic-with-project.json")
                                + "]")
                        .header("Link", "<" + base + "/api/v4/runners/3000000000/jobs?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitLabCiJobBasicWithProject.class, "ci-job-basic-with-project.json")
                                + "]"));

        final List<GitLabCiJobBasicWithProject> items =
                call(api -> api.listJobs(3_000_000_000L).all());

        assertThat(items)
                .containsExactly(
                        RunnersCatalogFixtures.ciJobBasicWithProject(), RunnersCatalogFixtures.ciJobBasicWithProject());
        HTTP.verifyRequested(GET, "/api/v4/runners/3000000000/jobs", 2);
    }

    @Test
    void resetAuthenticationTokenById_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/runners/3000000000/reset_authentication_token",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabCiResetTokenResult.class, "ci-reset-token-result.json")));

        final GitLabCiResetTokenResult result = call(api -> api.resetAuthenticationTokenById(3_000_000_000L));

        assertThat(result).isEqualTo(CommonCatalogFixtures.ciResetTokenResult());
        HTTP.verifyRequested(POST, "/api/v4/runners/3000000000/reset_authentication_token");
        HTTP.verifyAbsentBody(POST, "/api/v4/runners/3000000000/reset_authentication_token");
    }

    @Test
    void resetAuthenticationTokenById_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/runners/3000000000/reset_authentication_token", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabInstanceRunnersApi, Object> request =
                api -> api.resetAuthenticationTokenById(3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/runners/3000000000/reset_authentication_token");
    }

    @Test
    void resetRegistrationToken_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/runners/reset_registration_token",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabCiResetTokenResult.class, "ci-reset-token-result.json")));

        final GitLabCiResetTokenResult result = call(GitLabInstanceRunnersApi::resetRegistrationToken);

        assertThat(result).isEqualTo(CommonCatalogFixtures.ciResetTokenResult());
        HTTP.verifyRequested(POST, "/api/v4/runners/reset_registration_token");
        HTTP.verifyAbsentBody(POST, "/api/v4/runners/reset_registration_token");
    }

    @Test
    void resetRegistrationToken_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/runners/reset_registration_token", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabInstanceRunnersApi, Object> request = GitLabInstanceRunnersApi::resetRegistrationToken;

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/runners/reset_registration_token");
    }

    @Test
    void deleteManager_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/api/v4/runners/managers", GitLabApiStubSupport.noContent());

        run(api -> api.deleteManager(GitLabInstanceRunnersDeleteManagerFilter.of("token", "system_id")));

        HTTP.verifyRequested(DELETE, "/api/v4/runners/managers");
        HTTP.verifyQueryParam(DELETE, "/api/v4/runners/managers", "token", "token");
        HTTP.verifyQueryParam(DELETE, "/api/v4/runners/managers", "system_id", "system_id");
        HTTP.verifyAbsentBody(DELETE, "/api/v4/runners/managers");
    }

    @Test
    void deleteManager_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/api/v4/runners/managers", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabInstanceRunnersApi> request =
                api -> api.deleteManager(GitLabInstanceRunnersDeleteManagerFilter.of("token", "system_id"));

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/api/v4/runners/managers");
    }

    @Test
    void verify_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/runners/verify",
                GitLabApiStubSupport.okJson(FileUtils.readString(
                        GitLabCiRunnerRegistrationDetails.class, "ci-runner-registration-details.json")));

        final GitLabCiRunnerRegistrationDetails result =
                call(api -> api.verify(RunnersCatalogFixtures.instanceRunnersVerifyPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.ciRunnerRegistrationDetails());
        HTTP.verifyRequested(POST, "/api/v4/runners/verify");
        HTTP.verifyBody(
                POST,
                "/api/v4/runners/verify",
                GitLabApiStubSupport.json(RunnersCatalogFixtures.instanceRunnersVerifyPayload()));
        HTTP.verifyHeader(POST, "/api/v4/runners/verify", "Content-Type", "application/json");
    }

    @Test
    void verify_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/runners/verify", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabInstanceRunnersApi, Object> request =
                api -> api.verify(RunnersCatalogFixtures.instanceRunnersVerifyPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/runners/verify");
    }

    @Test
    void resetAuthenticationToken_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/runners/reset_authentication_token",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabCiResetTokenResult.class, "ci-reset-token-result.json")));

        final GitLabCiResetTokenResult result = call(api ->
                api.resetAuthenticationToken(RunnersCatalogFixtures.instanceRunnersResetAuthenticationTokenPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.ciResetTokenResult());
        HTTP.verifyRequested(POST, "/api/v4/runners/reset_authentication_token");
        HTTP.verifyBody(
                POST,
                "/api/v4/runners/reset_authentication_token",
                GitLabApiStubSupport.json(RunnersCatalogFixtures.instanceRunnersResetAuthenticationTokenPayload()));
        HTTP.verifyHeader(POST, "/api/v4/runners/reset_authentication_token", "Content-Type", "application/json");
    }

    @Test
    void resetAuthenticationToken_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/runners/reset_authentication_token", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabInstanceRunnersApi, Object> request = api ->
                api.resetAuthenticationToken(RunnersCatalogFixtures.instanceRunnersResetAuthenticationTokenPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/runners/reset_authentication_token");
    }

    @Test
    void getRouterDiscovery_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/runners/router/discovery",
                GitLabApiStubSupport.okJson(FileUtils.readString(
                        GitLabCiJobRouterDiscoveryInformation.class, "ci-job-router-discovery-information.json")));

        final GitLabCiJobRouterDiscoveryInformation result = call(GitLabInstanceRunnersApi::getRouterDiscovery);

        assertThat(result).isEqualTo(RunnersCatalogFixtures.ciJobRouterDiscoveryInformation());
        HTTP.verifyRequested(GET, "/api/v4/runners/router/discovery");
        HTTP.verifyAbsentBody(GET, "/api/v4/runners/router/discovery");
    }

    @Test
    void getRouterDiscovery_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/api/v4/runners/router/discovery", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabInstanceRunnersApi, Object> request = GitLabInstanceRunnersApi::getRouterDiscovery;

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(GET, "/api/v4/runners/router/discovery");
    }
}
