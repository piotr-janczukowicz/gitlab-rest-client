package io.github.piotr_janczukowicz.gitlab.api.discussions;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static io.github.piotr_janczukowicz.http.HttpMethod.PUT;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.gitlab.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabNote;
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
class GitLabProjectDiscussionsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabProjectDiscussionsApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabProjectDiscussionsApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void listIssuesDiscussions_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/discussions",
                GitLabApiStubSupport.okJson("[" + FileUtils.readString(GitLabDiscussion.class, "discussion.json") + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/discussions?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitLabDiscussion.class, "discussion.json") + "]"));

        final List<GitLabDiscussion> items = call(api ->
                api.listIssuesDiscussions("group/sub/project", 3_000_000_000L).all());

        assertThat(items)
                .containsExactly(DiscussionsCatalogFixtures.discussion(), DiscussionsCatalogFixtures.discussion());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/discussions", 2);
    }

    @Test
    void createIssuesDiscussions_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/discussions",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabDiscussion.class, "discussion.json")));

        final GitLabDiscussion result = call(api -> api.createIssuesDiscussions(
                "group/sub/project",
                3_000_000_000L,
                DiscussionsCatalogFixtures.projectDiscussionsCreateIssuesDiscussionsPayload()));

        assertThat(result).isEqualTo(DiscussionsCatalogFixtures.discussion());
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/discussions");
        HTTP.verifyBody(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/discussions",
                GitLabApiStubSupport.json(
                        DiscussionsCatalogFixtures.projectDiscussionsCreateIssuesDiscussionsPayload()));
        HTTP.verifyHeader(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/discussions",
                "Content-Type",
                "application/json");
    }

    @Test
    void createIssuesDiscussions_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/discussions",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectDiscussionsApi, Object> request = api -> api.createIssuesDiscussions(
                "group/sub/project",
                3_000_000_000L,
                DiscussionsCatalogFixtures.projectDiscussionsCreateIssuesDiscussionsPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/discussions");
    }

    @Test
    void getIssuesDiscussions_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/discussions/discussion_id",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabDiscussion.class, "discussion.json")));

        final Optional<GitLabDiscussion> result =
                call(api -> api.getIssuesDiscussions("group/sub/project", 3_000_000_000L, "discussion_id"));

        assertThat(result).contains(DiscussionsCatalogFixtures.discussion());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/discussions/discussion_id");
        HTTP.verifyAbsentBody(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/discussions/discussion_id");
    }

    @Test
    void getIssuesDiscussions_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/discussions/discussion_id",
                GitLabApiStubSupport.notFound());

        final Optional<GitLabDiscussion> result =
                call(api -> api.getIssuesDiscussions("group/sub/project", 3_000_000_000L, "discussion_id"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/discussions/discussion_id");
    }

    @Test
    void updateIssuesDiscussions_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/discussions/discussion_id",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabDiscussion.class, "discussion.json")));

        final GitLabDiscussion result = call(api -> api.updateIssuesDiscussions(
                "group/sub/project",
                3_000_000_000L,
                "discussion_id",
                DiscussionsCatalogFixtures.projectDiscussionsUpdateIssuesDiscussionsPayload()));

        assertThat(result).isEqualTo(DiscussionsCatalogFixtures.discussion());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/discussions/discussion_id");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/discussions/discussion_id",
                GitLabApiStubSupport.json(
                        DiscussionsCatalogFixtures.projectDiscussionsUpdateIssuesDiscussionsPayload()));
        HTTP.verifyHeader(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/discussions/discussion_id",
                "Content-Type",
                "application/json");
    }

    @Test
    void updateIssuesDiscussions_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/discussions/discussion_id",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectDiscussionsApi, Object> request = api -> api.updateIssuesDiscussions(
                "group/sub/project",
                3_000_000_000L,
                "discussion_id",
                DiscussionsCatalogFixtures.projectDiscussionsUpdateIssuesDiscussionsPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/discussions/discussion_id");
    }

    @Test
    void listSnippetsDiscussions_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000/discussions",
                GitLabApiStubSupport.okJson("[" + FileUtils.readString(GitLabDiscussion.class, "discussion.json") + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000/discussions?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitLabDiscussion.class, "discussion.json") + "]"));

        final List<GitLabDiscussion> items = call(api ->
                api.listSnippetsDiscussions("group/sub/project", 3_000_000_000L).all());

        assertThat(items)
                .containsExactly(DiscussionsCatalogFixtures.discussion(), DiscussionsCatalogFixtures.discussion());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000/discussions", 2);
    }

    @Test
    void createSnippetsDiscussions_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000/discussions",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabDiscussion.class, "discussion.json")));

        final GitLabDiscussion result = call(api -> api.createSnippetsDiscussions(
                "group/sub/project",
                3_000_000_000L,
                DiscussionsCatalogFixtures.projectDiscussionsCreateSnippetsDiscussionsPayload()));

        assertThat(result).isEqualTo(DiscussionsCatalogFixtures.discussion());
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000/discussions");
        HTTP.verifyBody(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000/discussions",
                GitLabApiStubSupport.json(
                        DiscussionsCatalogFixtures.projectDiscussionsCreateSnippetsDiscussionsPayload()));
        HTTP.verifyHeader(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000/discussions",
                "Content-Type",
                "application/json");
    }

    @Test
    void createSnippetsDiscussions_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000/discussions",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectDiscussionsApi, Object> request = api -> api.createSnippetsDiscussions(
                "group/sub/project",
                3_000_000_000L,
                DiscussionsCatalogFixtures.projectDiscussionsCreateSnippetsDiscussionsPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000/discussions");
    }

    @Test
    void getSnippetsDiscussions_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000/discussions/discussion_id",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabDiscussion.class, "discussion.json")));

        final Optional<GitLabDiscussion> result =
                call(api -> api.getSnippetsDiscussions("group/sub/project", 3_000_000_000L, "discussion_id"));

        assertThat(result).contains(DiscussionsCatalogFixtures.discussion());
        HTTP.verifyRequested(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000/discussions/discussion_id");
        HTTP.verifyAbsentBody(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000/discussions/discussion_id");
    }

    @Test
    void getSnippetsDiscussions_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000/discussions/discussion_id",
                GitLabApiStubSupport.notFound());

        final Optional<GitLabDiscussion> result =
                call(api -> api.getSnippetsDiscussions("group/sub/project", 3_000_000_000L, "discussion_id"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000/discussions/discussion_id");
    }

    @Test
    void listRequestsDiscussions_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/discussions",
                GitLabApiStubSupport.okJson("[" + FileUtils.readString(GitLabDiscussion.class, "discussion.json") + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/discussions?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitLabDiscussion.class, "discussion.json") + "]"));

        final List<GitLabDiscussion> items = call(api ->
                api.listRequestsDiscussions("group/sub/project", 3_000_000_000L).all());

        assertThat(items)
                .containsExactly(DiscussionsCatalogFixtures.discussion(), DiscussionsCatalogFixtures.discussion());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/discussions", 2);
    }

    @Test
    void createRequestsDiscussions_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/discussions",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabDiscussion.class, "discussion.json")));

        final GitLabDiscussion result = call(api -> api.createRequestsDiscussions(
                "group/sub/project",
                3_000_000_000L,
                DiscussionsCatalogFixtures.projectDiscussionsCreateRequestsDiscussionsPayload()));

        assertThat(result).isEqualTo(DiscussionsCatalogFixtures.discussion());
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/discussions");
        HTTP.verifyBody(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/discussions",
                GitLabApiStubSupport.json(
                        DiscussionsCatalogFixtures.projectDiscussionsCreateRequestsDiscussionsPayload()));
        HTTP.verifyHeader(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/discussions",
                "Content-Type",
                "application/json");
    }

    @Test
    void createRequestsDiscussions_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/discussions",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectDiscussionsApi, Object> request = api -> api.createRequestsDiscussions(
                "group/sub/project",
                3_000_000_000L,
                DiscussionsCatalogFixtures.projectDiscussionsCreateRequestsDiscussionsPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/discussions");
    }

    @Test
    void getRequestsDiscussions_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/discussions/discussion_id",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabDiscussion.class, "discussion.json")));

        final Optional<GitLabDiscussion> result =
                call(api -> api.getRequestsDiscussions("group/sub/project", 3_000_000_000L, "discussion_id"));

        assertThat(result).contains(DiscussionsCatalogFixtures.discussion());
        HTTP.verifyRequested(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/discussions/discussion_id");
        HTTP.verifyAbsentBody(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/discussions/discussion_id");
    }

    @Test
    void getRequestsDiscussions_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/discussions/discussion_id",
                GitLabApiStubSupport.notFound());

        final Optional<GitLabDiscussion> result =
                call(api -> api.getRequestsDiscussions("group/sub/project", 3_000_000_000L, "discussion_id"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/discussions/discussion_id");
    }

    @Test
    void updateRequestsDiscussions_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/discussions/discussion_id",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabDiscussion.class, "discussion.json")));

        final GitLabDiscussion result = call(api -> api.updateRequestsDiscussions(
                "group/sub/project",
                3_000_000_000L,
                "discussion_id",
                DiscussionsCatalogFixtures.projectDiscussionsUpdateRequestsDiscussionsPayload()));

        assertThat(result).isEqualTo(DiscussionsCatalogFixtures.discussion());
        HTTP.verifyRequested(
                PUT, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/discussions/discussion_id");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/discussions/discussion_id",
                GitLabApiStubSupport.json(
                        DiscussionsCatalogFixtures.projectDiscussionsUpdateRequestsDiscussionsPayload()));
        HTTP.verifyHeader(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/discussions/discussion_id",
                "Content-Type",
                "application/json");
    }

    @Test
    void updateRequestsDiscussions_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/discussions/discussion_id",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectDiscussionsApi, Object> request = api -> api.updateRequestsDiscussions(
                "group/sub/project",
                3_000_000_000L,
                "discussion_id",
                DiscussionsCatalogFixtures.projectDiscussionsUpdateRequestsDiscussionsPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                PUT, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/discussions/discussion_id");
    }

    @Test
    void listRepositoryCommitsDiscussions_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/repository/commits/noteable_id/discussions",
                GitLabApiStubSupport.okJson("[" + FileUtils.readString(GitLabDiscussion.class, "discussion.json") + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/api/v4/projects/group%2Fsub%2Fproject/repository/commits/noteable_id/discussions?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitLabDiscussion.class, "discussion.json") + "]"));

        final List<GitLabDiscussion> items =
                call(api -> api.listRepositoryCommitsDiscussions("group/sub/project", "noteable_id")
                        .all());

        assertThat(items)
                .containsExactly(DiscussionsCatalogFixtures.discussion(), DiscussionsCatalogFixtures.discussion());
        HTTP.verifyRequested(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/repository/commits/noteable_id/discussions", 2);
    }

    @Test
    void createRepositoryCommitsDiscussion_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/repository/commits/noteable_id/discussions",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabDiscussion.class, "discussion.json")));

        final GitLabDiscussion result = call(api -> api.createRepositoryCommitsDiscussion(
                "group/sub/project", "noteable_id", DiscussionsCatalogFixtures.projectCommitDiscussionCreatePayload()));

        assertThat(result).isEqualTo(DiscussionsCatalogFixtures.discussion());
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/repository/commits/noteable_id/discussions");
        HTTP.verifyBody(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/repository/commits/noteable_id/discussions",
                GitLabApiStubSupport.json(DiscussionsCatalogFixtures.projectCommitDiscussionCreatePayload()));
        HTTP.verifyHeader(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/repository/commits/noteable_id/discussions",
                "Content-Type",
                "application/json");
    }

    @Test
    void createRepositoryCommitsDiscussion_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/repository/commits/noteable_id/discussions",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectDiscussionsApi, Object> request = api -> api.createRepositoryCommitsDiscussion(
                "group/sub/project", "noteable_id", DiscussionsCatalogFixtures.projectCommitDiscussionCreatePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/repository/commits/noteable_id/discussions");
    }

    @Test
    void getRepositoryCommitsDiscussion_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/repository/commits/noteable_id/discussions/discussion_id",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabDiscussion.class, "discussion.json")));

        final Optional<GitLabDiscussion> result =
                call(api -> api.getRepositoryCommitsDiscussion("group/sub/project", "noteable_id", "discussion_id"));

        assertThat(result).contains(DiscussionsCatalogFixtures.discussion());
        HTTP.verifyRequested(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/repository/commits/noteable_id/discussions/discussion_id");
        HTTP.verifyAbsentBody(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/repository/commits/noteable_id/discussions/discussion_id");
    }

    @Test
    void getRepositoryCommitsDiscussion_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/repository/commits/noteable_id/discussions/discussion_id",
                GitLabApiStubSupport.notFound());

        final Optional<GitLabDiscussion> result =
                call(api -> api.getRepositoryCommitsDiscussion("group/sub/project", "noteable_id", "discussion_id"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/repository/commits/noteable_id/discussions/discussion_id");
    }

    @Test
    void listRepositoryCommitsDiscussionsNotes_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/repository/commits/noteable_id/discussions/discussion_id/notes",
                GitLabApiStubSupport.okJson("[" + FileUtils.readString(GitLabNote.class, "note.json") + "]"));

        final List<GitLabNote> result = call(
                api -> api.listRepositoryCommitsDiscussionsNotes("group/sub/project", "noteable_id", "discussion_id"));

        assertThat(result).containsExactly(CommonCatalogFixtures.note());
        HTTP.verifyRequested(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/repository/commits/noteable_id/discussions/discussion_id/notes");
        HTTP.verifyAbsentBody(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/repository/commits/noteable_id/discussions/discussion_id/notes");
    }

    @Test
    void createRepositoryCommitsDiscussionsNote_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/repository/commits/noteable_id/discussions/discussion_id/notes",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabNote.class, "note.json")));

        final GitLabNote result = call(api -> api.createRepositoryCommitsDiscussionsNote(
                "group/sub/project",
                "noteable_id",
                "discussion_id",
                DiscussionsCatalogFixtures.projectDiscussionsCreateRepositoryCommitsDiscussionsNotePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.note());
        HTTP.verifyRequested(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/repository/commits/noteable_id/discussions/discussion_id/notes");
        HTTP.verifyBody(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/repository/commits/noteable_id/discussions/discussion_id/notes",
                GitLabApiStubSupport.json(
                        DiscussionsCatalogFixtures.projectDiscussionsCreateRepositoryCommitsDiscussionsNotePayload()));
        HTTP.verifyHeader(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/repository/commits/noteable_id/discussions/discussion_id/notes",
                "Content-Type",
                "application/json");
    }

    @Test
    void createRepositoryCommitsDiscussionsNote_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/repository/commits/noteable_id/discussions/discussion_id/notes",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectDiscussionsApi, Object> request =
                api -> api.createRepositoryCommitsDiscussionsNote(
                        "group/sub/project",
                        "noteable_id",
                        "discussion_id",
                        DiscussionsCatalogFixtures.projectDiscussionsCreateRepositoryCommitsDiscussionsNotePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/repository/commits/noteable_id/discussions/discussion_id/notes");
    }

    @Test
    void getRepositoryCommitsDiscussionsNote_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/repository/commits/noteable_id/discussions/discussion_id/notes/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabNote.class, "note.json")));

        final Optional<GitLabNote> result = call(api -> api.getRepositoryCommitsDiscussionsNote(
                "group/sub/project", "noteable_id", "discussion_id", 3_000_000_000L));

        assertThat(result).contains(CommonCatalogFixtures.note());
        HTTP.verifyRequested(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/repository/commits/noteable_id/discussions/discussion_id/notes/3000000000");
        HTTP.verifyAbsentBody(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/repository/commits/noteable_id/discussions/discussion_id/notes/3000000000");
    }

    @Test
    void getRepositoryCommitsDiscussionsNote_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/repository/commits/noteable_id/discussions/discussion_id/notes/3000000000",
                GitLabApiStubSupport.notFound());

        final Optional<GitLabNote> result = call(api -> api.getRepositoryCommitsDiscussionsNote(
                "group/sub/project", "noteable_id", "discussion_id", 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/repository/commits/noteable_id/discussions/discussion_id/notes/3000000000");
    }

    @Test
    void updateRepositoryCommitsDiscussionsNote_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/repository/commits/noteable_id/discussions/discussion_id/notes/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabNote.class, "note.json")));

        final GitLabNote result = call(api -> api.updateRepositoryCommitsDiscussionsNote(
                "group/sub/project",
                "noteable_id",
                "discussion_id",
                3_000_000_000L,
                DiscussionsCatalogFixtures.projectDiscussionsUpdateRepositoryCommitsDiscussionsNotePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.note());
        HTTP.verifyRequested(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/repository/commits/noteable_id/discussions/discussion_id/notes/3000000000");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/repository/commits/noteable_id/discussions/discussion_id/notes/3000000000",
                GitLabApiStubSupport.json(
                        DiscussionsCatalogFixtures.projectDiscussionsUpdateRepositoryCommitsDiscussionsNotePayload()));
        HTTP.verifyHeader(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/repository/commits/noteable_id/discussions/discussion_id/notes/3000000000",
                "Content-Type",
                "application/json");
    }

    @Test
    void updateRepositoryCommitsDiscussionsNote_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/repository/commits/noteable_id/discussions/discussion_id/notes/3000000000",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectDiscussionsApi, Object> request =
                api -> api.updateRepositoryCommitsDiscussionsNote(
                        "group/sub/project",
                        "noteable_id",
                        "discussion_id",
                        3_000_000_000L,
                        DiscussionsCatalogFixtures.projectDiscussionsUpdateRepositoryCommitsDiscussionsNotePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/repository/commits/noteable_id/discussions/discussion_id/notes/3000000000");
    }

    @Test
    void updateRepositoryCommitsDiscussionsNoteWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/repository/commits/noteable_id/discussions/discussion_id/notes/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabNote.class, "note.json")));

        final GitLabNote result = call(api -> api.updateRepositoryCommitsDiscussionsNote(
                "group/sub/project", "noteable_id", "discussion_id", 3_000_000_000L));

        assertThat(result).isEqualTo(CommonCatalogFixtures.note());
        HTTP.verifyRequested(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/repository/commits/noteable_id/discussions/discussion_id/notes/3000000000");
        HTTP.verifyAbsentBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/repository/commits/noteable_id/discussions/discussion_id/notes/3000000000");
    }

    @Test
    void updateRepositoryCommitsDiscussionsNoteWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/repository/commits/noteable_id/discussions/discussion_id/notes/3000000000",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectDiscussionsApi, Object> request =
                api -> api.updateRepositoryCommitsDiscussionsNote(
                        "group/sub/project", "noteable_id", "discussion_id", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/repository/commits/noteable_id/discussions/discussion_id/notes/3000000000");
    }

    @Test
    void deleteRepositoryCommitsDiscussionsNote_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/repository/commits/noteable_id/discussions/discussion_id/notes/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabNote.class, "note.json")));

        final Optional<GitLabNote> result = call(api -> api.deleteRepositoryCommitsDiscussionsNote(
                "group/sub/project", "noteable_id", "discussion_id", 3_000_000_000L));

        assertThat(result).contains(CommonCatalogFixtures.note());
        HTTP.verifyRequested(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/repository/commits/noteable_id/discussions/discussion_id/notes/3000000000");
        HTTP.verifyAbsentBody(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/repository/commits/noteable_id/discussions/discussion_id/notes/3000000000");
    }

    @Test
    void deleteRepositoryCommitsDiscussionsNote_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/repository/commits/noteable_id/discussions/discussion_id/notes/3000000000",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectDiscussionsApi, Object> request =
                api -> api.deleteRepositoryCommitsDiscussionsNote(
                        "group/sub/project", "noteable_id", "discussion_id", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/repository/commits/noteable_id/discussions/discussion_id/notes/3000000000");
    }

    @Test
    void deleteRepositoryCommitsDiscussionsNote_shouldReturnEmpty_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/repository/commits/noteable_id/discussions/discussion_id/notes/3000000000",
                GitLabApiStubSupport.noContent());

        final Optional<GitLabNote> result = call(api -> api.deleteRepositoryCommitsDiscussionsNote(
                "group/sub/project", "noteable_id", "discussion_id", 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/repository/commits/noteable_id/discussions/discussion_id/notes/3000000000");
        HTTP.verifyAbsentBody(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/repository/commits/noteable_id/discussions/discussion_id/notes/3000000000");
    }
}
