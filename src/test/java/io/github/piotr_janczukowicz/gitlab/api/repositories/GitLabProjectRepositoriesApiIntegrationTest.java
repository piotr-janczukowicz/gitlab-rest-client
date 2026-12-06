package io.github.piotr_janczukowicz.gitlab.api.repositories;

import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.gitlab.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabCommit;
import io.github.piotr_janczukowicz.gitlab.client.GitLabCaller;
import io.github.piotr_janczukowicz.gitlab.client.GitLabClient;
import io.github.piotr_janczukowicz.gitlab.client.exception.GitLabNotFoundException;
import io.github.piotr_janczukowicz.gitlab.test.GitLabApiStubSupport;
import io.github.piotr_janczukowicz.test.http.StubHttpServer;
import io.github.piotr_janczukowicz.testsupport.IntegrationTest;
import io.github.piotr_janczukowicz.testsupport.IoConsumer;
import io.github.piotr_janczukowicz.testsupport.IoFunction;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.io.IOException;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitLabProjectRepositoriesApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabProjectRepositoriesApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabProjectRepositoriesApi(GitLabCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitLabProjectRepositoriesApi> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            request.accept(new GitLabProjectRepositoriesApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void listTree_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/repository/tree",
                GitLabApiStubSupport.okJson(
                                "[" + FileUtils.readString(GitLabTreeObject.class, "tree-object.json") + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/api/v4/projects/group%2Fsub%2Fproject/repository/tree?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitLabTreeObject.class, "tree-object.json") + "]"));

        final List<GitLabTreeObject> items =
                call(api -> api.listTree("group/sub/project").all());

        assertThat(items)
                .containsExactly(RepositoriesCatalogFixtures.treeObject(), RepositoriesCatalogFixtures.treeObject());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/repository/tree", 2);
    }

    @Test
    void callBlobsRaw_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/repository/blobs/sha/raw",
                GitLabApiStubSupport.noContent());

        run(api -> api.callBlobsRaw("group/sub/project", "sha"));

        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/repository/blobs/sha/raw");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/repository/blobs/sha/raw");
    }

    @Test
    void callBlobsRaw_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/repository/blobs/sha/raw",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectRepositoriesApi> request = api -> api.callBlobsRaw("group/sub/project", "sha");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/repository/blobs/sha/raw");
    }

    @Test
    void callBlob_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(GET, "/api/v4/projects/group%2Fsub%2Fproject/repository/blobs/sha", GitLabApiStubSupport.noContent());

        run(api -> api.callBlob("group/sub/project", "sha"));

        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/repository/blobs/sha");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/repository/blobs/sha");
    }

    @Test
    void callBlob_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/api/v4/projects/group%2Fsub%2Fproject/repository/blobs/sha", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectRepositoriesApi> request = api -> api.callBlob("group/sub/project", "sha");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/repository/blobs/sha");
    }

    @Test
    void callArchive_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(GET, "/api/v4/projects/group%2Fsub%2Fproject/repository/archive", GitLabApiStubSupport.noContent());

        run(api -> api.callArchive("group/sub/project"));

        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/repository/archive");
        HTTP.verifyNoQueryParam(GET, "/api/v4/projects/group%2Fsub%2Fproject/repository/archive", "sha");
        HTTP.verifyNoQueryParam(GET, "/api/v4/projects/group%2Fsub%2Fproject/repository/archive", "ref_type");
        HTTP.verifyNoQueryParam(GET, "/api/v4/projects/group%2Fsub%2Fproject/repository/archive", "format");
        HTTP.verifyNoQueryParam(GET, "/api/v4/projects/group%2Fsub%2Fproject/repository/archive", "path");
        HTTP.verifyNoQueryParam(GET, "/api/v4/projects/group%2Fsub%2Fproject/repository/archive", "include_lfs_blobs");
        HTTP.verifyNoQueryParam(GET, "/api/v4/projects/group%2Fsub%2Fproject/repository/archive", "exclude_paths");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/repository/archive");
    }

    @Test
    void callArchive_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/api/v4/projects/group%2Fsub%2Fproject/repository/archive", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectRepositoriesApi> request = api -> api.callArchive("group/sub/project");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/repository/archive");
    }

    @Test
    void getCompare_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/repository/compare",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabCompare.class, "compare.json")));

        final GitLabCompare result = call(
                api -> api.getCompare("group/sub/project", GitLabProjectRepositoriesGetCompareFilter.of("from", "to")));

        assertThat(result).isEqualTo(RepositoriesCatalogFixtures.compare());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/repository/compare");
        HTTP.verifyQueryParam(GET, "/api/v4/projects/group%2Fsub%2Fproject/repository/compare", "from", "from");
        HTTP.verifyQueryParam(GET, "/api/v4/projects/group%2Fsub%2Fproject/repository/compare", "to", "to");
        HTTP.verifyNoQueryParam(GET, "/api/v4/projects/group%2Fsub%2Fproject/repository/compare", "from_project_id");
        HTTP.verifyNoQueryParam(GET, "/api/v4/projects/group%2Fsub%2Fproject/repository/compare", "straight");
        HTTP.verifyNoQueryParam(GET, "/api/v4/projects/group%2Fsub%2Fproject/repository/compare", "unidiff");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/repository/compare");
    }

    @Test
    void getCompare_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/api/v4/projects/group%2Fsub%2Fproject/repository/compare", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectRepositoriesApi, Object> request =
                api -> api.getCompare("group/sub/project", GitLabProjectRepositoriesGetCompareFilter.of("from", "to"));

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/repository/compare");
    }

    @Test
    void getHealth_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/repository/health",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabRepositoryHealth.class, "repository-health.json")));

        final GitLabRepositoryHealth result = call(api -> api.getHealth("group/sub/project"));

        assertThat(result).isEqualTo(RepositoriesCatalogFixtures.repositoryHealth());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/repository/health");
        HTTP.verifyNoQueryParam(GET, "/api/v4/projects/group%2Fsub%2Fproject/repository/health", "generate");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/repository/health");
    }

    @Test
    void getHealth_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/api/v4/projects/group%2Fsub%2Fproject/repository/health", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectRepositoriesApi, Object> request = api -> api.getHealth("group/sub/project");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/repository/health");
    }

    @Test
    void listContributors_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/repository/contributors",
                GitLabApiStubSupport.okJson(
                                "[" + FileUtils.readString(GitLabContributor.class, "contributor.json") + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/api/v4/projects/group%2Fsub%2Fproject/repository/contributors?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitLabContributor.class, "contributor.json") + "]"));

        final List<GitLabContributor> items =
                call(api -> api.listContributors("group/sub/project").all());

        assertThat(items)
                .containsExactly(RepositoriesCatalogFixtures.contributor(), RepositoriesCatalogFixtures.contributor());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/repository/contributors", 2);
    }

    @Test
    void getMergeBase_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/repository/merge_base",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabCommit.class, "commit.json")));

        final GitLabCommit result = call(api ->
                api.getMergeBase("group/sub/project", GitLabProjectRepositoriesGetMergeBaseFilter.of(List.of("ref"))));

        assertThat(result).isEqualTo(CommonCatalogFixtures.commit());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/repository/merge_base");
        HTTP.verifyQueryParam(GET, "/api/v4/projects/group%2Fsub%2Fproject/repository/merge_base", "refs", "ref");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/repository/merge_base");
    }

    @Test
    void getMergeBase_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/api/v4/projects/group%2Fsub%2Fproject/repository/merge_base", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectRepositoriesApi, Object> request = api ->
                api.getMergeBase("group/sub/project", GitLabProjectRepositoriesGetMergeBaseFilter.of(List.of("ref")));

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/repository/merge_base");
    }

    @Test
    void batchBlob_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/repository/blobs/batch",
                GitLabApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitLabBatchBlob.class, "batch-blob.json") + "]"));

        final List<GitLabBatchBlob> result = call(api ->
                api.batchBlob("group/sub/project", RepositoriesCatalogFixtures.projectRepositoriesBatchBlobPayload()));

        assertThat(result).containsExactly(RepositoriesCatalogFixtures.batchBlob());
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/repository/blobs/batch");
        HTTP.verifyBody(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/repository/blobs/batch",
                GitLabApiStubSupport.json(RepositoriesCatalogFixtures.projectRepositoriesBatchBlobPayload()));
        HTTP.verifyHeader(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/repository/blobs/batch",
                "Content-Type",
                "application/json");
    }

    @Test
    void listChangedPaths_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/repository/changed_paths",
                GitLabApiStubSupport.okJson(
                                "[" + FileUtils.readString(GitLabChangedPath.class, "changed-path.json") + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/api/v4/projects/group%2Fsub%2Fproject/repository/changed_paths?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitLabChangedPath.class, "changed-path.json") + "]"));

        final List<GitLabChangedPath> items = call(api -> api.listChangedPaths(
                        "group/sub/project", GitLabProjectRepositoriesListChangedPathsFilter.of("from", "to"))
                .all());

        assertThat(items)
                .containsExactly(RepositoriesCatalogFixtures.changedPath(), RepositoriesCatalogFixtures.changedPath());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/repository/changed_paths", 2);
    }

    @Test
    void getDivergingCommits_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/repository/diverging_commits",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabDivergingCommitCount.class, "diverging-commit-count.json")));

        final GitLabDivergingCommitCount result = call(api -> api.getDivergingCommits(
                "group/sub/project", GitLabProjectRepositoriesGetDivergingCommitsFilter.of("from", "to")));

        assertThat(result).isEqualTo(RepositoriesCatalogFixtures.divergingCommitCount());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/repository/diverging_commits");
        HTTP.verifyQueryParam(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/repository/diverging_commits", "from", "from");
        HTTP.verifyQueryParam(GET, "/api/v4/projects/group%2Fsub%2Fproject/repository/diverging_commits", "to", "to");
        HTTP.verifyNoQueryParam(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/repository/diverging_commits", "max_count");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/repository/diverging_commits");
    }

    @Test
    void getDivergingCommits_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/repository/diverging_commits",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectRepositoriesApi, Object> request = api -> api.getDivergingCommits(
                "group/sub/project", GitLabProjectRepositoriesGetDivergingCommitsFilter.of("from", "to"));

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/repository/diverging_commits");
    }

    @Test
    void listDiffStats_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/repository/diff_stats",
                GitLabApiStubSupport.okJson("[" + FileUtils.readString(GitLabDiffStat.class, "diff-stat.json") + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/api/v4/projects/group%2Fsub%2Fproject/repository/diff_stats?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson("[" + FileUtils.readString(GitLabDiffStat.class, "diff-stat.json") + "]"));

        final List<GitLabDiffStat> items = call(api -> api.listDiffStats(
                        "group/sub/project", GitLabProjectRepositoriesListDiffStatsFilter.of("from", "to"))
                .all());

        assertThat(items)
                .containsExactly(RepositoriesCatalogFixtures.diffStat(), RepositoriesCatalogFixtures.diffStat());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/repository/diff_stats", 2);
    }

    @Test
    void getChangelog_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/repository/changelog",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabChangelog.class, "changelog.json")));

        final GitLabChangelog result = call(
                api -> api.getChangelog("group/sub/project", GitLabProjectRepositoriesGetChangelogFilter.of("1.2.3")));

        assertThat(result).isEqualTo(RepositoriesCatalogFixtures.changelog());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/repository/changelog");
        HTTP.verifyQueryParam(GET, "/api/v4/projects/group%2Fsub%2Fproject/repository/changelog", "version", "1.2.3");
        HTTP.verifyNoQueryParam(GET, "/api/v4/projects/group%2Fsub%2Fproject/repository/changelog", "from");
        HTTP.verifyNoQueryParam(GET, "/api/v4/projects/group%2Fsub%2Fproject/repository/changelog", "to");
        HTTP.verifyNoQueryParam(GET, "/api/v4/projects/group%2Fsub%2Fproject/repository/changelog", "date");
        HTTP.verifyNoQueryParam(GET, "/api/v4/projects/group%2Fsub%2Fproject/repository/changelog", "trailer");
        HTTP.verifyNoQueryParam(GET, "/api/v4/projects/group%2Fsub%2Fproject/repository/changelog", "config_file");
        HTTP.verifyNoQueryParam(GET, "/api/v4/projects/group%2Fsub%2Fproject/repository/changelog", "config_file_ref");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/repository/changelog");
    }

    @Test
    void getChangelog_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/api/v4/projects/group%2Fsub%2Fproject/repository/changelog", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectRepositoriesApi, Object> request =
                api -> api.getChangelog("group/sub/project", GitLabProjectRepositoriesGetChangelogFilter.of("1.2.3"));

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/repository/changelog");
    }

    @Test
    void createChangelog_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                POST, "/api/v4/projects/group%2Fsub%2Fproject/repository/changelog", GitLabApiStubSupport.noContent());

        run(api -> api.createChangelog(
                "group/sub/project", RepositoriesCatalogFixtures.projectRepositoriesCreateChangelogPayload()));

        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/repository/changelog");
        HTTP.verifyBody(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/repository/changelog",
                GitLabApiStubSupport.json(RepositoriesCatalogFixtures.projectRepositoriesCreateChangelogPayload()));
        HTTP.verifyHeader(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/repository/changelog",
                "Content-Type",
                "application/json");
    }

    @Test
    void createChangelog_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/projects/group%2Fsub%2Fproject/repository/changelog", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectRepositoriesApi> request = api -> api.createChangelog(
                "group/sub/project", RepositoriesCatalogFixtures.projectRepositoriesCreateChangelogPayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/repository/changelog");
    }

    @Test
    void createChangelogWithoutBody_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                POST, "/api/v4/projects/group%2Fsub%2Fproject/repository/changelog", GitLabApiStubSupport.noContent());

        run(api -> api.createChangelog("group/sub/project"));

        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/repository/changelog");
        HTTP.verifyAbsentBody(POST, "/api/v4/projects/group%2Fsub%2Fproject/repository/changelog");
    }

    @Test
    void createChangelogWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/projects/group%2Fsub%2Fproject/repository/changelog", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectRepositoriesApi> request = api -> api.createChangelog("group/sub/project");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/repository/changelog");
    }
}
