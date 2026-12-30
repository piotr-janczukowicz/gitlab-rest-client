package io.github.piotr_janczukowicz.gitlab.api.workitems;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.PATCH;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static io.github.piotr_janczukowicz.http.HttpMethod.PUT;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.gitlab.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabAwardEmoji;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabDiscussion;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabMergeRequestBasic;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabNote;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabResourceLabelEvent;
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
class GitLabProjectWorkItemsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabProjectWorkItemsApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabProjectWorkItemsApi(GitLabCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitLabProjectWorkItemsApi> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            request.accept(new GitLabProjectWorkItemsApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void listWorkItemsFeatureFlags_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/feature_flags",
                GitLabApiStubSupport.okJson("["
                                + FileUtils.readString(
                                        GitLabWorkItemsFeaturesFeatureFlag.class,
                                        "work-items-features-feature-flag.json")
                                + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/feature_flags?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson("["
                        + FileUtils.readString(
                                GitLabWorkItemsFeaturesFeatureFlag.class, "work-items-features-feature-flag.json")
                        + "]"));

        final List<GitLabWorkItemsFeaturesFeatureFlag> items =
                call(api -> api.listWorkItemsFeatureFlags("group/sub/project", 3_000_000_000L)
                        .all());

        assertThat(items)
                .containsExactly(
                        WorkItemsCatalogFixtures.workItemsFeaturesFeatureFlag(),
                        WorkItemsCatalogFixtures.workItemsFeaturesFeatureFlag());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/feature_flags", 2);
    }

    @Test
    void listWorkItemsEmailParticipants_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/email_participants",
                GitLabApiStubSupport.okJson("["
                                + FileUtils.readString(
                                        GitLabWorkItemsEmailParticipant.class, "work-items-email-participant.json")
                                + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/email_participants?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson("["
                        + FileUtils.readString(
                                GitLabWorkItemsEmailParticipant.class, "work-items-email-participant.json")
                        + "]"));

        final List<GitLabWorkItemsEmailParticipant> items =
                call(api -> api.listWorkItemsEmailParticipants("group/sub/project", 3_000_000_000L)
                        .all());

        assertThat(items)
                .containsExactly(
                        WorkItemsCatalogFixtures.workItemsEmailParticipant(),
                        WorkItemsCatalogFixtures.workItemsEmailParticipant());
        HTTP.verifyRequested(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/email_participants", 2);
    }

    @Test
    void listWorkItemsDiscussionsNotes_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/discussions/discussion_id/notes",
                GitLabApiStubSupport.okJson("[" + FileUtils.readString(GitLabNote.class, "note.json") + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/discussions/discussion_id/notes?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson("[" + FileUtils.readString(GitLabNote.class, "note.json") + "]"));

        final List<GitLabNote> items =
                call(api -> api.listWorkItemsDiscussionsNotes("group/sub/project", 3_000_000_000L, "discussion_id")
                        .all());

        assertThat(items).containsExactly(CommonCatalogFixtures.note(), CommonCatalogFixtures.note());
        HTTP.verifyRequested(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/discussions/discussion_id/notes",
                2);
    }

    @Test
    void createWorkItemsDiscussionsNote_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/discussions/discussion_id/notes",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabNote.class, "note.json")));

        final GitLabNote result = call(api -> api.createWorkItemsDiscussionsNote(
                "group/sub/project",
                3_000_000_000L,
                "discussion_id",
                WorkItemsCatalogFixtures.projectWorkItemsCreateWorkItemsDiscussionsNotePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.note());
        HTTP.verifyRequested(
                POST, "/api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/discussions/discussion_id/notes");
        HTTP.verifyBody(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/discussions/discussion_id/notes",
                GitLabApiStubSupport.json(
                        WorkItemsCatalogFixtures.projectWorkItemsCreateWorkItemsDiscussionsNotePayload()));
        HTTP.verifyHeader(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/discussions/discussion_id/notes",
                "Content-Type",
                "application/json");
    }

    @Test
    void createWorkItemsDiscussionsNote_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/discussions/discussion_id/notes",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectWorkItemsApi, Object> request = api -> api.createWorkItemsDiscussionsNote(
                "group/sub/project",
                3_000_000_000L,
                "discussion_id",
                WorkItemsCatalogFixtures.projectWorkItemsCreateWorkItemsDiscussionsNotePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                POST, "/api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/discussions/discussion_id/notes");
    }

    @Test
    void getWorkItemsDiscussionsNote_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/discussions/discussion_id/notes/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabNote.class, "note.json")));

        final Optional<GitLabNote> result = call(api ->
                api.getWorkItemsDiscussionsNote("group/sub/project", 3_000_000_000L, "discussion_id", 3_000_000_000L));

        assertThat(result).contains(CommonCatalogFixtures.note());
        HTTP.verifyRequested(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/discussions/discussion_id/notes/3000000000");
        HTTP.verifyAbsentBody(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/discussions/discussion_id/notes/3000000000");
    }

    @Test
    void getWorkItemsDiscussionsNote_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/discussions/discussion_id/notes/3000000000",
                GitLabApiStubSupport.notFound());

        final Optional<GitLabNote> result = call(api ->
                api.getWorkItemsDiscussionsNote("group/sub/project", 3_000_000_000L, "discussion_id", 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/discussions/discussion_id/notes/3000000000");
    }

    @Test
    void updateWorkItemsDiscussionsNote_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/discussions/discussion_id/notes/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabNote.class, "note.json")));

        final GitLabNote result = call(api -> api.updateWorkItemsDiscussionsNote(
                "group/sub/project",
                3_000_000_000L,
                "discussion_id",
                3_000_000_000L,
                WorkItemsCatalogFixtures.projectWorkItemsUpdateWorkItemsDiscussionsNotePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.note());
        HTTP.verifyRequested(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/discussions/discussion_id/notes/3000000000");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/discussions/discussion_id/notes/3000000000",
                GitLabApiStubSupport.json(
                        WorkItemsCatalogFixtures.projectWorkItemsUpdateWorkItemsDiscussionsNotePayload()));
        HTTP.verifyHeader(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/discussions/discussion_id/notes/3000000000",
                "Content-Type",
                "application/json");
    }

    @Test
    void updateWorkItemsDiscussionsNote_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/discussions/discussion_id/notes/3000000000",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectWorkItemsApi, Object> request = api -> api.updateWorkItemsDiscussionsNote(
                "group/sub/project",
                3_000_000_000L,
                "discussion_id",
                3_000_000_000L,
                WorkItemsCatalogFixtures.projectWorkItemsUpdateWorkItemsDiscussionsNotePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/discussions/discussion_id/notes/3000000000");
    }

    @Test
    void updateWorkItemsDiscussionsNoteWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/discussions/discussion_id/notes/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabNote.class, "note.json")));

        final GitLabNote result = call(api -> api.updateWorkItemsDiscussionsNote(
                "group/sub/project", 3_000_000_000L, "discussion_id", 3_000_000_000L));

        assertThat(result).isEqualTo(CommonCatalogFixtures.note());
        HTTP.verifyRequested(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/discussions/discussion_id/notes/3000000000");
        HTTP.verifyAbsentBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/discussions/discussion_id/notes/3000000000");
    }

    @Test
    void updateWorkItemsDiscussionsNoteWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/discussions/discussion_id/notes/3000000000",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectWorkItemsApi, Object> request = api -> api.updateWorkItemsDiscussionsNote(
                "group/sub/project", 3_000_000_000L, "discussion_id", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/discussions/discussion_id/notes/3000000000");
    }

    @Test
    void deleteWorkItemsDiscussionsNote_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/discussions/discussion_id/notes/3000000000",
                GitLabApiStubSupport.noContent());

        run(api -> api.deleteWorkItemsDiscussionsNote(
                "group/sub/project", 3_000_000_000L, "discussion_id", 3_000_000_000L));

        HTTP.verifyRequested(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/discussions/discussion_id/notes/3000000000");
        HTTP.verifyAbsentBody(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/discussions/discussion_id/notes/3000000000");
    }

    @Test
    void deleteWorkItemsDiscussionsNote_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/discussions/discussion_id/notes/3000000000",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectWorkItemsApi> request = api -> api.deleteWorkItemsDiscussionsNote(
                "group/sub/project", 3_000_000_000L, "discussion_id", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/discussions/discussion_id/notes/3000000000");
    }

    @Test
    void listWorkItemsDiscussions_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/discussions",
                GitLabApiStubSupport.okJson("[" + FileUtils.readString(GitLabDiscussion.class, "discussion.json") + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/discussions?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitLabDiscussion.class, "discussion.json") + "]"));

        final List<GitLabDiscussion> items =
                call(api -> api.listWorkItemsDiscussions("group/sub/project", 3_000_000_000L)
                        .all());

        assertThat(items).containsExactly(CommonCatalogFixtures.discussion(), CommonCatalogFixtures.discussion());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/discussions", 2);
    }

    @Test
    void createWorkItemsDiscussion_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/discussions",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabDiscussion.class, "discussion.json")));

        final GitLabDiscussion result = call(api -> api.createWorkItemsDiscussion(
                "group/sub/project",
                3_000_000_000L,
                WorkItemsCatalogFixtures.projectWorkItemsCreateWorkItemsDiscussionPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.discussion());
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/discussions");
        HTTP.verifyBody(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/discussions",
                GitLabApiStubSupport.json(WorkItemsCatalogFixtures.projectWorkItemsCreateWorkItemsDiscussionPayload()));
        HTTP.verifyHeader(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/discussions",
                "Content-Type",
                "application/json");
    }

    @Test
    void createWorkItemsDiscussion_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/discussions",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectWorkItemsApi, Object> request = api -> api.createWorkItemsDiscussion(
                "group/sub/project",
                3_000_000_000L,
                WorkItemsCatalogFixtures.projectWorkItemsCreateWorkItemsDiscussionPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/discussions");
    }

    @Test
    void getWorkItemsDiscussion_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/discussions/discussion_id",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabDiscussion.class, "discussion.json")));

        final Optional<GitLabDiscussion> result =
                call(api -> api.getWorkItemsDiscussion("group/sub/project", 3_000_000_000L, "discussion_id"));

        assertThat(result).contains(CommonCatalogFixtures.discussion());
        HTTP.verifyRequested(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/discussions/discussion_id");
        HTTP.verifyAbsentBody(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/discussions/discussion_id");
    }

    @Test
    void getWorkItemsDiscussion_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/discussions/discussion_id",
                GitLabApiStubSupport.notFound());

        final Optional<GitLabDiscussion> result =
                call(api -> api.getWorkItemsDiscussion("group/sub/project", 3_000_000_000L, "discussion_id"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/discussions/discussion_id");
    }

    @Test
    void updateWorkItemsDiscussion_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/discussions/discussion_id",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabDiscussion.class, "discussion.json")));

        final GitLabDiscussion result = call(api -> api.updateWorkItemsDiscussion(
                "group/sub/project",
                3_000_000_000L,
                "discussion_id",
                WorkItemsCatalogFixtures.projectWorkItemsUpdateWorkItemsDiscussionPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.discussion());
        HTTP.verifyRequested(
                PUT, "/api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/discussions/discussion_id");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/discussions/discussion_id",
                GitLabApiStubSupport.json(WorkItemsCatalogFixtures.projectWorkItemsUpdateWorkItemsDiscussionPayload()));
        HTTP.verifyHeader(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/discussions/discussion_id",
                "Content-Type",
                "application/json");
    }

    @Test
    void updateWorkItemsDiscussion_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/discussions/discussion_id",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectWorkItemsApi, Object> request = api -> api.updateWorkItemsDiscussion(
                "group/sub/project",
                3_000_000_000L,
                "discussion_id",
                WorkItemsCatalogFixtures.projectWorkItemsUpdateWorkItemsDiscussionPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                PUT, "/api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/discussions/discussion_id");
    }

    @Test
    void listWorkItemsNotes_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/notes",
                GitLabApiStubSupport.okJson("[" + FileUtils.readString(GitLabNote.class, "note.json") + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/notes?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson("[" + FileUtils.readString(GitLabNote.class, "note.json") + "]"));

        final List<GitLabNote> items = call(api ->
                api.listWorkItemsNotes("group/sub/project", 3_000_000_000L).all());

        assertThat(items).containsExactly(CommonCatalogFixtures.note(), CommonCatalogFixtures.note());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/notes", 2);
    }

    @Test
    void createWorkItemsNote_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/notes",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabNote.class, "note.json")));

        final GitLabNote result = call(api -> api.createWorkItemsNote(
                "group/sub/project",
                3_000_000_000L,
                WorkItemsCatalogFixtures.projectWorkItemsCreateWorkItemsNotePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.note());
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/notes");
        HTTP.verifyBody(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/notes",
                GitLabApiStubSupport.json(WorkItemsCatalogFixtures.projectWorkItemsCreateWorkItemsNotePayload()));
        HTTP.verifyHeader(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/notes",
                "Content-Type",
                "application/json");
    }

    @Test
    void createWorkItemsNote_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/notes",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectWorkItemsApi, Object> request = api -> api.createWorkItemsNote(
                "group/sub/project",
                3_000_000_000L,
                WorkItemsCatalogFixtures.projectWorkItemsCreateWorkItemsNotePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/notes");
    }

    @Test
    void getWorkItemsNote_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/notes/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabNote.class, "note.json")));

        final Optional<GitLabNote> result =
                call(api -> api.getWorkItemsNote("group/sub/project", 3_000_000_000L, 3_000_000_000L));

        assertThat(result).contains(CommonCatalogFixtures.note());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/notes/3000000000");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/notes/3000000000");
    }

    @Test
    void getWorkItemsNote_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/notes/3000000000",
                GitLabApiStubSupport.notFound());

        final Optional<GitLabNote> result =
                call(api -> api.getWorkItemsNote("group/sub/project", 3_000_000_000L, 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/notes/3000000000");
    }

    @Test
    void updateWorkItemsNote_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/notes/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabNote.class, "note.json")));

        final GitLabNote result = call(api -> api.updateWorkItemsNote(
                "group/sub/project",
                3_000_000_000L,
                3_000_000_000L,
                WorkItemsCatalogFixtures.projectWorkItemsUpdateWorkItemsNotePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.note());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/notes/3000000000");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/notes/3000000000",
                GitLabApiStubSupport.json(WorkItemsCatalogFixtures.projectWorkItemsUpdateWorkItemsNotePayload()));
        HTTP.verifyHeader(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/notes/3000000000",
                "Content-Type",
                "application/json");
    }

    @Test
    void updateWorkItemsNote_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/notes/3000000000",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectWorkItemsApi, Object> request = api -> api.updateWorkItemsNote(
                "group/sub/project",
                3_000_000_000L,
                3_000_000_000L,
                WorkItemsCatalogFixtures.projectWorkItemsUpdateWorkItemsNotePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/notes/3000000000");
    }

    @Test
    void deleteWorkItemsNote_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/notes/3000000000",
                GitLabApiStubSupport.noContent());

        run(api -> api.deleteWorkItemsNote("group/sub/project", 3_000_000_000L, 3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/notes/3000000000");
        HTTP.verifyAbsentBody(
                DELETE, "/api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/notes/3000000000");
    }

    @Test
    void deleteWorkItemsNote_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/notes/3000000000",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectWorkItemsApi> request =
                api -> api.deleteWorkItemsNote("group/sub/project", 3_000_000_000L, 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/notes/3000000000");
    }

    @Test
    void listWorkItemsCurrentUserTodos_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/current_user_todos",
                GitLabApiStubSupport.okJson("[" + FileUtils.readString(GitLabTodo.class, "todo.json") + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/current_user_todos?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson("[" + FileUtils.readString(GitLabTodo.class, "todo.json") + "]"));

        final List<GitLabTodo> items =
                call(api -> api.listWorkItemsCurrentUserTodos("group/sub/project", 3_000_000_000L)
                        .all());

        assertThat(items).containsExactly(CommonCatalogFixtures.todo(), CommonCatalogFixtures.todo());
        HTTP.verifyRequested(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/current_user_todos", 2);
    }

    @Test
    void listWorkItemsRelatedMergeRequests_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/related_merge_requests",
                GitLabApiStubSupport.okJson("["
                                + FileUtils.readString(GitLabMergeRequestBasic.class, "merge-request-basic.json") + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/related_merge_requests?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitLabMergeRequestBasic.class, "merge-request-basic.json") + "]"));

        final List<GitLabMergeRequestBasic> items =
                call(api -> api.listWorkItemsRelatedMergeRequests("group/sub/project", 3_000_000_000L)
                        .all());

        assertThat(items)
                .containsExactly(CommonCatalogFixtures.mergeRequestBasic(), CommonCatalogFixtures.mergeRequestBasic());
        HTTP.verifyRequested(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/related_merge_requests", 2);
    }

    @Test
    void listWorkItemsRelatedBranches_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/related_branches",
                GitLabApiStubSupport.okJson("["
                                + FileUtils.readString(
                                        GitLabWorkItemsFeaturesRelatedBranch.class,
                                        "work-items-features-related-branch.json")
                                + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/related_branches?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson("["
                        + FileUtils.readString(
                                GitLabWorkItemsFeaturesRelatedBranch.class, "work-items-features-related-branch.json")
                        + "]"));

        final List<GitLabWorkItemsFeaturesRelatedBranch> items =
                call(api -> api.listWorkItemsRelatedBranches("group/sub/project", 3_000_000_000L)
                        .all());

        assertThat(items)
                .containsExactly(
                        WorkItemsCatalogFixtures.workItemsFeaturesRelatedBranch(),
                        WorkItemsCatalogFixtures.workItemsFeaturesRelatedBranch());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/related_branches", 2);
    }

    @Test
    void listWorkItemsClosingMergeRequests_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/closing_merge_requests",
                GitLabApiStubSupport.okJson("["
                                + FileUtils.readString(
                                        GitLabWorkItemsFeaturesClosingMergeRequest.class,
                                        "work-items-features-closing-merge-request.json")
                                + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/closing_merge_requests?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson("["
                        + FileUtils.readString(
                                GitLabWorkItemsFeaturesClosingMergeRequest.class,
                                "work-items-features-closing-merge-request.json")
                        + "]"));

        final List<GitLabWorkItemsFeaturesClosingMergeRequest> items =
                call(api -> api.listWorkItemsClosingMergeRequests("group/sub/project", 3_000_000_000L)
                        .all());

        assertThat(items)
                .containsExactly(
                        WorkItemsCatalogFixtures.workItemsFeaturesClosingMergeRequest(),
                        WorkItemsCatalogFixtures.workItemsFeaturesClosingMergeRequest());
        HTTP.verifyRequested(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/closing_merge_requests", 2);
    }

    @Test
    void listWorkItemsResourceLabelEvents_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/resource_label_events",
                GitLabApiStubSupport.okJson(
                                "[" + FileUtils.readString(GitLabResourceLabelEvent.class, "resource-label-event.json")
                                        + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/resource_label_events?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitLabResourceLabelEvent.class, "resource-label-event.json") + "]"));

        final List<GitLabResourceLabelEvent> items =
                call(api -> api.listWorkItemsResourceLabelEvents("group/sub/project", 3_000_000_000L)
                        .all());

        assertThat(items)
                .containsExactly(
                        CommonCatalogFixtures.resourceLabelEvent(), CommonCatalogFixtures.resourceLabelEvent());
        HTTP.verifyRequested(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/resource_label_events", 2);
    }

    @Test
    void getWorkItemsResourceLabelEvent_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/resource_label_events/3000000000",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabResourceLabelEvent.class, "resource-label-event.json")));

        final Optional<GitLabResourceLabelEvent> result =
                call(api -> api.getWorkItemsResourceLabelEvent("group/sub/project", 3_000_000_000L, 3_000_000_000L));

        assertThat(result).contains(CommonCatalogFixtures.resourceLabelEvent());
        HTTP.verifyRequested(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/resource_label_events/3000000000");
        HTTP.verifyAbsentBody(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/resource_label_events/3000000000");
    }

    @Test
    void getWorkItemsResourceLabelEvent_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/resource_label_events/3000000000",
                GitLabApiStubSupport.notFound());

        final Optional<GitLabResourceLabelEvent> result =
                call(api -> api.getWorkItemsResourceLabelEvent("group/sub/project", 3_000_000_000L, 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/resource_label_events/3000000000");
    }

    @Test
    void listWorkItemsAwardEmoji_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/award_emoji",
                GitLabApiStubSupport.okJson(
                                "[" + FileUtils.readString(GitLabAwardEmoji.class, "award-emoji.json") + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/award_emoji?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitLabAwardEmoji.class, "award-emoji.json") + "]"));

        final List<GitLabAwardEmoji> items = call(api ->
                api.listWorkItemsAwardEmoji("group/sub/project", 3_000_000_000L).all());

        assertThat(items).containsExactly(CommonCatalogFixtures.awardEmoji(), CommonCatalogFixtures.awardEmoji());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/award_emoji", 2);
    }

    @Test
    void listWorkItemsLinkedResources_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/linked_resources",
                GitLabApiStubSupport.okJson("["
                                + FileUtils.readString(
                                        GitLabWorkItemsLinkedResource.class, "work-items-linked-resource.json")
                                + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/linked_resources?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson("["
                        + FileUtils.readString(GitLabWorkItemsLinkedResource.class, "work-items-linked-resource.json")
                        + "]"));

        final List<GitLabWorkItemsLinkedResource> items =
                call(api -> api.listWorkItemsLinkedResources("group/sub/project", 3_000_000_000L)
                        .all());

        assertThat(items)
                .containsExactly(
                        WorkItemsCatalogFixtures.workItemsLinkedResource(),
                        WorkItemsCatalogFixtures.workItemsLinkedResource());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/linked_resources", 2);
    }

    @Test
    void listWorkItemsLinkedItems_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/linked_items",
                GitLabApiStubSupport.okJson("["
                                + FileUtils.readString(
                                        GitLabWorkItemsLinkedWorkItem.class, "work-items-linked-work-item.json")
                                + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/linked_items?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson("["
                        + FileUtils.readString(GitLabWorkItemsLinkedWorkItem.class, "work-items-linked-work-item.json")
                        + "]"));

        final List<GitLabWorkItemsLinkedWorkItem> items =
                call(api -> api.listWorkItemsLinkedItems("group/sub/project", 3_000_000_000L)
                        .all());

        assertThat(items)
                .containsExactly(
                        WorkItemsCatalogFixtures.workItemsLinkedWorkItem(),
                        WorkItemsCatalogFixtures.workItemsLinkedWorkItem());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/linked_items", 2);
    }

    @Test
    void listWorkItemsChildren_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/children",
                GitLabApiStubSupport.okJson(
                                "[" + FileUtils.readString(GitLabWorkItemBasic.class, "work-item-basic.json") + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/children?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitLabWorkItemBasic.class, "work-item-basic.json") + "]"));

        final List<GitLabWorkItemBasic> items = call(api ->
                api.listWorkItemsChildren("group/sub/project", 3_000_000_000L).all());

        assertThat(items)
                .containsExactly(WorkItemsCatalogFixtures.workItemBasic(), WorkItemsCatalogFixtures.workItemBasic());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/children", 2);
    }

    @Test
    void createWorkItemsChildren_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/children/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabWorkItemBasic.class, "work-item-basic.json")));

        final GitLabWorkItemBasic result =
                call(api -> api.createWorkItemsChildren("group/sub/project", 3_000_000_000L, 3_000_000_000L));

        assertThat(result).isEqualTo(WorkItemsCatalogFixtures.workItemBasic());
        HTTP.verifyRequested(
                POST, "/api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/children/3000000000");
        HTTP.verifyAbsentBody(
                POST, "/api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/children/3000000000");
    }

    @Test
    void createWorkItemsChildren_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/children/3000000000",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectWorkItemsApi, Object> request =
                api -> api.createWorkItemsChildren("group/sub/project", 3_000_000_000L, 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                POST, "/api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/children/3000000000");
    }

    @Test
    void updateWorkItemsChildren_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/children/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabWorkItemBasic.class, "work-item-basic.json")));

        final GitLabWorkItemBasic result = call(api -> api.updateWorkItemsChildren(
                "group/sub/project",
                3_000_000_000L,
                3_000_000_000L,
                WorkItemsCatalogFixtures.projectWorkItemsUpdateWorkItemsChildrenPayload()));

        assertThat(result).isEqualTo(WorkItemsCatalogFixtures.workItemBasic());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/children/3000000000");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/children/3000000000",
                GitLabApiStubSupport.json(WorkItemsCatalogFixtures.projectWorkItemsUpdateWorkItemsChildrenPayload()));
        HTTP.verifyHeader(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/children/3000000000",
                "Content-Type",
                "application/json");
    }

    @Test
    void updateWorkItemsChildren_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/children/3000000000",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectWorkItemsApi, Object> request = api -> api.updateWorkItemsChildren(
                "group/sub/project",
                3_000_000_000L,
                3_000_000_000L,
                WorkItemsCatalogFixtures.projectWorkItemsUpdateWorkItemsChildrenPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/children/3000000000");
    }

    @Test
    void updateWorkItemsChildrenWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/children/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabWorkItemBasic.class, "work-item-basic.json")));

        final GitLabWorkItemBasic result =
                call(api -> api.updateWorkItemsChildren("group/sub/project", 3_000_000_000L, 3_000_000_000L));

        assertThat(result).isEqualTo(WorkItemsCatalogFixtures.workItemBasic());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/children/3000000000");
        HTTP.verifyAbsentBody(
                PUT, "/api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/children/3000000000");
    }

    @Test
    void updateWorkItemsChildrenWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/children/3000000000",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectWorkItemsApi, Object> request =
                api -> api.updateWorkItemsChildren("group/sub/project", 3_000_000_000L, 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/children/3000000000");
    }

    @Test
    void deleteWorkItemsChildren_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/children/3000000000",
                GitLabApiStubSupport.noContent());

        run(api -> api.deleteWorkItemsChildren("group/sub/project", 3_000_000_000L, 3_000_000_000L));

        HTTP.verifyRequested(
                DELETE, "/api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/children/3000000000");
        HTTP.verifyAbsentBody(
                DELETE, "/api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/children/3000000000");
    }

    @Test
    void deleteWorkItemsChildren_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/children/3000000000",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectWorkItemsApi> request =
                api -> api.deleteWorkItemsChildren("group/sub/project", 3_000_000_000L, 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                DELETE, "/api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/children/3000000000");
    }

    @Test
    void getWorkItem_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabWorkItemBasic.class, "work-item-basic.json")));

        final Optional<GitLabWorkItemBasic> result = call(api -> api.getWorkItem("group/sub/project", 3_000_000_000L));

        assertThat(result).contains(WorkItemsCatalogFixtures.workItemBasic());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000");
        HTTP.verifyNoQueryParam(GET, "/api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000", "fields");
        HTTP.verifyNoQueryParam(GET, "/api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000", "features");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000");
    }

    @Test
    void getWorkItem_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000", GitLabApiStubSupport.notFound());

        final Optional<GitLabWorkItemBasic> result = call(api -> api.getWorkItem("group/sub/project", 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000");
    }

    @Test
    void updateWorkItem_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabWorkItemBasic.class, "work-item-basic.json")));

        final GitLabWorkItemBasic result = call(api -> api.updateWorkItem(
                "group/sub/project", 3_000_000_000L, WorkItemsCatalogFixtures.projectWorkItemsUpdateWorkItemPayload()));

        assertThat(result).isEqualTo(WorkItemsCatalogFixtures.workItemBasic());
        HTTP.verifyRequested(PATCH, "/api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000");
        HTTP.verifyBody(
                PATCH,
                "/api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000",
                GitLabApiStubSupport.json(WorkItemsCatalogFixtures.projectWorkItemsUpdateWorkItemPayload()));
        HTTP.verifyHeader(
                PATCH,
                "/api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000",
                "Content-Type",
                "application/json");
    }

    @Test
    void updateWorkItem_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PATCH,
                "/api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectWorkItemsApi, Object> request = api -> api.updateWorkItem(
                "group/sub/project", 3_000_000_000L, WorkItemsCatalogFixtures.projectWorkItemsUpdateWorkItemPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000");
    }

    @Test
    void updateWorkItemWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabWorkItemBasic.class, "work-item-basic.json")));

        final GitLabWorkItemBasic result = call(api -> api.updateWorkItem("group/sub/project", 3_000_000_000L));

        assertThat(result).isEqualTo(WorkItemsCatalogFixtures.workItemBasic());
        HTTP.verifyRequested(PATCH, "/api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000");
        HTTP.verifyAbsentBody(PATCH, "/api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000");
    }

    @Test
    void updateWorkItemWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PATCH,
                "/api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectWorkItemsApi, Object> request =
                api -> api.updateWorkItem("group/sub/project", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000");
    }

    @Test
    void deleteWorkItem_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000",
                GitLabApiStubSupport.noContent());

        run(api -> api.deleteWorkItem("group/sub/project", 3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000");
    }

    @Test
    void deleteWorkItem_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectWorkItemsApi> request =
                api -> api.deleteWorkItem("group/sub/project", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000");
    }

    @Test
    void listWorkItems_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/-/work_items",
                GitLabApiStubSupport.okJson(
                                "[" + FileUtils.readString(GitLabWorkItemBasic.class, "work-item-basic.json") + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/api/v4/projects/group%2Fsub%2Fproject/-/work_items?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitLabWorkItemBasic.class, "work-item-basic.json") + "]"));

        final List<GitLabWorkItemBasic> items =
                call(api -> api.listWorkItems("group/sub/project").all());

        assertThat(items)
                .containsExactly(WorkItemsCatalogFixtures.workItemBasic(), WorkItemsCatalogFixtures.workItemBasic());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/-/work_items", 2);
    }

    @Test
    void createWorkItem_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/-/work_items",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabWorkItemBasic.class, "work-item-basic.json")));

        final GitLabWorkItemBasic result = call(api -> api.createWorkItem(
                "group/sub/project", WorkItemsCatalogFixtures.projectWorkItemsCreateWorkItemPayload()));

        assertThat(result).isEqualTo(WorkItemsCatalogFixtures.workItemBasic());
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/-/work_items");
        HTTP.verifyBody(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/-/work_items",
                GitLabApiStubSupport.json(WorkItemsCatalogFixtures.projectWorkItemsCreateWorkItemPayload()));
        HTTP.verifyHeader(
                POST, "/api/v4/projects/group%2Fsub%2Fproject/-/work_items", "Content-Type", "application/json");
    }

    @Test
    void createWorkItem_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/projects/group%2Fsub%2Fproject/-/work_items", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectWorkItemsApi, Object> request = api -> api.createWorkItem(
                "group/sub/project", WorkItemsCatalogFixtures.projectWorkItemsCreateWorkItemPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/-/work_items");
    }
}
