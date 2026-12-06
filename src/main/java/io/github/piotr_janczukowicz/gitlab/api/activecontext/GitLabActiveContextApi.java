package io.github.piotr_janczukowicz.gitlab.api.activecontext;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.gitlab.client.GitLabCaller;
import io.github.piotr_janczukowicz.gitlab.client.GitLabResourceApi;
import io.github.piotr_janczukowicz.gitlab.client.exception.GitLabApiException;
import io.github.piotr_janczukowicz.json.JsonType;
import io.github.piotr_janczukowicz.json.JsonTypes;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;
import java.util.List;

public final class GitLabActiveContextApi extends GitLabResourceApi {
    private static final String PARAM_PAYLOAD = "payload";
    private static final PathTemplate LIST_CONNECTIONS = PathTemplate.of("/admin/active_context/connections");
    private static final PathTemplate ACTIVATE_CONNECTION =
            PathTemplate.of("/admin/active_context/connections/activate");
    private static final PathTemplate DEACTIVATE_CONNECTION =
            PathTemplate.of("/admin/active_context/connections/deactivate");
    private static final PathTemplate UPDATE_COLLECTION = PathTemplate.of("/admin/active_context/collections/{id}");
    private static final PathTemplate DELETE_DEAD_QUEUE = PathTemplate.of("/admin/active_context/dead_queue");
    private static final PathTemplate REPLAY_DEAD_QUEUE = PathTemplate.of("/admin/active_context/dead_queue/replay");
    private static final PathTemplate UPDATE_CODE_ENABLED_NAMESPACE =
            PathTemplate.of("/admin/active_context/code/enabled_namespaces");
    private static final JsonType<List<GitLabAiActiveContextConnection>> AI_ACTIVE_CONTEXT_CONNECTION_LIST_TYPE =
            JsonTypes.listOf(GitLabAiActiveContextConnection.class);

    public GitLabActiveContextApi(final GitLabCaller caller) {
        super(caller);
    }

    /**
     * List connections ({@code GET /admin/active_context/connections}).
     *
     * @return the items
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public List<GitLabAiActiveContextConnection> listConnections() throws IOException {
        return caller.fetch(get(LIST_CONNECTIONS), AI_ACTIVE_CONTEXT_CONNECTION_LIST_TYPE);
    }

    /**
     * Activate connection ({@code PUT /admin/active_context/connections/activate}).
     *
     * @param payload the request body
     * @return the resource
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabAiActiveContextConnection activateConnection(
            final GitLabActiveContextActivateConnectionPayload payload) throws IOException {
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(caller.json(put(ACTIVATE_CONNECTION), payload), GitLabAiActiveContextConnection.class);
    }

    /**
     * Deactivate connection ({@code PUT /admin/active_context/connections/deactivate}).
     *
     * @param payload the request body
     * @return the resource
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabAiActiveContextConnection deactivateConnection(
            final GitLabActiveContextDeactivateConnectionPayload payload) throws IOException {
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(caller.json(put(DEACTIVATE_CONNECTION), payload), GitLabAiActiveContextConnection.class);
    }

    /**
     * Deactivate connection ({@code PUT /admin/active_context/connections/deactivate}).
     *
     * @return the resource
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabAiActiveContextConnection deactivateConnection() throws IOException {
        return caller.fetch(put(DEACTIVATE_CONNECTION), GitLabAiActiveContextConnection.class);
    }

    /**
     * Update collection ({@code PUT /admin/active_context/collections/{id}}).
     *
     * @param id the id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabAiActiveContextCollection updateCollection(
            final String id, final GitLabActiveContextUpdateCollectionPayload payload) throws IOException {
        requireNotBlank(id, "id");
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(caller.json(put(UPDATE_COLLECTION, id), payload), GitLabAiActiveContextCollection.class);
    }

    /**
     * Update collection ({@code PUT /admin/active_context/collections/{id}}).
     *
     * @param id the id
     * @return the resource
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabAiActiveContextCollection updateCollection(final String id) throws IOException {
        requireNotBlank(id, "id");
        return caller.fetch(put(UPDATE_COLLECTION, id), GitLabAiActiveContextCollection.class);
    }

    /**
     * Delete dead queue ({@code DELETE /admin/active_context/dead_queue}).
     *
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public void deleteDeadQueue() throws IOException {
        caller.send(delete(DELETE_DEAD_QUEUE));
    }

    /**
     * Replay dead queue ({@code POST /admin/active_context/dead_queue/replay}).
     *
     * @param payload the request body
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public void replayDeadQueue(final GitLabActiveContextReplayDeadQueuePayload payload) throws IOException {
        requireNonNull(payload, PARAM_PAYLOAD);
        caller.send(caller.json(post(REPLAY_DEAD_QUEUE), payload));
    }

    /**
     * Update code enabled namespace ({@code PUT /admin/active_context/code/enabled_namespaces}).
     *
     * @param payload the request body
     * @return the resource
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabAiActiveContextCodeEnabledNamespace updateCodeEnabledNamespace(
            final GitLabActiveContextUpdateCodeEnabledNamespacePayload payload) throws IOException {
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(put(UPDATE_CODE_ENABLED_NAMESPACE), payload),
                GitLabAiActiveContextCodeEnabledNamespace.class);
    }
}
