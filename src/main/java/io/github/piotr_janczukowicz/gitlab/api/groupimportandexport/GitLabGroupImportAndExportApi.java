package io.github.piotr_janczukowicz.gitlab.api.groupimportandexport;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.gitlab.api.common.GitLabGroupImportAndExportGetExportRelationsStatusVariants;
import io.github.piotr_janczukowicz.gitlab.client.GitLabCaller;
import io.github.piotr_janczukowicz.gitlab.client.GitLabResourceApi;
import io.github.piotr_janczukowicz.gitlab.client.exception.GitLabApiException;
import io.github.piotr_janczukowicz.http.MultipartFormData;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.file.Path;

public final class GitLabGroupImportAndExportApi extends GitLabResourceApi {
    private static final String PARAM_ACCEPT = "Accept";
    private static final String ACCEPT_APPLICATION_OCTET_STREAM = "application/octet-stream, */*;q=0.1";
    private static final String PARAM_FILTER = "filter";
    private static final String PARAM_ID = "id";
    private static final PathTemplate AUTHORIZE = PathTemplate.of("/groups/import/authorize");
    private static final PathTemplate CREATE = PathTemplate.of("/groups/import");
    private static final PathTemplate GET_DOWNLOAD = PathTemplate.of("/groups/{id}/export/download");
    private static final PathTemplate CREATE_GROUP = PathTemplate.of("/groups/{id}/export");
    private static final PathTemplate CREATE_EXPORT_RELATION = PathTemplate.of("/groups/{id}/export_relations");
    private static final PathTemplate GET_EXPORT_RELATIONS_DOWNLOAD =
            PathTemplate.of("/groups/{id}/export_relations/download");
    private static final PathTemplate GET_EXPORT_RELATIONS_STATUS =
            PathTemplate.of("/groups/{id}/export_relations/status");

    public GitLabGroupImportAndExportApi(final GitLabCaller caller) {
        super(caller);
    }

    /**
     * Authorize ({@code POST /groups/import/authorize}).
     *
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public void authorize() throws IOException {
        caller.send(post(AUTHORIZE));
    }

    /**
     * Create ({@code POST /groups/import}).
     *
     * @param form the form to send
     * @throws NullPointerException if {@code form} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public void create(final MultipartFormData form) throws IOException {
        requireNonNull(form, "form");
        caller.send(caller.multipart(post(CREATE), form));
    }

    /**
     * Get download ({@code GET /groups/{id}/export/download}).
     *
     * @param id the id
     * @param out the stream to write the content to
     * @return the number of bytes written
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code out} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public long getDownload(final String id, final OutputStream out) throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNonNull(out, "out");
        return caller.download(get(GET_DOWNLOAD, id).withHeader(PARAM_ACCEPT, ACCEPT_APPLICATION_OCTET_STREAM), out);
    }

    /**
     * Get download ({@code GET /groups/{id}/export/download}).
     *
     * @param id the id
     * @param target the file to write the content to
     * @return the file that was written
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code target} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public Path getDownload(final String id, final Path target) throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNonNull(target, "target");
        return caller.download(get(GET_DOWNLOAD, id).withHeader(PARAM_ACCEPT, ACCEPT_APPLICATION_OCTET_STREAM), target);
    }

    /**
     * Create group ({@code POST /groups/{id}/export}).
     *
     * @param id the id
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public void createGroup(final String id) throws IOException {
        requireNotBlank(id, PARAM_ID);
        caller.send(post(CREATE_GROUP, id));
    }

    /**
     * Create export relation ({@code POST /groups/{id}/export_relations}).
     *
     * @param id the id
     * @param payload the request body
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public void createExportRelation(
            final String id, final GitLabGroupImportAndExportCreateExportRelationPayload payload) throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNonNull(payload, "payload");
        caller.send(caller.json(post(CREATE_EXPORT_RELATION, id), payload));
    }

    /**
     * Create export relation ({@code POST /groups/{id}/export_relations}).
     *
     * @param id the id
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public void createExportRelation(final String id) throws IOException {
        requireNotBlank(id, PARAM_ID);
        caller.send(post(CREATE_EXPORT_RELATION, id));
    }

    /**
     * Get export relations download ({@code GET /groups/{id}/export_relations/download}).
     *
     * @param id the id
     * @param filter the query parameters
     * @param out the stream to write the content to
     * @return the number of bytes written
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code filter} or {@code out} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public long getExportRelationsDownload(
            final String id,
            final GitLabGroupImportAndExportGetExportRelationsDownloadFilter filter,
            final OutputStream out)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(out, "out");
        return caller.download(
                get(GET_EXPORT_RELATIONS_DOWNLOAD, id)
                        .withQuery(filter.toQueryParameters())
                        .withHeader(PARAM_ACCEPT, ACCEPT_APPLICATION_OCTET_STREAM),
                out);
    }

    /**
     * Get export relations download ({@code GET /groups/{id}/export_relations/download}).
     *
     * @param id the id
     * @param filter the query parameters
     * @param target the file to write the content to
     * @return the file that was written
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code filter} or {@code target} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public Path getExportRelationsDownload(
            final String id, final GitLabGroupImportAndExportGetExportRelationsDownloadFilter filter, final Path target)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(target, "target");
        return caller.download(
                get(GET_EXPORT_RELATIONS_DOWNLOAD, id)
                        .withQuery(filter.toQueryParameters())
                        .withHeader(PARAM_ACCEPT, ACCEPT_APPLICATION_OCTET_STREAM),
                target);
    }

    /**
     * Get export relations status ({@code GET /groups/{id}/export_relations/status}).
     *
     * @param id the id
     * @return the resource
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabGroupImportAndExportGetExportRelationsStatusVariants getExportRelationsStatus(final String id)
            throws IOException {
        return getExportRelationsStatus(id, GitLabGroupImportAndExportGetExportRelationsStatusFilter.empty());
    }

    /**
     * Get export relations status ({@code GET /groups/{id}/export_relations/status}).
     *
     * @param id the id
     * @param filter the optional query parameters
     * @return the resource
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabGroupImportAndExportGetExportRelationsStatusVariants getExportRelationsStatus(
            final String id, final GitLabGroupImportAndExportGetExportRelationsStatusFilter filter) throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNonNull(filter, PARAM_FILTER);
        return caller.fetch(
                get(GET_EXPORT_RELATIONS_STATUS, id).withQuery(filter.toQueryParameters()),
                GitLabGroupImportAndExportGetExportRelationsStatusVariants.class);
    }
}
