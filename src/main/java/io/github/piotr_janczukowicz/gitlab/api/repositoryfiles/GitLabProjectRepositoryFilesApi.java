package io.github.piotr_janczukowicz.gitlab.api.repositoryfiles;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.gitlab.client.GitLabCaller;
import io.github.piotr_janczukowicz.gitlab.client.GitLabResourceApi;
import io.github.piotr_janczukowicz.gitlab.client.exception.GitLabApiException;
import io.github.piotr_janczukowicz.http.HttpMethod;
import io.github.piotr_janczukowicz.http.client.HttpCall;
import io.github.piotr_janczukowicz.json.JsonType;
import io.github.piotr_janczukowicz.json.JsonTypes;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.file.Path;
import java.util.List;
import java.util.Optional;

public final class GitLabProjectRepositoryFilesApi extends GitLabResourceApi {
    private static final String PARAM_FILEPATH = "filePath";
    private static final String PARAM_FILTER = "filter";
    private static final String PARAM_ID = "id";
    private static final PathTemplate LIST_BLAME = PathTemplate.of("/projects/{id}/repository/files/{file_path}/blame");
    private static final PathTemplate GET_RAW = PathTemplate.of("/projects/{id}/repository/files/{file_path}/raw");
    private static final PathTemplate GET = PathTemplate.of("/projects/{id}/repository/files/{file_path}");
    private static final JsonType<List<GitLabBlameRange>> BLAME_RANGE_LIST_TYPE =
            JsonTypes.listOf(GitLabBlameRange.class);

    public GitLabProjectRepositoryFilesApi(final GitLabCaller caller) {
        super(caller);
    }

