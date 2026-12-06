package io.github.piotr_janczukowicz.gitlab.api.projectrelationsexport;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.gitlab.api.common.GitLabProjectRelationsExportGetStatusVariants;
import io.github.piotr_janczukowicz.gitlab.client.GitLabCaller;
import io.github.piotr_janczukowicz.gitlab.client.GitLabResourceApi;
import io.github.piotr_janczukowicz.gitlab.client.exception.GitLabApiException;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.file.Path;

public final class GitLabProjectRelationsExportApi extends GitLabResourceApi {
    private static final String PARAM_ACCEPT = "Accept";
    private static final String PARAM_FILTER = "filter";
    private static final String PARAM_ID = "id";
    private static final PathTemplate CREATE = PathTemplate.of("/projects/{id}/export_relations");
    private static final PathTemplate GET_DOWNLOAD_OCTET_STREAM =
            PathTemplate.of("/projects/{id}/export_relations/download");
    private static final PathTemplate GET_STATUS = PathTemplate.of("/projects/{id}/export_relations/status");

    public GitLabProjectRelationsExportApi(final GitLabCaller caller) {
        super(caller);
    }

    /**
     * Create ({@code POST /projects/{id}/export_relations}).
     *
     * @param id the id
     * @param payload the request body
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public void create(final String id, final GitLabProjectRelationsExportCreatePayload payload) throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNonNull(payload, "payload");
        caller.send(caller.json(post(CREATE, id), payload));
    }

    /**
     * Create ({@code POST /projects/{id}/export_relations}).
     *
     * @param id the id
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public void create(final String id) throws IOException {
        requireNotBlank(id, PARAM_ID);
        caller.send(post(CREATE, id));
    }

    /**
     * Get download octet stream ({@code GET /projects/{id}/export_relations/download}).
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
    public long getDownloadOctetStream(
            final String id, final GitLabProjectRelationsExportGetDownloadFilter filter, final OutputStream out)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(out, "out");
        return caller.download(
                get(GET_DOWNLOAD_OCTET_STREAM, id)
                        .withQuery(filter.toQueryParameters())
                        .withHeader(PARAM_ACCEPT, "application/octet-stream"),
                out);
    }

    /**
     * Get download octet stream ({@code GET /projects/{id}/export_relations/download}).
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
    public Path getDownloadOctetStream(
            final String id, final GitLabProjectRelationsExportGetDownloadFilter filter, final Path target)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(target, "target");
        return caller.download(
                get(GET_DOWNLOAD_OCTET_STREAM, id)
                        .withQuery(filter.toQueryParameters())
                        .withHeader(PARAM_ACCEPT, "application/octet-stream"),
                target);
    }

    /**
     * Get download gzip ({@code GET /projects/{id}/export_relations/download}).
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
    public long getDownloadGzip(
            final String id, final GitLabProjectRelationsExportGetDownloadFilter filter, final OutputStream out)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(out, "out");
        return caller.download(
                get(GET_DOWNLOAD_OCTET_STREAM, id)
                        .withQuery(filter.toQueryParameters())
                        .withHeader(PARAM_ACCEPT, "application/gzip"),
                out);
    }

    /**
     * Get download gzip ({@code GET /projects/{id}/export_relations/download}).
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
    public Path getDownloadGzip(
            final String id, final GitLabProjectRelationsExportGetDownloadFilter filter, final Path target)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(target, "target");
        return caller.download(
                get(GET_DOWNLOAD_OCTET_STREAM, id)
                        .withQuery(filter.toQueryParameters())
                        .withHeader(PARAM_ACCEPT, "application/gzip"),
                target);
    }

    /**
     * Get status ({@code GET /projects/{id}/export_relations/status}).
     *
     * @param id the id
     * @return the resource
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabProjectRelationsExportGetStatusVariants getStatus(final String id) throws IOException {
        return getStatus(id, GitLabProjectRelationsExportGetStatusFilter.empty());
    }

    /**
     * Get status ({@code GET /projects/{id}/export_relations/status}).
     *
     * @param id the id
     * @param filter the optional query parameters
     * @return the resource
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabProjectRelationsExportGetStatusVariants getStatus(
            final String id, final GitLabProjectRelationsExportGetStatusFilter filter) throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNonNull(filter, PARAM_FILTER);
        return caller.fetch(
                get(GET_STATUS, id).withQuery(filter.toQueryParameters()),
                GitLabProjectRelationsExportGetStatusVariants.class);
    }
}
