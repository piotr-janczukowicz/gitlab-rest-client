package io.github.piotr_janczukowicz.gitlab.api.commits;

import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.gitlab.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabCommit;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabCommitDetail;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabDiff;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabMergeRequestBasic;
import io.github.piotr_janczukowicz.gitlab.client.GitLabCaller;
import io.github.piotr_janczukowicz.gitlab.client.GitLabClient;
import io.github.piotr_janczukowicz.gitlab.client.exception.GitLabNotFoundException;
import io.github.piotr_janczukowicz.gitlab.test.GitLabApiStubSupport;
import io.github.piotr_janczukowicz.test.http.StubHttpServer;
import io.github.piotr_janczukowicz.testsupport.IntegrationTest;
import io.github.piotr_janczukowicz.testsupport.IoFunction;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.io.IOException;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitLabProjectCommitsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabProjectCommitsApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabProjectCommitsApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void listStatuses_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/repository/commits/sha/statuses",
                GitLabApiStubSupport.okJson(
                                "[" + FileUtils.readString(GitLabCommitStatus.class, "commit-status.json") + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/api/v4/projects/group%2Fsub%2Fproject/repository/commits/sha/statuses?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitLabCommitStatus.class, "commit-status.json") + "]"));

        final List<GitLabCommitStatus> items =
                call(api -> api.listStatuses("group/sub/project", "sha").all());

        assertThat(items).containsExactly(CommitsCatalogFixtures.commitStatus(), CommitsCatalogFixtures.commitStatus());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/repository/commits/sha/statuses", 2);
    }

    @Test
    void create_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/statuses/sha",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabCommitStatus.class, "commit-status.json")));

        final GitLabCommitStatus result = call(
                api -> api.create("group/sub/project", "sha", CommitsCatalogFixtures.projectCommitsCreatePayload()));

        assertThat(result).isEqualTo(CommitsCatalogFixtures.commitStatus());
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/statuses/sha");
        HTTP.verifyBody(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/statuses/sha",
                GitLabApiStubSupport.json(CommitsCatalogFixtures.projectCommitsCreatePayload()));
        HTTP.verifyHeader(
                POST, "/api/v4/projects/group%2Fsub%2Fproject/statuses/sha", "Content-Type", "application/json");
    }

    @Test
    void create_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/projects/group%2Fsub%2Fproject/statuses/sha", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectCommitsApi, Object> request =
                api -> api.create("group/sub/project", "sha", CommitsCatalogFixtures.projectCommitsCreatePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/statuses/sha");
    }

    @Test
    void list_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/repository/commits",
                GitLabApiStubSupport.okJson("[" + FileUtils.readString(GitLabCommit.class, "commit.json") + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/api/v4/projects/group%2Fsub%2Fproject/repository/commits?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson("[" + FileUtils.readString(GitLabCommit.class, "commit.json") + "]"));

        final List<GitLabCommit> items =
                call(api -> api.list("group/sub/project").all());

        assertThat(items).containsExactly(CommonCatalogFixtures.commit(), CommonCatalogFixtures.commit());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/repository/commits", 2);
    }

    @Test
    void createCommits_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/repository/commits",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabCommitDetail.class, "commit-detail.json")));

        final GitLabCommitDetail result = call(api ->
                api.createCommits("group/sub/project", CommitsCatalogFixtures.projectCommitsCreateCommitsPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.commitDetail());
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/repository/commits");
        HTTP.verifyBody(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/repository/commits",
                GitLabApiStubSupport.json(CommitsCatalogFixtures.projectCommitsCreateCommitsPayload()));
        HTTP.verifyHeader(
                POST, "/api/v4/projects/group%2Fsub%2Fproject/repository/commits", "Content-Type", "application/json");
    }

    @Test
    void createCommits_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/projects/group%2Fsub%2Fproject/repository/commits", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectCommitsApi, Object> request = api ->
                api.createCommits("group/sub/project", CommitsCatalogFixtures.projectCommitsCreateCommitsPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/repository/commits");
    }

    @Test
    void get_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/repository/commits/sha",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabCommitDetail.class, "commit-detail.json")));

        final Optional<GitLabCommitDetail> result = call(api -> api.get("group/sub/project", "sha"));

        assertThat(result).contains(CommonCatalogFixtures.commitDetail());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/repository/commits/sha");
        HTTP.verifyNoQueryParam(GET, "/api/v4/projects/group%2Fsub%2Fproject/repository/commits/sha", "stats");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/repository/commits/sha");
    }

    @Test
    void get_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/repository/commits/sha", GitLabApiStubSupport.notFound());

        final Optional<GitLabCommitDetail> result = call(api -> api.get("group/sub/project", "sha"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/repository/commits/sha");
    }

    @Test
    void listDiff_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/repository/commits/sha/diff",
                GitLabApiStubSupport.okJson("[" + FileUtils.readString(GitLabDiff.class, "diff.json") + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/api/v4/projects/group%2Fsub%2Fproject/repository/commits/sha/diff?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson("[" + FileUtils.readString(GitLabDiff.class, "diff.json") + "]"));

        final List<GitLabDiff> items =
                call(api -> api.listDiff("group/sub/project", "sha").all());

        assertThat(items).containsExactly(CommonCatalogFixtures.diff(), CommonCatalogFixtures.diff());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/repository/commits/sha/diff", 2);
    }

    @Test
    void listComments_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/repository/commits/sha/comments",
                GitLabApiStubSupport.okJson(
                                "[" + FileUtils.readString(GitLabCommitNote.class, "commit-note.json") + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/api/v4/projects/group%2Fsub%2Fproject/repository/commits/sha/comments?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitLabCommitNote.class, "commit-note.json") + "]"));

        final List<GitLabCommitNote> items =
                call(api -> api.listComments("group/sub/project", "sha").all());

        assertThat(items).containsExactly(CommitsCatalogFixtures.commitNote(), CommitsCatalogFixtures.commitNote());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/repository/commits/sha/comments", 2);
    }

    @Test
    void createComment_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/repository/commits/sha/comments",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabCommitNote.class, "commit-note.json")));

        final GitLabCommitNote result = call(api -> api.createComment(
                "group/sub/project", "sha", CommitsCatalogFixtures.projectCommitsCreateCommentPayload()));

        assertThat(result).isEqualTo(CommitsCatalogFixtures.commitNote());
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/repository/commits/sha/comments");
        HTTP.verifyBody(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/repository/commits/sha/comments",
                GitLabApiStubSupport.json(CommitsCatalogFixtures.projectCommitsCreateCommentPayload()));
        HTTP.verifyHeader(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/repository/commits/sha/comments",
                "Content-Type",
                "application/json");
    }

    @Test
    void createComment_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/repository/commits/sha/comments",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectCommitsApi, Object> request = api -> api.createComment(
                "group/sub/project", "sha", CommitsCatalogFixtures.projectCommitsCreateCommentPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/repository/commits/sha/comments");
    }

    @Test
    void getSequence_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/repository/commits/sha/sequence",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabCommitSequence.class, "commit-sequence.json")));

        final Optional<GitLabCommitSequence> result = call(api -> api.getSequence("group/sub/project", "sha"));

        assertThat(result).contains(CommitsCatalogFixtures.commitSequence());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/repository/commits/sha/sequence");
        HTTP.verifyNoQueryParam(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/repository/commits/sha/sequence", "first_parent");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/repository/commits/sha/sequence");
    }

    @Test
    void getSequence_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/repository/commits/sha/sequence",
                GitLabApiStubSupport.notFound());

        final Optional<GitLabCommitSequence> result = call(api -> api.getSequence("group/sub/project", "sha"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/repository/commits/sha/sequence");
    }

    @Test
    void cherryPick_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/repository/commits/sha/cherry_pick",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabCommit.class, "commit.json")));

        final GitLabCommit result = call(api ->
                api.cherryPick("group/sub/project", "sha", CommitsCatalogFixtures.projectCommitsCherryPickPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.commit());
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/repository/commits/sha/cherry_pick");
        HTTP.verifyBody(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/repository/commits/sha/cherry_pick",
                GitLabApiStubSupport.json(CommitsCatalogFixtures.projectCommitsCherryPickPayload()));
        HTTP.verifyHeader(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/repository/commits/sha/cherry_pick",
                "Content-Type",
                "application/json");
    }

    @Test
    void cherryPick_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/repository/commits/sha/cherry_pick",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectCommitsApi, Object> request = api ->
                api.cherryPick("group/sub/project", "sha", CommitsCatalogFixtures.projectCommitsCherryPickPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/repository/commits/sha/cherry_pick");
    }

    @Test
    void revert_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/repository/commits/sha/revert",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabCommit.class, "commit.json")));

        final GitLabCommit result = call(
                api -> api.revert("group/sub/project", "sha", CommitsCatalogFixtures.projectCommitsRevertPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.commit());
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/repository/commits/sha/revert");
        HTTP.verifyBody(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/repository/commits/sha/revert",
                GitLabApiStubSupport.json(CommitsCatalogFixtures.projectCommitsRevertPayload()));
        HTTP.verifyHeader(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/repository/commits/sha/revert",
                "Content-Type",
                "application/json");
    }

    @Test
    void revert_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/repository/commits/sha/revert",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectCommitsApi, Object> request =
                api -> api.revert("group/sub/project", "sha", CommitsCatalogFixtures.projectCommitsRevertPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/repository/commits/sha/revert");
    }

    @Test
    void listRefs_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/repository/commits/sha/refs",
                GitLabApiStubSupport.okJson("[" + FileUtils.readString(GitLabBasicRef.class, "basic-ref.json") + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/api/v4/projects/group%2Fsub%2Fproject/repository/commits/sha/refs?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson("[" + FileUtils.readString(GitLabBasicRef.class, "basic-ref.json") + "]"));

        final List<GitLabBasicRef> items =
                call(api -> api.listRefs("group/sub/project", "sha").all());

        assertThat(items).containsExactly(CommitsCatalogFixtures.basicRef(), CommitsCatalogFixtures.basicRef());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/repository/commits/sha/refs", 2);
    }

    @Test
    void listMergeRequests_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/repository/commits/sha/merge_requests",
                GitLabApiStubSupport.okJson("["
                                + FileUtils.readString(GitLabMergeRequestBasic.class, "merge-request-basic.json") + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/api/v4/projects/group%2Fsub%2Fproject/repository/commits/sha/merge_requests?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitLabMergeRequestBasic.class, "merge-request-basic.json") + "]"));

        final List<GitLabMergeRequestBasic> items =
                call(api -> api.listMergeRequests("group/sub/project", "sha").all());

        assertThat(items)
                .containsExactly(CommonCatalogFixtures.mergeRequestBasic(), CommonCatalogFixtures.mergeRequestBasic());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/repository/commits/sha/merge_requests", 2);
    }

    @Test
    void getSignature_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/repository/commits/sha/signature",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabCommitSignature.class, "commit-signature.json")));

        final Optional<GitLabCommitSignature> result = call(api -> api.getSignature("group/sub/project", "sha"));

        assertThat(result).contains(CommitsCatalogFixtures.commitSignature());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/repository/commits/sha/signature");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/repository/commits/sha/signature");
    }

    @Test
    void getSignature_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/repository/commits/sha/signature",
                GitLabApiStubSupport.notFound());

        final Optional<GitLabCommitSignature> result = call(api -> api.getSignature("group/sub/project", "sha"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/repository/commits/sha/signature");
    }
}
