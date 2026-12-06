package io.github.piotr_janczukowicz.gitlab.api.integrations;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.gitlab.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabIntegration;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabIntegrationBasic;
import io.github.piotr_janczukowicz.gitlab.client.GitLabTier;
import io.github.piotr_janczukowicz.gitlab.client.exception.GitLabNotFoundException;
import io.github.piotr_janczukowicz.gitlab.client.exception.GitLabTierException;
import io.github.piotr_janczukowicz.gitlab.test.GitLabApiTestClients;
import io.github.piotr_janczukowicz.http.HttpRequest;
import io.github.piotr_janczukowicz.http.transport.HttpTransport;
import io.github.piotr_janczukowicz.test.http.HttpTransportMocks;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

@UnitTest
class GitLabProjectIntegrationsApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitLabProjectIntegrationsApi api() {
        return new GitLabProjectIntegrationsApi(GitLabApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitLabProjectIntegrationsApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void createSlackOption_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().createSlackOption();

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request)).isEqualTo("POST /api/v4/integrations/slack/options");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void createSlackOption_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createSlackOption());

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void createSlackInteraction_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().createSlackInteraction();

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("POST /api/v4/integrations/slack/interactions");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void createSlackInteraction_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createSlackInteraction());

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void createSlackEvent_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().createSlackEvent(IntegrationsCatalogFixtures.projectIntegrationsCreateSlackEventPayload());

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request)).isEqualTo("POST /api/v4/integrations/slack/events");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"token\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createSlackEvent_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().createSlackEvent(IntegrationsCatalogFixtures.projectIntegrationsCreateSlackEventPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void createSlackEvent_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createSlackEvent(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createSlackEventWithoutBody_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().createSlackEvent();

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request)).isEqualTo("POST /api/v4/integrations/slack/events");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void createSlackEventWithoutBody_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createSlackEvent());

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void listServices_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, "[" + FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json") + "]"));

        final List<GitLabIntegrationBasic> result = api().listServices("group/sub/project");
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).containsExactly(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/services");
        });
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listServices_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listServices(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void appleAppStoreService_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = api().appleAppStoreService(
                        "group/sub/project",
                        IntegrationsCatalogFixtures.projectIntegrationsAppleAppStoreServicePayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/projects/group%2Fsub%2Fproject/services/apple-app-store");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"app_store_issuer_id\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void appleAppStoreService_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().appleAppStoreService(
                        "group/sub/project",
                        IntegrationsCatalogFixtures.projectIntegrationsAppleAppStoreServicePayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void appleAppStoreService_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.appleAppStoreService("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void appleAppStoreService_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectIntegrationsApi api = api();
        final GitLabProjectIntegrationsAppleAppStoreServicePayload payload =
                IntegrationsCatalogFixtures.projectIntegrationsAppleAppStoreServicePayload();

        final Throwable thrown = catchThrowable(() -> api.appleAppStoreService(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void asanaService_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = api().asanaService(
                        "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsAsanaServicePayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/projects/group%2Fsub%2Fproject/services/asana");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"api_key\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void asanaService_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().asanaService(
                        "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsAsanaServicePayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void asanaService_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.asanaService("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void asanaService_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectIntegrationsApi api = api();
        final GitLabProjectIntegrationsAsanaServicePayload payload =
                IntegrationsCatalogFixtures.projectIntegrationsAsanaServicePayload();

        final Throwable thrown = catchThrowable(() -> api.asanaService(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void assemblaService_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = api().assemblaService(
                        "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsAssemblaServicePayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/projects/group%2Fsub%2Fproject/services/assembla");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"token\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void assemblaService_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().assemblaService(
                        "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsAssemblaServicePayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void assemblaService_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.assemblaService("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void assemblaService_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectIntegrationsApi api = api();
        final GitLabProjectIntegrationsAssemblaServicePayload payload =
                IntegrationsCatalogFixtures.projectIntegrationsAssemblaServicePayload();

        final Throwable thrown = catchThrowable(() -> api.assemblaService(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void bambooService_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = api().bambooService(
                        "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsBambooServicePayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/projects/group%2Fsub%2Fproject/services/bamboo");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"enable_ssl_verification\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void bambooService_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().bambooService(
                        "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsBambooServicePayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void bambooService_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.bambooService("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void bambooService_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectIntegrationsApi api = api();
        final GitLabProjectIntegrationsBambooServicePayload payload =
                IntegrationsCatalogFixtures.projectIntegrationsBambooServicePayload();

        final Throwable thrown = catchThrowable(() -> api.bambooService(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void bugzillaService_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = api().bugzillaService(
                        "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsBugzillaServicePayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/projects/group%2Fsub%2Fproject/services/bugzilla");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"project_url\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void bugzillaService_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().bugzillaService(
                        "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsBugzillaServicePayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void bugzillaService_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.bugzillaService("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void bugzillaService_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectIntegrationsApi api = api();
        final GitLabProjectIntegrationsBugzillaServicePayload payload =
                IntegrationsCatalogFixtures.projectIntegrationsBugzillaServicePayload();

        final Throwable thrown = catchThrowable(() -> api.bugzillaService(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void buildkiteService_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = api().buildkiteService(
                        "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsBuildkiteServicePayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/projects/group%2Fsub%2Fproject/services/buildkite");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"project_url\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void buildkiteService_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().buildkiteService(
                        "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsBuildkiteServicePayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void buildkiteService_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.buildkiteService("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void buildkiteService_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectIntegrationsApi api = api();
        final GitLabProjectIntegrationsBuildkiteServicePayload payload =
                IntegrationsCatalogFixtures.projectIntegrationsBuildkiteServicePayload();

        final Throwable thrown = catchThrowable(() -> api.buildkiteService(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void campfireService_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = api().campfireService(
                        "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsCampfireServicePayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/projects/group%2Fsub%2Fproject/services/campfire");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"token\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void campfireService_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().campfireService(
                        "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsCampfireServicePayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void campfireService_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.campfireService("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void campfireService_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectIntegrationsApi api = api();
        final GitLabProjectIntegrationsCampfireServicePayload payload =
                IntegrationsCatalogFixtures.projectIntegrationsCampfireServicePayload();

        final Throwable thrown = catchThrowable(() -> api.campfireService(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void confluenceService_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = api().confluenceService(
                        "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsConfluenceServicePayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/projects/group%2Fsub%2Fproject/services/confluence");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"confluence_url\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void confluenceService_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().confluenceService(
                        "group/sub/project",
                        IntegrationsCatalogFixtures.projectIntegrationsConfluenceServicePayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void confluenceService_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.confluenceService("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void confluenceService_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectIntegrationsApi api = api();
        final GitLabProjectIntegrationsConfluenceServicePayload payload =
                IntegrationsCatalogFixtures.projectIntegrationsConfluenceServicePayload();

        final Throwable thrown = catchThrowable(() -> api.confluenceService(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void customIssueTrackerService_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = api().customIssueTrackerService(
                        "group/sub/project",
                        IntegrationsCatalogFixtures.projectIntegrationsCustomIssueTrackerServicePayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/projects/group%2Fsub%2Fproject/services/custom-issue-tracker");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"project_url\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void customIssueTrackerService_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().customIssueTrackerService(
                        "group/sub/project",
                        IntegrationsCatalogFixtures.projectIntegrationsCustomIssueTrackerServicePayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void customIssueTrackerService_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.customIssueTrackerService("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void customIssueTrackerService_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectIntegrationsApi api = api();
        final GitLabProjectIntegrationsCustomIssueTrackerServicePayload payload =
                IntegrationsCatalogFixtures.projectIntegrationsCustomIssueTrackerServicePayload();

        final Throwable thrown = catchThrowable(() -> api.customIssueTrackerService(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void datadogService_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = api().datadogService(
                        "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsDatadogServicePayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/projects/group%2Fsub%2Fproject/services/datadog");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"datadog_site\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void datadogService_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().datadogService(
                        "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsDatadogServicePayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void datadogService_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.datadogService("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void datadogService_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectIntegrationsApi api = api();
        final GitLabProjectIntegrationsDatadogServicePayload payload =
                IntegrationsCatalogFixtures.projectIntegrationsDatadogServicePayload();

        final Throwable thrown = catchThrowable(() -> api.datadogService(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void diffblueCoverService_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = api().diffblueCoverService(
                        "group/sub/project",
                        IntegrationsCatalogFixtures.projectIntegrationsDiffblueCoverServicePayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/projects/group%2Fsub%2Fproject/services/diffblue-cover");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"diffblue_license_key\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void diffblueCoverService_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().diffblueCoverService(
                        "group/sub/project",
                        IntegrationsCatalogFixtures.projectIntegrationsDiffblueCoverServicePayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void diffblueCoverService_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.diffblueCoverService("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void diffblueCoverService_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectIntegrationsApi api = api();
        final GitLabProjectIntegrationsDiffblueCoverServicePayload payload =
                IntegrationsCatalogFixtures.projectIntegrationsDiffblueCoverServicePayload();

        final Throwable thrown = catchThrowable(() -> api.diffblueCoverService(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void discordService_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = api().discordService(
                        "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsDiscordServicePayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/projects/group%2Fsub%2Fproject/services/discord");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"webhook\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void discordService_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().discordService(
                        "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsDiscordServicePayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void discordService_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.discordService("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void discordService_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectIntegrationsApi api = api();
        final GitLabProjectIntegrationsDiscordServicePayload payload =
                IntegrationsCatalogFixtures.projectIntegrationsDiscordServicePayload();

        final Throwable thrown = catchThrowable(() -> api.discordService(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void droneCiService_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = api().droneCiService(
                        "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsDroneCiServicePayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/projects/group%2Fsub%2Fproject/services/drone-ci");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"enable_ssl_verification\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void droneCiService_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().droneCiService(
                        "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsDroneCiServicePayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void droneCiService_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.droneCiService("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void droneCiService_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectIntegrationsApi api = api();
        final GitLabProjectIntegrationsDroneCiServicePayload payload =
                IntegrationsCatalogFixtures.projectIntegrationsDroneCiServicePayload();

        final Throwable thrown = catchThrowable(() -> api.droneCiService(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void emailsOnPushService_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = api().emailsOnPushService(
                        "group/sub/project",
                        IntegrationsCatalogFixtures.projectIntegrationsEmailsOnPushServicePayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/projects/group%2Fsub%2Fproject/services/emails-on-push");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"send_from_committer_email\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void emailsOnPushService_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().emailsOnPushService(
                        "group/sub/project",
                        IntegrationsCatalogFixtures.projectIntegrationsEmailsOnPushServicePayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void emailsOnPushService_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.emailsOnPushService("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void emailsOnPushService_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectIntegrationsApi api = api();
        final GitLabProjectIntegrationsEmailsOnPushServicePayload payload =
                IntegrationsCatalogFixtures.projectIntegrationsEmailsOnPushServicePayload();

        final Throwable thrown = catchThrowable(() -> api.emailsOnPushService(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void externalWikiService_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = api().externalWikiService(
                        "group/sub/project",
                        IntegrationsCatalogFixtures.projectIntegrationsExternalWikiServicePayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/projects/group%2Fsub%2Fproject/services/external-wiki");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"external_wiki_url\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void externalWikiService_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().externalWikiService(
                        "group/sub/project",
                        IntegrationsCatalogFixtures.projectIntegrationsExternalWikiServicePayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void externalWikiService_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.externalWikiService("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void externalWikiService_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectIntegrationsApi api = api();
        final GitLabProjectIntegrationsExternalWikiServicePayload payload =
                IntegrationsCatalogFixtures.projectIntegrationsExternalWikiServicePayload();

        final Throwable thrown = catchThrowable(() -> api.externalWikiService(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void gitlabSlackApplicationService_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = api().gitlabSlackApplicationService(
                        "group/sub/project",
                        IntegrationsCatalogFixtures.projectIntegrationsGitlabSlackApplicationServicePayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/projects/group%2Fsub%2Fproject/services/gitlab-slack-application");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"channel\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void gitlabSlackApplicationService_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().gitlabSlackApplicationService(
                        "group/sub/project",
                        IntegrationsCatalogFixtures.projectIntegrationsGitlabSlackApplicationServicePayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void gitlabSlackApplicationService_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.gitlabSlackApplicationService("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void gitlabSlackApplicationService_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectIntegrationsApi api = api();
        final GitLabProjectIntegrationsGitlabSlackApplicationServicePayload payload =
                IntegrationsCatalogFixtures.projectIntegrationsGitlabSlackApplicationServicePayload();

        final Throwable thrown = catchThrowable(() -> api.gitlabSlackApplicationService(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void gitlabSlackApplicationServiceWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = api().gitlabSlackApplicationService("group/sub/project");
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/projects/group%2Fsub%2Fproject/services/gitlab-slack-application");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void gitlabSlackApplicationServiceWithoutBody_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().gitlabSlackApplicationService("group/sub/project"));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void gitlabSlackApplicationServiceWithoutBody_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitLabProjectIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.gitlabSlackApplicationService(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void googlePlayService_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = api().googlePlayService(
                        "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsGooglePlayServicePayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/projects/group%2Fsub%2Fproject/services/google-play");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"package_name\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void googlePlayService_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().googlePlayService(
                        "group/sub/project",
                        IntegrationsCatalogFixtures.projectIntegrationsGooglePlayServicePayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void googlePlayService_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.googlePlayService("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void googlePlayService_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectIntegrationsApi api = api();
        final GitLabProjectIntegrationsGooglePlayServicePayload payload =
                IntegrationsCatalogFixtures.projectIntegrationsGooglePlayServicePayload();

        final Throwable thrown = catchThrowable(() -> api.googlePlayService(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void hangoutsChatService_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = api().hangoutsChatService(
                        "group/sub/project",
                        IntegrationsCatalogFixtures.projectIntegrationsHangoutsChatServicePayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/projects/group%2Fsub%2Fproject/services/hangouts-chat");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"webhook\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void hangoutsChatService_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().hangoutsChatService(
                        "group/sub/project",
                        IntegrationsCatalogFixtures.projectIntegrationsHangoutsChatServicePayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void hangoutsChatService_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.hangoutsChatService("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void hangoutsChatService_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectIntegrationsApi api = api();
        final GitLabProjectIntegrationsHangoutsChatServicePayload payload =
                IntegrationsCatalogFixtures.projectIntegrationsHangoutsChatServicePayload();

        final Throwable thrown = catchThrowable(() -> api.hangoutsChatService(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void harborService_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = api().harborService(
                        "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsHarborServicePayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/projects/group%2Fsub%2Fproject/services/harbor");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"url\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void harborService_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().harborService(
                        "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsHarborServicePayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void harborService_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.harborService("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void harborService_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectIntegrationsApi api = api();
        final GitLabProjectIntegrationsHarborServicePayload payload =
                IntegrationsCatalogFixtures.projectIntegrationsHarborServicePayload();

        final Throwable thrown = catchThrowable(() -> api.harborService(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void irkerService_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = api().irkerService(
                        "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsIrkerServicePayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/projects/group%2Fsub%2Fproject/services/irker");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"server_host\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void irkerService_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().irkerService(
                        "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsIrkerServicePayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void irkerService_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.irkerService("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void irkerService_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectIntegrationsApi api = api();
        final GitLabProjectIntegrationsIrkerServicePayload payload =
                IntegrationsCatalogFixtures.projectIntegrationsIrkerServicePayload();

        final Throwable thrown = catchThrowable(() -> api.irkerService(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void jenkinsService_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = api().jenkinsService(
                        "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsJenkinsServicePayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/projects/group%2Fsub%2Fproject/services/jenkins");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"enable_ssl_verification\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void jenkinsService_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().jenkinsService(
                        "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsJenkinsServicePayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void jenkinsService_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.jenkinsService("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void jenkinsService_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectIntegrationsApi api = api();
        final GitLabProjectIntegrationsJenkinsServicePayload payload =
                IntegrationsCatalogFixtures.projectIntegrationsJenkinsServicePayload();

        final Throwable thrown = catchThrowable(() -> api.jenkinsService(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void jiraService_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = api().jiraService(
                        "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsJiraServicePayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/projects/group%2Fsub%2Fproject/services/jira");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"url\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void jiraService_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().jiraService(
                        "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsJiraServicePayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void jiraService_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.jiraService("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void jiraService_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectIntegrationsApi api = api();
        final GitLabProjectIntegrationsJiraServicePayload payload =
                IntegrationsCatalogFixtures.projectIntegrationsJiraServicePayload();

        final Throwable thrown = catchThrowable(() -> api.jiraService(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void jiraCloudAppService_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = api().jiraCloudAppService(
                        "group/sub/project",
                        IntegrationsCatalogFixtures.projectIntegrationsJiraCloudAppServicePayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/projects/group%2Fsub%2Fproject/services/jira-cloud-app");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"jira_cloud_app_service_ids\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void jiraCloudAppService_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().jiraCloudAppService(
                        "group/sub/project",
                        IntegrationsCatalogFixtures.projectIntegrationsJiraCloudAppServicePayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void jiraCloudAppService_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.jiraCloudAppService("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void jiraCloudAppService_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectIntegrationsApi api = api();
        final GitLabProjectIntegrationsJiraCloudAppServicePayload payload =
                IntegrationsCatalogFixtures.projectIntegrationsJiraCloudAppServicePayload();

        final Throwable thrown = catchThrowable(() -> api.jiraCloudAppService(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void jiraCloudAppServiceWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = api().jiraCloudAppService("group/sub/project");
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/projects/group%2Fsub%2Fproject/services/jira-cloud-app");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void jiraCloudAppServiceWithoutBody_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().jiraCloudAppService("group/sub/project"));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void jiraCloudAppServiceWithoutBody_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.jiraCloudAppService(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void linearService_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = api().linearService(
                        "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsLinearServicePayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/projects/group%2Fsub%2Fproject/services/linear");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"workspace_url\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void linearService_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().linearService(
                        "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsLinearServicePayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void linearService_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.linearService("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void linearService_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectIntegrationsApi api = api();
        final GitLabProjectIntegrationsLinearServicePayload payload =
                IntegrationsCatalogFixtures.projectIntegrationsLinearServicePayload();

        final Throwable thrown = catchThrowable(() -> api.linearService(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void matrixService_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = api().matrixService(
                        "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsMatrixServicePayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/projects/group%2Fsub%2Fproject/services/matrix");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"hostname\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void matrixService_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().matrixService(
                        "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsMatrixServicePayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void matrixService_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.matrixService("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void matrixService_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectIntegrationsApi api = api();
        final GitLabProjectIntegrationsMatrixServicePayload payload =
                IntegrationsCatalogFixtures.projectIntegrationsMatrixServicePayload();

        final Throwable thrown = catchThrowable(() -> api.matrixService(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void mattermostSlashCommandsService_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = api().mattermostSlashCommandsService(
                        "group/sub/project",
                        IntegrationsCatalogFixtures.projectIntegrationsMattermostSlashCommandsServicePayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/projects/group%2Fsub%2Fproject/services/mattermost-slash-commands");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"token\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void mattermostSlashCommandsService_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().mattermostSlashCommandsService(
                        "group/sub/project",
                        IntegrationsCatalogFixtures.projectIntegrationsMattermostSlashCommandsServicePayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void mattermostSlashCommandsService_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.mattermostSlashCommandsService("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void mattermostSlashCommandsService_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectIntegrationsApi api = api();
        final GitLabProjectIntegrationsMattermostSlashCommandsServicePayload payload =
                IntegrationsCatalogFixtures.projectIntegrationsMattermostSlashCommandsServicePayload();

        final Throwable thrown = catchThrowable(() -> api.mattermostSlashCommandsService(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void packagistService_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = api().packagistService(
                        "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsPackagistServicePayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/projects/group%2Fsub%2Fproject/services/packagist");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"username\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void packagistService_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().packagistService(
                        "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsPackagistServicePayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void packagistService_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.packagistService("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void packagistService_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectIntegrationsApi api = api();
        final GitLabProjectIntegrationsPackagistServicePayload payload =
                IntegrationsCatalogFixtures.projectIntegrationsPackagistServicePayload();

        final Throwable thrown = catchThrowable(() -> api.packagistService(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void phorgeService_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = api().phorgeService(
                        "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsPhorgeServicePayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/projects/group%2Fsub%2Fproject/services/phorge");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"project_url\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void phorgeService_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().phorgeService(
                        "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsPhorgeServicePayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void phorgeService_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.phorgeService("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void phorgeService_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectIntegrationsApi api = api();
        final GitLabProjectIntegrationsPhorgeServicePayload payload =
                IntegrationsCatalogFixtures.projectIntegrationsPhorgeServicePayload();

        final Throwable thrown = catchThrowable(() -> api.phorgeService(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void pipelinesEmailService_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = api().pipelinesEmailService(
                        "group/sub/project",
                        IntegrationsCatalogFixtures.projectIntegrationsPipelinesEmailServicePayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/projects/group%2Fsub%2Fproject/services/pipelines-email");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"recipients\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void pipelinesEmailService_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().pipelinesEmailService(
                        "group/sub/project",
                        IntegrationsCatalogFixtures.projectIntegrationsPipelinesEmailServicePayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void pipelinesEmailService_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.pipelinesEmailService("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void pipelinesEmailService_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectIntegrationsApi api = api();
        final GitLabProjectIntegrationsPipelinesEmailServicePayload payload =
                IntegrationsCatalogFixtures.projectIntegrationsPipelinesEmailServicePayload();

        final Throwable thrown = catchThrowable(() -> api.pipelinesEmailService(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void pivotaltrackerService_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = api().pivotaltrackerService(
                        "group/sub/project",
                        IntegrationsCatalogFixtures.projectIntegrationsPivotaltrackerServicePayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/projects/group%2Fsub%2Fproject/services/pivotaltracker");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"token\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void pivotaltrackerService_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().pivotaltrackerService(
                        "group/sub/project",
                        IntegrationsCatalogFixtures.projectIntegrationsPivotaltrackerServicePayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void pivotaltrackerService_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.pivotaltrackerService("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void pivotaltrackerService_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectIntegrationsApi api = api();
        final GitLabProjectIntegrationsPivotaltrackerServicePayload payload =
                IntegrationsCatalogFixtures.projectIntegrationsPivotaltrackerServicePayload();

        final Throwable thrown = catchThrowable(() -> api.pivotaltrackerService(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void pumbleService_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = api().pumbleService(
                        "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsPumbleServicePayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/projects/group%2Fsub%2Fproject/services/pumble");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"webhook\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void pumbleService_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().pumbleService(
                        "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsPumbleServicePayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void pumbleService_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.pumbleService("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void pumbleService_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectIntegrationsApi api = api();
        final GitLabProjectIntegrationsPumbleServicePayload payload =
                IntegrationsCatalogFixtures.projectIntegrationsPumbleServicePayload();

        final Throwable thrown = catchThrowable(() -> api.pumbleService(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void pushoverService_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = api().pushoverService(
                        "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsPushoverServicePayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/projects/group%2Fsub%2Fproject/services/pushover");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"api_key\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void pushoverService_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().pushoverService(
                        "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsPushoverServicePayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void pushoverService_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.pushoverService("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void pushoverService_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectIntegrationsApi api = api();
        final GitLabProjectIntegrationsPushoverServicePayload payload =
                IntegrationsCatalogFixtures.projectIntegrationsPushoverServicePayload();

        final Throwable thrown = catchThrowable(() -> api.pushoverService(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void redmineService_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = api().redmineService(
                        "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsRedmineServicePayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/projects/group%2Fsub%2Fproject/services/redmine");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"project_url\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void redmineService_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().redmineService(
                        "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsRedmineServicePayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void redmineService_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.redmineService("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void redmineService_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectIntegrationsApi api = api();
        final GitLabProjectIntegrationsRedmineServicePayload payload =
                IntegrationsCatalogFixtures.projectIntegrationsRedmineServicePayload();

        final Throwable thrown = catchThrowable(() -> api.redmineService(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void ewmService_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = api().ewmService(
                        "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsEwmServicePayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/projects/group%2Fsub%2Fproject/services/ewm");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"project_url\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void ewmService_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().ewmService(
                        "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsEwmServicePayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void ewmService_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.ewmService("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void ewmService_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectIntegrationsApi api = api();
        final GitLabProjectIntegrationsEwmServicePayload payload =
                IntegrationsCatalogFixtures.projectIntegrationsEwmServicePayload();

        final Throwable thrown = catchThrowable(() -> api.ewmService(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void youtrackService_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = api().youtrackService(
                        "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsYoutrackServicePayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/projects/group%2Fsub%2Fproject/services/youtrack");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"project_url\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void youtrackService_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().youtrackService(
                        "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsYoutrackServicePayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void youtrackService_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.youtrackService("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void youtrackService_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectIntegrationsApi api = api();
        final GitLabProjectIntegrationsYoutrackServicePayload payload =
                IntegrationsCatalogFixtures.projectIntegrationsYoutrackServicePayload();

        final Throwable thrown = catchThrowable(() -> api.youtrackService(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void clickupService_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = api().clickupService(
                        "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsClickupServicePayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/projects/group%2Fsub%2Fproject/services/clickup");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"project_url\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void clickupService_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().clickupService(
                        "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsClickupServicePayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void clickupService_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.clickupService("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void clickupService_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectIntegrationsApi api = api();
        final GitLabProjectIntegrationsClickupServicePayload payload =
                IntegrationsCatalogFixtures.projectIntegrationsClickupServicePayload();

        final Throwable thrown = catchThrowable(() -> api.clickupService(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void slackService_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = api().slackService(
                        "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsSlackServicePayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/projects/group%2Fsub%2Fproject/services/slack");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"webhook\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void slackService_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().slackService(
                        "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsSlackServicePayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void slackService_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.slackService("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void slackService_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectIntegrationsApi api = api();
        final GitLabProjectIntegrationsSlackServicePayload payload =
                IntegrationsCatalogFixtures.projectIntegrationsSlackServicePayload();

        final Throwable thrown = catchThrowable(() -> api.slackService(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void microsoftTeamsService_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = api().microsoftTeamsService(
                        "group/sub/project",
                        IntegrationsCatalogFixtures.projectIntegrationsMicrosoftTeamsServicePayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/projects/group%2Fsub%2Fproject/services/microsoft-teams");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"webhook\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void microsoftTeamsService_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().microsoftTeamsService(
                        "group/sub/project",
                        IntegrationsCatalogFixtures.projectIntegrationsMicrosoftTeamsServicePayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void microsoftTeamsService_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.microsoftTeamsService("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void microsoftTeamsService_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectIntegrationsApi api = api();
        final GitLabProjectIntegrationsMicrosoftTeamsServicePayload payload =
                IntegrationsCatalogFixtures.projectIntegrationsMicrosoftTeamsServicePayload();

        final Throwable thrown = catchThrowable(() -> api.microsoftTeamsService(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void mattermostService_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = api().mattermostService(
                        "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsMattermostServicePayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/projects/group%2Fsub%2Fproject/services/mattermost");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"webhook\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void mattermostService_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().mattermostService(
                        "group/sub/project",
                        IntegrationsCatalogFixtures.projectIntegrationsMattermostServicePayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void mattermostService_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.mattermostService("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void mattermostService_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectIntegrationsApi api = api();
        final GitLabProjectIntegrationsMattermostServicePayload payload =
                IntegrationsCatalogFixtures.projectIntegrationsMattermostServicePayload();

        final Throwable thrown = catchThrowable(() -> api.mattermostService(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void teamcityService_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = api().teamcityService(
                        "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsTeamcityServicePayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/projects/group%2Fsub%2Fproject/services/teamcity");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"enable_ssl_verification\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void teamcityService_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().teamcityService(
                        "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsTeamcityServicePayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void teamcityService_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.teamcityService("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void teamcityService_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectIntegrationsApi api = api();
        final GitLabProjectIntegrationsTeamcityServicePayload payload =
                IntegrationsCatalogFixtures.projectIntegrationsTeamcityServicePayload();

        final Throwable thrown = catchThrowable(() -> api.teamcityService(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void telegramService_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = api().telegramService(
                        "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsTelegramServicePayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/projects/group%2Fsub%2Fproject/services/telegram");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"hostname\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void telegramService_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().telegramService(
                        "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsTelegramServicePayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void telegramService_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.telegramService("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void telegramService_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectIntegrationsApi api = api();
        final GitLabProjectIntegrationsTelegramServicePayload payload =
                IntegrationsCatalogFixtures.projectIntegrationsTelegramServicePayload();

        final Throwable thrown = catchThrowable(() -> api.telegramService(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void unifyCircuitService_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = api().unifyCircuitService(
                        "group/sub/project",
                        IntegrationsCatalogFixtures.projectIntegrationsUnifyCircuitServicePayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/projects/group%2Fsub%2Fproject/services/unify-circuit");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"webhook\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void unifyCircuitService_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().unifyCircuitService(
                        "group/sub/project",
                        IntegrationsCatalogFixtures.projectIntegrationsUnifyCircuitServicePayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void unifyCircuitService_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.unifyCircuitService("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void unifyCircuitService_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectIntegrationsApi api = api();
        final GitLabProjectIntegrationsUnifyCircuitServicePayload payload =
                IntegrationsCatalogFixtures.projectIntegrationsUnifyCircuitServicePayload();

        final Throwable thrown = catchThrowable(() -> api.unifyCircuitService(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void webexTeamsService_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = api().webexTeamsService(
                        "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsWebexTeamsServicePayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/projects/group%2Fsub%2Fproject/services/webex-teams");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"webhook\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void webexTeamsService_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().webexTeamsService(
                        "group/sub/project",
                        IntegrationsCatalogFixtures.projectIntegrationsWebexTeamsServicePayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void webexTeamsService_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.webexTeamsService("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void webexTeamsService_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectIntegrationsApi api = api();
        final GitLabProjectIntegrationsWebexTeamsServicePayload payload =
                IntegrationsCatalogFixtures.projectIntegrationsWebexTeamsServicePayload();

        final Throwable thrown = catchThrowable(() -> api.webexTeamsService(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void zentaoService_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = api().zentaoService(
                        "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsZentaoServicePayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/projects/group%2Fsub%2Fproject/services/zentao");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"url\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void zentaoService_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().zentaoService(
                        "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsZentaoServicePayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void zentaoService_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.zentaoService("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void zentaoService_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectIntegrationsApi api = api();
        final GitLabProjectIntegrationsZentaoServicePayload payload =
                IntegrationsCatalogFixtures.projectIntegrationsZentaoServicePayload();

        final Throwable thrown = catchThrowable(() -> api.zentaoService(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void squashTmService_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = api().squashTmService(
                        "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsSquashTmServicePayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/projects/group%2Fsub%2Fproject/services/squash-tm");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"url\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void squashTmService_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().squashTmService(
                        "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsSquashTmServicePayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void squashTmService_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.squashTmService("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void squashTmService_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectIntegrationsApi api = api();
        final GitLabProjectIntegrationsSquashTmServicePayload payload =
                IntegrationsCatalogFixtures.projectIntegrationsSquashTmServicePayload();

        final Throwable thrown = catchThrowable(() -> api.squashTmService(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void githubService_shouldRefuse_whenTheTierIsTooLow() {
        final GitLabProjectIntegrationsApi lowTier =
                new GitLabProjectIntegrationsApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.githubService(
                "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsGithubServicePayload()));

        assertThat(thrown).isInstanceOf(GitLabTierException.class);
    }

    @Test
    void githubService_shouldSendNoRequest_whenTheTierIsTooLow() throws Exception {
        final GitLabProjectIntegrationsApi lowTier =
                new GitLabProjectIntegrationsApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.githubService(
                "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsGithubServicePayload()));

        GitLabApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void githubService_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = api().githubService(
                        "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsGithubServicePayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/projects/group%2Fsub%2Fproject/services/github");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"token\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void githubService_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().githubService(
                        "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsGithubServicePayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void githubService_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.githubService("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void githubService_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectIntegrationsApi api = api();
        final GitLabProjectIntegrationsGithubServicePayload payload =
                IntegrationsCatalogFixtures.projectIntegrationsGithubServicePayload();

        final Throwable thrown = catchThrowable(() -> api.githubService(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void gitGuardianService_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = api().gitGuardianService(
                        "group/sub/project",
                        IntegrationsCatalogFixtures.projectIntegrationsGitGuardianServicePayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/projects/group%2Fsub%2Fproject/services/git-guardian");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"api_url\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void gitGuardianService_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().gitGuardianService(
                        "group/sub/project",
                        IntegrationsCatalogFixtures.projectIntegrationsGitGuardianServicePayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void gitGuardianService_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.gitGuardianService("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void gitGuardianService_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectIntegrationsApi api = api();
        final GitLabProjectIntegrationsGitGuardianServicePayload payload =
                IntegrationsCatalogFixtures.projectIntegrationsGitGuardianServicePayload();

        final Throwable thrown = catchThrowable(() -> api.gitGuardianService(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void googleCloudPlatformArtifactRegistryService_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = api().googleCloudPlatformArtifactRegistryService(
                        "group/sub/project",
                        IntegrationsCatalogFixtures.projectServiceGoogleCloudArtifactRegistryPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "PUT /api/v4/projects/group%2Fsub%2Fproject/services/google-cloud-platform-artifact-registry");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"artifact_registry_project_id\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void googleCloudPlatformArtifactRegistryService_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().googleCloudPlatformArtifactRegistryService(
                        "group/sub/project",
                        IntegrationsCatalogFixtures.projectServiceGoogleCloudArtifactRegistryPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void googleCloudPlatformArtifactRegistryService_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectIntegrationsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.googleCloudPlatformArtifactRegistryService("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void googleCloudPlatformArtifactRegistryService_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitLabProjectIntegrationsApi api = api();
        final GitLabProjectServiceGoogleCloudArtifactRegistryPayload payload =
                IntegrationsCatalogFixtures.projectServiceGoogleCloudArtifactRegistryPayload();

        final Throwable thrown = catchThrowable(() -> api.googleCloudPlatformArtifactRegistryService(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void googleCloudPlatformWorkloadIdentityFederationService_shouldReturnTheResource_whenResponseIsOk()
            throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = api().googleCloudPlatformWorkloadIdentityFederationService(
                        "group/sub/project",
                        IntegrationsCatalogFixtures.projectServiceGoogleCloudWorkloadIdentityFederationPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "PUT /api/v4/projects/group%2Fsub%2Fproject/services/google-cloud-platform-workload-identity-federation");
            softly.assertThat(GitLabApiTestClients.bodyText(request))
                    .contains("\"workload_identity_federation_project_id\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void googleCloudPlatformWorkloadIdentityFederationService_shouldThrowNotFound_whenResponseIsNotFound()
            throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().googleCloudPlatformWorkloadIdentityFederationService(
                        "group/sub/project",
                        IntegrationsCatalogFixtures.projectServiceGoogleCloudWorkloadIdentityFederationPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void googleCloudPlatformWorkloadIdentityFederationService_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.googleCloudPlatformWorkloadIdentityFederationService("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void googleCloudPlatformWorkloadIdentityFederationService_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitLabProjectIntegrationsApi api = api();
        final GitLabProjectServiceGoogleCloudWorkloadIdentityFederationPayload payload =
                IntegrationsCatalogFixtures.projectServiceGoogleCloudWorkloadIdentityFederationPayload();

        final Throwable thrown =
                catchThrowable(() -> api.googleCloudPlatformWorkloadIdentityFederationService(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void workdayService_shouldRefuse_whenTheTierIsTooLow() {
        final GitLabProjectIntegrationsApi lowTier =
                new GitLabProjectIntegrationsApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.workdayService(
                "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsWorkdayServicePayload()));

        assertThat(thrown).isInstanceOf(GitLabTierException.class);
    }

    @Test
    void workdayService_shouldSendNoRequest_whenTheTierIsTooLow() throws Exception {
        final GitLabProjectIntegrationsApi lowTier =
                new GitLabProjectIntegrationsApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.workdayService(
                "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsWorkdayServicePayload()));

        GitLabApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void workdayService_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = api().workdayService(
                        "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsWorkdayServicePayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/projects/group%2Fsub%2Fproject/services/workday");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"people_report_url\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void workdayService_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().workdayService(
                        "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsWorkdayServicePayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void workdayService_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.workdayService("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void workdayService_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectIntegrationsApi api = api();
        final GitLabProjectIntegrationsWorkdayServicePayload payload =
                IntegrationsCatalogFixtures.projectIntegrationsWorkdayServicePayload();

        final Throwable thrown = catchThrowable(() -> api.workdayService(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void mockCiService_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = api().mockCiService(
                        "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsMockCiServicePayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/projects/group%2Fsub%2Fproject/services/mock-ci");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"enable_ssl_verification\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void mockCiService_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().mockCiService(
                        "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsMockCiServicePayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void mockCiService_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.mockCiService("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void mockCiService_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectIntegrationsApi api = api();
        final GitLabProjectIntegrationsMockCiServicePayload payload =
                IntegrationsCatalogFixtures.projectIntegrationsMockCiServicePayload();

        final Throwable thrown = catchThrowable(() -> api.mockCiService(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void mockMonitoringService_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = api().mockMonitoringService(
                        "group/sub/project",
                        IntegrationsCatalogFixtures.projectIntegrationsMockMonitoringServicePayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/projects/group%2Fsub%2Fproject/services/mock-monitoring");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"use_inherited_settings\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void mockMonitoringService_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().mockMonitoringService(
                        "group/sub/project",
                        IntegrationsCatalogFixtures.projectIntegrationsMockMonitoringServicePayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void mockMonitoringService_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.mockMonitoringService("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void mockMonitoringService_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectIntegrationsApi api = api();
        final GitLabProjectIntegrationsMockMonitoringServicePayload payload =
                IntegrationsCatalogFixtures.projectIntegrationsMockMonitoringServicePayload();

        final Throwable thrown = catchThrowable(() -> api.mockMonitoringService(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void mockMonitoringServiceWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = api().mockMonitoringService("group/sub/project");
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/projects/group%2Fsub%2Fproject/services/mock-monitoring");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void mockMonitoringServiceWithoutBody_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().mockMonitoringService("group/sub/project"));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void mockMonitoringServiceWithoutBody_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.mockMonitoringService(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getService_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitLabIntegration.class, "integration.json")));

        final Optional<GitLabIntegration> result =
                api().getService("group/sub/project", GitLabProjectIntegrationsGetServiceSlug.APPLE_APP_STORE);
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(CommonCatalogFixtures.integration());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/services/apple-app-store");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getService_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitLabIntegration> result =
                api().getService("group/sub/project", GitLabProjectIntegrationsGetServiceSlug.APPLE_APP_STORE);

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getService_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectIntegrationsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.getService(value, GitLabProjectIntegrationsGetServiceSlug.APPLE_APP_STORE));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteService_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteService("group/sub/project", GitLabProjectIntegrationsDeleteServiceSlug.APPLE_APP_STORE);

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("DELETE /api/v4/projects/group%2Fsub%2Fproject/services/apple-app-store");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteService_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() ->
                api().deleteService("group/sub/project", GitLabProjectIntegrationsDeleteServiceSlug.APPLE_APP_STORE));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deleteService_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.deleteService(value, GitLabProjectIntegrationsDeleteServiceSlug.APPLE_APP_STORE));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void triggerServicesMattermostSlashCommand_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().triggerServicesMattermostSlashCommand(
                        "group/sub/project",
                        IntegrationsCatalogFixtures.projectIntegrationsTriggerServicesMattermostSlashCommandPayload());

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "POST /api/v4/projects/group%2Fsub%2Fproject/services/mattermost_slash_commands/trigger");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"token\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void triggerServicesMattermostSlashCommand_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().triggerServicesMattermostSlashCommand(
                        "group/sub/project",
                        IntegrationsCatalogFixtures.projectIntegrationsTriggerServicesMattermostSlashCommandPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void triggerServicesMattermostSlashCommand_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectIntegrationsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.triggerServicesMattermostSlashCommand("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void triggerServicesMattermostSlashCommand_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitLabProjectIntegrationsApi api = api();
        final GitLabProjectIntegrationsTriggerServicesMattermostSlashCommandPayload payload =
                IntegrationsCatalogFixtures.projectIntegrationsTriggerServicesMattermostSlashCommandPayload();

        final Throwable thrown = catchThrowable(() -> api.triggerServicesMattermostSlashCommand(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void list_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, "[" + FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json") + "]"));

        final List<GitLabIntegrationBasic> result = api().list("group/sub/project");
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).containsExactly(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/integrations");
        });
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void list_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.list(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void appleAppStore_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = api().appleAppStore(
                        "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsAppleAppStorePayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/projects/group%2Fsub%2Fproject/integrations/apple-app-store");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"app_store_issuer_id\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void appleAppStore_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().appleAppStore(
                        "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsAppleAppStorePayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void appleAppStore_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.appleAppStore("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void appleAppStore_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectIntegrationsApi api = api();
        final GitLabProjectIntegrationsAppleAppStorePayload payload =
                IntegrationsCatalogFixtures.projectIntegrationsAppleAppStorePayload();

        final Throwable thrown = catchThrowable(() -> api.appleAppStore(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void asana_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result =
                api().asana("group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsAsanaPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/projects/group%2Fsub%2Fproject/integrations/asana");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"api_key\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void asana_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().asana("group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsAsanaPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void asana_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.asana("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void asana_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectIntegrationsApi api = api();
        final GitLabProjectIntegrationsAsanaPayload payload =
                IntegrationsCatalogFixtures.projectIntegrationsAsanaPayload();

        final Throwable thrown = catchThrowable(() -> api.asana(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void assembla_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result =
                api().assembla("group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsAssemblaPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/projects/group%2Fsub%2Fproject/integrations/assembla");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"token\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void assembla_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() ->
                api().assembla("group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsAssemblaPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void assembla_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.assembla("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void assembla_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectIntegrationsApi api = api();
        final GitLabProjectIntegrationsAssemblaPayload payload =
                IntegrationsCatalogFixtures.projectIntegrationsAssemblaPayload();

        final Throwable thrown = catchThrowable(() -> api.assembla(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void bamboo_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result =
                api().bamboo("group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsBambooPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/projects/group%2Fsub%2Fproject/integrations/bamboo");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"enable_ssl_verification\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void bamboo_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() ->
                api().bamboo("group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsBambooPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void bamboo_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.bamboo("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void bamboo_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectIntegrationsApi api = api();
        final GitLabProjectIntegrationsBambooPayload payload =
                IntegrationsCatalogFixtures.projectIntegrationsBambooPayload();

        final Throwable thrown = catchThrowable(() -> api.bamboo(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void bugzilla_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result =
                api().bugzilla("group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsBugzillaPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/projects/group%2Fsub%2Fproject/integrations/bugzilla");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"project_url\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void bugzilla_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() ->
                api().bugzilla("group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsBugzillaPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void bugzilla_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.bugzilla("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void bugzilla_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectIntegrationsApi api = api();
        final GitLabProjectIntegrationsBugzillaPayload payload =
                IntegrationsCatalogFixtures.projectIntegrationsBugzillaPayload();

        final Throwable thrown = catchThrowable(() -> api.bugzilla(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void buildkite_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result =
                api().buildkite("group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsBuildkitePayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/projects/group%2Fsub%2Fproject/integrations/buildkite");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"project_url\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void buildkite_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().buildkite(
                        "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsBuildkitePayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void buildkite_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.buildkite("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void buildkite_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectIntegrationsApi api = api();
        final GitLabProjectIntegrationsBuildkitePayload payload =
                IntegrationsCatalogFixtures.projectIntegrationsBuildkitePayload();

        final Throwable thrown = catchThrowable(() -> api.buildkite(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void campfire_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result =
                api().campfire("group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsCampfirePayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/projects/group%2Fsub%2Fproject/integrations/campfire");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"token\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void campfire_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() ->
                api().campfire("group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsCampfirePayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void campfire_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.campfire("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void campfire_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectIntegrationsApi api = api();
        final GitLabProjectIntegrationsCampfirePayload payload =
                IntegrationsCatalogFixtures.projectIntegrationsCampfirePayload();

        final Throwable thrown = catchThrowable(() -> api.campfire(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void confluence_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = api().confluence(
                        "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsConfluencePayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/projects/group%2Fsub%2Fproject/integrations/confluence");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"confluence_url\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void confluence_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().confluence(
                        "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsConfluencePayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void confluence_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.confluence("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void confluence_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectIntegrationsApi api = api();
        final GitLabProjectIntegrationsConfluencePayload payload =
                IntegrationsCatalogFixtures.projectIntegrationsConfluencePayload();

        final Throwable thrown = catchThrowable(() -> api.confluence(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void customIssueTracker_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = api().customIssueTracker(
                        "group/sub/project",
                        IntegrationsCatalogFixtures.projectIntegrationsCustomIssueTrackerPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/projects/group%2Fsub%2Fproject/integrations/custom-issue-tracker");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"project_url\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void customIssueTracker_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().customIssueTracker(
                        "group/sub/project",
                        IntegrationsCatalogFixtures.projectIntegrationsCustomIssueTrackerPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void customIssueTracker_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.customIssueTracker("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void customIssueTracker_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectIntegrationsApi api = api();
        final GitLabProjectIntegrationsCustomIssueTrackerPayload payload =
                IntegrationsCatalogFixtures.projectIntegrationsCustomIssueTrackerPayload();

        final Throwable thrown = catchThrowable(() -> api.customIssueTracker(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void datadog_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result =
                api().datadog("group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsDatadogPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/projects/group%2Fsub%2Fproject/integrations/datadog");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"datadog_site\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void datadog_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() ->
                api().datadog("group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsDatadogPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void datadog_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.datadog("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void datadog_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectIntegrationsApi api = api();
        final GitLabProjectIntegrationsDatadogPayload payload =
                IntegrationsCatalogFixtures.projectIntegrationsDatadogPayload();

        final Throwable thrown = catchThrowable(() -> api.datadog(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void diffblueCover_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = api().diffblueCover(
                        "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsDiffblueCoverPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/projects/group%2Fsub%2Fproject/integrations/diffblue-cover");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"diffblue_license_key\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void diffblueCover_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().diffblueCover(
                        "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsDiffblueCoverPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void diffblueCover_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.diffblueCover("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void diffblueCover_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectIntegrationsApi api = api();
        final GitLabProjectIntegrationsDiffblueCoverPayload payload =
                IntegrationsCatalogFixtures.projectIntegrationsDiffblueCoverPayload();

        final Throwable thrown = catchThrowable(() -> api.diffblueCover(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void discord_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result =
                api().discord("group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsDiscordPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/projects/group%2Fsub%2Fproject/integrations/discord");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"webhook\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void discord_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() ->
                api().discord("group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsDiscordPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void discord_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.discord("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void discord_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectIntegrationsApi api = api();
        final GitLabProjectIntegrationsDiscordPayload payload =
                IntegrationsCatalogFixtures.projectIntegrationsDiscordPayload();

        final Throwable thrown = catchThrowable(() -> api.discord(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void droneCi_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result =
                api().droneCi("group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsDroneCiPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/projects/group%2Fsub%2Fproject/integrations/drone-ci");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"enable_ssl_verification\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void droneCi_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() ->
                api().droneCi("group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsDroneCiPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void droneCi_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.droneCi("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void droneCi_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectIntegrationsApi api = api();
        final GitLabProjectIntegrationsDroneCiPayload payload =
                IntegrationsCatalogFixtures.projectIntegrationsDroneCiPayload();

        final Throwable thrown = catchThrowable(() -> api.droneCi(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void emailsOnPush_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = api().emailsOnPush(
                        "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsEmailsOnPushPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/projects/group%2Fsub%2Fproject/integrations/emails-on-push");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"send_from_committer_email\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void emailsOnPush_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().emailsOnPush(
                        "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsEmailsOnPushPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void emailsOnPush_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.emailsOnPush("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void emailsOnPush_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectIntegrationsApi api = api();
        final GitLabProjectIntegrationsEmailsOnPushPayload payload =
                IntegrationsCatalogFixtures.projectIntegrationsEmailsOnPushPayload();

        final Throwable thrown = catchThrowable(() -> api.emailsOnPush(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void externalWiki_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = api().externalWiki(
                        "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsExternalWikiPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/projects/group%2Fsub%2Fproject/integrations/external-wiki");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"external_wiki_url\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void externalWiki_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().externalWiki(
                        "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsExternalWikiPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void externalWiki_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.externalWiki("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void externalWiki_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectIntegrationsApi api = api();
        final GitLabProjectIntegrationsExternalWikiPayload payload =
                IntegrationsCatalogFixtures.projectIntegrationsExternalWikiPayload();

        final Throwable thrown = catchThrowable(() -> api.externalWiki(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void gitlabSlackApplication_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = api().gitlabSlackApplication(
                        "group/sub/project",
                        IntegrationsCatalogFixtures.projectIntegrationsGitlabSlackApplicationPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/projects/group%2Fsub%2Fproject/integrations/gitlab-slack-application");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"channel\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void gitlabSlackApplication_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().gitlabSlackApplication(
                        "group/sub/project",
                        IntegrationsCatalogFixtures.projectIntegrationsGitlabSlackApplicationPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void gitlabSlackApplication_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.gitlabSlackApplication("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void gitlabSlackApplication_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectIntegrationsApi api = api();
        final GitLabProjectIntegrationsGitlabSlackApplicationPayload payload =
                IntegrationsCatalogFixtures.projectIntegrationsGitlabSlackApplicationPayload();

        final Throwable thrown = catchThrowable(() -> api.gitlabSlackApplication(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void gitlabSlackApplicationWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = api().gitlabSlackApplication("group/sub/project");
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/projects/group%2Fsub%2Fproject/integrations/gitlab-slack-application");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void gitlabSlackApplicationWithoutBody_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().gitlabSlackApplication("group/sub/project"));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void gitlabSlackApplicationWithoutBody_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.gitlabSlackApplication(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void googlePlay_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = api().googlePlay(
                        "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsGooglePlayPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/projects/group%2Fsub%2Fproject/integrations/google-play");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"package_name\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void googlePlay_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().googlePlay(
                        "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsGooglePlayPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void googlePlay_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.googlePlay("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void googlePlay_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectIntegrationsApi api = api();
        final GitLabProjectIntegrationsGooglePlayPayload payload =
                IntegrationsCatalogFixtures.projectIntegrationsGooglePlayPayload();

        final Throwable thrown = catchThrowable(() -> api.googlePlay(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void hangoutsChat_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = api().hangoutsChat(
                        "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsHangoutsChatPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/projects/group%2Fsub%2Fproject/integrations/hangouts-chat");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"webhook\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void hangoutsChat_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().hangoutsChat(
                        "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsHangoutsChatPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void hangoutsChat_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.hangoutsChat("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void hangoutsChat_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectIntegrationsApi api = api();
        final GitLabProjectIntegrationsHangoutsChatPayload payload =
                IntegrationsCatalogFixtures.projectIntegrationsHangoutsChatPayload();

        final Throwable thrown = catchThrowable(() -> api.hangoutsChat(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void harbor_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result =
                api().harbor("group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsHarborPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/projects/group%2Fsub%2Fproject/integrations/harbor");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"url\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void harbor_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() ->
                api().harbor("group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsHarborPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void harbor_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.harbor("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void harbor_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectIntegrationsApi api = api();
        final GitLabProjectIntegrationsHarborPayload payload =
                IntegrationsCatalogFixtures.projectIntegrationsHarborPayload();

        final Throwable thrown = catchThrowable(() -> api.harbor(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void irker_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result =
                api().irker("group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsIrkerPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/projects/group%2Fsub%2Fproject/integrations/irker");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"server_host\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void irker_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().irker("group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsIrkerPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void irker_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.irker("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void irker_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectIntegrationsApi api = api();
        final GitLabProjectIntegrationsIrkerPayload payload =
                IntegrationsCatalogFixtures.projectIntegrationsIrkerPayload();

        final Throwable thrown = catchThrowable(() -> api.irker(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void jenkins_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result =
                api().jenkins("group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsJenkinsPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/projects/group%2Fsub%2Fproject/integrations/jenkins");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"enable_ssl_verification\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void jenkins_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() ->
                api().jenkins("group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsJenkinsPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void jenkins_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.jenkins("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void jenkins_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectIntegrationsApi api = api();
        final GitLabProjectIntegrationsJenkinsPayload payload =
                IntegrationsCatalogFixtures.projectIntegrationsJenkinsPayload();

        final Throwable thrown = catchThrowable(() -> api.jenkins(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void jira_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result =
                api().jira("group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsJiraPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/projects/group%2Fsub%2Fproject/integrations/jira");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"url\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void jira_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().jira("group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsJiraPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void jira_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.jira("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void jira_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectIntegrationsApi api = api();
        final GitLabProjectIntegrationsJiraPayload payload =
                IntegrationsCatalogFixtures.projectIntegrationsJiraPayload();

        final Throwable thrown = catchThrowable(() -> api.jira(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void jiraCloudApp_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = api().jiraCloudApp(
                        "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsJiraCloudAppPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/projects/group%2Fsub%2Fproject/integrations/jira-cloud-app");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"jira_cloud_app_service_ids\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void jiraCloudApp_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().jiraCloudApp(
                        "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsJiraCloudAppPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void jiraCloudApp_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.jiraCloudApp("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void jiraCloudApp_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectIntegrationsApi api = api();
        final GitLabProjectIntegrationsJiraCloudAppPayload payload =
                IntegrationsCatalogFixtures.projectIntegrationsJiraCloudAppPayload();

        final Throwable thrown = catchThrowable(() -> api.jiraCloudApp(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void jiraCloudAppWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = api().jiraCloudApp("group/sub/project");
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/projects/group%2Fsub%2Fproject/integrations/jira-cloud-app");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void jiraCloudAppWithoutBody_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().jiraCloudApp("group/sub/project"));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void jiraCloudAppWithoutBody_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.jiraCloudApp(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void linear_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result =
                api().linear("group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsLinearPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/projects/group%2Fsub%2Fproject/integrations/linear");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"workspace_url\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void linear_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() ->
                api().linear("group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsLinearPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void linear_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.linear("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void linear_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectIntegrationsApi api = api();
        final GitLabProjectIntegrationsLinearPayload payload =
                IntegrationsCatalogFixtures.projectIntegrationsLinearPayload();

        final Throwable thrown = catchThrowable(() -> api.linear(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void matrix_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result =
                api().matrix("group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsMatrixPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/projects/group%2Fsub%2Fproject/integrations/matrix");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"hostname\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void matrix_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() ->
                api().matrix("group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsMatrixPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void matrix_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.matrix("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void matrix_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectIntegrationsApi api = api();
        final GitLabProjectIntegrationsMatrixPayload payload =
                IntegrationsCatalogFixtures.projectIntegrationsMatrixPayload();

        final Throwable thrown = catchThrowable(() -> api.matrix(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void mattermostSlashCommands_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = api().mattermostSlashCommands(
                        "group/sub/project",
                        IntegrationsCatalogFixtures.projectIntegrationsMattermostSlashCommandsPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/projects/group%2Fsub%2Fproject/integrations/mattermost-slash-commands");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"token\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void mattermostSlashCommands_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().mattermostSlashCommands(
                        "group/sub/project",
                        IntegrationsCatalogFixtures.projectIntegrationsMattermostSlashCommandsPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void mattermostSlashCommands_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.mattermostSlashCommands("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void mattermostSlashCommands_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectIntegrationsApi api = api();
        final GitLabProjectIntegrationsMattermostSlashCommandsPayload payload =
                IntegrationsCatalogFixtures.projectIntegrationsMattermostSlashCommandsPayload();

        final Throwable thrown = catchThrowable(() -> api.mattermostSlashCommands(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void packagist_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result =
                api().packagist("group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsPackagistPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/projects/group%2Fsub%2Fproject/integrations/packagist");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"username\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void packagist_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().packagist(
                        "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsPackagistPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void packagist_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.packagist("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void packagist_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectIntegrationsApi api = api();
        final GitLabProjectIntegrationsPackagistPayload payload =
                IntegrationsCatalogFixtures.projectIntegrationsPackagistPayload();

        final Throwable thrown = catchThrowable(() -> api.packagist(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void phorge_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result =
                api().phorge("group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsPhorgePayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/projects/group%2Fsub%2Fproject/integrations/phorge");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"project_url\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void phorge_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() ->
                api().phorge("group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsPhorgePayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void phorge_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.phorge("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void phorge_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectIntegrationsApi api = api();
        final GitLabProjectIntegrationsPhorgePayload payload =
                IntegrationsCatalogFixtures.projectIntegrationsPhorgePayload();

        final Throwable thrown = catchThrowable(() -> api.phorge(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void pipelinesEmail_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = api().pipelinesEmail(
                        "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsPipelinesEmailPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/projects/group%2Fsub%2Fproject/integrations/pipelines-email");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"recipients\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void pipelinesEmail_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().pipelinesEmail(
                        "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsPipelinesEmailPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void pipelinesEmail_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.pipelinesEmail("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void pipelinesEmail_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectIntegrationsApi api = api();
        final GitLabProjectIntegrationsPipelinesEmailPayload payload =
                IntegrationsCatalogFixtures.projectIntegrationsPipelinesEmailPayload();

        final Throwable thrown = catchThrowable(() -> api.pipelinesEmail(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void pivotaltracker_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = api().pivotaltracker(
                        "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsPivotaltrackerPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/projects/group%2Fsub%2Fproject/integrations/pivotaltracker");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"token\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void pivotaltracker_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().pivotaltracker(
                        "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsPivotaltrackerPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void pivotaltracker_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.pivotaltracker("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void pivotaltracker_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectIntegrationsApi api = api();
        final GitLabProjectIntegrationsPivotaltrackerPayload payload =
                IntegrationsCatalogFixtures.projectIntegrationsPivotaltrackerPayload();

        final Throwable thrown = catchThrowable(() -> api.pivotaltracker(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void pumble_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result =
                api().pumble("group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsPumblePayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/projects/group%2Fsub%2Fproject/integrations/pumble");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"webhook\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void pumble_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() ->
                api().pumble("group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsPumblePayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void pumble_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.pumble("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void pumble_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectIntegrationsApi api = api();
        final GitLabProjectIntegrationsPumblePayload payload =
                IntegrationsCatalogFixtures.projectIntegrationsPumblePayload();

        final Throwable thrown = catchThrowable(() -> api.pumble(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void pushover_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result =
                api().pushover("group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsPushoverPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/projects/group%2Fsub%2Fproject/integrations/pushover");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"api_key\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void pushover_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() ->
                api().pushover("group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsPushoverPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void pushover_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.pushover("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void pushover_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectIntegrationsApi api = api();
        final GitLabProjectIntegrationsPushoverPayload payload =
                IntegrationsCatalogFixtures.projectIntegrationsPushoverPayload();

        final Throwable thrown = catchThrowable(() -> api.pushover(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void redmine_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result =
                api().redmine("group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsRedminePayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/projects/group%2Fsub%2Fproject/integrations/redmine");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"project_url\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void redmine_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() ->
                api().redmine("group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsRedminePayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void redmine_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.redmine("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void redmine_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectIntegrationsApi api = api();
        final GitLabProjectIntegrationsRedminePayload payload =
                IntegrationsCatalogFixtures.projectIntegrationsRedminePayload();

        final Throwable thrown = catchThrowable(() -> api.redmine(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void ewm_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result =
                api().ewm("group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsEwmPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/projects/group%2Fsub%2Fproject/integrations/ewm");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"project_url\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void ewm_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().ewm("group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsEwmPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void ewm_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.ewm("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void ewm_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectIntegrationsApi api = api();
        final GitLabProjectIntegrationsEwmPayload payload = IntegrationsCatalogFixtures.projectIntegrationsEwmPayload();

        final Throwable thrown = catchThrowable(() -> api.ewm(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void youtrack_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result =
                api().youtrack("group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsYoutrackPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/projects/group%2Fsub%2Fproject/integrations/youtrack");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"project_url\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void youtrack_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() ->
                api().youtrack("group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsYoutrackPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void youtrack_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.youtrack("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void youtrack_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectIntegrationsApi api = api();
        final GitLabProjectIntegrationsYoutrackPayload payload =
                IntegrationsCatalogFixtures.projectIntegrationsYoutrackPayload();

        final Throwable thrown = catchThrowable(() -> api.youtrack(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void clickup_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result =
                api().clickup("group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsClickupPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/projects/group%2Fsub%2Fproject/integrations/clickup");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"project_url\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void clickup_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() ->
                api().clickup("group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsClickupPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void clickup_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.clickup("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void clickup_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectIntegrationsApi api = api();
        final GitLabProjectIntegrationsClickupPayload payload =
                IntegrationsCatalogFixtures.projectIntegrationsClickupPayload();

        final Throwable thrown = catchThrowable(() -> api.clickup(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void slack_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result =
                api().slack("group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsSlackPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/projects/group%2Fsub%2Fproject/integrations/slack");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"webhook\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void slack_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().slack("group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsSlackPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void slack_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.slack("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void slack_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectIntegrationsApi api = api();
        final GitLabProjectIntegrationsSlackPayload payload =
                IntegrationsCatalogFixtures.projectIntegrationsSlackPayload();

        final Throwable thrown = catchThrowable(() -> api.slack(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void microsoftTeams_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = api().microsoftTeams(
                        "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsMicrosoftTeamsPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/projects/group%2Fsub%2Fproject/integrations/microsoft-teams");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"webhook\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void microsoftTeams_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().microsoftTeams(
                        "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsMicrosoftTeamsPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void microsoftTeams_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.microsoftTeams("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void microsoftTeams_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectIntegrationsApi api = api();
        final GitLabProjectIntegrationsMicrosoftTeamsPayload payload =
                IntegrationsCatalogFixtures.projectIntegrationsMicrosoftTeamsPayload();

        final Throwable thrown = catchThrowable(() -> api.microsoftTeams(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void mattermost_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = api().mattermost(
                        "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsMattermostPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/projects/group%2Fsub%2Fproject/integrations/mattermost");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"webhook\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void mattermost_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().mattermost(
                        "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsMattermostPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void mattermost_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.mattermost("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void mattermost_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectIntegrationsApi api = api();
        final GitLabProjectIntegrationsMattermostPayload payload =
                IntegrationsCatalogFixtures.projectIntegrationsMattermostPayload();

        final Throwable thrown = catchThrowable(() -> api.mattermost(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void teamcity_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result =
                api().teamcity("group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsTeamcityPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/projects/group%2Fsub%2Fproject/integrations/teamcity");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"enable_ssl_verification\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void teamcity_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() ->
                api().teamcity("group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsTeamcityPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void teamcity_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.teamcity("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void teamcity_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectIntegrationsApi api = api();
        final GitLabProjectIntegrationsTeamcityPayload payload =
                IntegrationsCatalogFixtures.projectIntegrationsTeamcityPayload();

        final Throwable thrown = catchThrowable(() -> api.teamcity(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void telegram_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result =
                api().telegram("group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsTelegramPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/projects/group%2Fsub%2Fproject/integrations/telegram");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"hostname\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void telegram_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() ->
                api().telegram("group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsTelegramPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void telegram_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.telegram("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void telegram_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectIntegrationsApi api = api();
        final GitLabProjectIntegrationsTelegramPayload payload =
                IntegrationsCatalogFixtures.projectIntegrationsTelegramPayload();

        final Throwable thrown = catchThrowable(() -> api.telegram(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void unifyCircuit_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = api().unifyCircuit(
                        "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsUnifyCircuitPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/projects/group%2Fsub%2Fproject/integrations/unify-circuit");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"webhook\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void unifyCircuit_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().unifyCircuit(
                        "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsUnifyCircuitPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void unifyCircuit_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.unifyCircuit("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void unifyCircuit_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectIntegrationsApi api = api();
        final GitLabProjectIntegrationsUnifyCircuitPayload payload =
                IntegrationsCatalogFixtures.projectIntegrationsUnifyCircuitPayload();

        final Throwable thrown = catchThrowable(() -> api.unifyCircuit(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void webexTeams_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = api().webexTeams(
                        "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsWebexTeamsPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/projects/group%2Fsub%2Fproject/integrations/webex-teams");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"webhook\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void webexTeams_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().webexTeams(
                        "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsWebexTeamsPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void webexTeams_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.webexTeams("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void webexTeams_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectIntegrationsApi api = api();
        final GitLabProjectIntegrationsWebexTeamsPayload payload =
                IntegrationsCatalogFixtures.projectIntegrationsWebexTeamsPayload();

        final Throwable thrown = catchThrowable(() -> api.webexTeams(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void zentao_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result =
                api().zentao("group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsZentaoPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/projects/group%2Fsub%2Fproject/integrations/zentao");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"url\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void zentao_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() ->
                api().zentao("group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsZentaoPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void zentao_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.zentao("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void zentao_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectIntegrationsApi api = api();
        final GitLabProjectIntegrationsZentaoPayload payload =
                IntegrationsCatalogFixtures.projectIntegrationsZentaoPayload();

        final Throwable thrown = catchThrowable(() -> api.zentao(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void squashTm_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result =
                api().squashTm("group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsSquashTmPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/projects/group%2Fsub%2Fproject/integrations/squash-tm");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"url\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void squashTm_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() ->
                api().squashTm("group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsSquashTmPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void squashTm_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.squashTm("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void squashTm_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectIntegrationsApi api = api();
        final GitLabProjectIntegrationsSquashTmPayload payload =
                IntegrationsCatalogFixtures.projectIntegrationsSquashTmPayload();

        final Throwable thrown = catchThrowable(() -> api.squashTm(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void github_shouldRefuse_whenTheTierIsTooLow() {
        final GitLabProjectIntegrationsApi lowTier =
                new GitLabProjectIntegrationsApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() ->
                lowTier.github("group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsGithubPayload()));

        assertThat(thrown).isInstanceOf(GitLabTierException.class);
    }

    @Test
    void github_shouldSendNoRequest_whenTheTierIsTooLow() throws Exception {
        final GitLabProjectIntegrationsApi lowTier =
                new GitLabProjectIntegrationsApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() ->
                lowTier.github("group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsGithubPayload()));

        GitLabApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void github_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result =
                api().github("group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsGithubPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/projects/group%2Fsub%2Fproject/integrations/github");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"token\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void github_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() ->
                api().github("group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsGithubPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void github_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.github("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void github_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectIntegrationsApi api = api();
        final GitLabProjectIntegrationsGithubPayload payload =
                IntegrationsCatalogFixtures.projectIntegrationsGithubPayload();

        final Throwable thrown = catchThrowable(() -> api.github(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void gitGuardian_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = api().gitGuardian(
                        "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsGitGuardianPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/projects/group%2Fsub%2Fproject/integrations/git-guardian");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"api_url\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void gitGuardian_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().gitGuardian(
                        "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsGitGuardianPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void gitGuardian_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.gitGuardian("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void gitGuardian_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectIntegrationsApi api = api();
        final GitLabProjectIntegrationsGitGuardianPayload payload =
                IntegrationsCatalogFixtures.projectIntegrationsGitGuardianPayload();

        final Throwable thrown = catchThrowable(() -> api.gitGuardian(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void googleCloudPlatformArtifactRegistry_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = api().googleCloudPlatformArtifactRegistry(
                        "group/sub/project", IntegrationsCatalogFixtures.projectGoogleCloudArtifactRegistryPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "PUT /api/v4/projects/group%2Fsub%2Fproject/integrations/google-cloud-platform-artifact-registry");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"artifact_registry_project_id\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void googleCloudPlatformArtifactRegistry_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().googleCloudPlatformArtifactRegistry(
                        "group/sub/project", IntegrationsCatalogFixtures.projectGoogleCloudArtifactRegistryPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void googleCloudPlatformArtifactRegistry_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectIntegrationsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.googleCloudPlatformArtifactRegistry("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void googleCloudPlatformArtifactRegistry_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitLabProjectIntegrationsApi api = api();
        final GitLabProjectGoogleCloudArtifactRegistryPayload payload =
                IntegrationsCatalogFixtures.projectGoogleCloudArtifactRegistryPayload();

        final Throwable thrown = catchThrowable(() -> api.googleCloudPlatformArtifactRegistry(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void googleCloudPlatformWorkloadIdentityFederation_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = api().googleCloudPlatformWorkloadIdentityFederation(
                        "group/sub/project",
                        IntegrationsCatalogFixtures.projectGoogleCloudWorkloadIdentityFederationPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "PUT /api/v4/projects/group%2Fsub%2Fproject/integrations/google-cloud-platform-workload-identity-federation");
            softly.assertThat(GitLabApiTestClients.bodyText(request))
                    .contains("\"workload_identity_federation_project_id\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void googleCloudPlatformWorkloadIdentityFederation_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().googleCloudPlatformWorkloadIdentityFederation(
                        "group/sub/project",
                        IntegrationsCatalogFixtures.projectGoogleCloudWorkloadIdentityFederationPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void googleCloudPlatformWorkloadIdentityFederation_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectIntegrationsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.googleCloudPlatformWorkloadIdentityFederation("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void googleCloudPlatformWorkloadIdentityFederation_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitLabProjectIntegrationsApi api = api();
        final GitLabProjectGoogleCloudWorkloadIdentityFederationPayload payload =
                IntegrationsCatalogFixtures.projectGoogleCloudWorkloadIdentityFederationPayload();

        final Throwable thrown =
                catchThrowable(() -> api.googleCloudPlatformWorkloadIdentityFederation(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void workday_shouldRefuse_whenTheTierIsTooLow() {
        final GitLabProjectIntegrationsApi lowTier =
                new GitLabProjectIntegrationsApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() ->
                lowTier.workday("group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsWorkdayPayload()));

        assertThat(thrown).isInstanceOf(GitLabTierException.class);
    }

    @Test
    void workday_shouldSendNoRequest_whenTheTierIsTooLow() throws Exception {
        final GitLabProjectIntegrationsApi lowTier =
                new GitLabProjectIntegrationsApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() ->
                lowTier.workday("group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsWorkdayPayload()));

        GitLabApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void workday_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result =
                api().workday("group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsWorkdayPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/projects/group%2Fsub%2Fproject/integrations/workday");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"people_report_url\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void workday_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() ->
                api().workday("group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsWorkdayPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void workday_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.workday("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void workday_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectIntegrationsApi api = api();
        final GitLabProjectIntegrationsWorkdayPayload payload =
                IntegrationsCatalogFixtures.projectIntegrationsWorkdayPayload();

        final Throwable thrown = catchThrowable(() -> api.workday(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void mockCi_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result =
                api().mockCi("group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsMockCiPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/projects/group%2Fsub%2Fproject/integrations/mock-ci");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"enable_ssl_verification\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void mockCi_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() ->
                api().mockCi("group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsMockCiPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void mockCi_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.mockCi("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void mockCi_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectIntegrationsApi api = api();
        final GitLabProjectIntegrationsMockCiPayload payload =
                IntegrationsCatalogFixtures.projectIntegrationsMockCiPayload();

        final Throwable thrown = catchThrowable(() -> api.mockCi(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void mockMonitoring_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = api().mockMonitoring(
                        "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsMockMonitoringPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/projects/group%2Fsub%2Fproject/integrations/mock-monitoring");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"use_inherited_settings\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void mockMonitoring_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().mockMonitoring(
                        "group/sub/project", IntegrationsCatalogFixtures.projectIntegrationsMockMonitoringPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void mockMonitoring_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.mockMonitoring("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void mockMonitoring_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectIntegrationsApi api = api();
        final GitLabProjectIntegrationsMockMonitoringPayload payload =
                IntegrationsCatalogFixtures.projectIntegrationsMockMonitoringPayload();

        final Throwable thrown = catchThrowable(() -> api.mockMonitoring(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void mockMonitoringWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = api().mockMonitoring("group/sub/project");
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/projects/group%2Fsub%2Fproject/integrations/mock-monitoring");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void mockMonitoringWithoutBody_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().mockMonitoring("group/sub/project"));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void mockMonitoringWithoutBody_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.mockMonitoring(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void get_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitLabIntegration.class, "integration.json")));

        final Optional<GitLabIntegration> result =
                api().get("group/sub/project", GitLabProjectIntegrationsGetSlug.APPLE_APP_STORE);
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(CommonCatalogFixtures.integration());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/integrations/apple-app-store");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void get_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitLabIntegration> result =
                api().get("group/sub/project", GitLabProjectIntegrationsGetSlug.APPLE_APP_STORE);

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void get_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.get(value, GitLabProjectIntegrationsGetSlug.APPLE_APP_STORE));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void delete_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().delete("group/sub/project", GitLabProjectIntegrationsDeleteSlug.APPLE_APP_STORE);

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("DELETE /api/v4/projects/group%2Fsub%2Fproject/integrations/apple-app-store");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void delete_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().delete("group/sub/project", GitLabProjectIntegrationsDeleteSlug.APPLE_APP_STORE));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void delete_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectIntegrationsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.delete(value, GitLabProjectIntegrationsDeleteSlug.APPLE_APP_STORE));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void triggerMattermostSlashCommand_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().triggerMattermostSlashCommand(
                        "group/sub/project",
                        IntegrationsCatalogFixtures.projectIntegrationsTriggerMattermostSlashCommandPayload());

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "POST /api/v4/projects/group%2Fsub%2Fproject/integrations/mattermost_slash_commands/trigger");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"token\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void triggerMattermostSlashCommand_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().triggerMattermostSlashCommand(
                        "group/sub/project",
                        IntegrationsCatalogFixtures.projectIntegrationsTriggerMattermostSlashCommandPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void triggerMattermostSlashCommand_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.triggerMattermostSlashCommand("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void triggerMattermostSlashCommand_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectIntegrationsApi api = api();
        final GitLabProjectIntegrationsTriggerMattermostSlashCommandPayload payload =
                IntegrationsCatalogFixtures.projectIntegrationsTriggerMattermostSlashCommandPayload();

        final Throwable thrown = catchThrowable(() -> api.triggerMattermostSlashCommand(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void triggerSlack_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().triggerSlack(IntegrationsCatalogFixtures.projectIntegrationsTriggerSlackPayload());

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request)).isEqualTo("POST /api/v4/slack/trigger");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"text\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void triggerSlack_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().triggerSlack(IntegrationsCatalogFixtures.projectIntegrationsTriggerSlackPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void triggerSlack_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.triggerSlack(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }
}
