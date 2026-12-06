package io.github.piotr_janczukowicz.gitlab.api.groupintegrations;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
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

@IntegrationTest
class GitLabGroupIntegrationsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabGroupIntegrationsApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabGroupIntegrationsApi(GitLabCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitLabGroupIntegrationsApi> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            request.accept(new GitLabGroupIntegrationsApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void list_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/groups/group%2Fsub%2Fproject/integrations",
                GitLabApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json") + "]"));

        final List<GitLabIntegrationBasic> result = call(api -> api.list("group/sub/project"));

        assertThat(result).containsExactly(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(GET, "/api/v4/groups/group%2Fsub%2Fproject/integrations");
        HTTP.verifyAbsentBody(GET, "/api/v4/groups/group%2Fsub%2Fproject/integrations");
    }

    @Test
    void appleAppStore_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/integrations/apple-app-store",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(api -> api.appleAppStore(
                "group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsAppleAppStorePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/apple-app-store");
        HTTP.verifyBody(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/integrations/apple-app-store",
                GitLabApiStubSupport.json(GroupIntegrationsCatalogFixtures.groupIntegrationsAppleAppStorePayload()));
        HTTP.verifyHeader(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/integrations/apple-app-store",
                "Content-Type",
                "application/json");
    }

    @Test
    void appleAppStore_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/integrations/apple-app-store",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabGroupIntegrationsApi, Object> request = api -> api.appleAppStore(
                "group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsAppleAppStorePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/apple-app-store");
    }

    @Test
    void asana_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/integrations/asana",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(api ->
                api.asana("group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsAsanaPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/asana");
        HTTP.verifyBody(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/integrations/asana",
                GitLabApiStubSupport.json(GroupIntegrationsCatalogFixtures.groupIntegrationsAsanaPayload()));
        HTTP.verifyHeader(
                PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/asana", "Content-Type", "application/json");
    }

    @Test
    void asana_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/asana", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabGroupIntegrationsApi, Object> request =
                api -> api.asana("group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsAsanaPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/asana");
    }

    @Test
    void assembla_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/integrations/assembla",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(api ->
                api.assembla("group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsAssemblaPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/assembla");
        HTTP.verifyBody(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/integrations/assembla",
                GitLabApiStubSupport.json(GroupIntegrationsCatalogFixtures.groupIntegrationsAssemblaPayload()));
        HTTP.verifyHeader(
                PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/assembla", "Content-Type", "application/json");
    }

    @Test
    void assembla_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/assembla", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabGroupIntegrationsApi, Object> request = api ->
                api.assembla("group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsAssemblaPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/assembla");
    }

    @Test
    void bamboo_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/integrations/bamboo",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(api ->
                api.bamboo("group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsBambooPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/bamboo");
        HTTP.verifyBody(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/integrations/bamboo",
                GitLabApiStubSupport.json(GroupIntegrationsCatalogFixtures.groupIntegrationsBambooPayload()));
        HTTP.verifyHeader(
                PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/bamboo", "Content-Type", "application/json");
    }

    @Test
    void bamboo_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/bamboo", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabGroupIntegrationsApi, Object> request = api ->
                api.bamboo("group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsBambooPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/bamboo");
    }

    @Test
    void bugzilla_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/integrations/bugzilla",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(api ->
                api.bugzilla("group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsBugzillaPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/bugzilla");
        HTTP.verifyBody(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/integrations/bugzilla",
                GitLabApiStubSupport.json(GroupIntegrationsCatalogFixtures.groupIntegrationsBugzillaPayload()));
        HTTP.verifyHeader(
                PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/bugzilla", "Content-Type", "application/json");
    }

    @Test
    void bugzilla_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/bugzilla", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabGroupIntegrationsApi, Object> request = api ->
                api.bugzilla("group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsBugzillaPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/bugzilla");
    }

    @Test
    void buildkite_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/integrations/buildkite",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(api -> api.buildkite(
                "group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsBuildkitePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/buildkite");
        HTTP.verifyBody(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/integrations/buildkite",
                GitLabApiStubSupport.json(GroupIntegrationsCatalogFixtures.groupIntegrationsBuildkitePayload()));
        HTTP.verifyHeader(
                PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/buildkite", "Content-Type", "application/json");
    }

    @Test
    void buildkite_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/buildkite", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabGroupIntegrationsApi, Object> request = api -> api.buildkite(
                "group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsBuildkitePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/buildkite");
    }

    @Test
    void campfire_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/integrations/campfire",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(api ->
                api.campfire("group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsCampfirePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/campfire");
        HTTP.verifyBody(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/integrations/campfire",
                GitLabApiStubSupport.json(GroupIntegrationsCatalogFixtures.groupIntegrationsCampfirePayload()));
        HTTP.verifyHeader(
                PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/campfire", "Content-Type", "application/json");
    }

    @Test
    void campfire_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/campfire", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabGroupIntegrationsApi, Object> request = api ->
                api.campfire("group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsCampfirePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/campfire");
    }

    @Test
    void confluence_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/integrations/confluence",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(api -> api.confluence(
                "group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsConfluencePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/confluence");
        HTTP.verifyBody(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/integrations/confluence",
                GitLabApiStubSupport.json(GroupIntegrationsCatalogFixtures.groupIntegrationsConfluencePayload()));
        HTTP.verifyHeader(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/integrations/confluence",
                "Content-Type",
                "application/json");
    }

    @Test
    void confluence_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/confluence", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabGroupIntegrationsApi, Object> request = api -> api.confluence(
                "group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsConfluencePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/confluence");
    }

    @Test
    void customIssueTracker_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/integrations/custom-issue-tracker",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(api -> api.customIssueTracker(
                "group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsCustomIssueTrackerPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/custom-issue-tracker");
        HTTP.verifyBody(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/integrations/custom-issue-tracker",
                GitLabApiStubSupport.json(
                        GroupIntegrationsCatalogFixtures.groupIntegrationsCustomIssueTrackerPayload()));
        HTTP.verifyHeader(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/integrations/custom-issue-tracker",
                "Content-Type",
                "application/json");
    }

    @Test
    void customIssueTracker_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/integrations/custom-issue-tracker",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabGroupIntegrationsApi, Object> request = api -> api.customIssueTracker(
                "group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsCustomIssueTrackerPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/custom-issue-tracker");
    }

    @Test
    void datadog_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/integrations/datadog",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(api ->
                api.datadog("group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsDatadogPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/datadog");
        HTTP.verifyBody(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/integrations/datadog",
                GitLabApiStubSupport.json(GroupIntegrationsCatalogFixtures.groupIntegrationsDatadogPayload()));
        HTTP.verifyHeader(
                PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/datadog", "Content-Type", "application/json");
    }

    @Test
    void datadog_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/datadog", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabGroupIntegrationsApi, Object> request = api ->
                api.datadog("group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsDatadogPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/datadog");
    }

    @Test
    void diffblueCover_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/integrations/diffblue-cover",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(api -> api.diffblueCover(
                "group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsDiffblueCoverPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/diffblue-cover");
        HTTP.verifyBody(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/integrations/diffblue-cover",
                GitLabApiStubSupport.json(GroupIntegrationsCatalogFixtures.groupIntegrationsDiffblueCoverPayload()));
        HTTP.verifyHeader(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/integrations/diffblue-cover",
                "Content-Type",
                "application/json");
    }

    @Test
    void diffblueCover_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/integrations/diffblue-cover",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabGroupIntegrationsApi, Object> request = api -> api.diffblueCover(
                "group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsDiffblueCoverPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/diffblue-cover");
    }

    @Test
    void discord_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/integrations/discord",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(api ->
                api.discord("group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsDiscordPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/discord");
        HTTP.verifyBody(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/integrations/discord",
                GitLabApiStubSupport.json(GroupIntegrationsCatalogFixtures.groupIntegrationsDiscordPayload()));
        HTTP.verifyHeader(
                PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/discord", "Content-Type", "application/json");
    }

    @Test
    void discord_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/discord", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabGroupIntegrationsApi, Object> request = api ->
                api.discord("group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsDiscordPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/discord");
    }

    @Test
    void droneCi_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/integrations/drone-ci",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(api ->
                api.droneCi("group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsDroneCiPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/drone-ci");
        HTTP.verifyBody(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/integrations/drone-ci",
                GitLabApiStubSupport.json(GroupIntegrationsCatalogFixtures.groupIntegrationsDroneCiPayload()));
        HTTP.verifyHeader(
                PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/drone-ci", "Content-Type", "application/json");
    }

    @Test
    void droneCi_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/drone-ci", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabGroupIntegrationsApi, Object> request = api ->
                api.droneCi("group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsDroneCiPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/drone-ci");
    }

    @Test
    void emailsOnPush_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/integrations/emails-on-push",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(api -> api.emailsOnPush(
                "group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsEmailsOnPushPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/emails-on-push");
        HTTP.verifyBody(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/integrations/emails-on-push",
                GitLabApiStubSupport.json(GroupIntegrationsCatalogFixtures.groupIntegrationsEmailsOnPushPayload()));
        HTTP.verifyHeader(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/integrations/emails-on-push",
                "Content-Type",
                "application/json");
    }

    @Test
    void emailsOnPush_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/integrations/emails-on-push",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabGroupIntegrationsApi, Object> request = api -> api.emailsOnPush(
                "group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsEmailsOnPushPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/emails-on-push");
    }

    @Test
    void externalWiki_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/integrations/external-wiki",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(api -> api.externalWiki(
                "group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsExternalWikiPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/external-wiki");
        HTTP.verifyBody(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/integrations/external-wiki",
                GitLabApiStubSupport.json(GroupIntegrationsCatalogFixtures.groupIntegrationsExternalWikiPayload()));
        HTTP.verifyHeader(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/integrations/external-wiki",
                "Content-Type",
                "application/json");
    }

    @Test
    void externalWiki_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/integrations/external-wiki",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabGroupIntegrationsApi, Object> request = api -> api.externalWiki(
                "group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsExternalWikiPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/external-wiki");
    }

    @Test
    void gitlabSlackApplication_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/integrations/gitlab-slack-application",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(api -> api.gitlabSlackApplication(
                "group/sub/project",
                GroupIntegrationsCatalogFixtures.groupIntegrationsGitlabSlackApplicationPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/gitlab-slack-application");
        HTTP.verifyBody(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/integrations/gitlab-slack-application",
                GitLabApiStubSupport.json(
                        GroupIntegrationsCatalogFixtures.groupIntegrationsGitlabSlackApplicationPayload()));
        HTTP.verifyHeader(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/integrations/gitlab-slack-application",
                "Content-Type",
                "application/json");
    }

    @Test
    void gitlabSlackApplication_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/integrations/gitlab-slack-application",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabGroupIntegrationsApi, Object> request = api -> api.gitlabSlackApplication(
                "group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsGitlabSlackApplicationPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/gitlab-slack-application");
    }

    @Test
    void gitlabSlackApplicationWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/integrations/gitlab-slack-application",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(api -> api.gitlabSlackApplication("group/sub/project"));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/gitlab-slack-application");
        HTTP.verifyAbsentBody(PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/gitlab-slack-application");
    }

    @Test
    void gitlabSlackApplicationWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/integrations/gitlab-slack-application",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabGroupIntegrationsApi, Object> request =
                api -> api.gitlabSlackApplication("group/sub/project");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/gitlab-slack-application");
    }

    @Test
    void googlePlay_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/integrations/google-play",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(api -> api.googlePlay(
                "group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsGooglePlayPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/google-play");
        HTTP.verifyBody(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/integrations/google-play",
                GitLabApiStubSupport.json(GroupIntegrationsCatalogFixtures.groupIntegrationsGooglePlayPayload()));
        HTTP.verifyHeader(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/integrations/google-play",
                "Content-Type",
                "application/json");
    }

    @Test
    void googlePlay_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/google-play", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabGroupIntegrationsApi, Object> request = api -> api.googlePlay(
                "group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsGooglePlayPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/google-play");
    }

    @Test
    void hangoutsChat_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/integrations/hangouts-chat",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(api -> api.hangoutsChat(
                "group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsHangoutsChatPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/hangouts-chat");
        HTTP.verifyBody(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/integrations/hangouts-chat",
                GitLabApiStubSupport.json(GroupIntegrationsCatalogFixtures.groupIntegrationsHangoutsChatPayload()));
        HTTP.verifyHeader(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/integrations/hangouts-chat",
                "Content-Type",
                "application/json");
    }

    @Test
    void hangoutsChat_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/integrations/hangouts-chat",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabGroupIntegrationsApi, Object> request = api -> api.hangoutsChat(
                "group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsHangoutsChatPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/hangouts-chat");
    }

    @Test
    void harbor_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/integrations/harbor",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(api ->
                api.harbor("group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsHarborPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/harbor");
        HTTP.verifyBody(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/integrations/harbor",
                GitLabApiStubSupport.json(GroupIntegrationsCatalogFixtures.groupIntegrationsHarborPayload()));
        HTTP.verifyHeader(
                PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/harbor", "Content-Type", "application/json");
    }

    @Test
    void harbor_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/harbor", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabGroupIntegrationsApi, Object> request = api ->
                api.harbor("group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsHarborPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/harbor");
    }

    @Test
    void irker_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/integrations/irker",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(api ->
                api.irker("group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsIrkerPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/irker");
        HTTP.verifyBody(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/integrations/irker",
                GitLabApiStubSupport.json(GroupIntegrationsCatalogFixtures.groupIntegrationsIrkerPayload()));
        HTTP.verifyHeader(
                PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/irker", "Content-Type", "application/json");
    }

    @Test
    void irker_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/irker", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabGroupIntegrationsApi, Object> request =
                api -> api.irker("group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsIrkerPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/irker");
    }

    @Test
    void jenkins_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/integrations/jenkins",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(api ->
                api.jenkins("group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsJenkinsPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/jenkins");
        HTTP.verifyBody(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/integrations/jenkins",
                GitLabApiStubSupport.json(GroupIntegrationsCatalogFixtures.groupIntegrationsJenkinsPayload()));
        HTTP.verifyHeader(
                PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/jenkins", "Content-Type", "application/json");
    }

    @Test
    void jenkins_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/jenkins", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabGroupIntegrationsApi, Object> request = api ->
                api.jenkins("group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsJenkinsPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/jenkins");
    }

    @Test
    void jira_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/integrations/jira",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(
                api -> api.jira("group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsJiraPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/jira");
        HTTP.verifyBody(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/integrations/jira",
                GitLabApiStubSupport.json(GroupIntegrationsCatalogFixtures.groupIntegrationsJiraPayload()));
        HTTP.verifyHeader(
                PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/jira", "Content-Type", "application/json");
    }

    @Test
    void jira_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/jira", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabGroupIntegrationsApi, Object> request =
                api -> api.jira("group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsJiraPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/jira");
    }

    @Test
    void jiraCloudApp_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/integrations/jira-cloud-app",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(api -> api.jiraCloudApp(
                "group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsJiraCloudAppPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/jira-cloud-app");
        HTTP.verifyBody(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/integrations/jira-cloud-app",
                GitLabApiStubSupport.json(GroupIntegrationsCatalogFixtures.groupIntegrationsJiraCloudAppPayload()));
        HTTP.verifyHeader(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/integrations/jira-cloud-app",
                "Content-Type",
                "application/json");
    }

    @Test
    void jiraCloudApp_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/integrations/jira-cloud-app",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabGroupIntegrationsApi, Object> request = api -> api.jiraCloudApp(
                "group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsJiraCloudAppPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/jira-cloud-app");
    }

    @Test
    void jiraCloudAppWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/integrations/jira-cloud-app",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(api -> api.jiraCloudApp("group/sub/project"));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/jira-cloud-app");
        HTTP.verifyAbsentBody(PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/jira-cloud-app");
    }

    @Test
    void jiraCloudAppWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/integrations/jira-cloud-app",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabGroupIntegrationsApi, Object> request = api -> api.jiraCloudApp("group/sub/project");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/jira-cloud-app");
    }

    @Test
    void linear_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/integrations/linear",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(api ->
                api.linear("group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsLinearPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/linear");
        HTTP.verifyBody(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/integrations/linear",
                GitLabApiStubSupport.json(GroupIntegrationsCatalogFixtures.groupIntegrationsLinearPayload()));
        HTTP.verifyHeader(
                PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/linear", "Content-Type", "application/json");
    }

    @Test
    void linear_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/linear", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabGroupIntegrationsApi, Object> request = api ->
                api.linear("group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsLinearPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/linear");
    }

    @Test
    void matrix_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/integrations/matrix",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(api ->
                api.matrix("group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsMatrixPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/matrix");
        HTTP.verifyBody(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/integrations/matrix",
                GitLabApiStubSupport.json(GroupIntegrationsCatalogFixtures.groupIntegrationsMatrixPayload()));
        HTTP.verifyHeader(
                PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/matrix", "Content-Type", "application/json");
    }

    @Test
    void matrix_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/matrix", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabGroupIntegrationsApi, Object> request = api ->
                api.matrix("group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsMatrixPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/matrix");
    }

    @Test
    void mattermostSlashCommands_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/integrations/mattermost-slash-commands",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(api -> api.mattermostSlashCommands(
                "group/sub/project",
                GroupIntegrationsCatalogFixtures.groupIntegrationsMattermostSlashCommandsPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/mattermost-slash-commands");
        HTTP.verifyBody(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/integrations/mattermost-slash-commands",
                GitLabApiStubSupport.json(
                        GroupIntegrationsCatalogFixtures.groupIntegrationsMattermostSlashCommandsPayload()));
        HTTP.verifyHeader(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/integrations/mattermost-slash-commands",
                "Content-Type",
                "application/json");
    }

    @Test
    void mattermostSlashCommands_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/integrations/mattermost-slash-commands",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabGroupIntegrationsApi, Object> request = api -> api.mattermostSlashCommands(
                "group/sub/project",
                GroupIntegrationsCatalogFixtures.groupIntegrationsMattermostSlashCommandsPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/mattermost-slash-commands");
    }

    @Test
    void packagist_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/integrations/packagist",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(api -> api.packagist(
                "group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsPackagistPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/packagist");
        HTTP.verifyBody(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/integrations/packagist",
                GitLabApiStubSupport.json(GroupIntegrationsCatalogFixtures.groupIntegrationsPackagistPayload()));
        HTTP.verifyHeader(
                PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/packagist", "Content-Type", "application/json");
    }

    @Test
    void packagist_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/packagist", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabGroupIntegrationsApi, Object> request = api -> api.packagist(
                "group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsPackagistPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/packagist");
    }

    @Test
    void phorge_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/integrations/phorge",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(api ->
                api.phorge("group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsPhorgePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/phorge");
        HTTP.verifyBody(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/integrations/phorge",
                GitLabApiStubSupport.json(GroupIntegrationsCatalogFixtures.groupIntegrationsPhorgePayload()));
        HTTP.verifyHeader(
                PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/phorge", "Content-Type", "application/json");
    }

    @Test
    void phorge_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/phorge", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabGroupIntegrationsApi, Object> request = api ->
                api.phorge("group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsPhorgePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/phorge");
    }

    @Test
    void pipelinesEmail_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/integrations/pipelines-email",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(api -> api.pipelinesEmail(
                "group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsPipelinesEmailPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/pipelines-email");
        HTTP.verifyBody(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/integrations/pipelines-email",
                GitLabApiStubSupport.json(GroupIntegrationsCatalogFixtures.groupIntegrationsPipelinesEmailPayload()));
        HTTP.verifyHeader(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/integrations/pipelines-email",
                "Content-Type",
                "application/json");
    }

    @Test
    void pipelinesEmail_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/integrations/pipelines-email",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabGroupIntegrationsApi, Object> request = api -> api.pipelinesEmail(
                "group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsPipelinesEmailPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/pipelines-email");
    }

    @Test
    void pivotaltracker_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/integrations/pivotaltracker",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(api -> api.pivotaltracker(
                "group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsPivotaltrackerPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/pivotaltracker");
        HTTP.verifyBody(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/integrations/pivotaltracker",
                GitLabApiStubSupport.json(GroupIntegrationsCatalogFixtures.groupIntegrationsPivotaltrackerPayload()));
        HTTP.verifyHeader(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/integrations/pivotaltracker",
                "Content-Type",
                "application/json");
    }

    @Test
    void pivotaltracker_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/integrations/pivotaltracker",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabGroupIntegrationsApi, Object> request = api -> api.pivotaltracker(
                "group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsPivotaltrackerPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/pivotaltracker");
    }

    @Test
    void pumble_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/integrations/pumble",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(api ->
                api.pumble("group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsPumblePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/pumble");
        HTTP.verifyBody(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/integrations/pumble",
                GitLabApiStubSupport.json(GroupIntegrationsCatalogFixtures.groupIntegrationsPumblePayload()));
        HTTP.verifyHeader(
                PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/pumble", "Content-Type", "application/json");
    }

    @Test
    void pumble_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/pumble", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabGroupIntegrationsApi, Object> request = api ->
                api.pumble("group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsPumblePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/pumble");
    }

    @Test
    void pushover_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/integrations/pushover",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(api ->
                api.pushover("group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsPushoverPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/pushover");
        HTTP.verifyBody(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/integrations/pushover",
                GitLabApiStubSupport.json(GroupIntegrationsCatalogFixtures.groupIntegrationsPushoverPayload()));
        HTTP.verifyHeader(
                PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/pushover", "Content-Type", "application/json");
    }

    @Test
    void pushover_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/pushover", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabGroupIntegrationsApi, Object> request = api ->
                api.pushover("group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsPushoverPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/pushover");
    }

    @Test
    void redmine_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/integrations/redmine",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(api ->
                api.redmine("group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsRedminePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/redmine");
        HTTP.verifyBody(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/integrations/redmine",
                GitLabApiStubSupport.json(GroupIntegrationsCatalogFixtures.groupIntegrationsRedminePayload()));
        HTTP.verifyHeader(
                PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/redmine", "Content-Type", "application/json");
    }

    @Test
    void redmine_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/redmine", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabGroupIntegrationsApi, Object> request = api ->
                api.redmine("group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsRedminePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/redmine");
    }

    @Test
    void ewm_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/integrations/ewm",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(
                api -> api.ewm("group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsEwmPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/ewm");
        HTTP.verifyBody(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/integrations/ewm",
                GitLabApiStubSupport.json(GroupIntegrationsCatalogFixtures.groupIntegrationsEwmPayload()));
        HTTP.verifyHeader(
                PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/ewm", "Content-Type", "application/json");
    }

    @Test
    void ewm_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/ewm", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabGroupIntegrationsApi, Object> request =
                api -> api.ewm("group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsEwmPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/ewm");
    }

    @Test
    void youtrack_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/integrations/youtrack",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(api ->
                api.youtrack("group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsYoutrackPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/youtrack");
        HTTP.verifyBody(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/integrations/youtrack",
                GitLabApiStubSupport.json(GroupIntegrationsCatalogFixtures.groupIntegrationsYoutrackPayload()));
        HTTP.verifyHeader(
                PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/youtrack", "Content-Type", "application/json");
    }

    @Test
    void youtrack_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/youtrack", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabGroupIntegrationsApi, Object> request = api ->
                api.youtrack("group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsYoutrackPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/youtrack");
    }

    @Test
    void clickup_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/integrations/clickup",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(api ->
                api.clickup("group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsClickupPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/clickup");
        HTTP.verifyBody(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/integrations/clickup",
                GitLabApiStubSupport.json(GroupIntegrationsCatalogFixtures.groupIntegrationsClickupPayload()));
        HTTP.verifyHeader(
                PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/clickup", "Content-Type", "application/json");
    }

    @Test
    void clickup_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/clickup", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabGroupIntegrationsApi, Object> request = api ->
                api.clickup("group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsClickupPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/clickup");
    }

    @Test
    void slack_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/integrations/slack",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(api ->
                api.slack("group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsSlackPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/slack");
        HTTP.verifyBody(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/integrations/slack",
                GitLabApiStubSupport.json(GroupIntegrationsCatalogFixtures.groupIntegrationsSlackPayload()));
        HTTP.verifyHeader(
                PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/slack", "Content-Type", "application/json");
    }

    @Test
    void slack_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/slack", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabGroupIntegrationsApi, Object> request =
                api -> api.slack("group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsSlackPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/slack");
    }

    @Test
    void microsoftTeams_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/integrations/microsoft-teams",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(api -> api.microsoftTeams(
                "group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsMicrosoftTeamsPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/microsoft-teams");
        HTTP.verifyBody(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/integrations/microsoft-teams",
                GitLabApiStubSupport.json(GroupIntegrationsCatalogFixtures.groupIntegrationsMicrosoftTeamsPayload()));
        HTTP.verifyHeader(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/integrations/microsoft-teams",
                "Content-Type",
                "application/json");
    }

    @Test
    void microsoftTeams_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/integrations/microsoft-teams",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabGroupIntegrationsApi, Object> request = api -> api.microsoftTeams(
                "group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsMicrosoftTeamsPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/microsoft-teams");
    }

    @Test
    void mattermost_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/integrations/mattermost",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(api -> api.mattermost(
                "group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsMattermostPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/mattermost");
        HTTP.verifyBody(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/integrations/mattermost",
                GitLabApiStubSupport.json(GroupIntegrationsCatalogFixtures.groupIntegrationsMattermostPayload()));
        HTTP.verifyHeader(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/integrations/mattermost",
                "Content-Type",
                "application/json");
    }

    @Test
    void mattermost_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/mattermost", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabGroupIntegrationsApi, Object> request = api -> api.mattermost(
                "group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsMattermostPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/mattermost");
    }

    @Test
    void teamcity_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/integrations/teamcity",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(api ->
                api.teamcity("group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsTeamcityPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/teamcity");
        HTTP.verifyBody(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/integrations/teamcity",
                GitLabApiStubSupport.json(GroupIntegrationsCatalogFixtures.groupIntegrationsTeamcityPayload()));
        HTTP.verifyHeader(
                PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/teamcity", "Content-Type", "application/json");
    }

    @Test
    void teamcity_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/teamcity", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabGroupIntegrationsApi, Object> request = api ->
                api.teamcity("group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsTeamcityPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/teamcity");
    }

    @Test
    void telegram_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/integrations/telegram",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(api ->
                api.telegram("group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsTelegramPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/telegram");
        HTTP.verifyBody(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/integrations/telegram",
                GitLabApiStubSupport.json(GroupIntegrationsCatalogFixtures.groupIntegrationsTelegramPayload()));
        HTTP.verifyHeader(
                PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/telegram", "Content-Type", "application/json");
    }

    @Test
    void telegram_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/telegram", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabGroupIntegrationsApi, Object> request = api ->
                api.telegram("group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsTelegramPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/telegram");
    }

    @Test
    void unifyCircuit_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/integrations/unify-circuit",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(api -> api.unifyCircuit(
                "group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsUnifyCircuitPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/unify-circuit");
        HTTP.verifyBody(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/integrations/unify-circuit",
                GitLabApiStubSupport.json(GroupIntegrationsCatalogFixtures.groupIntegrationsUnifyCircuitPayload()));
        HTTP.verifyHeader(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/integrations/unify-circuit",
                "Content-Type",
                "application/json");
    }

    @Test
    void unifyCircuit_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/integrations/unify-circuit",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabGroupIntegrationsApi, Object> request = api -> api.unifyCircuit(
                "group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsUnifyCircuitPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/unify-circuit");
    }

    @Test
    void webexTeams_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/integrations/webex-teams",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(api -> api.webexTeams(
                "group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsWebexTeamsPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/webex-teams");
        HTTP.verifyBody(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/integrations/webex-teams",
                GitLabApiStubSupport.json(GroupIntegrationsCatalogFixtures.groupIntegrationsWebexTeamsPayload()));
        HTTP.verifyHeader(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/integrations/webex-teams",
                "Content-Type",
                "application/json");
    }

    @Test
    void webexTeams_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/webex-teams", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabGroupIntegrationsApi, Object> request = api -> api.webexTeams(
                "group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsWebexTeamsPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/webex-teams");
    }

    @Test
    void zentao_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/integrations/zentao",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(api ->
                api.zentao("group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsZentaoPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/zentao");
        HTTP.verifyBody(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/integrations/zentao",
                GitLabApiStubSupport.json(GroupIntegrationsCatalogFixtures.groupIntegrationsZentaoPayload()));
        HTTP.verifyHeader(
                PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/zentao", "Content-Type", "application/json");
    }

    @Test
    void zentao_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/zentao", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabGroupIntegrationsApi, Object> request = api ->
                api.zentao("group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsZentaoPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/zentao");
    }

    @Test
    void squashTm_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/integrations/squash-tm",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(api ->
                api.squashTm("group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsSquashTmPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/squash-tm");
        HTTP.verifyBody(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/integrations/squash-tm",
                GitLabApiStubSupport.json(GroupIntegrationsCatalogFixtures.groupIntegrationsSquashTmPayload()));
        HTTP.verifyHeader(
                PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/squash-tm", "Content-Type", "application/json");
    }

    @Test
    void squashTm_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/squash-tm", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabGroupIntegrationsApi, Object> request = api ->
                api.squashTm("group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsSquashTmPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/squash-tm");
    }

    @Test
    void github_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/integrations/github",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(api ->
                api.github("group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsGithubPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/github");
        HTTP.verifyBody(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/integrations/github",
                GitLabApiStubSupport.json(GroupIntegrationsCatalogFixtures.groupIntegrationsGithubPayload()));
        HTTP.verifyHeader(
                PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/github", "Content-Type", "application/json");
    }

    @Test
    void github_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/github", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabGroupIntegrationsApi, Object> request = api ->
                api.github("group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsGithubPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/github");
    }

    @Test
    void gitGuardian_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/integrations/git-guardian",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(api -> api.gitGuardian(
                "group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsGitGuardianPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/git-guardian");
        HTTP.verifyBody(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/integrations/git-guardian",
                GitLabApiStubSupport.json(GroupIntegrationsCatalogFixtures.groupIntegrationsGitGuardianPayload()));
        HTTP.verifyHeader(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/integrations/git-guardian",
                "Content-Type",
                "application/json");
    }

    @Test
    void gitGuardian_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/git-guardian", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabGroupIntegrationsApi, Object> request = api -> api.gitGuardian(
                "group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsGitGuardianPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/git-guardian");
    }

    @Test
    void googleCloudPlatformArtifactRegistry_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/integrations/google-cloud-platform-artifact-registry",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(api -> api.googleCloudPlatformArtifactRegistry(
                "group/sub/project", GroupIntegrationsCatalogFixtures.groupGoogleCloudArtifactRegistryPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(
                PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/google-cloud-platform-artifact-registry");
        HTTP.verifyBody(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/integrations/google-cloud-platform-artifact-registry",
                GitLabApiStubSupport.json(GroupIntegrationsCatalogFixtures.groupGoogleCloudArtifactRegistryPayload()));
        HTTP.verifyHeader(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/integrations/google-cloud-platform-artifact-registry",
                "Content-Type",
                "application/json");
    }

    @Test
    void googleCloudPlatformArtifactRegistry_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/integrations/google-cloud-platform-artifact-registry",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabGroupIntegrationsApi, Object> request = api -> api.googleCloudPlatformArtifactRegistry(
                "group/sub/project", GroupIntegrationsCatalogFixtures.groupGoogleCloudArtifactRegistryPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/google-cloud-platform-artifact-registry");
    }

    @Test
    void googleCloudPlatformWorkloadIdentityFederation_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/integrations/google-cloud-platform-workload-identity-federation",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(api -> api.googleCloudPlatformWorkloadIdentityFederation(
                "group/sub/project",
                GroupIntegrationsCatalogFixtures.groupGoogleCloudWorkloadIdentityFederationPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/integrations/google-cloud-platform-workload-identity-federation");
        HTTP.verifyBody(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/integrations/google-cloud-platform-workload-identity-federation",
                GitLabApiStubSupport.json(
                        GroupIntegrationsCatalogFixtures.groupGoogleCloudWorkloadIdentityFederationPayload()));
        HTTP.verifyHeader(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/integrations/google-cloud-platform-workload-identity-federation",
                "Content-Type",
                "application/json");
    }

    @Test
    void googleCloudPlatformWorkloadIdentityFederation_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/integrations/google-cloud-platform-workload-identity-federation",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabGroupIntegrationsApi, Object> request =
                api -> api.googleCloudPlatformWorkloadIdentityFederation(
                        "group/sub/project",
                        GroupIntegrationsCatalogFixtures.groupGoogleCloudWorkloadIdentityFederationPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/integrations/google-cloud-platform-workload-identity-federation");
    }

    @Test
    void workday_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/integrations/workday",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(api ->
                api.workday("group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsWorkdayPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/workday");
        HTTP.verifyBody(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/integrations/workday",
                GitLabApiStubSupport.json(GroupIntegrationsCatalogFixtures.groupIntegrationsWorkdayPayload()));
        HTTP.verifyHeader(
                PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/workday", "Content-Type", "application/json");
    }

    @Test
    void workday_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/workday", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabGroupIntegrationsApi, Object> request = api ->
                api.workday("group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsWorkdayPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/workday");
    }

    @Test
    void mockCi_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/integrations/mock-ci",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(api ->
                api.mockCi("group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsMockCiPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/mock-ci");
        HTTP.verifyBody(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/integrations/mock-ci",
                GitLabApiStubSupport.json(GroupIntegrationsCatalogFixtures.groupIntegrationsMockCiPayload()));
        HTTP.verifyHeader(
                PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/mock-ci", "Content-Type", "application/json");
    }

    @Test
    void mockCi_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/mock-ci", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabGroupIntegrationsApi, Object> request = api ->
                api.mockCi("group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsMockCiPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/mock-ci");
    }

    @Test
    void mockMonitoring_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/integrations/mock-monitoring",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(api -> api.mockMonitoring(
                "group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsMockMonitoringPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/mock-monitoring");
        HTTP.verifyBody(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/integrations/mock-monitoring",
                GitLabApiStubSupport.json(GroupIntegrationsCatalogFixtures.groupIntegrationsMockMonitoringPayload()));
        HTTP.verifyHeader(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/integrations/mock-monitoring",
                "Content-Type",
                "application/json");
    }

    @Test
    void mockMonitoring_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/integrations/mock-monitoring",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabGroupIntegrationsApi, Object> request = api -> api.mockMonitoring(
                "group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsMockMonitoringPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/mock-monitoring");
    }

    @Test
    void mockMonitoringWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/integrations/mock-monitoring",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = call(api -> api.mockMonitoring("group/sub/project"));

        assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
        HTTP.verifyRequested(PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/mock-monitoring");
        HTTP.verifyAbsentBody(PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/mock-monitoring");
    }

    @Test
    void mockMonitoringWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/integrations/mock-monitoring",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabGroupIntegrationsApi, Object> request = api -> api.mockMonitoring("group/sub/project");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/groups/group%2Fsub%2Fproject/integrations/mock-monitoring");
    }

    @Test
    void get_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/groups/group%2Fsub%2Fproject/integrations/apple-app-store",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabIntegration.class, "integration.json")));

        final Optional<GitLabIntegration> result =
                call(api -> api.get("group/sub/project", GitLabGroupIntegrationsGetSlug.APPLE_APP_STORE));

        assertThat(result).contains(CommonCatalogFixtures.integration());
        HTTP.verifyRequested(GET, "/api/v4/groups/group%2Fsub%2Fproject/integrations/apple-app-store");
        HTTP.verifyAbsentBody(GET, "/api/v4/groups/group%2Fsub%2Fproject/integrations/apple-app-store");
    }

    @Test
    void get_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/groups/group%2Fsub%2Fproject/integrations/apple-app-store",
                GitLabApiStubSupport.notFound());

        final Optional<GitLabIntegration> result =
                call(api -> api.get("group/sub/project", GitLabGroupIntegrationsGetSlug.APPLE_APP_STORE));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/api/v4/groups/group%2Fsub%2Fproject/integrations/apple-app-store");
    }

    @Test
    void delete_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/api/v4/groups/group%2Fsub%2Fproject/integrations/apple-app-store",
                GitLabApiStubSupport.noContent());

        run(api -> api.delete("group/sub/project", GitLabGroupIntegrationsDeleteSlug.APPLE_APP_STORE));

        HTTP.verifyRequested(DELETE, "/api/v4/groups/group%2Fsub%2Fproject/integrations/apple-app-store");
        HTTP.verifyAbsentBody(DELETE, "/api/v4/groups/group%2Fsub%2Fproject/integrations/apple-app-store");
    }

    @Test
    void delete_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/api/v4/groups/group%2Fsub%2Fproject/integrations/apple-app-store",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabGroupIntegrationsApi> request =
                api -> api.delete("group/sub/project", GitLabGroupIntegrationsDeleteSlug.APPLE_APP_STORE);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/api/v4/groups/group%2Fsub%2Fproject/integrations/apple-app-store");
    }
}
