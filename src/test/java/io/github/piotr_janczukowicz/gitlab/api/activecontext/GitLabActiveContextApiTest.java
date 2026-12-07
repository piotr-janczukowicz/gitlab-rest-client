package io.github.piotr_janczukowicz.gitlab.api.activecontext;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.gitlab.client.exception.GitLabNotFoundException;
import io.github.piotr_janczukowicz.gitlab.test.GitLabApiTestClients;
import io.github.piotr_janczukowicz.http.HttpRequest;
import io.github.piotr_janczukowicz.http.transport.HttpTransport;
import io.github.piotr_janczukowicz.test.http.HttpTransportMocks;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

@UnitTest
class GitLabActiveContextApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitLabActiveContextApi api() {
        return new GitLabActiveContextApi(GitLabApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitLabActiveContextApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void listConnections_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitLabAiActiveContextConnection.class, "ai-active-context-connection.json")
                                + "]"));

        final List<GitLabAiActiveContextConnection> result = api().listConnections();
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).containsExactly(ActiveContextCatalogFixtures.aiActiveContextConnection());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/admin/active_context/connections");
        });
    }

    @Test
    void activateConnection_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitLabAiActiveContextConnection.class, "ai-active-context-connection.json")));

        final GitLabAiActiveContextConnection result =
                api().activateConnection(ActiveContextCatalogFixtures.activeContextActivateConnectionPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ActiveContextCatalogFixtures.aiActiveContextConnection());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/admin/active_context/connections/activate");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"connection_id\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void activateConnection_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().activateConnection(ActiveContextCatalogFixtures.activeContextActivateConnectionPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void activateConnection_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabActiveContextApi api = api();

        final Throwable thrown = catchThrowable(() -> api.activateConnection(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deactivateConnection_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitLabAiActiveContextConnection.class, "ai-active-context-connection.json")));

        final GitLabAiActiveContextConnection result =
                api().deactivateConnection(ActiveContextCatalogFixtures.activeContextDeactivateConnectionPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ActiveContextCatalogFixtures.aiActiveContextConnection());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/admin/active_context/connections/deactivate");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"connection_id\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void deactivateConnection_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() ->
                api().deactivateConnection(ActiveContextCatalogFixtures.activeContextDeactivateConnectionPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void deactivateConnection_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabActiveContextApi api = api();

        final Throwable thrown = catchThrowable(() -> api.deactivateConnection(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deactivateConnectionWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitLabAiActiveContextConnection.class, "ai-active-context-connection.json")));

        final GitLabAiActiveContextConnection result = api().deactivateConnection();
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ActiveContextCatalogFixtures.aiActiveContextConnection());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/admin/active_context/connections/deactivate");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deactivateConnectionWithoutBody_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().deactivateConnection());

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void updateCollection_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitLabAiActiveContextCollection.class, "ai-active-context-collection.json")));

        final GitLabAiActiveContextCollection result = api().updateCollection(
                        "group/sub/project", ActiveContextCatalogFixtures.activeContextUpdateCollectionPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ActiveContextCatalogFixtures.aiActiveContextCollection());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/admin/active_context/collections/group%2Fsub%2Fproject");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"queue_shard_count\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updateCollection_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updateCollection(
                        "group/sub/project", ActiveContextCatalogFixtures.activeContextUpdateCollectionPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void updateCollection_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabActiveContextApi api = api();

        final Throwable thrown = catchThrowable(() -> api.updateCollection("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateCollection_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabActiveContextApi api = api();
        final GitLabActiveContextUpdateCollectionPayload payload =
                ActiveContextCatalogFixtures.activeContextUpdateCollectionPayload();

        final Throwable thrown = catchThrowable(() -> api.updateCollection(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateCollectionWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitLabAiActiveContextCollection.class, "ai-active-context-collection.json")));

        final GitLabAiActiveContextCollection result = api().updateCollection("group/sub/project");
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ActiveContextCatalogFixtures.aiActiveContextCollection());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/admin/active_context/collections/group%2Fsub%2Fproject");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void updateCollectionWithoutBody_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updateCollection("group/sub/project"));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateCollectionWithoutBody_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabActiveContextApi api = api();

        final Throwable thrown = catchThrowable(() -> api.updateCollection(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteDeadQueue_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteDeadQueue();

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("DELETE /api/v4/admin/active_context/dead_queue");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteDeadQueue_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().deleteDeadQueue());

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void replayDeadQueue_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().replayDeadQueue(ActiveContextCatalogFixtures.activeContextReplayDeadQueuePayload());

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("POST /api/v4/admin/active_context/dead_queue/replay");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"source_queue\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void replayDeadQueue_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().replayDeadQueue(ActiveContextCatalogFixtures.activeContextReplayDeadQueuePayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void replayDeadQueue_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabActiveContextApi api = api();

        final Throwable thrown = catchThrowable(() -> api.replayDeadQueue(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateCodeEnabledNamespace_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitLabAiActiveContextCodeEnabledNamespace.class,
                                "ai-active-context-code-enabled-namespace.json")));

        final GitLabAiActiveContextCodeEnabledNamespace result = api().updateCodeEnabledNamespace(
                        ActiveContextCatalogFixtures.activeContextUpdateCodeEnabledNamespacePayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ActiveContextCatalogFixtures.aiActiveContextCodeEnabledNamespace());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/admin/active_context/code/enabled_namespaces");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"namespace_id\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updateCodeEnabledNamespace_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updateCodeEnabledNamespace(
                        ActiveContextCatalogFixtures.activeContextUpdateCodeEnabledNamespacePayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void updateCodeEnabledNamespace_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabActiveContextApi api = api();

        final Throwable thrown = catchThrowable(() -> api.updateCodeEnabledNamespace(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }
}
