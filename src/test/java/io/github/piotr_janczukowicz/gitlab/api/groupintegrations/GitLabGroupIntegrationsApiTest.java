package io.github.piotr_janczukowicz.gitlab.api.groupintegrations;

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
class GitLabGroupIntegrationsApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitLabGroupIntegrationsApi api() {
        return new GitLabGroupIntegrationsApi(GitLabApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitLabGroupIntegrationsApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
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
                    .isEqualTo("GET /api/v4/groups/group%2Fsub%2Fproject/integrations");
        });
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void list_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabGroupIntegrationsApi api = api();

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
                        "group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsAppleAppStorePayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/groups/group%2Fsub%2Fproject/integrations/apple-app-store");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"app_store_issuer_id\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void appleAppStore_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().appleAppStore(
                        "group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsAppleAppStorePayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void appleAppStore_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabGroupIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.appleAppStore("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void appleAppStore_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabGroupIntegrationsApi api = api();
        final GitLabGroupIntegrationsAppleAppStorePayload payload =
                GroupIntegrationsCatalogFixtures.groupIntegrationsAppleAppStorePayload();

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
                api().asana("group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsAsanaPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/groups/group%2Fsub%2Fproject/integrations/asana");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"api_key\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void asana_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() ->
                api().asana("group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsAsanaPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void asana_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabGroupIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.asana("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void asana_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabGroupIntegrationsApi api = api();
        final GitLabGroupIntegrationsAsanaPayload payload =
                GroupIntegrationsCatalogFixtures.groupIntegrationsAsanaPayload();

        final Throwable thrown = catchThrowable(() -> api.asana(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void assembla_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = api().assembla(
                        "group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsAssemblaPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/groups/group%2Fsub%2Fproject/integrations/assembla");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"token\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void assembla_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().assembla(
                        "group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsAssemblaPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void assembla_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabGroupIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.assembla("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void assembla_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabGroupIntegrationsApi api = api();
        final GitLabGroupIntegrationsAssemblaPayload payload =
                GroupIntegrationsCatalogFixtures.groupIntegrationsAssemblaPayload();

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
                api().bamboo("group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsBambooPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/groups/group%2Fsub%2Fproject/integrations/bamboo");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"enable_ssl_verification\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void bamboo_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() ->
                api().bamboo("group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsBambooPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void bamboo_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabGroupIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.bamboo("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void bamboo_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabGroupIntegrationsApi api = api();
        final GitLabGroupIntegrationsBambooPayload payload =
                GroupIntegrationsCatalogFixtures.groupIntegrationsBambooPayload();

        final Throwable thrown = catchThrowable(() -> api.bamboo(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void bugzilla_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = api().bugzilla(
                        "group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsBugzillaPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/groups/group%2Fsub%2Fproject/integrations/bugzilla");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"project_url\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void bugzilla_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().bugzilla(
                        "group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsBugzillaPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void bugzilla_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabGroupIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.bugzilla("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void bugzilla_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabGroupIntegrationsApi api = api();
        final GitLabGroupIntegrationsBugzillaPayload payload =
                GroupIntegrationsCatalogFixtures.groupIntegrationsBugzillaPayload();

        final Throwable thrown = catchThrowable(() -> api.bugzilla(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void buildkite_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = api().buildkite(
                        "group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsBuildkitePayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/groups/group%2Fsub%2Fproject/integrations/buildkite");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"project_url\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void buildkite_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().buildkite(
                        "group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsBuildkitePayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void buildkite_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabGroupIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.buildkite("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void buildkite_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabGroupIntegrationsApi api = api();
        final GitLabGroupIntegrationsBuildkitePayload payload =
                GroupIntegrationsCatalogFixtures.groupIntegrationsBuildkitePayload();

        final Throwable thrown = catchThrowable(() -> api.buildkite(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void campfire_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = api().campfire(
                        "group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsCampfirePayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/groups/group%2Fsub%2Fproject/integrations/campfire");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"token\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void campfire_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().campfire(
                        "group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsCampfirePayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void campfire_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabGroupIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.campfire("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void campfire_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabGroupIntegrationsApi api = api();
        final GitLabGroupIntegrationsCampfirePayload payload =
                GroupIntegrationsCatalogFixtures.groupIntegrationsCampfirePayload();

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
                        "group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsConfluencePayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/groups/group%2Fsub%2Fproject/integrations/confluence");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"confluence_url\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void confluence_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().confluence(
                        "group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsConfluencePayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void confluence_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabGroupIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.confluence("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void confluence_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabGroupIntegrationsApi api = api();
        final GitLabGroupIntegrationsConfluencePayload payload =
                GroupIntegrationsCatalogFixtures.groupIntegrationsConfluencePayload();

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
                        GroupIntegrationsCatalogFixtures.groupIntegrationsCustomIssueTrackerPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/groups/group%2Fsub%2Fproject/integrations/custom-issue-tracker");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"project_url\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void customIssueTracker_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().customIssueTracker(
                        "group/sub/project",
                        GroupIntegrationsCatalogFixtures.groupIntegrationsCustomIssueTrackerPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void customIssueTracker_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabGroupIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.customIssueTracker("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void customIssueTracker_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabGroupIntegrationsApi api = api();
        final GitLabGroupIntegrationsCustomIssueTrackerPayload payload =
                GroupIntegrationsCatalogFixtures.groupIntegrationsCustomIssueTrackerPayload();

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
                api().datadog("group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsDatadogPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/groups/group%2Fsub%2Fproject/integrations/datadog");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"datadog_site\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void datadog_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() ->
                api().datadog("group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsDatadogPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void datadog_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabGroupIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.datadog("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void datadog_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabGroupIntegrationsApi api = api();
        final GitLabGroupIntegrationsDatadogPayload payload =
                GroupIntegrationsCatalogFixtures.groupIntegrationsDatadogPayload();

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
                        "group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsDiffblueCoverPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/groups/group%2Fsub%2Fproject/integrations/diffblue-cover");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"diffblue_license_key\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void diffblueCover_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().diffblueCover(
                        "group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsDiffblueCoverPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void diffblueCover_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabGroupIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.diffblueCover("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void diffblueCover_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabGroupIntegrationsApi api = api();
        final GitLabGroupIntegrationsDiffblueCoverPayload payload =
                GroupIntegrationsCatalogFixtures.groupIntegrationsDiffblueCoverPayload();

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
                api().discord("group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsDiscordPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/groups/group%2Fsub%2Fproject/integrations/discord");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"webhook\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void discord_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() ->
                api().discord("group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsDiscordPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void discord_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabGroupIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.discord("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void discord_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabGroupIntegrationsApi api = api();
        final GitLabGroupIntegrationsDiscordPayload payload =
                GroupIntegrationsCatalogFixtures.groupIntegrationsDiscordPayload();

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
                api().droneCi("group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsDroneCiPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/groups/group%2Fsub%2Fproject/integrations/drone-ci");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"enable_ssl_verification\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void droneCi_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() ->
                api().droneCi("group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsDroneCiPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void droneCi_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabGroupIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.droneCi("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void droneCi_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabGroupIntegrationsApi api = api();
        final GitLabGroupIntegrationsDroneCiPayload payload =
                GroupIntegrationsCatalogFixtures.groupIntegrationsDroneCiPayload();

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
                        "group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsEmailsOnPushPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/groups/group%2Fsub%2Fproject/integrations/emails-on-push");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"send_from_committer_email\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void emailsOnPush_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().emailsOnPush(
                        "group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsEmailsOnPushPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void emailsOnPush_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabGroupIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.emailsOnPush("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void emailsOnPush_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabGroupIntegrationsApi api = api();
        final GitLabGroupIntegrationsEmailsOnPushPayload payload =
                GroupIntegrationsCatalogFixtures.groupIntegrationsEmailsOnPushPayload();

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
                        "group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsExternalWikiPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/groups/group%2Fsub%2Fproject/integrations/external-wiki");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"external_wiki_url\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void externalWiki_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().externalWiki(
                        "group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsExternalWikiPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void externalWiki_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabGroupIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.externalWiki("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void externalWiki_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabGroupIntegrationsApi api = api();
        final GitLabGroupIntegrationsExternalWikiPayload payload =
                GroupIntegrationsCatalogFixtures.groupIntegrationsExternalWikiPayload();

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
                        GroupIntegrationsCatalogFixtures.groupIntegrationsGitlabSlackApplicationPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/groups/group%2Fsub%2Fproject/integrations/gitlab-slack-application");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"channel\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void gitlabSlackApplication_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().gitlabSlackApplication(
                        "group/sub/project",
                        GroupIntegrationsCatalogFixtures.groupIntegrationsGitlabSlackApplicationPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void gitlabSlackApplication_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabGroupIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.gitlabSlackApplication("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void gitlabSlackApplication_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabGroupIntegrationsApi api = api();
        final GitLabGroupIntegrationsGitlabSlackApplicationPayload payload =
                GroupIntegrationsCatalogFixtures.groupIntegrationsGitlabSlackApplicationPayload();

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
                    .isEqualTo("PUT /api/v4/groups/group%2Fsub%2Fproject/integrations/gitlab-slack-application");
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
        final GitLabGroupIntegrationsApi api = api();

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
                        "group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsGooglePlayPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/groups/group%2Fsub%2Fproject/integrations/google-play");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"package_name\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void googlePlay_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().googlePlay(
                        "group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsGooglePlayPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void googlePlay_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabGroupIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.googlePlay("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void googlePlay_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabGroupIntegrationsApi api = api();
        final GitLabGroupIntegrationsGooglePlayPayload payload =
                GroupIntegrationsCatalogFixtures.groupIntegrationsGooglePlayPayload();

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
                        "group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsHangoutsChatPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/groups/group%2Fsub%2Fproject/integrations/hangouts-chat");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"webhook\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void hangoutsChat_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().hangoutsChat(
                        "group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsHangoutsChatPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void hangoutsChat_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabGroupIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.hangoutsChat("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void hangoutsChat_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabGroupIntegrationsApi api = api();
        final GitLabGroupIntegrationsHangoutsChatPayload payload =
                GroupIntegrationsCatalogFixtures.groupIntegrationsHangoutsChatPayload();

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
                api().harbor("group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsHarborPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/groups/group%2Fsub%2Fproject/integrations/harbor");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"url\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void harbor_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() ->
                api().harbor("group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsHarborPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void harbor_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabGroupIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.harbor("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void harbor_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabGroupIntegrationsApi api = api();
        final GitLabGroupIntegrationsHarborPayload payload =
                GroupIntegrationsCatalogFixtures.groupIntegrationsHarborPayload();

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
                api().irker("group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsIrkerPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/groups/group%2Fsub%2Fproject/integrations/irker");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"server_host\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void irker_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() ->
                api().irker("group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsIrkerPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void irker_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabGroupIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.irker("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void irker_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabGroupIntegrationsApi api = api();
        final GitLabGroupIntegrationsIrkerPayload payload =
                GroupIntegrationsCatalogFixtures.groupIntegrationsIrkerPayload();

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
                api().jenkins("group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsJenkinsPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/groups/group%2Fsub%2Fproject/integrations/jenkins");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"enable_ssl_verification\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void jenkins_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() ->
                api().jenkins("group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsJenkinsPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void jenkins_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabGroupIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.jenkins("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void jenkins_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabGroupIntegrationsApi api = api();
        final GitLabGroupIntegrationsJenkinsPayload payload =
                GroupIntegrationsCatalogFixtures.groupIntegrationsJenkinsPayload();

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
                api().jira("group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsJiraPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/groups/group%2Fsub%2Fproject/integrations/jira");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"url\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void jira_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().jira("group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsJiraPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void jira_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabGroupIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.jira("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void jira_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabGroupIntegrationsApi api = api();
        final GitLabGroupIntegrationsJiraPayload payload =
                GroupIntegrationsCatalogFixtures.groupIntegrationsJiraPayload();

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
                        "group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsJiraCloudAppPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/groups/group%2Fsub%2Fproject/integrations/jira-cloud-app");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"jira_cloud_app_service_ids\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void jiraCloudApp_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().jiraCloudApp(
                        "group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsJiraCloudAppPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void jiraCloudApp_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabGroupIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.jiraCloudApp("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void jiraCloudApp_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabGroupIntegrationsApi api = api();
        final GitLabGroupIntegrationsJiraCloudAppPayload payload =
                GroupIntegrationsCatalogFixtures.groupIntegrationsJiraCloudAppPayload();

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
                    .isEqualTo("PUT /api/v4/groups/group%2Fsub%2Fproject/integrations/jira-cloud-app");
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
        final GitLabGroupIntegrationsApi api = api();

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
                api().linear("group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsLinearPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/groups/group%2Fsub%2Fproject/integrations/linear");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"workspace_url\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void linear_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() ->
                api().linear("group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsLinearPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void linear_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabGroupIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.linear("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void linear_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabGroupIntegrationsApi api = api();
        final GitLabGroupIntegrationsLinearPayload payload =
                GroupIntegrationsCatalogFixtures.groupIntegrationsLinearPayload();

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
                api().matrix("group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsMatrixPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/groups/group%2Fsub%2Fproject/integrations/matrix");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"hostname\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void matrix_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() ->
                api().matrix("group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsMatrixPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void matrix_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabGroupIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.matrix("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void matrix_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabGroupIntegrationsApi api = api();
        final GitLabGroupIntegrationsMatrixPayload payload =
                GroupIntegrationsCatalogFixtures.groupIntegrationsMatrixPayload();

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
                        GroupIntegrationsCatalogFixtures.groupIntegrationsMattermostSlashCommandsPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/groups/group%2Fsub%2Fproject/integrations/mattermost-slash-commands");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"token\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void mattermostSlashCommands_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().mattermostSlashCommands(
                        "group/sub/project",
                        GroupIntegrationsCatalogFixtures.groupIntegrationsMattermostSlashCommandsPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void mattermostSlashCommands_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabGroupIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.mattermostSlashCommands("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void mattermostSlashCommands_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabGroupIntegrationsApi api = api();
        final GitLabGroupIntegrationsMattermostSlashCommandsPayload payload =
                GroupIntegrationsCatalogFixtures.groupIntegrationsMattermostSlashCommandsPayload();

        final Throwable thrown = catchThrowable(() -> api.mattermostSlashCommands(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void packagist_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = api().packagist(
                        "group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsPackagistPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/groups/group%2Fsub%2Fproject/integrations/packagist");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"username\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void packagist_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().packagist(
                        "group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsPackagistPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void packagist_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabGroupIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.packagist("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void packagist_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabGroupIntegrationsApi api = api();
        final GitLabGroupIntegrationsPackagistPayload payload =
                GroupIntegrationsCatalogFixtures.groupIntegrationsPackagistPayload();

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
                api().phorge("group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsPhorgePayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/groups/group%2Fsub%2Fproject/integrations/phorge");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"project_url\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void phorge_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() ->
                api().phorge("group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsPhorgePayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void phorge_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabGroupIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.phorge("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void phorge_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabGroupIntegrationsApi api = api();
        final GitLabGroupIntegrationsPhorgePayload payload =
                GroupIntegrationsCatalogFixtures.groupIntegrationsPhorgePayload();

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
                        "group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsPipelinesEmailPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/groups/group%2Fsub%2Fproject/integrations/pipelines-email");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"recipients\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void pipelinesEmail_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().pipelinesEmail(
                        "group/sub/project",
                        GroupIntegrationsCatalogFixtures.groupIntegrationsPipelinesEmailPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void pipelinesEmail_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabGroupIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.pipelinesEmail("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void pipelinesEmail_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabGroupIntegrationsApi api = api();
        final GitLabGroupIntegrationsPipelinesEmailPayload payload =
                GroupIntegrationsCatalogFixtures.groupIntegrationsPipelinesEmailPayload();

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
                        "group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsPivotaltrackerPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/groups/group%2Fsub%2Fproject/integrations/pivotaltracker");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"token\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void pivotaltracker_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().pivotaltracker(
                        "group/sub/project",
                        GroupIntegrationsCatalogFixtures.groupIntegrationsPivotaltrackerPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void pivotaltracker_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabGroupIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.pivotaltracker("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void pivotaltracker_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabGroupIntegrationsApi api = api();
        final GitLabGroupIntegrationsPivotaltrackerPayload payload =
                GroupIntegrationsCatalogFixtures.groupIntegrationsPivotaltrackerPayload();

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
                api().pumble("group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsPumblePayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/groups/group%2Fsub%2Fproject/integrations/pumble");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"webhook\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void pumble_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() ->
                api().pumble("group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsPumblePayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void pumble_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabGroupIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.pumble("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void pumble_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabGroupIntegrationsApi api = api();
        final GitLabGroupIntegrationsPumblePayload payload =
                GroupIntegrationsCatalogFixtures.groupIntegrationsPumblePayload();

        final Throwable thrown = catchThrowable(() -> api.pumble(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void pushover_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = api().pushover(
                        "group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsPushoverPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/groups/group%2Fsub%2Fproject/integrations/pushover");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"api_key\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void pushover_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().pushover(
                        "group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsPushoverPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void pushover_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabGroupIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.pushover("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void pushover_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabGroupIntegrationsApi api = api();
        final GitLabGroupIntegrationsPushoverPayload payload =
                GroupIntegrationsCatalogFixtures.groupIntegrationsPushoverPayload();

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
                api().redmine("group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsRedminePayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/groups/group%2Fsub%2Fproject/integrations/redmine");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"project_url\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void redmine_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() ->
                api().redmine("group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsRedminePayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void redmine_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabGroupIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.redmine("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void redmine_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabGroupIntegrationsApi api = api();
        final GitLabGroupIntegrationsRedminePayload payload =
                GroupIntegrationsCatalogFixtures.groupIntegrationsRedminePayload();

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
                api().ewm("group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsEwmPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/groups/group%2Fsub%2Fproject/integrations/ewm");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"project_url\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void ewm_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().ewm("group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsEwmPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void ewm_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabGroupIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.ewm("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void ewm_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabGroupIntegrationsApi api = api();
        final GitLabGroupIntegrationsEwmPayload payload =
                GroupIntegrationsCatalogFixtures.groupIntegrationsEwmPayload();

        final Throwable thrown = catchThrowable(() -> api.ewm(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void youtrack_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = api().youtrack(
                        "group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsYoutrackPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/groups/group%2Fsub%2Fproject/integrations/youtrack");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"project_url\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void youtrack_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().youtrack(
                        "group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsYoutrackPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void youtrack_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabGroupIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.youtrack("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void youtrack_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabGroupIntegrationsApi api = api();
        final GitLabGroupIntegrationsYoutrackPayload payload =
                GroupIntegrationsCatalogFixtures.groupIntegrationsYoutrackPayload();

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
                api().clickup("group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsClickupPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/groups/group%2Fsub%2Fproject/integrations/clickup");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"project_url\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void clickup_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() ->
                api().clickup("group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsClickupPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void clickup_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabGroupIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.clickup("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void clickup_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabGroupIntegrationsApi api = api();
        final GitLabGroupIntegrationsClickupPayload payload =
                GroupIntegrationsCatalogFixtures.groupIntegrationsClickupPayload();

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
                api().slack("group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsSlackPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/groups/group%2Fsub%2Fproject/integrations/slack");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"webhook\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void slack_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() ->
                api().slack("group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsSlackPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void slack_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabGroupIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.slack("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void slack_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabGroupIntegrationsApi api = api();
        final GitLabGroupIntegrationsSlackPayload payload =
                GroupIntegrationsCatalogFixtures.groupIntegrationsSlackPayload();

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
                        "group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsMicrosoftTeamsPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/groups/group%2Fsub%2Fproject/integrations/microsoft-teams");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"webhook\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void microsoftTeams_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().microsoftTeams(
                        "group/sub/project",
                        GroupIntegrationsCatalogFixtures.groupIntegrationsMicrosoftTeamsPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void microsoftTeams_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabGroupIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.microsoftTeams("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void microsoftTeams_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabGroupIntegrationsApi api = api();
        final GitLabGroupIntegrationsMicrosoftTeamsPayload payload =
                GroupIntegrationsCatalogFixtures.groupIntegrationsMicrosoftTeamsPayload();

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
                        "group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsMattermostPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/groups/group%2Fsub%2Fproject/integrations/mattermost");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"webhook\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void mattermost_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().mattermost(
                        "group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsMattermostPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void mattermost_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabGroupIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.mattermost("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void mattermost_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabGroupIntegrationsApi api = api();
        final GitLabGroupIntegrationsMattermostPayload payload =
                GroupIntegrationsCatalogFixtures.groupIntegrationsMattermostPayload();

        final Throwable thrown = catchThrowable(() -> api.mattermost(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void teamcity_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = api().teamcity(
                        "group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsTeamcityPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/groups/group%2Fsub%2Fproject/integrations/teamcity");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"enable_ssl_verification\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void teamcity_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().teamcity(
                        "group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsTeamcityPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void teamcity_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabGroupIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.teamcity("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void teamcity_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabGroupIntegrationsApi api = api();
        final GitLabGroupIntegrationsTeamcityPayload payload =
                GroupIntegrationsCatalogFixtures.groupIntegrationsTeamcityPayload();

        final Throwable thrown = catchThrowable(() -> api.teamcity(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void telegram_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = api().telegram(
                        "group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsTelegramPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/groups/group%2Fsub%2Fproject/integrations/telegram");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"hostname\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void telegram_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().telegram(
                        "group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsTelegramPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void telegram_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabGroupIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.telegram("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void telegram_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabGroupIntegrationsApi api = api();
        final GitLabGroupIntegrationsTelegramPayload payload =
                GroupIntegrationsCatalogFixtures.groupIntegrationsTelegramPayload();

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
                        "group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsUnifyCircuitPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/groups/group%2Fsub%2Fproject/integrations/unify-circuit");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"webhook\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void unifyCircuit_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().unifyCircuit(
                        "group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsUnifyCircuitPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void unifyCircuit_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabGroupIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.unifyCircuit("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void unifyCircuit_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabGroupIntegrationsApi api = api();
        final GitLabGroupIntegrationsUnifyCircuitPayload payload =
                GroupIntegrationsCatalogFixtures.groupIntegrationsUnifyCircuitPayload();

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
                        "group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsWebexTeamsPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/groups/group%2Fsub%2Fproject/integrations/webex-teams");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"webhook\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void webexTeams_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().webexTeams(
                        "group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsWebexTeamsPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void webexTeams_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabGroupIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.webexTeams("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void webexTeams_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabGroupIntegrationsApi api = api();
        final GitLabGroupIntegrationsWebexTeamsPayload payload =
                GroupIntegrationsCatalogFixtures.groupIntegrationsWebexTeamsPayload();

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
                api().zentao("group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsZentaoPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/groups/group%2Fsub%2Fproject/integrations/zentao");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"url\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void zentao_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() ->
                api().zentao("group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsZentaoPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void zentao_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabGroupIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.zentao("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void zentao_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabGroupIntegrationsApi api = api();
        final GitLabGroupIntegrationsZentaoPayload payload =
                GroupIntegrationsCatalogFixtures.groupIntegrationsZentaoPayload();

        final Throwable thrown = catchThrowable(() -> api.zentao(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void squashTm_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result = api().squashTm(
                        "group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsSquashTmPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/groups/group%2Fsub%2Fproject/integrations/squash-tm");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"url\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void squashTm_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().squashTm(
                        "group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsSquashTmPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void squashTm_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabGroupIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.squashTm("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void squashTm_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabGroupIntegrationsApi api = api();
        final GitLabGroupIntegrationsSquashTmPayload payload =
                GroupIntegrationsCatalogFixtures.groupIntegrationsSquashTmPayload();

        final Throwable thrown = catchThrowable(() -> api.squashTm(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void github_shouldRefuse_whenTheTierIsTooLow() {
        final GitLabGroupIntegrationsApi lowTier =
                new GitLabGroupIntegrationsApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() ->
                lowTier.github("group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsGithubPayload()));

        assertThat(thrown).isInstanceOf(GitLabTierException.class);
    }

    @Test
    void github_shouldSendNoRequest_whenTheTierIsTooLow() throws Exception {
        final GitLabGroupIntegrationsApi lowTier =
                new GitLabGroupIntegrationsApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() ->
                lowTier.github("group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsGithubPayload()));

        GitLabApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void github_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result =
                api().github("group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsGithubPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/groups/group%2Fsub%2Fproject/integrations/github");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"token\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void github_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() ->
                api().github("group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsGithubPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void github_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabGroupIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.github("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void github_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabGroupIntegrationsApi api = api();
        final GitLabGroupIntegrationsGithubPayload payload =
                GroupIntegrationsCatalogFixtures.groupIntegrationsGithubPayload();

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
                        "group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsGitGuardianPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/groups/group%2Fsub%2Fproject/integrations/git-guardian");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"api_url\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void gitGuardian_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().gitGuardian(
                        "group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsGitGuardianPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void gitGuardian_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabGroupIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.gitGuardian("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void gitGuardian_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabGroupIntegrationsApi api = api();
        final GitLabGroupIntegrationsGitGuardianPayload payload =
                GroupIntegrationsCatalogFixtures.groupIntegrationsGitGuardianPayload();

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
                        "group/sub/project",
                        GroupIntegrationsCatalogFixtures.groupGoogleCloudArtifactRegistryPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "PUT /api/v4/groups/group%2Fsub%2Fproject/integrations/google-cloud-platform-artifact-registry");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"artifact_registry_project_id\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void googleCloudPlatformArtifactRegistry_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().googleCloudPlatformArtifactRegistry(
                        "group/sub/project",
                        GroupIntegrationsCatalogFixtures.groupGoogleCloudArtifactRegistryPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void googleCloudPlatformArtifactRegistry_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabGroupIntegrationsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.googleCloudPlatformArtifactRegistry("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void googleCloudPlatformArtifactRegistry_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitLabGroupIntegrationsApi api = api();
        final GitLabGroupGoogleCloudArtifactRegistryPayload payload =
                GroupIntegrationsCatalogFixtures.groupGoogleCloudArtifactRegistryPayload();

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
                        GroupIntegrationsCatalogFixtures.groupGoogleCloudWorkloadIdentityFederationPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "PUT /api/v4/groups/group%2Fsub%2Fproject/integrations/google-cloud-platform-workload-identity-federation");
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
                        GroupIntegrationsCatalogFixtures.groupGoogleCloudWorkloadIdentityFederationPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void googleCloudPlatformWorkloadIdentityFederation_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabGroupIntegrationsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.googleCloudPlatformWorkloadIdentityFederation("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void googleCloudPlatformWorkloadIdentityFederation_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitLabGroupIntegrationsApi api = api();
        final GitLabGroupGoogleCloudWorkloadIdentityFederationPayload payload =
                GroupIntegrationsCatalogFixtures.groupGoogleCloudWorkloadIdentityFederationPayload();

        final Throwable thrown =
                catchThrowable(() -> api.googleCloudPlatformWorkloadIdentityFederation(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void workday_shouldRefuse_whenTheTierIsTooLow() {
        final GitLabGroupIntegrationsApi lowTier =
                new GitLabGroupIntegrationsApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.workday(
                "group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsWorkdayPayload()));

        assertThat(thrown).isInstanceOf(GitLabTierException.class);
    }

    @Test
    void workday_shouldSendNoRequest_whenTheTierIsTooLow() throws Exception {
        final GitLabGroupIntegrationsApi lowTier =
                new GitLabGroupIntegrationsApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.workday(
                "group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsWorkdayPayload()));

        GitLabApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void workday_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitLabIntegrationBasic.class, "integration-basic.json")));

        final GitLabIntegrationBasic result =
                api().workday("group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsWorkdayPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/groups/group%2Fsub%2Fproject/integrations/workday");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"people_report_url\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void workday_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() ->
                api().workday("group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsWorkdayPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void workday_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabGroupIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.workday("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void workday_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabGroupIntegrationsApi api = api();
        final GitLabGroupIntegrationsWorkdayPayload payload =
                GroupIntegrationsCatalogFixtures.groupIntegrationsWorkdayPayload();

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
                api().mockCi("group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsMockCiPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/groups/group%2Fsub%2Fproject/integrations/mock-ci");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"enable_ssl_verification\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void mockCi_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() ->
                api().mockCi("group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsMockCiPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void mockCi_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabGroupIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.mockCi("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void mockCi_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabGroupIntegrationsApi api = api();
        final GitLabGroupIntegrationsMockCiPayload payload =
                GroupIntegrationsCatalogFixtures.groupIntegrationsMockCiPayload();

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
                        "group/sub/project", GroupIntegrationsCatalogFixtures.groupIntegrationsMockMonitoringPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integrationBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/groups/group%2Fsub%2Fproject/integrations/mock-monitoring");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"use_inherited_settings\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void mockMonitoring_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().mockMonitoring(
                        "group/sub/project",
                        GroupIntegrationsCatalogFixtures.groupIntegrationsMockMonitoringPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void mockMonitoring_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabGroupIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.mockMonitoring("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void mockMonitoring_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabGroupIntegrationsApi api = api();
        final GitLabGroupIntegrationsMockMonitoringPayload payload =
                GroupIntegrationsCatalogFixtures.groupIntegrationsMockMonitoringPayload();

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
                    .isEqualTo("PUT /api/v4/groups/group%2Fsub%2Fproject/integrations/mock-monitoring");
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
        final GitLabGroupIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.mockMonitoring(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void get_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitLabIntegration.class, "integration.json")));

        final Optional<GitLabIntegration> result =
                api().get("group/sub/project", GitLabGroupIntegrationsGetSlug.APPLE_APP_STORE);
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(CommonCatalogFixtures.integration());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/groups/group%2Fsub%2Fproject/integrations/apple-app-store");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void get_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitLabIntegration> result =
                api().get("group/sub/project", GitLabGroupIntegrationsGetSlug.APPLE_APP_STORE);

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void get_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabGroupIntegrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.get(value, GitLabGroupIntegrationsGetSlug.APPLE_APP_STORE));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void delete_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().delete("group/sub/project", GitLabGroupIntegrationsDeleteSlug.APPLE_APP_STORE);

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("DELETE /api/v4/groups/group%2Fsub%2Fproject/integrations/apple-app-store");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void delete_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().delete("group/sub/project", GitLabGroupIntegrationsDeleteSlug.APPLE_APP_STORE));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void delete_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabGroupIntegrationsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.delete(value, GitLabGroupIntegrationsDeleteSlug.APPLE_APP_STORE));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }
}
