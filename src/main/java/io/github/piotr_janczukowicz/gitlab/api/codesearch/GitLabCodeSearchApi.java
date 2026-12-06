package io.github.piotr_janczukowicz.gitlab.api.codesearch;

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

public final class GitLabCodeSearchApi extends GitLabResourceApi {
    private static final PathTemplate INDEX_PROJECT = PathTemplate.of("/admin/zoekt/projects/{project_id}/index");
    private static final PathTemplate UPDATE_NAMESPACE = PathTemplate.of("/admin/zoekt/namespaces/{id}");
    private static final PathTemplate LIST_SHARDS = PathTemplate.of("/admin/zoekt/shards");
    private static final PathTemplate LIST_SHARDS_INDEXED_NAMESPACES =
            PathTemplate.of("/admin/zoekt/shards/{node_id}/indexed_namespaces");
    private static final PathTemplate UPDATE_SHARDS_INDEXED_NAMESPACE =
            PathTemplate.of("/admin/zoekt/shards/{node_id}/indexed_namespaces/{namespace_id}");
    private static final JsonType<List<GitLabSearchZoektNode>> SEARCH_ZOEKT_NODE_LIST_TYPE =
            JsonTypes.listOf(GitLabSearchZoektNode.class);
    private static final JsonType<List<GitLabSearchZoektIndexedNamespace>> SEARCH_ZOEKT_INDEXED_NAMESPACE_LIST_TYPE =
            JsonTypes.listOf(GitLabSearchZoektIndexedNamespace.class);

    public GitLabCodeSearchApi(final GitLabCaller caller) {
        super(caller);
    }

    /**
     * Index project ({@code PUT /admin/zoekt/projects/{project_id}/index}).
     *
     * @param projectId the project id
     * @return the resource
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabSearchZoektProjectIndexSuccess indexProject(final long projectId) throws IOException {
        return caller.fetch(put(INDEX_PROJECT, projectId), GitLabSearchZoektProjectIndexSuccess.class);
    }

    /**
     * Update namespace ({@code PATCH /admin/zoekt/namespaces/{id}}).
     *
     * @param id the id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabSearchZoektIndexedNamespace updateNamespace(
            final String id, final GitLabCodeSearchUpdateNamespacePayload payload) throws IOException {
        requireNotBlank(id, "id");
        requireNonNull(payload, "payload");
        return caller.fetch(caller.json(patch(UPDATE_NAMESPACE, id), payload), GitLabSearchZoektIndexedNamespace.class);
    }

    /**
     * Update namespace ({@code PATCH /admin/zoekt/namespaces/{id}}).
     *
     * @param id the id
     * @return the resource
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabSearchZoektIndexedNamespace updateNamespace(final String id) throws IOException {
        requireNotBlank(id, "id");
        return caller.fetch(patch(UPDATE_NAMESPACE, id), GitLabSearchZoektIndexedNamespace.class);
    }

    /**
     * List shards ({@code GET /admin/zoekt/shards}).
     *
     * @return the items
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public List<GitLabSearchZoektNode> listShards() throws IOException {
        return caller.fetch(get(LIST_SHARDS), SEARCH_ZOEKT_NODE_LIST_TYPE);
    }

    /**
     * List shards indexed namespaces ({@code GET /admin/zoekt/shards/{node_id}/indexed_namespaces}).
     *
     * @param nodeId the node id
     * @return the items
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public List<GitLabSearchZoektIndexedNamespace> listShardsIndexedNamespaces(final long nodeId) throws IOException {
        return caller.fetch(get(LIST_SHARDS_INDEXED_NAMESPACES, nodeId), SEARCH_ZOEKT_INDEXED_NAMESPACE_LIST_TYPE);
    }

    /**
     * Update shards indexed namespace ({@code PUT /admin/zoekt/shards/{node_id}/indexed_namespaces/{namespace_id}}).
     *
     * @param nodeId the node id
     * @param namespaceId the namespace id
     * @param payload the request body
     * @return the resource
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabSearchZoektIndexedNamespace updateShardsIndexedNamespace(
            final long nodeId,
            final long namespaceId,
            final GitLabCodeSearchUpdateShardsIndexedNamespacePayload payload)
            throws IOException {
        requireNonNull(payload, "payload");
        return caller.fetch(
                caller.json(put(UPDATE_SHARDS_INDEXED_NAMESPACE, nodeId, namespaceId), payload),
                GitLabSearchZoektIndexedNamespace.class);
    }

    /**
     * Update shards indexed namespace ({@code PUT /admin/zoekt/shards/{node_id}/indexed_namespaces/{namespace_id}}).
     *
     * @param nodeId the node id
     * @param namespaceId the namespace id
     * @return the resource
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabSearchZoektIndexedNamespace updateShardsIndexedNamespace(final long nodeId, final long namespaceId)
            throws IOException {
        return caller.fetch(
                put(UPDATE_SHARDS_INDEXED_NAMESPACE, nodeId, namespaceId), GitLabSearchZoektIndexedNamespace.class);
    }

    /**
     * Delete shards indexed namespace ({@code DELETE /admin/zoekt/shards/{node_id}/indexed_namespaces/{namespace_id}}).
     *
     * @param nodeId the node id
     * @param namespaceId the namespace id
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public void deleteShardsIndexedNamespace(final long nodeId, final long namespaceId) throws IOException {
        caller.send(delete(UPDATE_SHARDS_INDEXED_NAMESPACE, nodeId, namespaceId));
    }
}
