package io.github.piotr_janczukowicz.gitlab.api.markdownuploads;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.gitlab.api.common.GitLabMarkdownUploadAdmin;
import io.github.piotr_janczukowicz.gitlab.client.GitLabCaller;
import io.github.piotr_janczukowicz.gitlab.client.GitLabListSpec;
import io.github.piotr_janczukowicz.gitlab.client.GitLabResourceApi;
import io.github.piotr_janczukowicz.gitlab.client.exception.GitLabApiException;
import io.github.piotr_janczukowicz.gitlab.pagination.GitLabPage;
import io.github.piotr_janczukowicz.gitlab.pagination.GitLabPageRequest;
import io.github.piotr_janczukowicz.http.MultipartFormData;
import io.github.piotr_janczukowicz.json.JsonType;
import io.github.piotr_janczukowicz.json.JsonTypes;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;

public final class GitLabProjectMarkdownUploadsApi extends GitLabResourceApi {
    private static final String PARAM_ACCEPT = "Accept";
    private static final String ACCEPT_APPLICATION_OCTET_STREAM = "application/octet-stream, */*;q=0.1";
    private static final String PARAM_FILENAME = "filename";
    private static final String PARAM_ID = "id";
    private static final String PARAM_SECRET = "secret";
    private static final PathTemplate AUTHORIZE = PathTemplate.of("/projects/{id}/uploads/authorize");
    private static final PathTemplate LIST = PathTemplate.of("/projects/{id}/uploads");
    private static final PathTemplate GET_BY_UPLOAD_ID = PathTemplate.of("/projects/{id}/uploads/{upload_id}");
    private static final PathTemplate GET_BY_SECRET_AND_FILENAME =
            PathTemplate.of("/projects/{id}/uploads/{secret}/{filename}");
    private static final JsonType<List<GitLabMarkdownUploadAdmin>> MARKDOWN_UPLOAD_ADMIN_LIST_TYPE =
            JsonTypes.listOf(GitLabMarkdownUploadAdmin.class);
    private static final GitLabListSpec<GitLabMarkdownUploadAdmin> MARKDOWN_UPLOAD_ADMIN_SPEC =
            GitLabListSpec.pages(MARKDOWN_UPLOAD_ADMIN_LIST_TYPE);

    public GitLabProjectMarkdownUploadsApi(final GitLabCaller caller) {
        super(caller);
    }

    /**
     * Authorize ({@code POST /projects/{id}/uploads/authorize}).
     *
     * @param id the id
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public void authorize(final String id) throws IOException {
        requireNotBlank(id, PARAM_ID);
        caller.send(post(AUTHORIZE, id));
    }

    /**
     * List ({@code GET /projects/{id}/uploads}).
     *
     * @param id the id
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabMarkdownUploadAdmin> list(final String id) throws IOException {
        return list(id, GitLabPageRequest.byPage());
    }

    /**
     * List ({@code GET /projects/{id}/uploads}).
     *
     * @param id the id
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabMarkdownUploadAdmin> list(final String id, final GitLabPageRequest request)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNonNull(request, "request");
        return list(LIST, Map.of(), request, MARKDOWN_UPLOAD_ADMIN_SPEC, id);
    }

    /**
     * Create ({@code POST /projects/{id}/uploads}).
     *
     * @param id the id
     * @param form the form to send
     * @return the resource
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code form} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabProjectUpload create(final String id, final MultipartFormData form) throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNonNull(form, "form");
        return caller.fetch(caller.multipart(post(LIST, id), form), GitLabProjectUpload.class);
    }

    /**
     * Get by upload id ({@code GET /projects/{id}/uploads/{upload_id}}).
     *
     * @param id the id
     * @param uploadId the upload id
     * @param out the stream to write the content to
     * @return the number of bytes written
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code out} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public long getByUploadId(final String id, final long uploadId, final OutputStream out) throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNonNull(out, "out");
        return caller.download(
                get(GET_BY_UPLOAD_ID, id, uploadId).withHeader(PARAM_ACCEPT, ACCEPT_APPLICATION_OCTET_STREAM), out);
    }

    /**
     * Get by upload id ({@code GET /projects/{id}/uploads/{upload_id}}).
     *
     * @param id the id
     * @param uploadId the upload id
     * @param target the file to write the content to
     * @return the file that was written
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code target} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public Path getByUploadId(final String id, final long uploadId, final Path target) throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNonNull(target, "target");
        return caller.download(
                get(GET_BY_UPLOAD_ID, id, uploadId).withHeader(PARAM_ACCEPT, ACCEPT_APPLICATION_OCTET_STREAM), target);
    }

    /**
     * Delete by upload id ({@code DELETE /projects/{id}/uploads/{upload_id}}).
     *
     * @param id the id
     * @param uploadId the upload id
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public void deleteByUploadId(final String id, final long uploadId) throws IOException {
        requireNotBlank(id, PARAM_ID);
        caller.send(delete(GET_BY_UPLOAD_ID, id, uploadId));
    }

    /**
     * Get by secret and filename ({@code GET /projects/{id}/uploads/{secret}/{filename}}).
     *
     * @param id the id
     * @param secret the secret
     * @param filename the filename
     * @param out the stream to write the content to
     * @return the number of bytes written
     * @throws IllegalArgumentException if {@code id}, {@code secret} or {@code filename} is blank
     * @throws NullPointerException if {@code out} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public long getBySecretAndFilename(
            final String id, final String secret, final String filename, final OutputStream out) throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNotBlank(secret, PARAM_SECRET);
        requireNotBlank(filename, PARAM_FILENAME);
        requireNonNull(out, "out");
        return caller.download(
                get(GET_BY_SECRET_AND_FILENAME, id, secret, filename)
                        .withHeader(PARAM_ACCEPT, ACCEPT_APPLICATION_OCTET_STREAM),
                out);
    }

    /**
     * Get by secret and filename ({@code GET /projects/{id}/uploads/{secret}/{filename}}).
     *
     * @param id the id
     * @param secret the secret
     * @param filename the filename
     * @param target the file to write the content to
     * @return the file that was written
     * @throws IllegalArgumentException if {@code id}, {@code secret} or {@code filename} is blank
     * @throws NullPointerException if {@code target} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public Path getBySecretAndFilename(final String id, final String secret, final String filename, final Path target)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNotBlank(secret, PARAM_SECRET);
        requireNotBlank(filename, PARAM_FILENAME);
        requireNonNull(target, "target");
        return caller.download(
                get(GET_BY_SECRET_AND_FILENAME, id, secret, filename)
                        .withHeader(PARAM_ACCEPT, ACCEPT_APPLICATION_OCTET_STREAM),
                target);
    }

    /**
     * Delete by secret and filename ({@code DELETE /projects/{id}/uploads/{secret}/{filename}}).
     *
     * @param id the id
     * @param secret the secret
     * @param filename the filename
     * @throws IllegalArgumentException if {@code id}, {@code secret} or {@code filename} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public void deleteBySecretAndFilename(final String id, final String secret, final String filename)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNotBlank(secret, PARAM_SECRET);
        requireNotBlank(filename, PARAM_FILENAME);
        caller.send(delete(GET_BY_SECRET_AND_FILENAME, id, secret, filename));
    }
}
