package io.github.piotr_janczukowicz.gitlab.api.offlinetransfers;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.api.common.GitLabBulkImport;
import io.github.piotr_janczukowicz.gitlab.client.GitLabCaller;
import io.github.piotr_janczukowicz.gitlab.client.GitLabListSpec;
import io.github.piotr_janczukowicz.gitlab.client.GitLabResourceApi;
import io.github.piotr_janczukowicz.gitlab.client.exception.GitLabApiException;
import io.github.piotr_janczukowicz.gitlab.pagination.GitLabPage;
import io.github.piotr_janczukowicz.gitlab.pagination.GitLabPageRequest;
import io.github.piotr_janczukowicz.json.JsonType;
import io.github.piotr_janczukowicz.json.JsonTypes;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;
import java.util.List;
import java.util.Optional;

public final class GitLabOfflineTransfersApi extends GitLabResourceApi {
    private static final PathTemplate LIST_EXPORTS = PathTemplate.of("/offline_exports");
    private static final PathTemplate CANCEL = PathTemplate.of("/offline_exports/{id}/cancel");
    private static final PathTemplate GET = PathTemplate.of("/offline_exports/{id}");
    private static final PathTemplate LIST_IMPORTS = PathTemplate.of("/offline_imports");
    private static final JsonType<List<GitLabImportOfflineExport>> IMPORT_OFFLINE_EXPORT_LIST_TYPE =
            JsonTypes.listOf(GitLabImportOfflineExport.class);
    private static final JsonType<List<GitLabImportOfflineImport>> IMPORT_OFFLINE_IMPORT_LIST_TYPE =
            JsonTypes.listOf(GitLabImportOfflineImport.class);
    private static final GitLabListSpec<GitLabImportOfflineExport> IMPORT_OFFLINE_EXPORT_SPEC =
            GitLabListSpec.pages(IMPORT_OFFLINE_EXPORT_LIST_TYPE);
    private static final GitLabListSpec<GitLabImportOfflineImport> IMPORT_OFFLINE_IMPORT_SPEC =
            GitLabListSpec.pages(IMPORT_OFFLINE_IMPORT_LIST_TYPE);

    public GitLabOfflineTransfersApi(final GitLabCaller caller) {
        super(caller);
    }

    /**
     * List exports ({@code GET /offline_exports}).
     *
     * @return the first page; the others are requested when they are asked for
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabImportOfflineExport> listExports() throws IOException {
        return listExports(GitLabOfflineTransfersListExportsFilter.empty(), GitLabPageRequest.byPage());
    }

    /**
     * List exports ({@code GET /offline_exports}).
     *
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabImportOfflineExport> listExports(final GitLabPageRequest request) throws IOException {
        return listExports(GitLabOfflineTransfersListExportsFilter.empty(), request);
    }

    /**
     * List exports ({@code GET /offline_exports}).
     *
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabImportOfflineExport> listExports(final GitLabOfflineTransfersListExportsFilter filter)
            throws IOException {
        return listExports(filter, GitLabPageRequest.byPage());
    }

    /**
     * List exports ({@code GET /offline_exports}).
     *
     * @param filter the optional query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabImportOfflineExport> listExports(
            final GitLabOfflineTransfersListExportsFilter filter, final GitLabPageRequest request) throws IOException {
        requireNonNull(filter, "filter");
        requireNonNull(request, "request");
        return list(LIST_EXPORTS, filter.toQueryParameters(), request, IMPORT_OFFLINE_EXPORT_SPEC);
    }

    /**
     * Create exports ({@code POST /offline_exports}).
     *
     * @param payload the request body
     * @return the resource
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabImportOfflineExport createExports(final GitLabOfflineTransfersCreateExportsPayload payload)
            throws IOException {
        requireNonNull(payload, "payload");
        return caller.fetch(caller.json(post(LIST_EXPORTS), payload), GitLabImportOfflineExport.class);
    }

    /**
     * Cancel ({@code POST /offline_exports/{id}/cancel}).
     *
     * @param id the id
     * @return the resource
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabImportOfflineExport cancel(final long id) throws IOException {
        return caller.fetch(post(CANCEL, id), GitLabImportOfflineExport.class);
    }

    /**
     * Get ({@code GET /offline_exports/{id}}).
     *
     * @param id the id
     * @return the resource, or empty when GitLab answers 404
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public Optional<GitLabImportOfflineExport> get(final long id) throws IOException {
        return caller.find(get(GET, id), GitLabImportOfflineExport.class);
    }

    /**
     * List imports ({@code GET /offline_imports}).
     *
     * @return the first page; the others are requested when they are asked for
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabImportOfflineImport> listImports() throws IOException {
        return listImports(GitLabOfflineTransfersListImportsFilter.empty(), GitLabPageRequest.byPage());
    }

    /**
     * List imports ({@code GET /offline_imports}).
     *
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabImportOfflineImport> listImports(final GitLabPageRequest request) throws IOException {
        return listImports(GitLabOfflineTransfersListImportsFilter.empty(), request);
    }

    /**
     * List imports ({@code GET /offline_imports}).
     *
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabImportOfflineImport> listImports(final GitLabOfflineTransfersListImportsFilter filter)
            throws IOException {
        return listImports(filter, GitLabPageRequest.byPage());
    }

    /**
     * List imports ({@code GET /offline_imports}).
     *
     * @param filter the optional query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabImportOfflineImport> listImports(
            final GitLabOfflineTransfersListImportsFilter filter, final GitLabPageRequest request) throws IOException {
        requireNonNull(filter, "filter");
        requireNonNull(request, "request");
        return list(LIST_IMPORTS, filter.toQueryParameters(), request, IMPORT_OFFLINE_IMPORT_SPEC);
    }

    /**
     * Create imports ({@code POST /offline_imports}).
     *
     * @param payload the request body
     * @return the resource
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabBulkImport createImports(final GitLabOfflineTransfersCreateImportsPayload payload) throws IOException {
        requireNonNull(payload, "payload");
        return caller.fetch(caller.json(post(LIST_IMPORTS), payload), GitLabBulkImport.class);
    }
}
