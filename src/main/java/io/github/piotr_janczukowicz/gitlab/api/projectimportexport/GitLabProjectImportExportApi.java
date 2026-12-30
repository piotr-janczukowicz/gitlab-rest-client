package io.github.piotr_janczukowicz.gitlab.api.projectimportexport;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.gitlab.api.common.GitLabProjectImportStatus;
import io.github.piotr_janczukowicz.gitlab.client.GitLabCaller;
import io.github.piotr_janczukowicz.gitlab.client.GitLabResourceApi;
import io.github.piotr_janczukowicz.gitlab.client.GitLabTier;
import io.github.piotr_janczukowicz.gitlab.client.RequiresTier;
import io.github.piotr_janczukowicz.gitlab.client.exception.GitLabApiException;
import io.github.piotr_janczukowicz.gitlab.client.exception.GitLabTierException;
import io.github.piotr_janczukowicz.http.MultipartFormData;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.file.Path;

public final class GitLabProjectImportExportApi extends GitLabResourceApi {
    private static final String PARAM_ID = "id";
    private static final String PARAM_PAYLOAD = "payload";
    private static final PathTemplate AUTHORIZE = PathTemplate.of("/projects/import/authorize");
    private static final PathTemplate CREATE = PathTemplate.of("/projects/import");
    private static final PathTemplate GET_IMPORT = PathTemplate.of("/projects/{id}/import");
    private static final PathTemplate GIT = PathTemplate.of("/projects/{id}/import/git");
    private static final PathTemplate GET_EXPORT = PathTemplate.of("/projects/{id}/export");
    private static final PathTemplate GET_DOWNLOAD = PathTemplate.of("/projects/{id}/export/download");
    private static final PathTemplate RESTORE_GITHUB_SYNC =
            PathTemplate.of("/projects/{id}/import/github/sync/restore");

    public GitLabProjectImportExportApi(final GitLabCaller caller) {
        super(caller);
    }

    /**
     * Authorize ({@code POST /projects/import/authorize}).
     *
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public void authorize() throws IOException {
        caller.send(post(AUTHORIZE));
    }

    /**
     * Create ({@code POST /projects/import}).
     *
     * @param form the form to send
     * @return the resource
     * @throws NullPointerException if {@code form} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabProjectImportStatus create(final MultipartFormData form) throws IOException {
        requireNonNull(form, "form");
        return caller.fetch(caller.multipart(post(CREATE), form), GitLabProjectImportStatus.class);
    }

    /**
     * Get import ({@code GET /projects/{id}/import}).
     *
     * @param id the id
     * @return the resource
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabProjectImportStatus getImport(final String id) throws IOException {
        requireNotBlank(id, PARAM_ID);
        return caller.fetch(get(GET_IMPORT, id), GitLabProjectImportStatus.class);
    }

    /**
     * Git ({@code POST /projects/{id}/import/git}).
     *
     * @param id the id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabProjectImportStatus git(final String id, final GitLabProjectImportExportGitPayload payload)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(caller.json(post(GIT, id), payload), GitLabProjectImportStatus.class);
    }

    /**
     * Get export ({@code GET /projects/{id}/export}).
     *
     * @param id the id
     * @return the resource
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabProjectExportStatus getExport(final String id) throws IOException {
        requireNotBlank(id, PARAM_ID);
        return caller.fetch(get(GET_EXPORT, id), GitLabProjectExportStatus.class);
    }

    /**
     * Create project ({@code POST /projects/{id}/export}).
     *
     * @param id the id
     * @param payload the request body
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public void createProject(final String id, final GitLabProjectImportExportCreateProjectPayload payload)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNonNull(payload, PARAM_PAYLOAD);
        caller.send(caller.json(post(GET_EXPORT, id), payload));
    }

    /**
     * Create project ({@code POST /projects/{id}/export}).
     *
     * @param id the id
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public void createProject(final String id) throws IOException {
        requireNotBlank(id, PARAM_ID);
        caller.send(post(GET_EXPORT, id));
    }

    /**
     * Get download ({@code GET /projects/{id}/export/download}).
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
        return caller.download(get(GET_DOWNLOAD, id).withHeader("Accept", "application/octet-stream, */*;q=0.1"), out);
    }

    /**
     * Get download ({@code GET /projects/{id}/export/download}).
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
        return caller.download(
                get(GET_DOWNLOAD, id).withHeader("Accept", "application/octet-stream, */*;q=0.1"), target);
    }

    /**
     * Restore github sync ({@code POST /projects/{id}/import/github/sync/restore}).
     *
     * @param id the id
     * @param payload the request body
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     * @throws GitLabTierException if the configured tier is lower than premium
     */
    @RequiresTier(GitLabTier.PREMIUM)
    public void restoreGithubSync(final String id, final GitLabProjectImportExportRestoreGithubSyncPayload payload)
            throws IOException {
        requireTier(GitLabTier.PREMIUM, "postApiV4ProjectsIdImportGithubSyncRestore");
        requireNotBlank(id, PARAM_ID);
        requireNonNull(payload, PARAM_PAYLOAD);
        caller.send(caller.json(post(RESTORE_GITHUB_SYNC, id), payload));
    }
}
