package io.github.piotr_janczukowicz.gitlab.api.activecontext;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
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
import io.github.piotr_janczukowicz.testsupport.IoConsumer;
import io.github.piotr_janczukowicz.testsupport.IoFunction;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.io.IOException;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitLabActiveContextApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabActiveContextApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabActiveContextApi(GitLabCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitLabActiveContextApi> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            request.accept(new GitLabActiveContextApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void listConnections_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/admin/active_context/connections",
                GitLabApiStubSupport.okJson("["
                        + FileUtils.readString(
                                GitLabAiActiveContextConnection.class, "ai-active-context-connection.json")
                        + "]"));

        final List<GitLabAiActiveContextConnection> result = call(GitLabActiveContextApi::listConnections);

        assertThat(result).containsExactly(ActiveContextCatalogFixtures.aiActiveContextConnection());
        HTTP.verifyRequested(GET, "/api/v4/admin/active_context/connections");
        HTTP.verifyAbsentBody(GET, "/api/v4/admin/active_context/connections");
    }

    @Test
    void activateConnection_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/admin/active_context/connections/activate",
                GitLabApiStubSupport.okJson(FileUtils.readString(
                        GitLabAiActiveContextConnection.class, "ai-active-context-connection.json")));

        final GitLabAiActiveContextConnection result = call(
                api -> api.activateConnection(ActiveContextCatalogFixtures.activeContextActivateConnectionPayload()));

        assertThat(result).isEqualTo(ActiveContextCatalogFixtures.aiActiveContextConnection());
        HTTP.verifyRequested(PUT, "/api/v4/admin/active_context/connections/activate");
        HTTP.verifyBody(
                PUT,
                "/api/v4/admin/active_context/connections/activate",
                GitLabApiStubSupport.json(ActiveContextCatalogFixtures.activeContextActivateConnectionPayload()));
        HTTP.verifyHeader(PUT, "/api/v4/admin/active_context/connections/activate", "Content-Type", "application/json");
    }

    @Test
    void activateConnection_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/admin/active_context/connections/activate", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabActiveContextApi, Object> request =
                api -> api.activateConnection(ActiveContextCatalogFixtures.activeContextActivateConnectionPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/admin/active_context/connections/activate");
    }

    @Test
    void deactivateConnection_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/admin/active_context/connections/deactivate",
                GitLabApiStubSupport.okJson(FileUtils.readString(
                        GitLabAiActiveContextConnection.class, "ai-active-context-connection.json")));

        final GitLabAiActiveContextConnection result = call(api ->
                api.deactivateConnection(ActiveContextCatalogFixtures.activeContextDeactivateConnectionPayload()));

        assertThat(result).isEqualTo(ActiveContextCatalogFixtures.aiActiveContextConnection());
        HTTP.verifyRequested(PUT, "/api/v4/admin/active_context/connections/deactivate");
        HTTP.verifyBody(
                PUT,
                "/api/v4/admin/active_context/connections/deactivate",
                GitLabApiStubSupport.json(ActiveContextCatalogFixtures.activeContextDeactivateConnectionPayload()));
        HTTP.verifyHeader(
                PUT, "/api/v4/admin/active_context/connections/deactivate", "Content-Type", "application/json");
    }

    @Test
    void deactivateConnection_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/admin/active_context/connections/deactivate", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabActiveContextApi, Object> request = api ->
                api.deactivateConnection(ActiveContextCatalogFixtures.activeContextDeactivateConnectionPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/admin/active_context/connections/deactivate");
    }

    @Test
    void deactivateConnectionWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/admin/active_context/connections/deactivate",
                GitLabApiStubSupport.okJson(FileUtils.readString(
                        GitLabAiActiveContextConnection.class, "ai-active-context-connection.json")));

        final GitLabAiActiveContextConnection result = call(GitLabActiveContextApi::deactivateConnection);

        assertThat(result).isEqualTo(ActiveContextCatalogFixtures.aiActiveContextConnection());
        HTTP.verifyRequested(PUT, "/api/v4/admin/active_context/connections/deactivate");
        HTTP.verifyAbsentBody(PUT, "/api/v4/admin/active_context/connections/deactivate");
    }

    @Test
    void deactivateConnectionWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/admin/active_context/connections/deactivate", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabActiveContextApi, Object> request = GitLabActiveContextApi::deactivateConnection;

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/admin/active_context/connections/deactivate");
    }

    @Test
    void updateCollection_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/admin/active_context/collections/group%2Fsub%2Fproject",
                GitLabApiStubSupport.okJson(FileUtils.readString(
                        GitLabAiActiveContextCollection.class, "ai-active-context-collection.json")));

        final GitLabAiActiveContextCollection result = call(api -> api.updateCollection(
                "group/sub/project", ActiveContextCatalogFixtures.activeContextUpdateCollectionPayload()));

        assertThat(result).isEqualTo(ActiveContextCatalogFixtures.aiActiveContextCollection());
        HTTP.verifyRequested(PUT, "/api/v4/admin/active_context/collections/group%2Fsub%2Fproject");
        HTTP.verifyBody(
                PUT,
                "/api/v4/admin/active_context/collections/group%2Fsub%2Fproject",
                GitLabApiStubSupport.json(ActiveContextCatalogFixtures.activeContextUpdateCollectionPayload()));
        HTTP.verifyHeader(
                PUT,
                "/api/v4/admin/active_context/collections/group%2Fsub%2Fproject",
                "Content-Type",
                "application/json");
    }

    @Test
    void updateCollection_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT, "/api/v4/admin/active_context/collections/group%2Fsub%2Fproject", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabActiveContextApi, Object> request = api -> api.updateCollection(
                "group/sub/project", ActiveContextCatalogFixtures.activeContextUpdateCollectionPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/admin/active_context/collections/group%2Fsub%2Fproject");
    }

    @Test
    void updateCollectionWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/admin/active_context/collections/group%2Fsub%2Fproject",
                GitLabApiStubSupport.okJson(FileUtils.readString(
                        GitLabAiActiveContextCollection.class, "ai-active-context-collection.json")));

        final GitLabAiActiveContextCollection result = call(api -> api.updateCollection("group/sub/project"));

        assertThat(result).isEqualTo(ActiveContextCatalogFixtures.aiActiveContextCollection());
        HTTP.verifyRequested(PUT, "/api/v4/admin/active_context/collections/group%2Fsub%2Fproject");
        HTTP.verifyAbsentBody(PUT, "/api/v4/admin/active_context/collections/group%2Fsub%2Fproject");
    }

    @Test
    void updateCollectionWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT, "/api/v4/admin/active_context/collections/group%2Fsub%2Fproject", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabActiveContextApi, Object> request = api -> api.updateCollection("group/sub/project");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/admin/active_context/collections/group%2Fsub%2Fproject");
    }

    @Test
    void deleteDeadQueue_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/api/v4/admin/active_context/dead_queue", GitLabApiStubSupport.noContent());

        run(GitLabActiveContextApi::deleteDeadQueue);

        HTTP.verifyRequested(DELETE, "/api/v4/admin/active_context/dead_queue");
        HTTP.verifyAbsentBody(DELETE, "/api/v4/admin/active_context/dead_queue");
    }

    @Test
    void deleteDeadQueue_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/api/v4/admin/active_context/dead_queue", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabActiveContextApi> request = GitLabActiveContextApi::deleteDeadQueue;

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/api/v4/admin/active_context/dead_queue");
    }

    @Test
    void replayDeadQueue_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(POST, "/api/v4/admin/active_context/dead_queue/replay", GitLabApiStubSupport.noContent());

        run(api -> api.replayDeadQueue(ActiveContextCatalogFixtures.activeContextReplayDeadQueuePayload()));

        HTTP.verifyRequested(POST, "/api/v4/admin/active_context/dead_queue/replay");
        HTTP.verifyBody(
                POST,
                "/api/v4/admin/active_context/dead_queue/replay",
                GitLabApiStubSupport.json(ActiveContextCatalogFixtures.activeContextReplayDeadQueuePayload()));
        HTTP.verifyHeader(POST, "/api/v4/admin/active_context/dead_queue/replay", "Content-Type", "application/json");
    }

    @Test
    void replayDeadQueue_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/admin/active_context/dead_queue/replay", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabActiveContextApi> request =
                api -> api.replayDeadQueue(ActiveContextCatalogFixtures.activeContextReplayDeadQueuePayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/admin/active_context/dead_queue/replay");
    }

    @Test
    void updateCodeEnabledNamespace_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/admin/active_context/code/enabled_namespaces",
                GitLabApiStubSupport.okJson(FileUtils.readString(
                        GitLabAiActiveContextCodeEnabledNamespace.class,
                        "ai-active-context-code-enabled-namespace.json")));

        final GitLabAiActiveContextCodeEnabledNamespace result = call(api -> api.updateCodeEnabledNamespace(
                ActiveContextCatalogFixtures.activeContextUpdateCodeEnabledNamespacePayload()));

        assertThat(result).isEqualTo(ActiveContextCatalogFixtures.aiActiveContextCodeEnabledNamespace());
        HTTP.verifyRequested(PUT, "/api/v4/admin/active_context/code/enabled_namespaces");
        HTTP.verifyBody(
                PUT,
                "/api/v4/admin/active_context/code/enabled_namespaces",
                GitLabApiStubSupport.json(
                        ActiveContextCatalogFixtures.activeContextUpdateCodeEnabledNamespacePayload()));
        HTTP.verifyHeader(
                PUT, "/api/v4/admin/active_context/code/enabled_namespaces", "Content-Type", "application/json");
    }

    @Test
    void updateCodeEnabledNamespace_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/admin/active_context/code/enabled_namespaces", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabActiveContextApi, Object> request = api -> api.updateCodeEnabledNamespace(
                ActiveContextCatalogFixtures.activeContextUpdateCodeEnabledNamespacePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/admin/active_context/code/enabled_namespaces");
    }
}
