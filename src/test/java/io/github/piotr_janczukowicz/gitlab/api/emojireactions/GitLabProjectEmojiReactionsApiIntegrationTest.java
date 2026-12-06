package io.github.piotr_janczukowicz.gitlab.api.emojireactions;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.gitlab.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabAwardEmoji;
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
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitLabProjectEmojiReactionsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabProjectEmojiReactionsApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabProjectEmojiReactionsApi(GitLabCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitLabProjectEmojiReactionsApi> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            request.accept(new GitLabProjectEmojiReactionsApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void listIssuesAwardEmoji_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/award_emoji",
                GitLabApiStubSupport.okJson(
                                "[" + FileUtils.readString(GitLabAwardEmoji.class, "award-emoji.json") + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/award_emoji?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitLabAwardEmoji.class, "award-emoji.json") + "]"));

        final List<GitLabAwardEmoji> items = call(api ->
                api.listIssuesAwardEmoji("group/sub/project", 3_000_000_000L).all());

        assertThat(items).containsExactly(CommonCatalogFixtures.awardEmoji(), CommonCatalogFixtures.awardEmoji());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/award_emoji", 2);
    }

    @Test
    void createIssuesAwardEmoji_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/award_emoji",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabAwardEmoji.class, "award-emoji.json")));

        final GitLabAwardEmoji result = call(api -> api.createIssuesAwardEmoji(
                "group/sub/project",
                3_000_000_000L,
                EmojiReactionsCatalogFixtures.projectEmojiReactionsCreateIssuesAwardEmojiPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.awardEmoji());
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/award_emoji");
        HTTP.verifyBody(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/award_emoji",
                GitLabApiStubSupport.json(
                        EmojiReactionsCatalogFixtures.projectEmojiReactionsCreateIssuesAwardEmojiPayload()));
        HTTP.verifyHeader(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/award_emoji",
                "Content-Type",
                "application/json");
    }

    @Test
    void createIssuesAwardEmoji_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/award_emoji",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectEmojiReactionsApi, Object> request = api -> api.createIssuesAwardEmoji(
                "group/sub/project",
                3_000_000_000L,
                EmojiReactionsCatalogFixtures.projectEmojiReactionsCreateIssuesAwardEmojiPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/award_emoji");
    }

    @Test
    void getIssuesAwardEmoji_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/award_emoji/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabAwardEmoji.class, "award-emoji.json")));

        final Optional<GitLabAwardEmoji> result =
                call(api -> api.getIssuesAwardEmoji("group/sub/project", 3_000_000_000L, 3_000_000_000L));

        assertThat(result).contains(CommonCatalogFixtures.awardEmoji());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/award_emoji/3000000000");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/award_emoji/3000000000");
    }

    @Test
    void getIssuesAwardEmoji_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/award_emoji/3000000000",
                GitLabApiStubSupport.notFound());

        final Optional<GitLabAwardEmoji> result =
                call(api -> api.getIssuesAwardEmoji("group/sub/project", 3_000_000_000L, 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/award_emoji/3000000000");
    }

    @Test
    void deleteIssuesAwardEmoji_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/award_emoji/3000000000",
                GitLabApiStubSupport.noContent());

        run(api -> api.deleteIssuesAwardEmoji("group/sub/project", 3_000_000_000L, 3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/award_emoji/3000000000");
        HTTP.verifyAbsentBody(
                DELETE, "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/award_emoji/3000000000");
    }

    @Test
    void deleteIssuesAwardEmoji_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/award_emoji/3000000000",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectEmojiReactionsApi> request =
                api -> api.deleteIssuesAwardEmoji("group/sub/project", 3_000_000_000L, 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/award_emoji/3000000000");
    }

    @Test
    void listIssuesNotesAwardEmoji_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/notes/3000000000/award_emoji",
                GitLabApiStubSupport.okJson(
                                "[" + FileUtils.readString(GitLabAwardEmoji.class, "award-emoji.json") + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/notes/3000000000/award_emoji?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitLabAwardEmoji.class, "award-emoji.json") + "]"));

        final List<GitLabAwardEmoji> items =
                call(api -> api.listIssuesNotesAwardEmoji("group/sub/project", 3_000_000_000L, 3_000_000_000L)
                        .all());

        assertThat(items).containsExactly(CommonCatalogFixtures.awardEmoji(), CommonCatalogFixtures.awardEmoji());
        HTTP.verifyRequested(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/notes/3000000000/award_emoji", 2);
    }

    @Test
    void createIssuesNotesAwardEmoji_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/notes/3000000000/award_emoji",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabAwardEmoji.class, "award-emoji.json")));

        final GitLabAwardEmoji result = call(api -> api.createIssuesNotesAwardEmoji(
                "group/sub/project",
                3_000_000_000L,
                3_000_000_000L,
                EmojiReactionsCatalogFixtures.projectEmojiReactionsCreateIssuesNotesAwardEmojiPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.awardEmoji());
        HTTP.verifyRequested(
                POST, "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/notes/3000000000/award_emoji");
        HTTP.verifyBody(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/notes/3000000000/award_emoji",
                GitLabApiStubSupport.json(
                        EmojiReactionsCatalogFixtures.projectEmojiReactionsCreateIssuesNotesAwardEmojiPayload()));
        HTTP.verifyHeader(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/notes/3000000000/award_emoji",
                "Content-Type",
                "application/json");
    }

    @Test
    void createIssuesNotesAwardEmoji_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/notes/3000000000/award_emoji",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectEmojiReactionsApi, Object> request = api -> api.createIssuesNotesAwardEmoji(
                "group/sub/project",
                3_000_000_000L,
                3_000_000_000L,
                EmojiReactionsCatalogFixtures.projectEmojiReactionsCreateIssuesNotesAwardEmojiPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                POST, "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/notes/3000000000/award_emoji");
    }

    @Test
    void getIssuesNotesAwardEmoji_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/notes/3000000000/award_emoji/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabAwardEmoji.class, "award-emoji.json")));

        final Optional<GitLabAwardEmoji> result = call(api ->
                api.getIssuesNotesAwardEmoji("group/sub/project", 3_000_000_000L, 3_000_000_000L, 3_000_000_000L));

        assertThat(result).contains(CommonCatalogFixtures.awardEmoji());
        HTTP.verifyRequested(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/notes/3000000000/award_emoji/3000000000");
        HTTP.verifyAbsentBody(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/notes/3000000000/award_emoji/3000000000");
    }

    @Test
    void getIssuesNotesAwardEmoji_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/notes/3000000000/award_emoji/3000000000",
                GitLabApiStubSupport.notFound());

        final Optional<GitLabAwardEmoji> result = call(api ->
                api.getIssuesNotesAwardEmoji("group/sub/project", 3_000_000_000L, 3_000_000_000L, 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/notes/3000000000/award_emoji/3000000000");
    }

    @Test
    void deleteIssuesNotesAwardEmoji_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/notes/3000000000/award_emoji/3000000000",
                GitLabApiStubSupport.noContent());

        run(api ->
                api.deleteIssuesNotesAwardEmoji("group/sub/project", 3_000_000_000L, 3_000_000_000L, 3_000_000_000L));

        HTTP.verifyRequested(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/notes/3000000000/award_emoji/3000000000");
        HTTP.verifyAbsentBody(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/notes/3000000000/award_emoji/3000000000");
    }

    @Test
    void deleteIssuesNotesAwardEmoji_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/notes/3000000000/award_emoji/3000000000",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectEmojiReactionsApi> request = api ->
                api.deleteIssuesNotesAwardEmoji("group/sub/project", 3_000_000_000L, 3_000_000_000L, 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/notes/3000000000/award_emoji/3000000000");
    }

    @Test
    void listRequestsAwardEmoji_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/award_emoji",
                GitLabApiStubSupport.okJson(
                                "[" + FileUtils.readString(GitLabAwardEmoji.class, "award-emoji.json") + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/award_emoji?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitLabAwardEmoji.class, "award-emoji.json") + "]"));

        final List<GitLabAwardEmoji> items = call(api ->
                api.listRequestsAwardEmoji("group/sub/project", 3_000_000_000L).all());

        assertThat(items).containsExactly(CommonCatalogFixtures.awardEmoji(), CommonCatalogFixtures.awardEmoji());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/award_emoji", 2);
    }

    @Test
    void createRequestsAwardEmoji_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/award_emoji",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabAwardEmoji.class, "award-emoji.json")));

        final GitLabAwardEmoji result = call(api -> api.createRequestsAwardEmoji(
                "group/sub/project",
                3_000_000_000L,
                EmojiReactionsCatalogFixtures.projectEmojiReactionsCreateRequestsAwardEmojiPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.awardEmoji());
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/award_emoji");
        HTTP.verifyBody(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/award_emoji",
                GitLabApiStubSupport.json(
                        EmojiReactionsCatalogFixtures.projectEmojiReactionsCreateRequestsAwardEmojiPayload()));
        HTTP.verifyHeader(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/award_emoji",
                "Content-Type",
                "application/json");
    }

    @Test
    void createRequestsAwardEmoji_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/award_emoji",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectEmojiReactionsApi, Object> request = api -> api.createRequestsAwardEmoji(
                "group/sub/project",
                3_000_000_000L,
                EmojiReactionsCatalogFixtures.projectEmojiReactionsCreateRequestsAwardEmojiPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/award_emoji");
    }

    @Test
    void getRequestsAwardEmoji_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/award_emoji/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabAwardEmoji.class, "award-emoji.json")));

        final Optional<GitLabAwardEmoji> result =
                call(api -> api.getRequestsAwardEmoji("group/sub/project", 3_000_000_000L, 3_000_000_000L));

        assertThat(result).contains(CommonCatalogFixtures.awardEmoji());
        HTTP.verifyRequested(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/award_emoji/3000000000");
        HTTP.verifyAbsentBody(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/award_emoji/3000000000");
    }

    @Test
    void getRequestsAwardEmoji_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/award_emoji/3000000000",
                GitLabApiStubSupport.notFound());

        final Optional<GitLabAwardEmoji> result =
                call(api -> api.getRequestsAwardEmoji("group/sub/project", 3_000_000_000L, 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/award_emoji/3000000000");
    }

    @Test
    void deleteRequestsAwardEmoji_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/award_emoji/3000000000",
                GitLabApiStubSupport.noContent());

        run(api -> api.deleteRequestsAwardEmoji("group/sub/project", 3_000_000_000L, 3_000_000_000L));

        HTTP.verifyRequested(
                DELETE, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/award_emoji/3000000000");
        HTTP.verifyAbsentBody(
                DELETE, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/award_emoji/3000000000");
    }

    @Test
    void deleteRequestsAwardEmoji_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/award_emoji/3000000000",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectEmojiReactionsApi> request =
                api -> api.deleteRequestsAwardEmoji("group/sub/project", 3_000_000_000L, 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                DELETE, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/award_emoji/3000000000");
    }

    @Test
    void listRequestsNotesAwardEmoji_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/notes/3000000000/award_emoji",
                GitLabApiStubSupport.okJson(
                                "[" + FileUtils.readString(GitLabAwardEmoji.class, "award-emoji.json") + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/notes/3000000000/award_emoji?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitLabAwardEmoji.class, "award-emoji.json") + "]"));

        final List<GitLabAwardEmoji> items =
                call(api -> api.listRequestsNotesAwardEmoji("group/sub/project", 3_000_000_000L, 3_000_000_000L)
                        .all());

        assertThat(items).containsExactly(CommonCatalogFixtures.awardEmoji(), CommonCatalogFixtures.awardEmoji());
        HTTP.verifyRequested(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/notes/3000000000/award_emoji",
                2);
    }

    @Test
    void createRequestsNotesAwardEmoji_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/notes/3000000000/award_emoji",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabAwardEmoji.class, "award-emoji.json")));

        final GitLabAwardEmoji result = call(api -> api.createRequestsNotesAwardEmoji(
                "group/sub/project",
                3_000_000_000L,
                3_000_000_000L,
                EmojiReactionsCatalogFixtures.projectEmojiReactionsCreateRequestsNotesAwardEmojiPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.awardEmoji());
        HTTP.verifyRequested(
                POST, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/notes/3000000000/award_emoji");
        HTTP.verifyBody(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/notes/3000000000/award_emoji",
                GitLabApiStubSupport.json(
                        EmojiReactionsCatalogFixtures.projectEmojiReactionsCreateRequestsNotesAwardEmojiPayload()));
        HTTP.verifyHeader(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/notes/3000000000/award_emoji",
                "Content-Type",
                "application/json");
    }

    @Test
    void createRequestsNotesAwardEmoji_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/notes/3000000000/award_emoji",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectEmojiReactionsApi, Object> request = api -> api.createRequestsNotesAwardEmoji(
                "group/sub/project",
                3_000_000_000L,
                3_000_000_000L,
                EmojiReactionsCatalogFixtures.projectEmojiReactionsCreateRequestsNotesAwardEmojiPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                POST, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/notes/3000000000/award_emoji");
    }

    @Test
    void getRequestsNotesAwardEmoji_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/notes/3000000000/award_emoji/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabAwardEmoji.class, "award-emoji.json")));

        final Optional<GitLabAwardEmoji> result = call(api ->
                api.getRequestsNotesAwardEmoji("group/sub/project", 3_000_000_000L, 3_000_000_000L, 3_000_000_000L));

        assertThat(result).contains(CommonCatalogFixtures.awardEmoji());
        HTTP.verifyRequested(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/notes/3000000000/award_emoji/3000000000");
        HTTP.verifyAbsentBody(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/notes/3000000000/award_emoji/3000000000");
    }

    @Test
    void getRequestsNotesAwardEmoji_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/notes/3000000000/award_emoji/3000000000",
                GitLabApiStubSupport.notFound());

        final Optional<GitLabAwardEmoji> result = call(api ->
                api.getRequestsNotesAwardEmoji("group/sub/project", 3_000_000_000L, 3_000_000_000L, 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/notes/3000000000/award_emoji/3000000000");
    }

    @Test
    void deleteRequestsNotesAwardEmoji_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/notes/3000000000/award_emoji/3000000000",
                GitLabApiStubSupport.noContent());

        run(api ->
                api.deleteRequestsNotesAwardEmoji("group/sub/project", 3_000_000_000L, 3_000_000_000L, 3_000_000_000L));

        HTTP.verifyRequested(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/notes/3000000000/award_emoji/3000000000");
        HTTP.verifyAbsentBody(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/notes/3000000000/award_emoji/3000000000");
    }

    @Test
    void deleteRequestsNotesAwardEmoji_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/notes/3000000000/award_emoji/3000000000",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectEmojiReactionsApi> request = api ->
                api.deleteRequestsNotesAwardEmoji("group/sub/project", 3_000_000_000L, 3_000_000_000L, 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/notes/3000000000/award_emoji/3000000000");
    }

    @Test
    void listSnippetsAwardEmoji_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000/award_emoji",
                GitLabApiStubSupport.okJson(
                                "[" + FileUtils.readString(GitLabAwardEmoji.class, "award-emoji.json") + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000/award_emoji?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitLabAwardEmoji.class, "award-emoji.json") + "]"));

        final List<GitLabAwardEmoji> items = call(api ->
                api.listSnippetsAwardEmoji("group/sub/project", 3_000_000_000L).all());

        assertThat(items).containsExactly(CommonCatalogFixtures.awardEmoji(), CommonCatalogFixtures.awardEmoji());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000/award_emoji", 2);
    }

    @Test
    void createSnippetsAwardEmoji_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000/award_emoji",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabAwardEmoji.class, "award-emoji.json")));

        final GitLabAwardEmoji result = call(api -> api.createSnippetsAwardEmoji(
                "group/sub/project",
                3_000_000_000L,
                EmojiReactionsCatalogFixtures.projectEmojiReactionsCreateSnippetsAwardEmojiPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.awardEmoji());
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000/award_emoji");
        HTTP.verifyBody(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000/award_emoji",
                GitLabApiStubSupport.json(
                        EmojiReactionsCatalogFixtures.projectEmojiReactionsCreateSnippetsAwardEmojiPayload()));
        HTTP.verifyHeader(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000/award_emoji",
                "Content-Type",
                "application/json");
    }

    @Test
    void createSnippetsAwardEmoji_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000/award_emoji",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectEmojiReactionsApi, Object> request = api -> api.createSnippetsAwardEmoji(
                "group/sub/project",
                3_000_000_000L,
                EmojiReactionsCatalogFixtures.projectEmojiReactionsCreateSnippetsAwardEmojiPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000/award_emoji");
    }

    @Test
    void getSnippetsAwardEmoji_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000/award_emoji/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabAwardEmoji.class, "award-emoji.json")));

        final Optional<GitLabAwardEmoji> result =
                call(api -> api.getSnippetsAwardEmoji("group/sub/project", 3_000_000_000L, 3_000_000_000L));

        assertThat(result).contains(CommonCatalogFixtures.awardEmoji());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000/award_emoji/3000000000");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000/award_emoji/3000000000");
    }

    @Test
    void getSnippetsAwardEmoji_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000/award_emoji/3000000000",
                GitLabApiStubSupport.notFound());

        final Optional<GitLabAwardEmoji> result =
                call(api -> api.getSnippetsAwardEmoji("group/sub/project", 3_000_000_000L, 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000/award_emoji/3000000000");
    }

    @Test
    void deleteSnippetsAwardEmoji_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000/award_emoji/3000000000",
                GitLabApiStubSupport.noContent());

        run(api -> api.deleteSnippetsAwardEmoji("group/sub/project", 3_000_000_000L, 3_000_000_000L));

        HTTP.verifyRequested(
                DELETE, "/api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000/award_emoji/3000000000");
        HTTP.verifyAbsentBody(
                DELETE, "/api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000/award_emoji/3000000000");
    }

    @Test
    void deleteSnippetsAwardEmoji_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000/award_emoji/3000000000",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectEmojiReactionsApi> request =
                api -> api.deleteSnippetsAwardEmoji("group/sub/project", 3_000_000_000L, 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                DELETE, "/api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000/award_emoji/3000000000");
    }

    @Test
    void listSnippetsNotesAwardEmoji_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000/notes/3000000000/award_emoji",
                GitLabApiStubSupport.okJson(
                                "[" + FileUtils.readString(GitLabAwardEmoji.class, "award-emoji.json") + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000/notes/3000000000/award_emoji?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitLabAwardEmoji.class, "award-emoji.json") + "]"));

        final List<GitLabAwardEmoji> items =
                call(api -> api.listSnippetsNotesAwardEmoji("group/sub/project", 3_000_000_000L, 3_000_000_000L)
                        .all());

        assertThat(items).containsExactly(CommonCatalogFixtures.awardEmoji(), CommonCatalogFixtures.awardEmoji());
        HTTP.verifyRequested(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000/notes/3000000000/award_emoji", 2);
    }

    @Test
    void createSnippetsNotesAwardEmoji_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000/notes/3000000000/award_emoji",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabAwardEmoji.class, "award-emoji.json")));

        final GitLabAwardEmoji result = call(api -> api.createSnippetsNotesAwardEmoji(
                "group/sub/project",
                3_000_000_000L,
                3_000_000_000L,
                EmojiReactionsCatalogFixtures.projectEmojiReactionsCreateSnippetsNotesAwardEmojiPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.awardEmoji());
        HTTP.verifyRequested(
                POST, "/api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000/notes/3000000000/award_emoji");
        HTTP.verifyBody(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000/notes/3000000000/award_emoji",
                GitLabApiStubSupport.json(
                        EmojiReactionsCatalogFixtures.projectEmojiReactionsCreateSnippetsNotesAwardEmojiPayload()));
        HTTP.verifyHeader(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000/notes/3000000000/award_emoji",
                "Content-Type",
                "application/json");
    }

    @Test
    void createSnippetsNotesAwardEmoji_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000/notes/3000000000/award_emoji",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectEmojiReactionsApi, Object> request = api -> api.createSnippetsNotesAwardEmoji(
                "group/sub/project",
                3_000_000_000L,
                3_000_000_000L,
                EmojiReactionsCatalogFixtures.projectEmojiReactionsCreateSnippetsNotesAwardEmojiPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                POST, "/api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000/notes/3000000000/award_emoji");
    }

    @Test
    void getSnippetsNotesAwardEmoji_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000/notes/3000000000/award_emoji/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabAwardEmoji.class, "award-emoji.json")));

        final Optional<GitLabAwardEmoji> result = call(api ->
                api.getSnippetsNotesAwardEmoji("group/sub/project", 3_000_000_000L, 3_000_000_000L, 3_000_000_000L));

        assertThat(result).contains(CommonCatalogFixtures.awardEmoji());
        HTTP.verifyRequested(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000/notes/3000000000/award_emoji/3000000000");
        HTTP.verifyAbsentBody(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000/notes/3000000000/award_emoji/3000000000");
    }

    @Test
    void getSnippetsNotesAwardEmoji_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000/notes/3000000000/award_emoji/3000000000",
                GitLabApiStubSupport.notFound());

        final Optional<GitLabAwardEmoji> result = call(api ->
                api.getSnippetsNotesAwardEmoji("group/sub/project", 3_000_000_000L, 3_000_000_000L, 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000/notes/3000000000/award_emoji/3000000000");
    }

    @Test
    void deleteSnippetsNotesAwardEmoji_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000/notes/3000000000/award_emoji/3000000000",
                GitLabApiStubSupport.noContent());

        run(api ->
                api.deleteSnippetsNotesAwardEmoji("group/sub/project", 3_000_000_000L, 3_000_000_000L, 3_000_000_000L));

        HTTP.verifyRequested(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000/notes/3000000000/award_emoji/3000000000");
        HTTP.verifyAbsentBody(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000/notes/3000000000/award_emoji/3000000000");
    }

    @Test
    void deleteSnippetsNotesAwardEmoji_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000/notes/3000000000/award_emoji/3000000000",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectEmojiReactionsApi> request = api ->
                api.deleteSnippetsNotesAwardEmoji("group/sub/project", 3_000_000_000L, 3_000_000_000L, 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000/notes/3000000000/award_emoji/3000000000");
    }
}
