package io.github.piotr_janczukowicz.gitlab.api.repositories;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.gitlab.api.common.GitLabCommit;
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

public final class GitLabProjectRepositoriesApi extends GitLabResourceApi {
    private static final String PARAM_FILTER = "filter";
    private static final String PARAM_ID = "id";
    private static final String PARAM_REQUEST = "request";
    private static final PathTemplate LIST_TREE = PathTemplate.of("/projects/{id}/repository/tree");
    private static final PathTemplate CALL_BLOBS_RAW = PathTemplate.of("/projects/{id}/repository/blobs/{sha}/raw");
    private static final PathTemplate CALL_BLOB = PathTemplate.of("/projects/{id}/repository/blobs/{sha}");
    private static final PathTemplate CALL_ARCHIVE = PathTemplate.of("/projects/{id}/repository/archive");
    private static final PathTemplate GET_COMPARE = PathTemplate.of("/projects/{id}/repository/compare");
    private static final PathTemplate GET_HEALTH = PathTemplate.of("/projects/{id}/repository/health");
    private static final PathTemplate LIST_CONTRIBUTORS = PathTemplate.of("/projects/{id}/repository/contributors");
    private static final PathTemplate GET_MERGE_BASE = PathTemplate.of("/projects/{id}/repository/merge_base");
    private static final PathTemplate BATCH_BLOB = PathTemplate.of("/projects/{id}/repository/blobs/batch");
    private static final PathTemplate LIST_CHANGED_PATHS = PathTemplate.of("/projects/{id}/repository/changed_paths");
    private static final PathTemplate GET_DIVERGING_COMMITS =
            PathTemplate.of("/projects/{id}/repository/diverging_commits");
    private static final PathTemplate LIST_DIFF_STATS = PathTemplate.of("/projects/{id}/repository/diff_stats");
    private static final PathTemplate GET_CHANGELOG = PathTemplate.of("/projects/{id}/repository/changelog");
    private static final JsonType<List<GitLabTreeObject>> TREE_OBJECT_LIST_TYPE =
            JsonTypes.listOf(GitLabTreeObject.class);
    private static final JsonType<List<GitLabContributor>> CONTRIBUTOR_LIST_TYPE =
            JsonTypes.listOf(GitLabContributor.class);
    private static final JsonType<List<GitLabBatchBlob>> BATCH_BLOB_LIST_TYPE = JsonTypes.listOf(GitLabBatchBlob.class);
    private static final JsonType<List<GitLabChangedPath>> CHANGED_PATH_LIST_TYPE =
            JsonTypes.listOf(GitLabChangedPath.class);
    private static final JsonType<List<GitLabDiffStat>> DIFF_STAT_LIST_TYPE = JsonTypes.listOf(GitLabDiffStat.class);
    private static final GitLabListSpec<GitLabTreeObject> TREE_OBJECT_KEYSET_SPEC =
            GitLabListSpec.pagesAndKeyset(TREE_OBJECT_LIST_TYPE);
    private static final GitLabListSpec<GitLabContributor> CONTRIBUTOR_SPEC =
            GitLabListSpec.pages(CONTRIBUTOR_LIST_TYPE);
    private static final GitLabListSpec<GitLabChangedPath> CHANGED_PATH_SPEC =
            GitLabListSpec.pages(CHANGED_PATH_LIST_TYPE);
    private static final GitLabListSpec<GitLabDiffStat> DIFF_STAT_SPEC = GitLabListSpec.pages(DIFF_STAT_LIST_TYPE);

    public GitLabProjectRepositoriesApi(final GitLabCaller caller) {
        super(caller);
    }

