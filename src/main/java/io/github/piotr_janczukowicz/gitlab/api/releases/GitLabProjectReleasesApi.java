package io.github.piotr_janczukowicz.gitlab.api.releases;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.gitlab.api.common.GitLabRelease;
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
import java.io.OutputStream;
import java.net.URI;
import java.nio.file.Path;
import java.util.List;
import java.util.Optional;

public final class GitLabProjectReleasesApi extends GitLabResourceApi {
    private static final String ACCEPT_ANY = "*/*";
    private static final String PARAM_ACCEPT = "Accept";
    private static final String PARAM_DIRECTASSETPATH = "directAssetPath";
    private static final String PARAM_ID = "id";
    private static final String PARAM_OUT = "out";
    private static final String PARAM_SUFFIXPATH = "suffixPath";
    private static final String PARAM_TAGNAME = "tagName";
    private static final String PARAM_TARGET = "target";
    private static final PathTemplate LIST = PathTemplate.of("/projects/{id}/releases");
    private static final PathTemplate GET = PathTemplate.of("/projects/{id}/releases/{tag_name}");
    private static final PathTemplate GET_DOWNLOAD =
            PathTemplate.of("/projects/{id}/releases/{tag_name}/downloads/{direct_asset_path}");
    private static final PathTemplate GET_PERMALINK_LATEST =
            PathTemplate.of("/projects/{id}/releases/permalink/latest");
    private static final PathTemplate GET_PERMALINK_LATEST_BY_SUFFIX_PATH =
            PathTemplate.of("/projects/{id}/releases/permalink/latest/{suffix_path}");
    private static final PathTemplate EVIDENCE = PathTemplate.of("/projects/{id}/releases/{tag_name}/evidence");
    private static final JsonType<List<GitLabRelease>> RELEASE_LIST_TYPE = JsonTypes.listOf(GitLabRelease.class);
    private static final GitLabListSpec<GitLabRelease> RELEASE_SPEC = GitLabListSpec.pages(RELEASE_LIST_TYPE);

    public GitLabProjectReleasesApi(final GitLabCaller caller) {
        super(caller);
    }

