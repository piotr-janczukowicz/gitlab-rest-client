package io.github.piotr_janczukowicz.gitlab.api.integrations;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static io.github.piotr_janczukowicz.http.HttpMethod.PUT;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.gitlab.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabIntegration;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabIntegrationBasic;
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

@SuppressWarnings("PMD.NcssCount")
@IntegrationTest
class GitLabProjectIntegrationsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabProjectIntegrationsApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabProjectIntegrationsApi(GitLabCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitLabProjectIntegrationsApi> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            request.accept(new GitLabProjectIntegrationsApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void createSlackOption_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(POST, "/api/v4/integrations/slack/options", GitLabApiStubSupport.noContent());

        run(GitLabProjectIntegrationsApi::createSlackOption);

        HTTP.verifyRequested(POST, "/api/v4/integrations/slack/options");
        HTTP.verifyAbsentBody(POST, "/api/v4/integrations/slack/options");
    }

    @Test
    void createSlackOption_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/integrations/slack/options", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectIntegrationsApi> request = GitLabProjectIntegrationsApi::createSlackOption;

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/integrations/slack/options");
    }

    @Test
    void createSlackInteraction_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(POST, "/api/v4/integrations/slack/interactions", GitLabApiStubSupport.noContent());

        run(GitLabProjectIntegrationsApi::createSlackInteraction);

        HTTP.verifyRequested(POST, "/api/v4/integrations/slack/interactions");
        HTTP.verifyAbsentBody(POST, "/api/v4/integrations/slack/interactions");
    }

    @Test
    void createSlackInteraction_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/integrations/slack/interactions", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectIntegrationsApi> request = GitLabProjectIntegrationsApi::createSlackInteraction;

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/integrations/slack/interactions");
    }

    @Test
    void createSlackEvent_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(POST, "/api/v4/integrations/slack/events", GitLabApiStubSupport.noContent());

        run(api -> api.createSlackEvent(IntegrationsCatalogFixtures.projectIntegrationsCreateSlackEventPayload()));

        HTTP.verifyRequested(POST, "/api/v4/integrations/slack/events");
        HTTP.verifyBody(
                POST,
                "/api/v4/integrations/slack/events",
                GitLabApiStubSupport.json(IntegrationsCatalogFixtures.projectIntegrationsCreateSlackEventPayload()));
        HTTP.verifyHeader(POST, "/api/v4/integrations/slack/events", "Content-Type", "application/json");
    }

    @Test
    void createSlackEvent_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/integrations/slack/events", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectIntegrationsApi> request =
                api -> api.createSlackEvent(IntegrationsCatalogFixtures.projectIntegrationsCreateSlackEventPayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/integrations/slack/events");
    }

    @Test
    void createSlackEventWithoutBody_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(POST, "/api/v4/integrations/slack/events", GitLabApiStubSupport.noContent());

        run(GitLabProjectIntegrationsApi::createSlackEvent);

        HTTP.verifyRequested(POST, "/api/v4/integrations/slack/events");
        HTTP.verifyAbsentBody(POST, "/api/v4/integrations/slack/events");
    }

    @Test
    void createSlackEventWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/integrations/slack/events", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectIntegrationsApi> request = GitLabProjectIntegrationsApi::createSlackEvent;

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/integrations/slack/events");
    }

    @Test
    void listServices_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/services",
                GitLabApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json") + "]"));

        final List<GitLabIntegrationBasic> result = call(api -> api.listServices("group/sub/project"));

        assertThat(result).containsExactly(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/services");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/services");
    }

    @Test
    void appleAppStoreService_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/services/apple-app-store",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(api -> api.appleAppStoreService(
                "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsAppleAppStoreServicePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/apple-app-store");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/services/apple-app-store",
                GitLabApiStubSupport.json(
                        IntegrationsCatalogFixtures.projectIntegrationsAppleAppStoreServicePayload()));
        HTTP.verifyHeader(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/services/apple-app-store",
                "Content-Type",
                "application/json");
    }

    @Test
    void appleAppStoreService_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/services/apple-app-store",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectIntegrationsApi, Object> request = api -> api.appleAppStoreService(
                "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsAppleAppStoreServicePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/apple-app-store");
    }

    @Test
    void asanaService_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/services/asana",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(api -> api.asanaService(
                "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsAsanaServicePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/asana");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/services/asana",
                GitLabApiStubSupport.json(IntegrationsCatalogFixtures.projectIntegrationsAsanaServicePayload()));
        HTTP.verifyHeader(
                PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/asana", "Content-Type", "application/json");
    }

    @Test
    void asanaService_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/asana", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectIntegrationsApi, Object> request = api -> api.asanaService(
                "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsAsanaServicePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/asana");
    }

    @Test
    void assemblaService_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/services/assembla",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(api -> api.assemblaService(
                "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsAssemblaServicePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/assembla");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/services/assembla",
                GitLabApiStubSupport.json(IntegrationsCatalogFixtures.projectIntegrationsAssemblaServicePayload()));
        HTTP.verifyHeader(
                PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/assembla", "Content-Type", "application/json");
    }

    @Test
    void assemblaService_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/assembla", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectIntegrationsApi, Object> request = api -> api.assemblaService(
                "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsAssemblaServicePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/assembla");
    }

    @Test
    void bambooService_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/services/bamboo",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(api -> api.bambooService(
                "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsBambooServicePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/bamboo");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/services/bamboo",
                GitLabApiStubSupport.json(IntegrationsCatalogFixtures.projectIntegrationsBambooServicePayload()));
        HTTP.verifyHeader(
                PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/bamboo", "Content-Type", "application/json");
    }

    @Test
    void bambooService_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/bamboo", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectIntegrationsApi, Object> request = api -> api.bambooService(
                "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsBambooServicePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/bamboo");
    }

    @Test
    void bugzillaService_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/services/bugzilla",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(api -> api.bugzillaService(
                "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsBugzillaServicePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/bugzilla");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/services/bugzilla",
                GitLabApiStubSupport.json(IntegrationsCatalogFixtures.projectIntegrationsBugzillaServicePayload()));
        HTTP.verifyHeader(
                PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/bugzilla", "Content-Type", "application/json");
    }

    @Test
    void bugzillaService_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/bugzilla", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectIntegrationsApi, Object> request = api -> api.bugzillaService(
                "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsBugzillaServicePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/bugzilla");
    }

    @Test
    void buildkiteService_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/services/buildkite",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(api -> api.buildkiteService(
                "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsBuildkiteServicePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/buildkite");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/services/buildkite",
                GitLabApiStubSupport.json(IntegrationsCatalogFixtures.projectIntegrationsBuildkiteServicePayload()));
        HTTP.verifyHeader(
                PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/buildkite", "Content-Type", "application/json");
    }

    @Test
    void buildkiteService_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/buildkite", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectIntegrationsApi, Object> request = api -> api.buildkiteService(
                "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsBuildkiteServicePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/buildkite");
    }

    @Test
    void campfireService_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/services/campfire",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(api -> api.campfireService(
                "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsCampfireServicePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/campfire");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/services/campfire",
                GitLabApiStubSupport.json(IntegrationsCatalogFixtures.projectIntegrationsCampfireServicePayload()));
        HTTP.verifyHeader(
                PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/campfire", "Content-Type", "application/json");
    }

    @Test
    void campfireService_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/campfire", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectIntegrationsApi, Object> request = api -> api.campfireService(
                "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsCampfireServicePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/campfire");
    }

    @Test
    void confluenceService_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/services/confluence",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(api -> api.confluenceService(
                "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsConfluenceServicePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/confluence");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/services/confluence",
                GitLabApiStubSupport.json(IntegrationsCatalogFixtures.projectIntegrationsConfluenceServicePayload()));
        HTTP.verifyHeader(
                PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/confluence", "Content-Type", "application/json");
    }

    @Test
    void confluenceService_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/confluence", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectIntegrationsApi, Object> request = api -> api.confluenceService(
                "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsConfluenceServicePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/confluence");
    }

    @Test
    void customIssueTrackerService_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/services/custom-issue-tracker",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(api -> api.customIssueTrackerService(
                "group/sub/project",
                IntegrationsCatalogFixtures.projectIntegrationsCustomIssueTrackerServicePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/custom-issue-tracker");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/services/custom-issue-tracker",
                GitLabApiStubSupport.json(
                        IntegrationsCatalogFixtures.projectIntegrationsCustomIssueTrackerServicePayload()));
        HTTP.verifyHeader(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/services/custom-issue-tracker",
                "Content-Type",
                "application/json");
    }

    @Test
    void customIssueTrackerService_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/services/custom-issue-tracker",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectIntegrationsApi, Object> request = api -> api.customIssueTrackerService(
                "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsCustomIssueTrackerServicePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/custom-issue-tracker");
    }

    @Test
    void datadogService_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/services/datadog",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(api -> api.datadogService(
                "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsDatadogServicePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/datadog");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/services/datadog",
                GitLabApiStubSupport.json(IntegrationsCatalogFixtures.projectIntegrationsDatadogServicePayload()));
        HTTP.verifyHeader(
                PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/datadog", "Content-Type", "application/json");
    }

    @Test
    void datadogService_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/datadog", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectIntegrationsApi, Object> request = api -> api.datadogService(
                "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsDatadogServicePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/datadog");
    }

    @Test
    void diffblueCoverService_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/services/diffblue-cover",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(api -> api.diffblueCoverService(
                "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsDiffblueCoverServicePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/diffblue-cover");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/services/diffblue-cover",
                GitLabApiStubSupport.json(
                        IntegrationsCatalogFixtures.projectIntegrationsDiffblueCoverServicePayload()));
        HTTP.verifyHeader(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/services/diffblue-cover",
                "Content-Type",
                "application/json");
    }

    @Test
    void diffblueCoverService_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/diffblue-cover", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectIntegrationsApi, Object> request = api -> api.diffblueCoverService(
                "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsDiffblueCoverServicePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/diffblue-cover");
    }

    @Test
    void discordService_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/services/discord",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(api -> api.discordService(
                "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsDiscordServicePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/discord");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/services/discord",
                GitLabApiStubSupport.json(IntegrationsCatalogFixtures.projectIntegrationsDiscordServicePayload()));
        HTTP.verifyHeader(
                PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/discord", "Content-Type", "application/json");
    }

    @Test
    void discordService_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/discord", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectIntegrationsApi, Object> request = api -> api.discordService(
                "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsDiscordServicePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/discord");
    }

    @Test
    void droneCiService_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/services/drone-ci",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(api -> api.droneCiService(
                "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsDroneCiServicePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/drone-ci");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/services/drone-ci",
                GitLabApiStubSupport.json(IntegrationsCatalogFixtures.projectIntegrationsDroneCiServicePayload()));
        HTTP.verifyHeader(
                PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/drone-ci", "Content-Type", "application/json");
    }

    @Test
    void droneCiService_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/drone-ci", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectIntegrationsApi, Object> request = api -> api.droneCiService(
                "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsDroneCiServicePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/drone-ci");
    }

    @Test
    void emailsOnPushService_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/services/emails-on-push",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(api -> api.emailsOnPushService(
                "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsEmailsOnPushServicePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/emails-on-push");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/services/emails-on-push",
                GitLabApiStubSupport.json(IntegrationsCatalogFixtures.projectIntegrationsEmailsOnPushServicePayload()));
        HTTP.verifyHeader(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/services/emails-on-push",
                "Content-Type",
                "application/json");
    }

    @Test
    void emailsOnPushService_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/emails-on-push", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectIntegrationsApi, Object> request = api -> api.emailsOnPushService(
                "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsEmailsOnPushServicePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/emails-on-push");
    }

    @Test
    void externalWikiService_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/services/external-wiki",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(api -> api.externalWikiService(
                "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsExternalWikiServicePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/external-wiki");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/services/external-wiki",
                GitLabApiStubSupport.json(IntegrationsCatalogFixtures.projectIntegrationsExternalWikiServicePayload()));
        HTTP.verifyHeader(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/services/external-wiki",
                "Content-Type",
                "application/json");
    }

    @Test
    void externalWikiService_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/external-wiki", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectIntegrationsApi, Object> request = api -> api.externalWikiService(
                "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsExternalWikiServicePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/external-wiki");
    }

    @Test
    void gitlabSlackApplicationService_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/services/gitlab-slack-application",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(api -> api.gitlabSlackApplicationService(
                "group/sub/project",
                IntegrationsCatalogFixtures.projectIntegrationsGitlabSlackApplicationServicePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/gitlab-slack-application");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/services/gitlab-slack-application",
                GitLabApiStubSupport.json(
                        IntegrationsCatalogFixtures.projectIntegrationsGitlabSlackApplicationServicePayload()));
        HTTP.verifyHeader(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/services/gitlab-slack-application",
                "Content-Type",
                "application/json");
    }

    @Test
    void gitlabSlackApplicationService_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/services/gitlab-slack-application",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectIntegrationsApi, Object> request = api -> api.gitlabSlackApplicationService(
                "group/sub/project",
                IntegrationsCatalogFixtures.projectIntegrationsGitlabSlackApplicationServicePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/gitlab-slack-application");
    }

    @Test
    void gitlabSlackApplicationServiceWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/services/gitlab-slack-application",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(api -> api.gitlabSlackApplicationService("group/sub/project"));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/gitlab-slack-application");
        HTTP.verifyAbsentBody(PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/gitlab-slack-application");
    }

    @Test
    void gitlabSlackApplicationServiceWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/services/gitlab-slack-application",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectIntegrationsApi, Object> request =
                api -> api.gitlabSlackApplicationService("group/sub/project");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/gitlab-slack-application");
    }

    @Test
    void googlePlayService_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/services/google-play",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(api -> api.googlePlayService(
                "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsGooglePlayServicePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/google-play");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/services/google-play",
                GitLabApiStubSupport.json(IntegrationsCatalogFixtures.projectIntegrationsGooglePlayServicePayload()));
        HTTP.verifyHeader(
                PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/google-play", "Content-Type", "application/json");
    }

    @Test
    void googlePlayService_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/google-play", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectIntegrationsApi, Object> request = api -> api.googlePlayService(
                "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsGooglePlayServicePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/google-play");
    }

    @Test
    void hangoutsChatService_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/services/hangouts-chat",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(api -> api.hangoutsChatService(
                "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsHangoutsChatServicePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/hangouts-chat");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/services/hangouts-chat",
                GitLabApiStubSupport.json(IntegrationsCatalogFixtures.projectIntegrationsHangoutsChatServicePayload()));
        HTTP.verifyHeader(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/services/hangouts-chat",
                "Content-Type",
                "application/json");
    }

    @Test
    void hangoutsChatService_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/hangouts-chat", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectIntegrationsApi, Object> request = api -> api.hangoutsChatService(
                "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsHangoutsChatServicePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/hangouts-chat");
    }

    @Test
    void harborService_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/services/harbor",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(api -> api.harborService(
                "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsHarborServicePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/harbor");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/services/harbor",
                GitLabApiStubSupport.json(IntegrationsCatalogFixtures.projectIntegrationsHarborServicePayload()));
        HTTP.verifyHeader(
                PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/harbor", "Content-Type", "application/json");
    }

    @Test
    void harborService_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/harbor", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectIntegrationsApi, Object> request = api -> api.harborService(
                "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsHarborServicePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/harbor");
    }

    @Test
    void irkerService_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/services/irker",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(api -> api.irkerService(
                "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsIrkerServicePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/irker");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/services/irker",
                GitLabApiStubSupport.json(IntegrationsCatalogFixtures.projectIntegrationsIrkerServicePayload()));
        HTTP.verifyHeader(
                PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/irker", "Content-Type", "application/json");
    }

    @Test
    void irkerService_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/irker", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectIntegrationsApi, Object> request = api -> api.irkerService(
                "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsIrkerServicePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/irker");
    }

    @Test
    void jenkinsService_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/services/jenkins",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(api -> api.jenkinsService(
                "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsJenkinsServicePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/jenkins");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/services/jenkins",
                GitLabApiStubSupport.json(IntegrationsCatalogFixtures.projectIntegrationsJenkinsServicePayload()));
        HTTP.verifyHeader(
                PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/jenkins", "Content-Type", "application/json");
    }

    @Test
    void jenkinsService_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/jenkins", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectIntegrationsApi, Object> request = api -> api.jenkinsService(
                "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsJenkinsServicePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/jenkins");
    }

    @Test
    void jiraService_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/services/jira",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(api -> api.jiraService(
                "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsJiraServicePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/jira");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/services/jira",
                GitLabApiStubSupport.json(IntegrationsCatalogFixtures.projectIntegrationsJiraServicePayload()));
        HTTP.verifyHeader(
                PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/jira", "Content-Type", "application/json");
    }

    @Test
    void jiraService_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/jira", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectIntegrationsApi, Object> request = api -> api.jiraService(
                "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsJiraServicePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/jira");
    }

    @Test
    void jiraCloudAppService_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/services/jira-cloud-app",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(api -> api.jiraCloudAppService(
                "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsJiraCloudAppServicePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/jira-cloud-app");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/services/jira-cloud-app",
                GitLabApiStubSupport.json(IntegrationsCatalogFixtures.projectIntegrationsJiraCloudAppServicePayload()));
        HTTP.verifyHeader(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/services/jira-cloud-app",
                "Content-Type",
                "application/json");
    }

    @Test
    void jiraCloudAppService_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/jira-cloud-app", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectIntegrationsApi, Object> request = api -> api.jiraCloudAppService(
                "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsJiraCloudAppServicePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/jira-cloud-app");
    }

    @Test
    void jiraCloudAppServiceWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/services/jira-cloud-app",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(api -> api.jiraCloudAppService("group/sub/project"));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/jira-cloud-app");
        HTTP.verifyAbsentBody(PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/jira-cloud-app");
    }

    @Test
    void jiraCloudAppServiceWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/jira-cloud-app", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectIntegrationsApi, Object> request =
                api -> api.jiraCloudAppService("group/sub/project");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/jira-cloud-app");
    }

    @Test
    void linearService_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/services/linear",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(api -> api.linearService(
                "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsLinearServicePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/linear");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/services/linear",
                GitLabApiStubSupport.json(IntegrationsCatalogFixtures.projectIntegrationsLinearServicePayload()));
        HTTP.verifyHeader(
                PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/linear", "Content-Type", "application/json");
    }

    @Test
    void linearService_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/linear", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectIntegrationsApi, Object> request = api -> api.linearService(
                "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsLinearServicePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/linear");
    }

    @Test
    void matrixService_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/services/matrix",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(api -> api.matrixService(
                "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsMatrixServicePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/matrix");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/services/matrix",
                GitLabApiStubSupport.json(IntegrationsCatalogFixtures.projectIntegrationsMatrixServicePayload()));
        HTTP.verifyHeader(
                PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/matrix", "Content-Type", "application/json");
    }

    @Test
    void matrixService_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/matrix", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectIntegrationsApi, Object> request = api -> api.matrixService(
                "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsMatrixServicePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/matrix");
    }

    @Test
    void mattermostSlashCommandsService_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/services/mattermost-slash-commands",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(api -> api.mattermostSlashCommandsService(
                "group/sub/project",
                IntegrationsCatalogFixtures.projectIntegrationsMattermostSlashCommandsServicePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/mattermost-slash-commands");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/services/mattermost-slash-commands",
                GitLabApiStubSupport.json(
                        IntegrationsCatalogFixtures.projectIntegrationsMattermostSlashCommandsServicePayload()));
        HTTP.verifyHeader(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/services/mattermost-slash-commands",
                "Content-Type",
                "application/json");
    }

    @Test
    void mattermostSlashCommandsService_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/services/mattermost-slash-commands",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectIntegrationsApi, Object> request = api -> api.mattermostSlashCommandsService(
                "group/sub/project",
                IntegrationsCatalogFixtures.projectIntegrationsMattermostSlashCommandsServicePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/mattermost-slash-commands");
    }

    @Test
    void packagistService_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/services/packagist",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(api -> api.packagistService(
                "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsPackagistServicePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/packagist");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/services/packagist",
                GitLabApiStubSupport.json(IntegrationsCatalogFixtures.projectIntegrationsPackagistServicePayload()));
        HTTP.verifyHeader(
                PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/packagist", "Content-Type", "application/json");
    }

    @Test
    void packagistService_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/packagist", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectIntegrationsApi, Object> request = api -> api.packagistService(
                "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsPackagistServicePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/packagist");
    }

    @Test
    void phorgeService_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/services/phorge",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(api -> api.phorgeService(
                "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsPhorgeServicePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/phorge");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/services/phorge",
                GitLabApiStubSupport.json(IntegrationsCatalogFixtures.projectIntegrationsPhorgeServicePayload()));
        HTTP.verifyHeader(
                PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/phorge", "Content-Type", "application/json");
    }

    @Test
    void phorgeService_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/phorge", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectIntegrationsApi, Object> request = api -> api.phorgeService(
                "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsPhorgeServicePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/phorge");
    }

    @Test
    void pipelinesEmailService_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/services/pipelines-email",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(api -> api.pipelinesEmailService(
                "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsPipelinesEmailServicePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/pipelines-email");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/services/pipelines-email",
                GitLabApiStubSupport.json(
                        IntegrationsCatalogFixtures.projectIntegrationsPipelinesEmailServicePayload()));
        HTTP.verifyHeader(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/services/pipelines-email",
                "Content-Type",
                "application/json");
    }

    @Test
    void pipelinesEmailService_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/services/pipelines-email",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectIntegrationsApi, Object> request = api -> api.pipelinesEmailService(
                "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsPipelinesEmailServicePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/pipelines-email");
    }

    @Test
    void pivotaltrackerService_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/services/pivotaltracker",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(api -> api.pivotaltrackerService(
                "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsPivotaltrackerServicePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/pivotaltracker");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/services/pivotaltracker",
                GitLabApiStubSupport.json(
                        IntegrationsCatalogFixtures.projectIntegrationsPivotaltrackerServicePayload()));
        HTTP.verifyHeader(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/services/pivotaltracker",
                "Content-Type",
                "application/json");
    }

    @Test
    void pivotaltrackerService_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/pivotaltracker", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectIntegrationsApi, Object> request = api -> api.pivotaltrackerService(
                "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsPivotaltrackerServicePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/pivotaltracker");
    }

    @Test
    void pumbleService_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/services/pumble",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(api -> api.pumbleService(
                "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsPumbleServicePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/pumble");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/services/pumble",
                GitLabApiStubSupport.json(IntegrationsCatalogFixtures.projectIntegrationsPumbleServicePayload()));
        HTTP.verifyHeader(
                PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/pumble", "Content-Type", "application/json");
    }

    @Test
    void pumbleService_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/pumble", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectIntegrationsApi, Object> request = api -> api.pumbleService(
                "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsPumbleServicePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/pumble");
    }

    @Test
    void pushoverService_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/services/pushover",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(api -> api.pushoverService(
                "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsPushoverServicePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/pushover");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/services/pushover",
                GitLabApiStubSupport.json(IntegrationsCatalogFixtures.projectIntegrationsPushoverServicePayload()));
        HTTP.verifyHeader(
                PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/pushover", "Content-Type", "application/json");
    }

    @Test
    void pushoverService_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/pushover", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectIntegrationsApi, Object> request = api -> api.pushoverService(
                "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsPushoverServicePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/pushover");
    }

    @Test
    void redmineService_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/services/redmine",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(api -> api.redmineService(
                "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsRedmineServicePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/redmine");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/services/redmine",
                GitLabApiStubSupport.json(IntegrationsCatalogFixtures.projectIntegrationsRedmineServicePayload()));
        HTTP.verifyHeader(
                PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/redmine", "Content-Type", "application/json");
    }

    @Test
    void redmineService_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/redmine", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectIntegrationsApi, Object> request = api -> api.redmineService(
                "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsRedmineServicePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/redmine");
    }

    @Test
    void ewmService_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/services/ewm",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(api -> api.ewmService(
                "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsEwmServicePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/ewm");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/services/ewm",
                GitLabApiStubSupport.json(IntegrationsCatalogFixtures.projectIntegrationsEwmServicePayload()));
        HTTP.verifyHeader(
                PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/ewm", "Content-Type", "application/json");
    }

    @Test
    void ewmService_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/ewm", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectIntegrationsApi, Object> request = api ->
                api.ewmService("group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsEwmServicePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/ewm");
    }

    @Test
    void youtrackService_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/services/youtrack",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(api -> api.youtrackService(
                "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsYoutrackServicePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/youtrack");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/services/youtrack",
                GitLabApiStubSupport.json(IntegrationsCatalogFixtures.projectIntegrationsYoutrackServicePayload()));
        HTTP.verifyHeader(
                PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/youtrack", "Content-Type", "application/json");
    }

    @Test
    void youtrackService_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/youtrack", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectIntegrationsApi, Object> request = api -> api.youtrackService(
                "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsYoutrackServicePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/youtrack");
    }

    @Test
    void clickupService_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/services/clickup",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(api -> api.clickupService(
                "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsClickupServicePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/clickup");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/services/clickup",
                GitLabApiStubSupport.json(IntegrationsCatalogFixtures.projectIntegrationsClickupServicePayload()));
        HTTP.verifyHeader(
                PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/clickup", "Content-Type", "application/json");
    }

    @Test
    void clickupService_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/clickup", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectIntegrationsApi, Object> request = api -> api.clickupService(
                "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsClickupServicePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/clickup");
    }

    @Test
    void slackService_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/services/slack",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(api -> api.slackService(
                "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsSlackServicePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/slack");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/services/slack",
                GitLabApiStubSupport.json(IntegrationsCatalogFixtures.projectIntegrationsSlackServicePayload()));
        HTTP.verifyHeader(
                PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/slack", "Content-Type", "application/json");
    }

    @Test
    void slackService_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/slack", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectIntegrationsApi, Object> request = api -> api.slackService(
                "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsSlackServicePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/slack");
    }

    @Test
    void microsoftTeamsService_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/services/microsoft-teams",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(api -> api.microsoftTeamsService(
                "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsMicrosoftTeamsServicePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/microsoft-teams");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/services/microsoft-teams",
                GitLabApiStubSupport.json(
                        IntegrationsCatalogFixtures.projectIntegrationsMicrosoftTeamsServicePayload()));
        HTTP.verifyHeader(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/services/microsoft-teams",
                "Content-Type",
                "application/json");
    }

    @Test
    void microsoftTeamsService_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/services/microsoft-teams",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectIntegrationsApi, Object> request = api -> api.microsoftTeamsService(
                "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsMicrosoftTeamsServicePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/microsoft-teams");
    }

    @Test
    void mattermostService_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/services/mattermost",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(api -> api.mattermostService(
                "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsMattermostServicePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/mattermost");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/services/mattermost",
                GitLabApiStubSupport.json(IntegrationsCatalogFixtures.projectIntegrationsMattermostServicePayload()));
        HTTP.verifyHeader(
                PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/mattermost", "Content-Type", "application/json");
    }

    @Test
    void mattermostService_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/mattermost", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectIntegrationsApi, Object> request = api -> api.mattermostService(
                "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsMattermostServicePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/mattermost");
    }

    @Test
    void teamcityService_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/services/teamcity",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(api -> api.teamcityService(
                "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsTeamcityServicePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/teamcity");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/services/teamcity",
                GitLabApiStubSupport.json(IntegrationsCatalogFixtures.projectIntegrationsTeamcityServicePayload()));
        HTTP.verifyHeader(
                PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/teamcity", "Content-Type", "application/json");
    }

    @Test
    void teamcityService_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/teamcity", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectIntegrationsApi, Object> request = api -> api.teamcityService(
                "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsTeamcityServicePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/teamcity");
    }

    @Test
    void telegramService_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/services/telegram",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(api -> api.telegramService(
                "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsTelegramServicePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/telegram");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/services/telegram",
                GitLabApiStubSupport.json(IntegrationsCatalogFixtures.projectIntegrationsTelegramServicePayload()));
        HTTP.verifyHeader(
                PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/telegram", "Content-Type", "application/json");
    }

    @Test
    void telegramService_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/telegram", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectIntegrationsApi, Object> request = api -> api.telegramService(
                "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsTelegramServicePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/telegram");
    }

    @Test
    void unifyCircuitService_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/services/unify-circuit",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(api -> api.unifyCircuitService(
                "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsUnifyCircuitServicePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/unify-circuit");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/services/unify-circuit",
                GitLabApiStubSupport.json(IntegrationsCatalogFixtures.projectIntegrationsUnifyCircuitServicePayload()));
        HTTP.verifyHeader(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/services/unify-circuit",
                "Content-Type",
                "application/json");
    }

    @Test
    void unifyCircuitService_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/unify-circuit", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectIntegrationsApi, Object> request = api -> api.unifyCircuitService(
                "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsUnifyCircuitServicePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/unify-circuit");
    }

    @Test
    void webexTeamsService_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/services/webex-teams",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(api -> api.webexTeamsService(
                "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsWebexTeamsServicePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/webex-teams");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/services/webex-teams",
                GitLabApiStubSupport.json(IntegrationsCatalogFixtures.projectIntegrationsWebexTeamsServicePayload()));
        HTTP.verifyHeader(
                PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/webex-teams", "Content-Type", "application/json");
    }

    @Test
    void webexTeamsService_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/webex-teams", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectIntegrationsApi, Object> request = api -> api.webexTeamsService(
                "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsWebexTeamsServicePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/webex-teams");
    }

    @Test
    void zentaoService_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/services/zentao",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(api -> api.zentaoService(
                "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsZentaoServicePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/zentao");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/services/zentao",
                GitLabApiStubSupport.json(IntegrationsCatalogFixtures.projectIntegrationsZentaoServicePayload()));
        HTTP.verifyHeader(
                PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/zentao", "Content-Type", "application/json");
    }

    @Test
    void zentaoService_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/zentao", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectIntegrationsApi, Object> request = api -> api.zentaoService(
                "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsZentaoServicePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/zentao");
    }

    @Test
    void squashTmService_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/services/squash-tm",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(api -> api.squashTmService(
                "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsSquashTmServicePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/squash-tm");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/services/squash-tm",
                GitLabApiStubSupport.json(IntegrationsCatalogFixtures.projectIntegrationsSquashTmServicePayload()));
        HTTP.verifyHeader(
                PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/squash-tm", "Content-Type", "application/json");
    }

    @Test
    void squashTmService_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/squash-tm", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectIntegrationsApi, Object> request = api -> api.squashTmService(
                "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsSquashTmServicePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/squash-tm");
    }

    @Test
    void githubService_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/services/github",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(api -> api.githubService(
                "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsGithubServicePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/github");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/services/github",
                GitLabApiStubSupport.json(IntegrationsCatalogFixtures.projectIntegrationsGithubServicePayload()));
        HTTP.verifyHeader(
                PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/github", "Content-Type", "application/json");
    }

    @Test
    void githubService_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/github", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectIntegrationsApi, Object> request = api -> api.githubService(
                "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsGithubServicePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/github");
    }

    @Test
    void gitGuardianService_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/services/git-guardian",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(api -> api.gitGuardianService(
                "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsGitGuardianServicePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/git-guardian");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/services/git-guardian",
                GitLabApiStubSupport.json(IntegrationsCatalogFixtures.projectIntegrationsGitGuardianServicePayload()));
        HTTP.verifyHeader(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/services/git-guardian",
                "Content-Type",
                "application/json");
    }

    @Test
    void gitGuardianService_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/git-guardian", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectIntegrationsApi, Object> request = api -> api.gitGuardianService(
                "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsGitGuardianServicePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/git-guardian");
    }

    @Test
    void googleCloudPlatformArtifactRegistryService_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/services/google-cloud-platform-artifact-registry",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(api -> api.googleCloudPlatformArtifactRegistryService(
                "group/sub/project", IntegrationsCatalogFixtures.projectServiceGoogleCloudArtifactRegistryPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(
                PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/google-cloud-platform-artifact-registry");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/services/google-cloud-platform-artifact-registry",
                GitLabApiStubSupport.json(
                        IntegrationsCatalogFixtures.projectServiceGoogleCloudArtifactRegistryPayload()));
        HTTP.verifyHeader(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/services/google-cloud-platform-artifact-registry",
                "Content-Type",
                "application/json");
    }

    @Test
    void googleCloudPlatformArtifactRegistryService_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/services/google-cloud-platform-artifact-registry",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectIntegrationsApi, Object> request =
                api -> api.googleCloudPlatformArtifactRegistryService(
                        "group/sub/project",
                        IntegrationsCatalogFixtures.projectServiceGoogleCloudArtifactRegistryPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/google-cloud-platform-artifact-registry");
    }

    @Test
    void googleCloudPlatformWorkloadIdentityFederationService_shouldReturnTheResource_whenResponseIsOk()
            throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/services/google-cloud-platform-workload-identity-federation",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(api -> api.googleCloudPlatformWorkloadIdentityFederationService(
                "group/sub/project",
                IntegrationsCatalogFixtures.projectServiceGoogleCloudWorkloadIdentityFederationPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/services/google-cloud-platform-workload-identity-federation");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/services/google-cloud-platform-workload-identity-federation",
                GitLabApiStubSupport.json(
                        IntegrationsCatalogFixtures.projectServiceGoogleCloudWorkloadIdentityFederationPayload()));
        HTTP.verifyHeader(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/services/google-cloud-platform-workload-identity-federation",
                "Content-Type",
                "application/json");
    }

    @Test
    void googleCloudPlatformWorkloadIdentityFederationService_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/services/google-cloud-platform-workload-identity-federation",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectIntegrationsApi, Object> request =
                api -> api.googleCloudPlatformWorkloadIdentityFederationService(
                        "group/sub/project",
                        IntegrationsCatalogFixtures.projectServiceGoogleCloudWorkloadIdentityFederationPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/services/google-cloud-platform-workload-identity-federation");
    }

    @Test
    void workdayService_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/services/workday",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(api -> api.workdayService(
                "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsWorkdayServicePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/workday");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/services/workday",
                GitLabApiStubSupport.json(IntegrationsCatalogFixtures.projectIntegrationsWorkdayServicePayload()));
        HTTP.verifyHeader(
                PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/workday", "Content-Type", "application/json");
    }

    @Test
    void workdayService_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/workday", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectIntegrationsApi, Object> request = api -> api.workdayService(
                "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsWorkdayServicePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/workday");
    }

    @Test
    void mockCiService_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/services/mock-ci",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(api -> api.mockCiService(
                "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsMockCiServicePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/mock-ci");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/services/mock-ci",
                GitLabApiStubSupport.json(IntegrationsCatalogFixtures.projectIntegrationsMockCiServicePayload()));
        HTTP.verifyHeader(
                PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/mock-ci", "Content-Type", "application/json");
    }

    @Test
    void mockCiService_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/mock-ci", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectIntegrationsApi, Object> request = api -> api.mockCiService(
                "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsMockCiServicePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/mock-ci");
    }

    @Test
    void mockMonitoringService_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/services/mock-monitoring",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(api -> api.mockMonitoringService(
                "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsMockMonitoringServicePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/mock-monitoring");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/services/mock-monitoring",
                GitLabApiStubSupport.json(
                        IntegrationsCatalogFixtures.projectIntegrationsMockMonitoringServicePayload()));
        HTTP.verifyHeader(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/services/mock-monitoring",
                "Content-Type",
                "application/json");
    }

    @Test
    void mockMonitoringService_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/services/mock-monitoring",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectIntegrationsApi, Object> request = api -> api.mockMonitoringService(
                "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsMockMonitoringServicePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/mock-monitoring");
    }

    @Test
    void mockMonitoringServiceWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/services/mock-monitoring",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(api -> api.mockMonitoringService("group/sub/project"));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/mock-monitoring");
        HTTP.verifyAbsentBody(PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/mock-monitoring");
    }

    @Test
    void mockMonitoringServiceWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/services/mock-monitoring",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectIntegrationsApi, Object> request =
                api -> api.mockMonitoringService("group/sub/project");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/services/mock-monitoring");
    }

    @Test
    void getService_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/services/apple-app-store",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabIntegration.class, "integration.json")));

        final Optional<GitLabIntegration> result = call(
                api -> api.getService("group/sub/project", GitLabProjectIntegrationsGetServiceSlug.APPLE_APP_STORE));

        assertThat(result).contains(CommonCatalogFixtures.integration());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/services/apple-app-store");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/services/apple-app-store");
    }

    @Test
    void getService_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/services/apple-app-store",
                GitLabApiStubSupport.notFound());

        final Optional<GitLabIntegration> result = call(
                api -> api.getService("group/sub/project", GitLabProjectIntegrationsGetServiceSlug.APPLE_APP_STORE));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/services/apple-app-store");
    }

    @Test
    void deleteService_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/services/apple-app-store",
                GitLabApiStubSupport.noContent());

        run(api -> api.deleteService("group/sub/project", GitLabProjectIntegrationsDeleteServiceSlug.APPLE_APP_STORE));

        HTTP.verifyRequested(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/services/apple-app-store");
        HTTP.verifyAbsentBody(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/services/apple-app-store");
    }

    @Test
    void deleteService_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/services/apple-app-store",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectIntegrationsApi> request = api ->
                api.deleteService("group/sub/project", GitLabProjectIntegrationsDeleteServiceSlug.APPLE_APP_STORE);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/services/apple-app-store");
    }

    @Test
    void triggerServicesMattermostSlashCommand_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/services/mattermost_slash_commands/trigger",
                GitLabApiStubSupport.noContent());

        run(api -> api.triggerServicesMattermostSlashCommand(
                "group/sub/project",
                IntegrationsCatalogFixtures.projectIntegrationsTriggerServicesMattermostSlashCommandPayload()));

        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/services/mattermost_slash_commands/trigger");
        HTTP.verifyBody(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/services/mattermost_slash_commands/trigger",
                GitLabApiStubSupport.json(
                        IntegrationsCatalogFixtures.projectIntegrationsTriggerServicesMattermostSlashCommandPayload()));
        HTTP.verifyHeader(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/services/mattermost_slash_commands/trigger",
                "Content-Type",
                "application/json");
    }

    @Test
    void triggerServicesMattermostSlashCommand_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/services/mattermost_slash_commands/trigger",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectIntegrationsApi> request = api -> api.triggerServicesMattermostSlashCommand(
                "group/sub/project",
                IntegrationsCatalogFixtures.projectIntegrationsTriggerServicesMattermostSlashCommandPayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/services/mattermost_slash_commands/trigger");
    }

    @Test
    void list_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations",
                GitLabApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json") + "]"));

        final List<GitLabIntegrationBasic> result = call(api -> api.list("group/sub/project"));

        assertThat(result).containsExactly(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/integrations");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/integrations");
    }

    @Test
    void appleAppStore_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/apple-app-store",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(api -> api.appleAppStore(
                "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsAppleAppStorePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/apple-app-store");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/apple-app-store",
                GitLabApiStubSupport.json(IntegrationsCatalogFixtures.projectIntegrationsAppleAppStorePayload()));
        HTTP.verifyHeader(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/apple-app-store",
                "Content-Type",
                "application/json");
    }

    @Test
    void appleAppStore_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/apple-app-store",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectIntegrationsApi, Object> request = api -> api.appleAppStore(
                "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsAppleAppStorePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/apple-app-store");
    }

    @Test
    void asana_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/asana",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(
                api -> api.asana("group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsAsanaPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/asana");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/asana",
                GitLabApiStubSupport.json(IntegrationsCatalogFixtures.projectIntegrationsAsanaPayload()));
        HTTP.verifyHeader(
                PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/asana", "Content-Type", "application/json");
    }

    @Test
    void asana_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/asana", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectIntegrationsApi, Object> request =
                api -> api.asana("group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsAsanaPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/asana");
    }

    @Test
    void assembla_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/assembla",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(api ->
                api.assembla("group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsAssemblaPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/assembla");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/assembla",
                GitLabApiStubSupport.json(IntegrationsCatalogFixtures.projectIntegrationsAssemblaPayload()));
        HTTP.verifyHeader(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/assembla",
                "Content-Type",
                "application/json");
    }

    @Test
    void assembla_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/assembla", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectIntegrationsApi, Object> request = api ->
                api.assembla("group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsAssemblaPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/assembla");
    }

    @Test
    void bamboo_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/bamboo",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(
                api -> api.bamboo("group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsBambooPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/bamboo");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/bamboo",
                GitLabApiStubSupport.json(IntegrationsCatalogFixtures.projectIntegrationsBambooPayload()));
        HTTP.verifyHeader(
                PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/bamboo", "Content-Type", "application/json");
    }

    @Test
    void bamboo_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/bamboo", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectIntegrationsApi, Object> request =
                api -> api.bamboo("group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsBambooPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/bamboo");
    }

    @Test
    void bugzilla_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/bugzilla",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(api ->
                api.bugzilla("group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsBugzillaPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/bugzilla");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/bugzilla",
                GitLabApiStubSupport.json(IntegrationsCatalogFixtures.projectIntegrationsBugzillaPayload()));
        HTTP.verifyHeader(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/bugzilla",
                "Content-Type",
                "application/json");
    }

    @Test
    void bugzilla_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/bugzilla", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectIntegrationsApi, Object> request = api ->
                api.bugzilla("group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsBugzillaPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/bugzilla");
    }

    @Test
    void buildkite_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/buildkite",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(api ->
                api.buildkite("group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsBuildkitePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/buildkite");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/buildkite",
                GitLabApiStubSupport.json(IntegrationsCatalogFixtures.projectIntegrationsBuildkitePayload()));
        HTTP.verifyHeader(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/buildkite",
                "Content-Type",
                "application/json");
    }

    @Test
    void buildkite_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/buildkite", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectIntegrationsApi, Object> request = api ->
                api.buildkite("group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsBuildkitePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/buildkite");
    }

    @Test
    void campfire_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/campfire",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(api ->
                api.campfire("group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsCampfirePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/campfire");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/campfire",
                GitLabApiStubSupport.json(IntegrationsCatalogFixtures.projectIntegrationsCampfirePayload()));
        HTTP.verifyHeader(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/campfire",
                "Content-Type",
                "application/json");
    }

    @Test
    void campfire_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/campfire", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectIntegrationsApi, Object> request = api ->
                api.campfire("group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsCampfirePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/campfire");
    }

    @Test
    void confluence_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/confluence",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(api -> api.confluence(
                "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsConfluencePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/confluence");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/confluence",
                GitLabApiStubSupport.json(IntegrationsCatalogFixtures.projectIntegrationsConfluencePayload()));
        HTTP.verifyHeader(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/confluence",
                "Content-Type",
                "application/json");
    }

    @Test
    void confluence_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/confluence", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectIntegrationsApi, Object> request = api ->
                api.confluence("group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsConfluencePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/confluence");
    }

    @Test
    void customIssueTracker_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/custom-issue-tracker",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(api -> api.customIssueTracker(
                "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsCustomIssueTrackerPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/custom-issue-tracker");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/custom-issue-tracker",
                GitLabApiStubSupport.json(IntegrationsCatalogFixtures.projectIntegrationsCustomIssueTrackerPayload()));
        HTTP.verifyHeader(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/custom-issue-tracker",
                "Content-Type",
                "application/json");
    }

    @Test
    void customIssueTracker_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/custom-issue-tracker",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectIntegrationsApi, Object> request = api -> api.customIssueTracker(
                "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsCustomIssueTrackerPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/custom-issue-tracker");
    }

    @Test
    void datadog_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/datadog",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(api ->
                api.datadog("group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsDatadogPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/datadog");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/datadog",
                GitLabApiStubSupport.json(IntegrationsCatalogFixtures.projectIntegrationsDatadogPayload()));
        HTTP.verifyHeader(
                PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/datadog", "Content-Type", "application/json");
    }

    @Test
    void datadog_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/datadog", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectIntegrationsApi, Object> request = api ->
                api.datadog("group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsDatadogPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/datadog");
    }

    @Test
    void diffblueCover_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/diffblue-cover",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(api -> api.diffblueCover(
                "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsDiffblueCoverPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/diffblue-cover");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/diffblue-cover",
                GitLabApiStubSupport.json(IntegrationsCatalogFixtures.projectIntegrationsDiffblueCoverPayload()));
        HTTP.verifyHeader(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/diffblue-cover",
                "Content-Type",
                "application/json");
    }

    @Test
    void diffblueCover_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/diffblue-cover",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectIntegrationsApi, Object> request = api -> api.diffblueCover(
                "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsDiffblueCoverPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/diffblue-cover");
    }

    @Test
    void discord_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/discord",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(api ->
                api.discord("group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsDiscordPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/discord");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/discord",
                GitLabApiStubSupport.json(IntegrationsCatalogFixtures.projectIntegrationsDiscordPayload()));
        HTTP.verifyHeader(
                PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/discord", "Content-Type", "application/json");
    }

    @Test
    void discord_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/discord", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectIntegrationsApi, Object> request = api ->
                api.discord("group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsDiscordPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/discord");
    }

    @Test
    void droneCi_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/drone-ci",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(api ->
                api.droneCi("group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsDroneCiPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/drone-ci");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/drone-ci",
                GitLabApiStubSupport.json(IntegrationsCatalogFixtures.projectIntegrationsDroneCiPayload()));
        HTTP.verifyHeader(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/drone-ci",
                "Content-Type",
                "application/json");
    }

    @Test
    void droneCi_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/drone-ci", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectIntegrationsApi, Object> request = api ->
                api.droneCi("group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsDroneCiPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/drone-ci");
    }

    @Test
    void emailsOnPush_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/emails-on-push",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(api -> api.emailsOnPush(
                "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsEmailsOnPushPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/emails-on-push");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/emails-on-push",
                GitLabApiStubSupport.json(IntegrationsCatalogFixtures.projectIntegrationsEmailsOnPushPayload()));
        HTTP.verifyHeader(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/emails-on-push",
                "Content-Type",
                "application/json");
    }

    @Test
    void emailsOnPush_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/emails-on-push",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectIntegrationsApi, Object> request = api -> api.emailsOnPush(
                "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsEmailsOnPushPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/emails-on-push");
    }

    @Test
    void externalWiki_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/external-wiki",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(api -> api.externalWiki(
                "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsExternalWikiPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/external-wiki");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/external-wiki",
                GitLabApiStubSupport.json(IntegrationsCatalogFixtures.projectIntegrationsExternalWikiPayload()));
        HTTP.verifyHeader(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/external-wiki",
                "Content-Type",
                "application/json");
    }

    @Test
    void externalWiki_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/external-wiki",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectIntegrationsApi, Object> request = api -> api.externalWiki(
                "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsExternalWikiPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/external-wiki");
    }

    @Test
    void gitlabSlackApplication_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/gitlab-slack-application",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(api -> api.gitlabSlackApplication(
                "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsGitlabSlackApplicationPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/gitlab-slack-application");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/gitlab-slack-application",
                GitLabApiStubSupport.json(
                        IntegrationsCatalogFixtures.projectIntegrationsGitlabSlackApplicationPayload()));
        HTTP.verifyHeader(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/gitlab-slack-application",
                "Content-Type",
                "application/json");
    }

    @Test
    void gitlabSlackApplication_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/gitlab-slack-application",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectIntegrationsApi, Object> request = api -> api.gitlabSlackApplication(
                "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsGitlabSlackApplicationPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/gitlab-slack-application");
    }

    @Test
    void gitlabSlackApplicationWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/gitlab-slack-application",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(api -> api.gitlabSlackApplication("group/sub/project"));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/gitlab-slack-application");
        HTTP.verifyAbsentBody(PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/gitlab-slack-application");
    }

    @Test
    void gitlabSlackApplicationWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/gitlab-slack-application",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectIntegrationsApi, Object> request =
                api -> api.gitlabSlackApplication("group/sub/project");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/gitlab-slack-application");
    }

    @Test
    void googlePlay_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/google-play",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(api -> api.googlePlay(
                "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsGooglePlayPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/google-play");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/google-play",
                GitLabApiStubSupport.json(IntegrationsCatalogFixtures.projectIntegrationsGooglePlayPayload()));
        HTTP.verifyHeader(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/google-play",
                "Content-Type",
                "application/json");
    }

    @Test
    void googlePlay_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/google-play",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectIntegrationsApi, Object> request = api ->
                api.googlePlay("group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsGooglePlayPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/google-play");
    }

    @Test
    void hangoutsChat_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/hangouts-chat",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(api -> api.hangoutsChat(
                "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsHangoutsChatPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/hangouts-chat");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/hangouts-chat",
                GitLabApiStubSupport.json(IntegrationsCatalogFixtures.projectIntegrationsHangoutsChatPayload()));
        HTTP.verifyHeader(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/hangouts-chat",
                "Content-Type",
                "application/json");
    }

    @Test
    void hangoutsChat_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/hangouts-chat",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectIntegrationsApi, Object> request = api -> api.hangoutsChat(
                "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsHangoutsChatPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/hangouts-chat");
    }

    @Test
    void harbor_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/harbor",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(
                api -> api.harbor("group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsHarborPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/harbor");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/harbor",
                GitLabApiStubSupport.json(IntegrationsCatalogFixtures.projectIntegrationsHarborPayload()));
        HTTP.verifyHeader(
                PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/harbor", "Content-Type", "application/json");
    }

    @Test
    void harbor_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/harbor", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectIntegrationsApi, Object> request =
                api -> api.harbor("group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsHarborPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/harbor");
    }

    @Test
    void irker_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/irker",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(
                api -> api.irker("group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsIrkerPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/irker");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/irker",
                GitLabApiStubSupport.json(IntegrationsCatalogFixtures.projectIntegrationsIrkerPayload()));
        HTTP.verifyHeader(
                PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/irker", "Content-Type", "application/json");
    }

    @Test
    void irker_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/irker", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectIntegrationsApi, Object> request =
                api -> api.irker("group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsIrkerPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/irker");
    }

    @Test
    void jenkins_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/jenkins",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(api ->
                api.jenkins("group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsJenkinsPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/jenkins");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/jenkins",
                GitLabApiStubSupport.json(IntegrationsCatalogFixtures.projectIntegrationsJenkinsPayload()));
        HTTP.verifyHeader(
                PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/jenkins", "Content-Type", "application/json");
    }

    @Test
    void jenkins_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/jenkins", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectIntegrationsApi, Object> request = api ->
                api.jenkins("group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsJenkinsPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/jenkins");
    }

    @Test
    void jira_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/jira",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(
                api -> api.jira("group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsJiraPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/jira");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/jira",
                GitLabApiStubSupport.json(IntegrationsCatalogFixtures.projectIntegrationsJiraPayload()));
        HTTP.verifyHeader(
                PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/jira", "Content-Type", "application/json");
    }

    @Test
    void jira_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/jira", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectIntegrationsApi, Object> request =
                api -> api.jira("group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsJiraPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/jira");
    }

    @Test
    void jiraCloudApp_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/jira-cloud-app",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(api -> api.jiraCloudApp(
                "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsJiraCloudAppPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/jira-cloud-app");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/jira-cloud-app",
                GitLabApiStubSupport.json(IntegrationsCatalogFixtures.projectIntegrationsJiraCloudAppPayload()));
        HTTP.verifyHeader(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/jira-cloud-app",
                "Content-Type",
                "application/json");
    }

    @Test
    void jiraCloudApp_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/jira-cloud-app",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectIntegrationsApi, Object> request = api -> api.jiraCloudApp(
                "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsJiraCloudAppPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/jira-cloud-app");
    }

    @Test
    void jiraCloudAppWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/jira-cloud-app",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(api -> api.jiraCloudApp("group/sub/project"));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/jira-cloud-app");
        HTTP.verifyAbsentBody(PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/jira-cloud-app");
    }

    @Test
    void jiraCloudAppWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/jira-cloud-app",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectIntegrationsApi, Object> request = api -> api.jiraCloudApp("group/sub/project");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/jira-cloud-app");
    }

    @Test
    void linear_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/linear",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(
                api -> api.linear("group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsLinearPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/linear");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/linear",
                GitLabApiStubSupport.json(IntegrationsCatalogFixtures.projectIntegrationsLinearPayload()));
        HTTP.verifyHeader(
                PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/linear", "Content-Type", "application/json");
    }

    @Test
    void linear_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/linear", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectIntegrationsApi, Object> request =
                api -> api.linear("group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsLinearPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/linear");
    }

    @Test
    void matrix_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/matrix",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(
                api -> api.matrix("group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsMatrixPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/matrix");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/matrix",
                GitLabApiStubSupport.json(IntegrationsCatalogFixtures.projectIntegrationsMatrixPayload()));
        HTTP.verifyHeader(
                PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/matrix", "Content-Type", "application/json");
    }

    @Test
    void matrix_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/matrix", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectIntegrationsApi, Object> request =
                api -> api.matrix("group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsMatrixPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/matrix");
    }

    @Test
    void mattermostSlashCommands_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/mattermost-slash-commands",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(api -> api.mattermostSlashCommands(
                "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsMattermostSlashCommandsPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/mattermost-slash-commands");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/mattermost-slash-commands",
                GitLabApiStubSupport.json(
                        IntegrationsCatalogFixtures.projectIntegrationsMattermostSlashCommandsPayload()));
        HTTP.verifyHeader(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/mattermost-slash-commands",
                "Content-Type",
                "application/json");
    }

    @Test
    void mattermostSlashCommands_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/mattermost-slash-commands",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectIntegrationsApi, Object> request = api -> api.mattermostSlashCommands(
                "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsMattermostSlashCommandsPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/mattermost-slash-commands");
    }

    @Test
    void packagist_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/packagist",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(api ->
                api.packagist("group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsPackagistPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/packagist");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/packagist",
                GitLabApiStubSupport.json(IntegrationsCatalogFixtures.projectIntegrationsPackagistPayload()));
        HTTP.verifyHeader(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/packagist",
                "Content-Type",
                "application/json");
    }

    @Test
    void packagist_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/packagist", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectIntegrationsApi, Object> request = api ->
                api.packagist("group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsPackagistPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/packagist");
    }

    @Test
    void phorge_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/phorge",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(
                api -> api.phorge("group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsPhorgePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/phorge");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/phorge",
                GitLabApiStubSupport.json(IntegrationsCatalogFixtures.projectIntegrationsPhorgePayload()));
        HTTP.verifyHeader(
                PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/phorge", "Content-Type", "application/json");
    }

    @Test
    void phorge_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/phorge", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectIntegrationsApi, Object> request =
                api -> api.phorge("group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsPhorgePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/phorge");
    }

    @Test
    void pipelinesEmail_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/pipelines-email",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(api -> api.pipelinesEmail(
                "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsPipelinesEmailPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/pipelines-email");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/pipelines-email",
                GitLabApiStubSupport.json(IntegrationsCatalogFixtures.projectIntegrationsPipelinesEmailPayload()));
        HTTP.verifyHeader(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/pipelines-email",
                "Content-Type",
                "application/json");
    }

    @Test
    void pipelinesEmail_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/pipelines-email",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectIntegrationsApi, Object> request = api -> api.pipelinesEmail(
                "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsPipelinesEmailPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/pipelines-email");
    }

    @Test
    void pivotaltracker_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/pivotaltracker",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(api -> api.pivotaltracker(
                "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsPivotaltrackerPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/pivotaltracker");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/pivotaltracker",
                GitLabApiStubSupport.json(IntegrationsCatalogFixtures.projectIntegrationsPivotaltrackerPayload()));
        HTTP.verifyHeader(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/pivotaltracker",
                "Content-Type",
                "application/json");
    }

    @Test
    void pivotaltracker_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/pivotaltracker",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectIntegrationsApi, Object> request = api -> api.pivotaltracker(
                "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsPivotaltrackerPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/pivotaltracker");
    }

    @Test
    void pumble_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/pumble",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(
                api -> api.pumble("group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsPumblePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/pumble");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/pumble",
                GitLabApiStubSupport.json(IntegrationsCatalogFixtures.projectIntegrationsPumblePayload()));
        HTTP.verifyHeader(
                PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/pumble", "Content-Type", "application/json");
    }

    @Test
    void pumble_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/pumble", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectIntegrationsApi, Object> request =
                api -> api.pumble("group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsPumblePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/pumble");
    }

    @Test
    void pushover_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/pushover",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(api ->
                api.pushover("group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsPushoverPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/pushover");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/pushover",
                GitLabApiStubSupport.json(IntegrationsCatalogFixtures.projectIntegrationsPushoverPayload()));
        HTTP.verifyHeader(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/pushover",
                "Content-Type",
                "application/json");
    }

    @Test
    void pushover_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/pushover", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectIntegrationsApi, Object> request = api ->
                api.pushover("group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsPushoverPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/pushover");
    }

    @Test
    void redmine_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/redmine",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(api ->
                api.redmine("group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsRedminePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/redmine");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/redmine",
                GitLabApiStubSupport.json(IntegrationsCatalogFixtures.projectIntegrationsRedminePayload()));
        HTTP.verifyHeader(
                PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/redmine", "Content-Type", "application/json");
    }

    @Test
    void redmine_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/redmine", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectIntegrationsApi, Object> request = api ->
                api.redmine("group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsRedminePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/redmine");
    }

    @Test
    void ewm_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/ewm",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result =
                call(api -> api.ewm("group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsEwmPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/ewm");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/ewm",
                GitLabApiStubSupport.json(IntegrationsCatalogFixtures.projectIntegrationsEwmPayload()));
        HTTP.verifyHeader(
                PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/ewm", "Content-Type", "application/json");
    }

    @Test
    void ewm_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/ewm", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectIntegrationsApi, Object> request =
                api -> api.ewm("group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsEwmPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/ewm");
    }

    @Test
    void youtrack_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/youtrack",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(api ->
                api.youtrack("group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsYoutrackPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/youtrack");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/youtrack",
                GitLabApiStubSupport.json(IntegrationsCatalogFixtures.projectIntegrationsYoutrackPayload()));
        HTTP.verifyHeader(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/youtrack",
                "Content-Type",
                "application/json");
    }

    @Test
    void youtrack_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/youtrack", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectIntegrationsApi, Object> request = api ->
                api.youtrack("group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsYoutrackPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/youtrack");
    }

    @Test
    void clickup_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/clickup",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(api ->
                api.clickup("group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsClickupPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/clickup");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/clickup",
                GitLabApiStubSupport.json(IntegrationsCatalogFixtures.projectIntegrationsClickupPayload()));
        HTTP.verifyHeader(
                PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/clickup", "Content-Type", "application/json");
    }

    @Test
    void clickup_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/clickup", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectIntegrationsApi, Object> request = api ->
                api.clickup("group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsClickupPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/clickup");
    }

    @Test
    void slack_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/slack",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(
                api -> api.slack("group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsSlackPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/slack");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/slack",
                GitLabApiStubSupport.json(IntegrationsCatalogFixtures.projectIntegrationsSlackPayload()));
        HTTP.verifyHeader(
                PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/slack", "Content-Type", "application/json");
    }

    @Test
    void slack_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/slack", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectIntegrationsApi, Object> request =
                api -> api.slack("group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsSlackPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/slack");
    }

    @Test
    void microsoftTeams_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/microsoft-teams",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(api -> api.microsoftTeams(
                "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsMicrosoftTeamsPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/microsoft-teams");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/microsoft-teams",
                GitLabApiStubSupport.json(IntegrationsCatalogFixtures.projectIntegrationsMicrosoftTeamsPayload()));
        HTTP.verifyHeader(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/microsoft-teams",
                "Content-Type",
                "application/json");
    }

    @Test
    void microsoftTeams_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/microsoft-teams",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectIntegrationsApi, Object> request = api -> api.microsoftTeams(
                "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsMicrosoftTeamsPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/microsoft-teams");
    }

    @Test
    void mattermost_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/mattermost",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(api -> api.mattermost(
                "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsMattermostPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/mattermost");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/mattermost",
                GitLabApiStubSupport.json(IntegrationsCatalogFixtures.projectIntegrationsMattermostPayload()));
        HTTP.verifyHeader(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/mattermost",
                "Content-Type",
                "application/json");
    }

    @Test
    void mattermost_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/mattermost", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectIntegrationsApi, Object> request = api ->
                api.mattermost("group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsMattermostPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/mattermost");
    }

    @Test
    void teamcity_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/teamcity",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(api ->
                api.teamcity("group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsTeamcityPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/teamcity");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/teamcity",
                GitLabApiStubSupport.json(IntegrationsCatalogFixtures.projectIntegrationsTeamcityPayload()));
        HTTP.verifyHeader(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/teamcity",
                "Content-Type",
                "application/json");
    }

    @Test
    void teamcity_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/teamcity", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectIntegrationsApi, Object> request = api ->
                api.teamcity("group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsTeamcityPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/teamcity");
    }

    @Test
    void telegram_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/telegram",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(api ->
                api.telegram("group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsTelegramPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/telegram");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/telegram",
                GitLabApiStubSupport.json(IntegrationsCatalogFixtures.projectIntegrationsTelegramPayload()));
        HTTP.verifyHeader(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/telegram",
                "Content-Type",
                "application/json");
    }

    @Test
    void telegram_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/telegram", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectIntegrationsApi, Object> request = api ->
                api.telegram("group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsTelegramPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/telegram");
    }

    @Test
    void unifyCircuit_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/unify-circuit",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(api -> api.unifyCircuit(
                "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsUnifyCircuitPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/unify-circuit");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/unify-circuit",
                GitLabApiStubSupport.json(IntegrationsCatalogFixtures.projectIntegrationsUnifyCircuitPayload()));
        HTTP.verifyHeader(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/unify-circuit",
                "Content-Type",
                "application/json");
    }

    @Test
    void unifyCircuit_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/unify-circuit",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectIntegrationsApi, Object> request = api -> api.unifyCircuit(
                "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsUnifyCircuitPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/unify-circuit");
    }

    @Test
    void webexTeams_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/webex-teams",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(api -> api.webexTeams(
                "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsWebexTeamsPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/webex-teams");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/webex-teams",
                GitLabApiStubSupport.json(IntegrationsCatalogFixtures.projectIntegrationsWebexTeamsPayload()));
        HTTP.verifyHeader(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/webex-teams",
                "Content-Type",
                "application/json");
    }

    @Test
    void webexTeams_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/webex-teams",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectIntegrationsApi, Object> request = api ->
                api.webexTeams("group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsWebexTeamsPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/webex-teams");
    }

    @Test
    void zentao_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/zentao",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(
                api -> api.zentao("group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsZentaoPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/zentao");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/zentao",
                GitLabApiStubSupport.json(IntegrationsCatalogFixtures.projectIntegrationsZentaoPayload()));
        HTTP.verifyHeader(
                PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/zentao", "Content-Type", "application/json");
    }

    @Test
    void zentao_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/zentao", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectIntegrationsApi, Object> request =
                api -> api.zentao("group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsZentaoPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/zentao");
    }

    @Test
    void squashTm_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/squash-tm",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(api ->
                api.squashTm("group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsSquashTmPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/squash-tm");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/squash-tm",
                GitLabApiStubSupport.json(IntegrationsCatalogFixtures.projectIntegrationsSquashTmPayload()));
        HTTP.verifyHeader(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/squash-tm",
                "Content-Type",
                "application/json");
    }

    @Test
    void squashTm_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/squash-tm", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectIntegrationsApi, Object> request = api ->
                api.squashTm("group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsSquashTmPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/squash-tm");
    }

    @Test
    void github_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/github",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(
                api -> api.github("group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsGithubPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/github");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/github",
                GitLabApiStubSupport.json(IntegrationsCatalogFixtures.projectIntegrationsGithubPayload()));
        HTTP.verifyHeader(
                PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/github", "Content-Type", "application/json");
    }

    @Test
    void github_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/github", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectIntegrationsApi, Object> request =
                api -> api.github("group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsGithubPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/github");
    }

    @Test
    void gitGuardian_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/git-guardian",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(api -> api.gitGuardian(
                "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsGitGuardianPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/git-guardian");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/git-guardian",
                GitLabApiStubSupport.json(IntegrationsCatalogFixtures.projectIntegrationsGitGuardianPayload()));
        HTTP.verifyHeader(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/git-guardian",
                "Content-Type",
                "application/json");
    }

    @Test
    void gitGuardian_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/git-guardian",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectIntegrationsApi, Object> request = api -> api.gitGuardian(
                "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsGitGuardianPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/git-guardian");
    }

    @Test
    void googleCloudPlatformArtifactRegistry_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/google-cloud-platform-artifact-registry",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(api -> api.googleCloudPlatformArtifactRegistry(
                "group/sub/project", IntegrationsCatalogFixtures.projectGoogleCloudArtifactRegistryPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(
                PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/google-cloud-platform-artifact-registry");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/google-cloud-platform-artifact-registry",
                GitLabApiStubSupport.json(IntegrationsCatalogFixtures.projectGoogleCloudArtifactRegistryPayload()));
        HTTP.verifyHeader(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/google-cloud-platform-artifact-registry",
                "Content-Type",
                "application/json");
    }

    @Test
    void googleCloudPlatformArtifactRegistry_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/google-cloud-platform-artifact-registry",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectIntegrationsApi, Object> request = api -> api.googleCloudPlatformArtifactRegistry(
                "group/sub/project", IntegrationsCatalogFixtures.projectGoogleCloudArtifactRegistryPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/google-cloud-platform-artifact-registry");
    }

    @Test
    void googleCloudPlatformWorkloadIdentityFederation_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/google-cloud-platform-workload-identity-federation",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(api -> api.googleCloudPlatformWorkloadIdentityFederation(
                "group/sub/project",
                IntegrationsCatalogFixtures.projectGoogleCloudWorkloadIdentityFederationPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/google-cloud-platform-workload-identity-federation");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/google-cloud-platform-workload-identity-federation",
                GitLabApiStubSupport.json(
                        IntegrationsCatalogFixtures.projectGoogleCloudWorkloadIdentityFederationPayload()));
        HTTP.verifyHeader(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/google-cloud-platform-workload-identity-federation",
                "Content-Type",
                "application/json");
    }

    @Test
    void googleCloudPlatformWorkloadIdentityFederation_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/google-cloud-platform-workload-identity-federation",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectIntegrationsApi, Object> request =
                api -> api.googleCloudPlatformWorkloadIdentityFederation(
                        "group/sub/project",
                        IntegrationsCatalogFixtures.projectGoogleCloudWorkloadIdentityFederationPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/google-cloud-platform-workload-identity-federation");
    }

    @Test
    void workday_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/workday",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(api ->
                api.workday("group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsWorkdayPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/workday");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/workday",
                GitLabApiStubSupport.json(IntegrationsCatalogFixtures.projectIntegrationsWorkdayPayload()));
        HTTP.verifyHeader(
                PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/workday", "Content-Type", "application/json");
    }

    @Test
    void workday_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/workday", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectIntegrationsApi, Object> request = api ->
                api.workday("group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsWorkdayPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/workday");
    }

    @Test
    void mockCi_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/mock-ci",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(
                api -> api.mockCi("group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsMockCiPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/mock-ci");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/mock-ci",
                GitLabApiStubSupport.json(IntegrationsCatalogFixtures.projectIntegrationsMockCiPayload()));
        HTTP.verifyHeader(
                PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/mock-ci", "Content-Type", "application/json");
    }

    @Test
    void mockCi_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/mock-ci", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectIntegrationsApi, Object> request =
                api -> api.mockCi("group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsMockCiPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/mock-ci");
    }

    @Test
    void mockMonitoring_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/mock-monitoring",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(api -> api.mockMonitoring(
                "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsMockMonitoringPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/mock-monitoring");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/mock-monitoring",
                GitLabApiStubSupport.json(IntegrationsCatalogFixtures.projectIntegrationsMockMonitoringPayload()));
        HTTP.verifyHeader(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/mock-monitoring",
                "Content-Type",
                "application/json");
    }

    @Test
    void mockMonitoring_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/mock-monitoring",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectIntegrationsApi, Object> request = api -> api.mockMonitoring(
                "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsMockMonitoringPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/mock-monitoring");
    }

    @Test
    void mockMonitoringWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/mock-monitoring",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(api -> api.mockMonitoring("group/sub/project"));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/mock-monitoring");
        HTTP.verifyAbsentBody(PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/mock-monitoring");
    }

    @Test
    void mockMonitoringWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/mock-monitoring",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectIntegrationsApi, Object> request = api -> api.mockMonitoring("group/sub/project");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/integrations/mock-monitoring");
    }

    @Test
    void get_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/apple-app-store",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabIntegration.class, "integration.json")));

        final Optional<GitLabIntegration> result =
                call(api -> api.get("group/sub/project", GitLabProjectIntegrationsGetSlug.APPLE_APP_STORE));

        assertThat(result).contains(CommonCatalogFixtures.integration());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/integrations/apple-app-store");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/integrations/apple-app-store");
    }

    @Test
    void get_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/apple-app-store",
                GitLabApiStubSupport.notFound());

        final Optional<GitLabIntegration> result =
                call(api -> api.get("group/sub/project", GitLabProjectIntegrationsGetSlug.APPLE_APP_STORE));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/integrations/apple-app-store");
    }

    @Test
    void delete_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/apple-app-store",
                GitLabApiStubSupport.noContent());

        run(api -> api.delete("group/sub/project", GitLabProjectIntegrationsDeleteSlug.APPLE_APP_STORE));

        HTTP.verifyRequested(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/integrations/apple-app-store");
        HTTP.verifyAbsentBody(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/integrations/apple-app-store");
    }

    @Test
    void delete_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/apple-app-store",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectIntegrationsApi> request =
                api -> api.delete("group/sub/project", GitLabProjectIntegrationsDeleteSlug.APPLE_APP_STORE);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/integrations/apple-app-store");
    }

    @Test
    void triggerMattermostSlashCommand_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/mattermost_slash_commands/trigger",
                GitLabApiStubSupport.noContent());

        run(api -> api.triggerMattermostSlashCommand(
                "group/sub/project",
                IntegrationsCatalogFixtures.projectIntegrationsTriggerMattermostSlashCommandPayload()));

        HTTP.verifyRequested(
                POST, "/api/v4/projects/group%2Fsub%2Fproject/integrations/mattermost_slash_commands/trigger");
        HTTP.verifyBody(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/mattermost_slash_commands/trigger",
                GitLabApiStubSupport.json(
                        IntegrationsCatalogFixtures.projectIntegrationsTriggerMattermostSlashCommandPayload()));
        HTTP.verifyHeader(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/mattermost_slash_commands/trigger",
                "Content-Type",
                "application/json");
    }

    @Test
    void triggerMattermostSlashCommand_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/integrations/mattermost_slash_commands/trigger",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectIntegrationsApi> request = api -> api.triggerMattermostSlashCommand(
                "group/sub/project",
                IntegrationsCatalogFixtures.projectIntegrationsTriggerMattermostSlashCommandPayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                POST, "/api/v4/projects/group%2Fsub%2Fproject/integrations/mattermost_slash_commands/trigger");
    }

    @Test
    void triggerSlack_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(POST, "/api/v4/slack/trigger", GitLabApiStubSupport.noContent());

        run(api -> api.triggerSlack(IntegrationsCatalogFixtures.projectIntegrationsTriggerSlackPayload()));

        HTTP.verifyRequested(POST, "/api/v4/slack/trigger");
        HTTP.verifyBody(
                POST,
                "/api/v4/slack/trigger",
                GitLabApiStubSupport.json(IntegrationsCatalogFixtures.projectIntegrationsTriggerSlackPayload()));
        HTTP.verifyHeader(POST, "/api/v4/slack/trigger", "Content-Type", "application/json");
    }

    @Test
    void triggerSlack_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/slack/trigger", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectIntegrationsApi> request =
                api -> api.triggerSlack(IntegrationsCatalogFixtures.projectIntegrationsTriggerSlackPayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/slack/trigger");
    }
}
