package io.github.piotr_janczukowicz.gitlab.api.epics;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static io.github.piotr_janczukowicz.http.HttpMethod.PUT;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.gitlab.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabAwardEmoji;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabEpic;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabEpicIssue;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabRelatedEpicLink;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabTodo;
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
class GitLabGroupEpicsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabGroupEpicsApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabGroupEpicsApi(GitLabCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitLabGroupEpicsApi> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            request.accept(new GitLabGroupEpicsApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void listRelatedEpicLinks_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/groups/group%2Fsub%2Fproject/related_epic_links",
                GitLabApiStubSupport.okJson(
                                "[" + FileUtils.readString(GitLabRelatedEpicLink.class, "related-epic-link.json") + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/api/v4/groups/group%2Fsub%2Fproject/related_epic_links?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitLabRelatedEpicLink.class, "related-epic-link.json") + "]"));

        final List<GitLabRelatedEpicLink> items =
                call(api -> api.listRelatedEpicLinks("group/sub/project").all());

        assertThat(items)
                .containsExactly(CommonCatalogFixtures.relatedEpicLink(), CommonCatalogFixtures.relatedEpicLink());
        HTTP.verifyRequested(GET, "/api/v4/groups/group%2Fsub%2Fproject/related_epic_links", 2);
    }

    @Test
    void list_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/groups/group%2Fsub%2Fproject/epics",
                GitLabApiStubSupport.okJson("[" + FileUtils.readString(GitLabEpic.class, "epic.json") + "]")
                        .header(
                                "Link",
                                "<" + base + "/api/v4/groups/group%2Fsub%2Fproject/epics?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson("[" + FileUtils.readString(GitLabEpic.class, "epic.json") + "]"));

        final List<GitLabEpic> items = call(api -> api.list("group/sub/project").all());

        assertThat(items).containsExactly(CommonCatalogFixtures.epic(), CommonCatalogFixtures.epic());
        HTTP.verifyRequested(GET, "/api/v4/groups/group%2Fsub%2Fproject/epics", 2);
    }

    @Test
    void listDashed_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/groups/group%2Fsub%2Fproject/-/epics",
                GitLabApiStubSupport.okJson("[" + FileUtils.readString(GitLabEpic.class, "epic.json") + "]")
                        .header(
                                "Link",
                                "<" + base + "/api/v4/groups/group%2Fsub%2Fproject/-/epics?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson("[" + FileUtils.readString(GitLabEpic.class, "epic.json") + "]"));

        final List<GitLabEpic> items =
                call(api -> api.listDashed("group/sub/project").all());

        assertThat(items).containsExactly(CommonCatalogFixtures.epic(), CommonCatalogFixtures.epic());
        HTTP.verifyRequested(GET, "/api/v4/groups/group%2Fsub%2Fproject/-/epics", 2);
    }

    @Test
    void get_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabEpic.class, "epic.json")));

        final Optional<GitLabEpic> result = call(api -> api.get("group/sub/project", 3_000_000_000L));

        assertThat(result).contains(CommonCatalogFixtures.epic());
        HTTP.verifyRequested(GET, "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000");
        HTTP.verifyAbsentBody(GET, "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000");
    }

    @Test
    void get_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000", GitLabApiStubSupport.notFound());

        final Optional<GitLabEpic> result = call(api -> api.get("group/sub/project", 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000");
    }

    @Test
    void getDashed_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/groups/group%2Fsub%2Fproject/-/epics/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabEpic.class, "epic.json")));

        final Optional<GitLabEpic> result = call(api -> api.getDashed("group/sub/project", 3_000_000_000L));

        assertThat(result).contains(CommonCatalogFixtures.epic());
        HTTP.verifyRequested(GET, "/api/v4/groups/group%2Fsub%2Fproject/-/epics/3000000000");
        HTTP.verifyAbsentBody(GET, "/api/v4/groups/group%2Fsub%2Fproject/-/epics/3000000000");
    }

    @Test
    void getDashed_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/api/v4/groups/group%2Fsub%2Fproject/-/epics/3000000000", GitLabApiStubSupport.notFound());

        final Optional<GitLabEpic> result = call(api -> api.getDashed("group/sub/project", 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/api/v4/groups/group%2Fsub%2Fproject/-/epics/3000000000");
    }

    @Test
    void create_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/groups/group%2Fsub%2Fproject/epics",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabEpic.class, "epic.json")));

        final GitLabEpic result =
                call(api -> api.create("group/sub/project", EpicsCatalogFixtures.groupEpicsCreatePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.epic());
        HTTP.verifyRequested(POST, "/api/v4/groups/group%2Fsub%2Fproject/epics");
        HTTP.verifyBody(
                POST,
                "/api/v4/groups/group%2Fsub%2Fproject/epics",
                GitLabApiStubSupport.json(EpicsCatalogFixtures.groupEpicsCreatePayload()));
        HTTP.verifyHeader(POST, "/api/v4/groups/group%2Fsub%2Fproject/epics", "Content-Type", "application/json");
    }

    @Test
    void create_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/groups/group%2Fsub%2Fproject/epics", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabGroupEpicsApi, Object> request =
                api -> api.create("group/sub/project", EpicsCatalogFixtures.groupEpicsCreatePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/groups/group%2Fsub%2Fproject/epics");
    }

    @Test
    void update_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabEpic.class, "epic.json")));

        final GitLabEpic result = call(
                api -> api.update("group/sub/project", 3_000_000_000L, EpicsCatalogFixtures.groupEpicsUpdatePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.epic());
        HTTP.verifyRequested(PUT, "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000");
        HTTP.verifyBody(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000",
                GitLabApiStubSupport.json(EpicsCatalogFixtures.groupEpicsUpdatePayload()));
        HTTP.verifyHeader(
                PUT, "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000", "Content-Type", "application/json");
    }

    @Test
    void update_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabGroupEpicsApi, Object> request =
                api -> api.update("group/sub/project", 3_000_000_000L, EpicsCatalogFixtures.groupEpicsUpdatePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000");
    }

    @Test
    void updateWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabEpic.class, "epic.json")));

        final GitLabEpic result = call(api -> api.update("group/sub/project", 3_000_000_000L));

        assertThat(result).isEqualTo(CommonCatalogFixtures.epic());
        HTTP.verifyRequested(PUT, "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000");
        HTTP.verifyAbsentBody(PUT, "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000");
    }

    @Test
    void updateWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabGroupEpicsApi, Object> request = api -> api.update("group/sub/project", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000");
    }

    @Test
    void delete_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000", GitLabApiStubSupport.noContent());

        run(api -> api.delete("group/sub/project", 3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000");
    }

    @Test
    void delete_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabGroupEpicsApi> request = api -> api.delete("group/sub/project", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000");
    }

    @Test
    void listIssues_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/groups/group%2Fsub%2Fproject/-/epics/epic_iid/issues",
                GitLabApiStubSupport.okJson("[" + FileUtils.readString(GitLabEpicIssue.class, "epic-issue.json") + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/api/v4/groups/group%2Fsub%2Fproject/-/epics/epic_iid/issues?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitLabEpicIssue.class, "epic-issue.json") + "]"));

        final List<GitLabEpicIssue> items =
                call(api -> api.listIssues("group/sub/project", "epic_iid").all());

        assertThat(items).containsExactly(CommonCatalogFixtures.epicIssue(), CommonCatalogFixtures.epicIssue());
        HTTP.verifyRequested(GET, "/api/v4/groups/group%2Fsub%2Fproject/-/epics/epic_iid/issues", 2);
    }

    @Test
    void todo_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/todo",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabTodo.class, "todo.json")));

        final GitLabTodo result = call(api -> api.todo("group/sub/project", 3_000_000_000L));

        assertThat(result).isEqualTo(CommonCatalogFixtures.todo());
        HTTP.verifyRequested(POST, "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/todo");
        HTTP.verifyAbsentBody(POST, "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/todo");
    }

    @Test
    void todo_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/todo", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabGroupEpicsApi, Object> request = api -> api.todo("group/sub/project", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/todo");
    }

    @Test
    void listAwardEmoji_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/award_emoji",
                GitLabApiStubSupport.okJson(
                                "[" + FileUtils.readString(GitLabAwardEmoji.class, "award-emoji.json") + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/award_emoji?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitLabAwardEmoji.class, "award-emoji.json") + "]"));

        final List<GitLabAwardEmoji> items = call(
                api -> api.listAwardEmoji("group/sub/project", 3_000_000_000L).all());

        assertThat(items).containsExactly(CommonCatalogFixtures.awardEmoji(), CommonCatalogFixtures.awardEmoji());
        HTTP.verifyRequested(GET, "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/award_emoji", 2);
    }

    @Test
    void createAwardEmoji_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/award_emoji",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabAwardEmoji.class, "award-emoji.json")));

        final GitLabAwardEmoji result = call(api -> api.createAwardEmoji(
                "group/sub/project", 3_000_000_000L, EpicsCatalogFixtures.groupEpicsCreateAwardEmojiPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.awardEmoji());
        HTTP.verifyRequested(POST, "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/award_emoji");
        HTTP.verifyBody(
                POST,
                "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/award_emoji",
                GitLabApiStubSupport.json(EpicsCatalogFixtures.groupEpicsCreateAwardEmojiPayload()));
        HTTP.verifyHeader(
                POST,
                "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/award_emoji",
                "Content-Type",
                "application/json");
    }

    @Test
    void createAwardEmoji_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/award_emoji",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabGroupEpicsApi, Object> request = api -> api.createAwardEmoji(
                "group/sub/project", 3_000_000_000L, EpicsCatalogFixtures.groupEpicsCreateAwardEmojiPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/award_emoji");
    }

    @Test
    void getAwardEmoji_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/award_emoji/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabAwardEmoji.class, "award-emoji.json")));

        final Optional<GitLabAwardEmoji> result =
                call(api -> api.getAwardEmoji("group/sub/project", 3_000_000_000L, 3_000_000_000L));

        assertThat(result).contains(CommonCatalogFixtures.awardEmoji());
        HTTP.verifyRequested(GET, "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/award_emoji/3000000000");
        HTTP.verifyAbsentBody(GET, "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/award_emoji/3000000000");
    }

    @Test
    void getAwardEmoji_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/award_emoji/3000000000",
                GitLabApiStubSupport.notFound());

        final Optional<GitLabAwardEmoji> result =
                call(api -> api.getAwardEmoji("group/sub/project", 3_000_000_000L, 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/award_emoji/3000000000");
    }

    @Test
    void deleteAwardEmoji_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/award_emoji/3000000000",
                GitLabApiStubSupport.noContent());

        run(api -> api.deleteAwardEmoji("group/sub/project", 3_000_000_000L, 3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/award_emoji/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/award_emoji/3000000000");
    }

    @Test
    void deleteAwardEmoji_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/award_emoji/3000000000",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabGroupEpicsApi> request =
                api -> api.deleteAwardEmoji("group/sub/project", 3_000_000_000L, 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/award_emoji/3000000000");
    }
}