    /**
     * List tree ({@code GET /projects/{id}/repository/tree}).
     *
     * @param id the id
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabTreeObject> listTree(final String id) throws IOException {
        return listTree(id, GitLabProjectRepositoriesListTreeFilter.empty(), GitLabPageRequest.byPage());
    }

    /**
     * List tree ({@code GET /projects/{id}/repository/tree}).
     *
     * @param id the id
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabTreeObject> listTree(final String id, final GitLabPageRequest request) throws IOException {
        return listTree(id, GitLabProjectRepositoriesListTreeFilter.empty(), request);
    }

    /**
     * List tree ({@code GET /projects/{id}/repository/tree}).
     *
     * @param id the id
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabTreeObject> listTree(final String id, final GitLabProjectRepositoriesListTreeFilter filter)
            throws IOException {
        return listTree(id, filter, GitLabPageRequest.byPage());
    }

    /**
     * List tree ({@code GET /projects/{id}/repository/tree}).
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
    public GitLabPage<GitLabTreeObject> listTree(
            final String id, final GitLabProjectRepositoriesListTreeFilter filter, final GitLabPageRequest request)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return list(LIST_TREE, filter.toQueryParameters(), request, TREE_OBJECT_KEYSET_SPEC, id);
    }

    /**
     * Call blobs raw ({@code GET /projects/{id}/repository/blobs/{sha}/raw}).
     *
     * @param id the id
     * @param sha the sha
     * @throws IllegalArgumentException if {@code id} or {@code sha} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public void callBlobsRaw(final String id, final String sha) throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNotBlank(sha, "sha");
        caller.send(get(CALL_BLOBS_RAW, id, sha));
    }

    /**
     * Call blob ({@code GET /projects/{id}/repository/blobs/{sha}}).
     *
     * @param id the id
     * @param sha the sha
     * @throws IllegalArgumentException if {@code id} or {@code sha} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public void callBlob(final String id, final String sha) throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNotBlank(sha, "sha");
        caller.send(get(CALL_BLOB, id, sha));
    }

    /**
     * Call archive ({@code GET /projects/{id}/repository/archive}).
     *
     * @param id the id
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public void callArchive(final String id) throws IOException {
        callArchive(id, GitLabProjectRepositoriesCallArchiveFilter.empty());
    }

    /**
     * Call archive ({@code GET /projects/{id}/repository/archive}).
     *
     * @param id the id
     * @param filter the optional query parameters
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public void callArchive(final String id, final GitLabProjectRepositoriesCallArchiveFilter filter)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNonNull(filter, PARAM_FILTER);
        caller.send(get(CALL_ARCHIVE, id).withQuery(filter.toQueryParameters()));
    }

    /**
     * Get compare ({@code GET /projects/{id}/repository/compare}).
     *
     * @param id the id
     * @param filter the query parameters
     * @return the resource
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabCompare getCompare(final String id, final GitLabProjectRepositoriesGetCompareFilter filter)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNonNull(filter, PARAM_FILTER);
        return caller.fetch(get(GET_COMPARE, id).withQuery(filter.toQueryParameters()), GitLabCompare.class);
    }

    /**
     * Get health ({@code GET /projects/{id}/repository/health}).
     *
     * @param id the id
     * @return the resource
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabRepositoryHealth getHealth(final String id) throws IOException {
        return getHealth(id, GitLabProjectRepositoriesGetHealthFilter.empty());
    }

    /**
     * Get health ({@code GET /projects/{id}/repository/health}).
     *
     * @param id the id
     * @param filter the optional query parameters
     * @return the resource
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabRepositoryHealth getHealth(final String id, final GitLabProjectRepositoriesGetHealthFilter filter)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNonNull(filter, PARAM_FILTER);
        return caller.fetch(get(GET_HEALTH, id).withQuery(filter.toQueryParameters()), GitLabRepositoryHealth.class);
    }

    /**
     * List contributors ({@code GET /projects/{id}/repository/contributors}).
     *
     * @param id the id
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabContributor> listContributors(final String id) throws IOException {
        return listContributors(
                id, GitLabProjectRepositoriesListContributorsFilter.empty(), GitLabPageRequest.byPage());
    }

    /**
     * List contributors ({@code GET /projects/{id}/repository/contributors}).
     *
     * @param id the id
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabContributor> listContributors(final String id, final GitLabPageRequest request)
            throws IOException {
        return listContributors(id, GitLabProjectRepositoriesListContributorsFilter.empty(), request);
    }

    /**
     * List contributors ({@code GET /projects/{id}/repository/contributors}).
     *
     * @param id the id
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabContributor> listContributors(
            final String id, final GitLabProjectRepositoriesListContributorsFilter filter) throws IOException {
        return listContributors(id, filter, GitLabPageRequest.byPage());
    }

    /**
     * List contributors ({@code GET /projects/{id}/repository/contributors}).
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
    public GitLabPage<GitLabContributor> listContributors(
            final String id,
            final GitLabProjectRepositoriesListContributorsFilter filter,
            final GitLabPageRequest request)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return list(LIST_CONTRIBUTORS, filter.toQueryParameters(), request, CONTRIBUTOR_SPEC, id);
    }

    /**
     * Get merge base ({@code GET /projects/{id}/repository/merge_base}).
     *
     * @param id the id
     * @param filter the query parameters
     * @return the resource
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabCommit getMergeBase(final String id, final GitLabProjectRepositoriesGetMergeBaseFilter filter)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNonNull(filter, PARAM_FILTER);
        return caller.fetch(get(GET_MERGE_BASE, id).withQuery(filter.toQueryParameters()), GitLabCommit.class);
    }

    /**
     * Batch blob ({@code POST /projects/{id}/repository/blobs/batch}).
     *
     * @param id the id
     * @param payload the request body
     * @return the items
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public List<GitLabBatchBlob> batchBlob(final String id, final GitLabProjectRepositoriesBatchBlobPayload payload)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNonNull(payload, "payload");
        return caller.fetch(caller.json(post(BATCH_BLOB, id), payload), BATCH_BLOB_LIST_TYPE);
    }

    /**
     * List changed paths ({@code GET /projects/{id}/repository/changed_paths}).
     *
     * @param id the id
     * @param filter the query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabChangedPath> listChangedPaths(
            final String id, final GitLabProjectRepositoriesListChangedPathsFilter filter) throws IOException {
        return listChangedPaths(id, filter, GitLabPageRequest.byPage());
    }

    /**
     * List changed paths ({@code GET /projects/{id}/repository/changed_paths}).
     *
     * @param id the id
     * @param filter the query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabChangedPath> listChangedPaths(
            final String id,
            final GitLabProjectRepositoriesListChangedPathsFilter filter,
            final GitLabPageRequest request)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return list(LIST_CHANGED_PATHS, filter.toQueryParameters(), request, CHANGED_PATH_SPEC, id);
    }

    /**
     * Get diverging commits ({@code GET /projects/{id}/repository/diverging_commits}).
     *
     * @param id the id
     * @param filter the query parameters
     * @return the resource
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabDivergingCommitCount getDivergingCommits(
            final String id, final GitLabProjectRepositoriesGetDivergingCommitsFilter filter) throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNonNull(filter, PARAM_FILTER);
        return caller.fetch(
                get(GET_DIVERGING_COMMITS, id).withQuery(filter.toQueryParameters()), GitLabDivergingCommitCount.class);
    }

    /**
     * List diff stats ({@code GET /projects/{id}/repository/diff_stats}).
     *
     * @param id the id
     * @param filter the query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabDiffStat> listDiffStats(
            final String id, final GitLabProjectRepositoriesListDiffStatsFilter filter) throws IOException {
        return listDiffStats(id, filter, GitLabPageRequest.byPage());
    }

    /**
     * List diff stats ({@code GET /projects/{id}/repository/diff_stats}).
     *
     * @param id the id
     * @param filter the query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabDiffStat> listDiffStats(
            final String id, final GitLabProjectRepositoriesListDiffStatsFilter filter, final GitLabPageRequest request)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return list(LIST_DIFF_STATS, filter.toQueryParameters(), request, DIFF_STAT_SPEC, id);
    }

    /**
     * Get changelog ({@code GET /projects/{id}/repository/changelog}).
     *
     * @param id the id
     * @param filter the query parameters
     * @return the resource
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabChangelog getChangelog(final String id, final GitLabProjectRepositoriesGetChangelogFilter filter)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNonNull(filter, PARAM_FILTER);
        return caller.fetch(get(GET_CHANGELOG, id).withQuery(filter.toQueryParameters()), GitLabChangelog.class);
    }

    /**
     * Create changelog ({@code POST /projects/{id}/repository/changelog}).
     *
     * @param id the id
     * @param payload the request body
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public void createChangelog(final String id, final GitLabProjectRepositoriesCreateChangelogPayload payload)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNonNull(payload, "payload");
        caller.send(caller.json(post(GET_CHANGELOG, id), payload));
    }

    /**
     * Create changelog ({@code POST /projects/{id}/repository/changelog}).
     *
     * @param id the id
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public void createChangelog(final String id) throws IOException {
        requireNotBlank(id, PARAM_ID);
        caller.send(post(GET_CHANGELOG, id));
    }
}