    /**
     * List blame ({@code GET /projects/{id}/repository/files/{file_path}/blame}).
     *
     * @param id the id
     * @param filePath the file path
     * @param filter the query parameters
     * @return the items
     * @throws IllegalArgumentException if {@code id} or {@code filePath} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public List<GitLabBlameRange> listBlame(
            final String id, final String filePath, final GitLabProjectRepositoryFilesListBlameFilter filter)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNotBlank(filePath, PARAM_FILEPATH);
        requireNonNull(filter, PARAM_FILTER);
        return caller.fetch(get(LIST_BLAME, id, filePath).withQuery(filter.toQueryParameters()), BLAME_RANGE_LIST_TYPE);
    }

    /**
     * Head blame ({@code HEAD /projects/{id}/repository/files/{file_path}/blame}).
     *
     * @param id the id
     * @param filePath the file path
     * @param filter the query parameters
     * @return whether the resource exists
     * @throws IllegalArgumentException if {@code id} or {@code filePath} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public boolean headBlame(
            final String id, final String filePath, final GitLabProjectRepositoryFilesHeadBlameFilter filter)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNotBlank(filePath, PARAM_FILEPATH);
        requireNonNull(filter, PARAM_FILTER);
        return caller.exists(
                HttpCall.of(HttpMethod.HEAD, LIST_BLAME.expand(id, filePath)).withQuery(filter.toQueryParameters()));
    }

    /**
     * Get raw ({@code GET /projects/{id}/repository/files/{file_path}/raw}).
     *
     * @param id the id
     * @param filePath the file path
     * @param out the stream to write the content to
     * @return the number of bytes written
     * @throws IllegalArgumentException if {@code id} or {@code filePath} is blank
     * @throws NullPointerException if {@code out} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public long getRaw(final String id, final String filePath, final OutputStream out) throws IOException {
        return getRaw(id, filePath, GitLabProjectRepositoryFilesGetRawFilter.empty(), out);
    }

    /**
     * Get raw ({@code GET /projects/{id}/repository/files/{file_path}/raw}).
     *
     * @param id the id
     * @param filePath the file path
     * @param target the file to write the content to
     * @return the file that was written
     * @throws IllegalArgumentException if {@code id} or {@code filePath} is blank
     * @throws NullPointerException if {@code target} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public Path getRaw(final String id, final String filePath, final Path target) throws IOException {
        return getRaw(id, filePath, GitLabProjectRepositoryFilesGetRawFilter.empty(), target);
    }

    /**
     * Get raw ({@code GET /projects/{id}/repository/files/{file_path}/raw}).
     *
     * @param id the id
     * @param filePath the file path
     * @param filter the optional query parameters
     * @param out the stream to write the content to
     * @return the number of bytes written
     * @throws IllegalArgumentException if {@code id} or {@code filePath} is blank
     * @throws NullPointerException if {@code filter} or {@code out} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public long getRaw(
            final String id,
            final String filePath,
            final GitLabProjectRepositoryFilesGetRawFilter filter,
            final OutputStream out)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNotBlank(filePath, PARAM_FILEPATH);
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(out, "out");
        return caller.download(
                get(GET_RAW, id, filePath)
                        .withQuery(filter.toQueryParameters())
                        .withHeader("Accept", "application/octet-stream, */*;q=0.1"),
                out);
    }

    /**
     * Get raw ({@code GET /projects/{id}/repository/files/{file_path}/raw}).
     *
     * @param id the id
     * @param filePath the file path
     * @param filter the optional query parameters
     * @param target the file to write the content to
     * @return the file that was written
     * @throws IllegalArgumentException if {@code id} or {@code filePath} is blank
     * @throws NullPointerException if {@code filter} or {@code target} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public Path getRaw(
            final String id,
            final String filePath,
            final GitLabProjectRepositoryFilesGetRawFilter filter,
            final Path target)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNotBlank(filePath, PARAM_FILEPATH);
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(target, "target");
        return caller.download(
                get(GET_RAW, id, filePath)
                        .withQuery(filter.toQueryParameters())
                        .withHeader("Accept", "application/octet-stream, */*;q=0.1"),
                target);
    }

    /**
     * Get ({@code GET /projects/{id}/repository/files/{file_path}}).
     *
     * @param id the id
     * @param filePath the file path
     * @param filter the query parameters
     * @return the resource, or empty when GitLab answers 404
     * @throws IllegalArgumentException if {@code id} or {@code filePath} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public Optional<GitLabProjectRepositoryFilesGetResponse> get(
            final String id, final String filePath, final GitLabProjectRepositoryFilesGetFilter filter)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNotBlank(filePath, PARAM_FILEPATH);
        requireNonNull(filter, PARAM_FILTER);
        return caller.find(
                get(GET, id, filePath).withQuery(filter.toQueryParameters()),
                GitLabProjectRepositoryFilesGetResponse.class);
    }

    /**
     * Create ({@code POST /projects/{id}/repository/files/{file_path}}).
     *
     * @param id the id
     * @param filePath the file path
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code id} or {@code filePath} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabProjectRepositoryFilesCreateResponse create(
            final String id, final String filePath, final GitLabProjectRepositoryFilesCreatePayload payload)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNotBlank(filePath, PARAM_FILEPATH);
        requireNonNull(payload, "payload");
        return caller.fetch(
                caller.json(post(GET, id, filePath), payload), GitLabProjectRepositoryFilesCreateResponse.class);
    }

    /**
     * Update ({@code PUT /projects/{id}/repository/files/{file_path}}).
     *
     * @param id the id
     * @param filePath the file path
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code id} or {@code filePath} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabProjectRepositoryFilesUpdateResponse update(
            final String id, final String filePath, final GitLabProjectRepositoryFilesUpdatePayload payload)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNotBlank(filePath, PARAM_FILEPATH);
        requireNonNull(payload, "payload");
        return caller.fetch(
                caller.json(put(GET, id, filePath), payload), GitLabProjectRepositoryFilesUpdateResponse.class);
    }

    /**
     * Delete ({@code DELETE /projects/{id}/repository/files/{file_path}}).
     *
     * @param id the id
     * @param filePath the file path
     * @param filter the query parameters
     * @throws IllegalArgumentException if {@code id} or {@code filePath} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public void delete(final String id, final String filePath, final GitLabProjectRepositoryFilesDeleteFilter filter)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNotBlank(filePath, PARAM_FILEPATH);
        requireNonNull(filter, PARAM_FILTER);
        caller.send(delete(GET, id, filePath).withQuery(filter.toQueryParameters()));
    }

    /**
     * Head ({@code HEAD /projects/{id}/repository/files/{file_path}}).
     *
     * @param id the id
     * @param filePath the file path
     * @param filter the query parameters
     * @return whether the resource exists
     * @throws IllegalArgumentException if {@code id} or {@code filePath} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public boolean head(final String id, final String filePath, final GitLabProjectRepositoryFilesHeadFilter filter)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNotBlank(filePath, PARAM_FILEPATH);
        requireNonNull(filter, PARAM_FILTER);
        return caller.exists(
                HttpCall.of(HttpMethod.HEAD, GET.expand(id, filePath)).withQuery(filter.toQueryParameters()));
    }
}