    /**
     * List ({@code GET /projects/{id}/releases}).
     *
     * @param id the id
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabRelease> list(final String id) throws IOException {
        return list(id, GitLabProjectReleasesListFilter.empty(), GitLabPageRequest.byPage());
    }

    /**
     * List ({@code GET /projects/{id}/releases}).
     *
     * @param id the id
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabRelease> list(final String id, final GitLabPageRequest request) throws IOException {
        return list(id, GitLabProjectReleasesListFilter.empty(), request);
    }

    /**
     * List ({@code GET /projects/{id}/releases}).
     *
     * @param id the id
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabRelease> list(final String id, final GitLabProjectReleasesListFilter filter)
            throws IOException {
        return list(id, filter, GitLabPageRequest.byPage());
    }

    /**
     * List ({@code GET /projects/{id}/releases}).
     *
     * @param id the id
     * @param filter the optional query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabRelease> list(
            final String id, final GitLabProjectReleasesListFilter filter, final GitLabPageRequest request)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNonNull(filter, "filter");
        requireNonNull(request, "request");
        return list(LIST, filter.toQueryParameters(), request, RELEASE_SPEC, id);
    }

    /**
     * Create ({@code POST /projects/{id}/releases}).
     *
     * @param id the id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabRelease create(final String id, final GitLabProjectReleasesCreatePayload payload) throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNonNull(payload, "payload");
        return caller.fetch(caller.json(post(LIST, id), payload), GitLabRelease.class);
    }

    /**
     * Get ({@code GET /projects/{id}/releases/{tag_name}}).
     *
     * @param id the id
     * @param tagName the tag name
     * @return the resource, or empty when GitLab answers 404
     * @throws IllegalArgumentException if {@code id} or {@code tagName} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public Optional<GitLabRelease> get(final String id, final String tagName) throws IOException {
        return get(id, tagName, GitLabProjectReleasesGetFilter.empty());
    }

    /**
     * Get ({@code GET /projects/{id}/releases/{tag_name}}).
     *
     * @param id the id
     * @param tagName the tag name
     * @param filter the optional query parameters
     * @return the resource, or empty when GitLab answers 404
     * @throws IllegalArgumentException if {@code id} or {@code tagName} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public Optional<GitLabRelease> get(
            final String id, final String tagName, final GitLabProjectReleasesGetFilter filter) throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNotBlank(tagName, PARAM_TAGNAME);
        requireNonNull(filter, "filter");
        return caller.find(get(GET, id, tagName).withQuery(filter.toQueryParameters()), GitLabRelease.class);
    }

    /**
     * Update ({@code PUT /projects/{id}/releases/{tag_name}}).
     *
     * @param id the id
     * @param tagName the tag name
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code id} or {@code tagName} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabRelease update(final String id, final String tagName, final GitLabProjectReleasesUpdatePayload payload)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNotBlank(tagName, PARAM_TAGNAME);
        requireNonNull(payload, "payload");
        return caller.fetch(caller.json(put(GET, id, tagName), payload), GitLabRelease.class);
    }

    /**
     * Update ({@code PUT /projects/{id}/releases/{tag_name}}).
     *
     * @param id the id
     * @param tagName the tag name
     * @return the resource
     * @throws IllegalArgumentException if {@code id} or {@code tagName} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabRelease update(final String id, final String tagName) throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNotBlank(tagName, PARAM_TAGNAME);
        return caller.fetch(put(GET, id, tagName), GitLabRelease.class);
    }

    /**
     * Delete ({@code DELETE /projects/{id}/releases/{tag_name}}).
     *
     * @param id the id
     * @param tagName the tag name
     * @return the resource, or empty when GitLab answers with no body
     * @throws IllegalArgumentException if {@code id} or {@code tagName} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public Optional<GitLabRelease> delete(final String id, final String tagName) throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNotBlank(tagName, PARAM_TAGNAME);
        return caller.fetchOptional(delete(GET, id, tagName), GitLabRelease.class);
    }

    /**
     * Get download ({@code GET /projects/{id}/releases/{tag_name}/downloads/{direct_asset_path}}).
     *
     * @param id the id
     * @param tagName the tag name
     * @param directAssetPath the direct asset path
     * @return the location GitLab redirects to
     * @throws IllegalArgumentException if {@code id}, {@code tagName} or {@code directAssetPath} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public URI getDownload(final String id, final String tagName, final String directAssetPath) throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNotBlank(tagName, PARAM_TAGNAME);
        requireNotBlank(directAssetPath, PARAM_DIRECTASSETPATH);
        return caller.location(get(GET_DOWNLOAD, id, tagName, directAssetPath));
    }

    /**
     * Get download ({@code GET /projects/{id}/releases/{tag_name}/downloads/{direct_asset_path}}).
     *
     * @param id the id
     * @param tagName the tag name
     * @param directAssetPath the direct asset path
     * @param out the stream to write the content to
     * @return the number of bytes written
     * @throws IllegalArgumentException if {@code id}, {@code tagName} or {@code directAssetPath} is blank
     * @throws NullPointerException if {@code out} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public long getDownload(final String id, final String tagName, final String directAssetPath, final OutputStream out)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNotBlank(tagName, PARAM_TAGNAME);
        requireNotBlank(directAssetPath, PARAM_DIRECTASSETPATH);
        requireNonNull(out, PARAM_OUT);
        return caller.download(
                get(GET_DOWNLOAD, id, tagName, directAssetPath).withHeader(PARAM_ACCEPT, ACCEPT_ANY), out);
    }

    /**
     * Get download ({@code GET /projects/{id}/releases/{tag_name}/downloads/{direct_asset_path}}).
     *
     * @param id the id
     * @param tagName the tag name
     * @param directAssetPath the direct asset path
     * @param target the file to write the content to
     * @return the file that was written
     * @throws IllegalArgumentException if {@code id}, {@code tagName} or {@code directAssetPath} is blank
     * @throws NullPointerException if {@code target} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public Path getDownload(final String id, final String tagName, final String directAssetPath, final Path target)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNotBlank(tagName, PARAM_TAGNAME);
        requireNotBlank(directAssetPath, PARAM_DIRECTASSETPATH);
        requireNonNull(target, PARAM_TARGET);
        return caller.download(
                get(GET_DOWNLOAD, id, tagName, directAssetPath).withHeader(PARAM_ACCEPT, ACCEPT_ANY), target);
    }

    /**
     * Get permalink latest ({@code GET /projects/{id}/releases/permalink/latest}).
     *
     * @param id the id
     * @return the location GitLab redirects to
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public URI getPermalinkLatest(final String id) throws IOException {
        requireNotBlank(id, PARAM_ID);
        return caller.location(get(GET_PERMALINK_LATEST, id));
    }

    /**
     * Get permalink latest ({@code GET /projects/{id}/releases/permalink/latest}).
     *
     * @param id the id
     * @param out the stream to write the content to
     * @return the number of bytes written
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code out} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public long getPermalinkLatest(final String id, final OutputStream out) throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNonNull(out, PARAM_OUT);
        return caller.download(get(GET_PERMALINK_LATEST, id).withHeader(PARAM_ACCEPT, ACCEPT_ANY), out);
    }

    /**
     * Get permalink latest ({@code GET /projects/{id}/releases/permalink/latest}).
     *
     * @param id the id
     * @param target the file to write the content to
     * @return the file that was written
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code target} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public Path getPermalinkLatest(final String id, final Path target) throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNonNull(target, PARAM_TARGET);
        return caller.download(get(GET_PERMALINK_LATEST, id).withHeader(PARAM_ACCEPT, ACCEPT_ANY), target);
    }

    /**
     * Get permalink latest by suffix path ({@code GET /projects/{id}/releases/permalink/latest/{suffix_path}}).
     *
     * @param id the id
     * @param suffixPath the suffix path
     * @return the location GitLab redirects to
     * @throws IllegalArgumentException if {@code id} or {@code suffixPath} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public URI getPermalinkLatestBySuffixPath(final String id, final String suffixPath) throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNotBlank(suffixPath, PARAM_SUFFIXPATH);
        return caller.location(get(GET_PERMALINK_LATEST_BY_SUFFIX_PATH, id, suffixPath));
    }

    /**
     * Get permalink latest by suffix path ({@code GET /projects/{id}/releases/permalink/latest/{suffix_path}}).
     *
     * @param id the id
     * @param suffixPath the suffix path
     * @param out the stream to write the content to
     * @return the number of bytes written
     * @throws IllegalArgumentException if {@code id} or {@code suffixPath} is blank
     * @throws NullPointerException if {@code out} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public long getPermalinkLatestBySuffixPath(final String id, final String suffixPath, final OutputStream out)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNotBlank(suffixPath, PARAM_SUFFIXPATH);
        requireNonNull(out, PARAM_OUT);
        return caller.download(
                get(GET_PERMALINK_LATEST_BY_SUFFIX_PATH, id, suffixPath).withHeader(PARAM_ACCEPT, ACCEPT_ANY), out);
    }

    /**
     * Get permalink latest by suffix path ({@code GET /projects/{id}/releases/permalink/latest/{suffix_path}}).
     *
     * @param id the id
     * @param suffixPath the suffix path
     * @param target the file to write the content to
     * @return the file that was written
     * @throws IllegalArgumentException if {@code id} or {@code suffixPath} is blank
     * @throws NullPointerException if {@code target} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public Path getPermalinkLatestBySuffixPath(final String id, final String suffixPath, final Path target)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNotBlank(suffixPath, PARAM_SUFFIXPATH);
        requireNonNull(target, PARAM_TARGET);
        return caller.download(
                get(GET_PERMALINK_LATEST_BY_SUFFIX_PATH, id, suffixPath).withHeader(PARAM_ACCEPT, ACCEPT_ANY), target);
    }

    /**
     * Evidence ({@code POST /projects/{id}/releases/{tag_name}/evidence}).
     *
     * @param id the id
     * @param tagName the tag name
     * @return the resource
     * @throws IllegalArgumentException if {@code id} or {@code tagName} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabRelease evidence(final String id, final String tagName) throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNotBlank(tagName, PARAM_TAGNAME);
        return caller.fetch(post(EVIDENCE, id, tagName), GitLabRelease.class);
    }
}
