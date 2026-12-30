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
class GitLabInstanceWorkItemsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabInstanceWorkItemsApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabInstanceWorkItemsApi(GitLabCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitLabInstanceWorkItemsApi> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            request.accept(new GitLabInstanceWorkItemsApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void listNamespacesWorkItemsFeatureFlags_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/feature_flags",
                GitLabApiStubSupport.okJson("["
                                + FileUtils.readString(
                                        GitLabWorkItemsFeaturesFeatureFlag.class,
                                        "work-items-features-feature-flag.json")
                                + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/feature_flags?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson("["
                        + FileUtils.readString(
                                GitLabWorkItemsFeaturesFeatureFlag.class, "work-items-features-feature-flag.json")
                        + "]"));

        final List<GitLabWorkItemsFeaturesFeatureFlag> items =
                call(api -> api.listNamespacesWorkItemsFeatureFlags("group/sub/project", 3_000_000_000L)
                        .all());

        assertThat(items)
                .containsExactly(
                        WorkItemsCatalogFixtures.workItemsFeaturesFeatureFlag(),
                        WorkItemsCatalogFixtures.workItemsFeaturesFeatureFlag());
        HTTP.verifyRequested(GET, "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/feature_flags", 2);
    }

    @Test
    void listNamespacesWorkItemsEmailParticipants_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/email_participants",
                GitLabApiStubSupport.okJson("["
                                + FileUtils.readString(
                                        GitLabWorkItemsEmailParticipant.class, "work-items-email-participant.json")
                                + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/email_participants?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson("["
                        + FileUtils.readString(
                                GitLabWorkItemsEmailParticipant.class, "work-items-email-participant.json")
                        + "]"));

        final List<GitLabWorkItemsEmailParticipant> items =
                call(api -> api.listNamespacesWorkItemsEmailParticipants("group/sub/project", 3_000_000_000L)
                        .all());

        assertThat(items)
                .containsExactly(
                        WorkItemsCatalogFixtures.workItemsEmailParticipant(),
                        WorkItemsCatalogFixtures.workItemsEmailParticipant());
        HTTP.verifyRequested(
                GET, "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/email_participants", 2);
    }

    @Test
    void listNamespacesWorkItemsDiscussionsNotes_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/discussions/discussion_id/notes",
                GitLabApiStubSupport.okJson("[" + FileUtils.readString(GitLabNote.class, "note.json") + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/discussions/discussion_id/notes?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson("[" + FileUtils.readString(GitLabNote.class, "note.json") + "]"));

        final List<GitLabNote> items = call(
                api -> api.listNamespacesWorkItemsDiscussionsNotes("group/sub/project", 3_000_000_000L, "discussion_id")
                        .all());

        assertThat(items).containsExactly(CommonCatalogFixtures.note(), CommonCatalogFixtures.note());
        HTTP.verifyRequested(
                GET,
                "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/discussions/discussion_id/notes",
                2);
    }

    @Test
    void createNamespacesWorkItemsDiscussionsNote_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/discussions/discussion_id/notes",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabNote.class, "note.json")));

        final GitLabNote result = call(api -> api.createNamespacesWorkItemsDiscussionsNote(
                "group/sub/project",
                3_000_000_000L,
                "discussion_id",
                WorkItemsCatalogFixtures.instanceWorkItemsCreateNamespacesWorkItemsDiscussionsNotePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.note());
        HTTP.verifyRequested(
                POST,
                "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/discussions/discussion_id/notes");
        HTTP.verifyBody(
                POST,
                "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/discussions/discussion_id/notes",
                GitLabApiStubSupport.json(
                        WorkItemsCatalogFixtures.instanceWorkItemsCreateNamespacesWorkItemsDiscussionsNotePayload()));
        HTTP.verifyHeader(
                POST,
                "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/discussions/discussion_id/notes",
                "Content-Type",
                "application/json");
    }

    @Test
    void createNamespacesWorkItemsDiscussionsNote_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/discussions/discussion_id/notes",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabInstanceWorkItemsApi, Object> request =
                api -> api.createNamespacesWorkItemsDiscussionsNote(
                        "group/sub/project",
                        3_000_000_000L,
                        "discussion_id",
                        WorkItemsCatalogFixtures.instanceWorkItemsCreateNamespacesWorkItemsDiscussionsNotePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                POST,
                "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/discussions/discussion_id/notes");
    }

    @Test
    void getNamespacesWorkItemsDiscussionsNote_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/discussions/discussion_id/notes/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabNote.class, "note.json")));

        final Optional<GitLabNote> result = call(api -> api.getNamespacesWorkItemsDiscussionsNote(
                "group/sub/project", 3_000_000_000L, "discussion_id", 3_000_000_000L));

        assertThat(result).contains(CommonCatalogFixtures.note());
        HTTP.verifyRequested(
                GET,
                "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/discussions/discussion_id/notes/3000000000");
        HTTP.verifyAbsentBody(
                GET,
                "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/discussions/discussion_id/notes/3000000000");
    }

    @Test
    void getNamespacesWorkItemsDiscussionsNote_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/discussions/discussion_id/notes/3000000000",
                GitLabApiStubSupport.notFound());

        final Optional<GitLabNote> result = call(api -> api.getNamespacesWorkItemsDiscussionsNote(
                "group/sub/project", 3_000_000_000L, "discussion_id", 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(
                GET,
                "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/discussions/discussion_id/notes/3000000000");
    }

    @Test
    void updateNamespacesWorkItemsDiscussionsNote_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/discussions/discussion_id/notes/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabNote.class, "note.json")));

        final GitLabNote result = call(api -> api.updateNamespacesWorkItemsDiscussionsNote(
                "group/sub/project",
                3_000_000_000L,
                "discussion_id",
                3_000_000_000L,
                WorkItemsCatalogFixtures.instanceWorkItemsUpdateNamespacesWorkItemsDiscussionsNotePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.note());
        HTTP.verifyRequested(
                PUT,
                "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/discussions/discussion_id/notes/3000000000");
        HTTP.verifyBody(
                PUT,
                "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/discussions/discussion_id/notes/3000000000",
                GitLabApiStubSupport.json(
                        WorkItemsCatalogFixtures.instanceWorkItemsUpdateNamespacesWorkItemsDiscussionsNotePayload()));
        HTTP.verifyHeader(
                PUT,
                "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/discussions/discussion_id/notes/3000000000",
                "Content-Type",
                "application/json");
    }

    @Test
    void updateNamespacesWorkItemsDiscussionsNote_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/discussions/discussion_id/notes/3000000000",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabInstanceWorkItemsApi, Object> request =
                api -> api.updateNamespacesWorkItemsDiscussionsNote(
                        "group/sub/project",
                        3_000_000_000L,
                        "discussion_id",
                        3_000_000_000L,
                        WorkItemsCatalogFixtures.instanceWorkItemsUpdateNamespacesWorkItemsDiscussionsNotePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                PUT,
                "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/discussions/discussion_id/notes/3000000000");
    }

    @Test
    void updateNamespacesWorkItemsDiscussionsNoteWithoutBody_shouldReturnTheResource_whenResponseIsOk()
            throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/discussions/discussion_id/notes/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabNote.class, "note.json")));

        final GitLabNote result = call(api -> api.updateNamespacesWorkItemsDiscussionsNote(
                "group/sub/project", 3_000_000_000L, "discussion_id", 3_000_000_000L));

        assertThat(result).isEqualTo(CommonCatalogFixtures.note());
        HTTP.verifyRequested(
                PUT,
                "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/discussions/discussion_id/notes/3000000000");
        HTTP.verifyAbsentBody(
                PUT,
                "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/discussions/discussion_id/notes/3000000000");
    }

    @Test
    void updateNamespacesWorkItemsDiscussionsNoteWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/discussions/discussion_id/notes/3000000000",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabInstanceWorkItemsApi, Object> request =
                api -> api.updateNamespacesWorkItemsDiscussionsNote(
                        "group/sub/project", 3_000_000_000L, "discussion_id", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                PUT,
                "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/discussions/discussion_id/notes/3000000000");
    }

    @Test
    void deleteNamespacesWorkItemsDiscussionsNote_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/discussions/discussion_id/notes/3000000000",
                GitLabApiStubSupport.noContent());

        run(api -> api.deleteNamespacesWorkItemsDiscussionsNote(
                "group/sub/project", 3_000_000_000L, "discussion_id", 3_000_000_000L));

        HTTP.verifyRequested(
                DELETE,
                "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/discussions/discussion_id/notes/3000000000");
        HTTP.verifyAbsentBody(
                DELETE,
                "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/discussions/discussion_id/notes/3000000000");
    }

    @Test
    void deleteNamespacesWorkItemsDiscussionsNote_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/discussions/discussion_id/notes/3000000000",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabInstanceWorkItemsApi> request = api -> api.deleteNamespacesWorkItemsDiscussionsNote(
                "group/sub/project", 3_000_000_000L, "discussion_id", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                DELETE,
                "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/discussions/discussion_id/notes/3000000000");
    }

    @Test
    void listNamespacesWorkItemsDiscussions_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/discussions",
                GitLabApiStubSupport.okJson("[" + FileUtils.readString(GitLabDiscussion.class, "discussion.json") + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/discussions?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitLabDiscussion.class, "discussion.json") + "]"));

        final List<GitLabDiscussion> items =
                call(api -> api.listNamespacesWorkItemsDiscussions("group/sub/project", 3_000_000_000L)
                        .all());

        assertThat(items).containsExactly(CommonCatalogFixtures.discussion(), CommonCatalogFixtures.discussion());
        HTTP.verifyRequested(GET, "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/discussions", 2);
    }

    @Test
    void createNamespacesWorkItemsDiscussion_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/discussions",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabDiscussion.class, "discussion.json")));

        final GitLabDiscussion result = call(api -> api.createNamespacesWorkItemsDiscussion(
                "group/sub/project",
                3_000_000_000L,
                WorkItemsCatalogFixtures.instanceWorkItemsCreateNamespacesWorkItemsDiscussionPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.discussion());
        HTTP.verifyRequested(POST, "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/discussions");
        HTTP.verifyBody(
                POST,
                "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/discussions",
                GitLabApiStubSupport.json(
                        WorkItemsCatalogFixtures.instanceWorkItemsCreateNamespacesWorkItemsDiscussionPayload()));
        HTTP.verifyHeader(
                POST,
                "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/discussions",
                "Content-Type",
                "application/json");
    }

    @Test
    void createNamespacesWorkItemsDiscussion_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/discussions",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabInstanceWorkItemsApi, Object> request = api -> api.createNamespacesWorkItemsDiscussion(
                "group/sub/project",
                3_000_000_000L,
                WorkItemsCatalogFixtures.instanceWorkItemsCreateNamespacesWorkItemsDiscussionPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/discussions");
    }

    @Test
    void getNamespacesWorkItemsDiscussion_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/discussions/discussion_id",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabDiscussion.class, "discussion.json")));

        final Optional<GitLabDiscussion> result =
                call(api -> api.getNamespacesWorkItemsDiscussion("group/sub/project", 3_000_000_000L, "discussion_id"));

        assertThat(result).contains(CommonCatalogFixtures.discussion());
        HTTP.verifyRequested(
                GET, "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/discussions/discussion_id");
        HTTP.verifyAbsentBody(
                GET, "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/discussions/discussion_id");
    }

    @Test
    void getNamespacesWorkItemsDiscussion_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/discussions/discussion_id",
                GitLabApiStubSupport.notFound());

        final Optional<GitLabDiscussion> result =
                call(api -> api.getNamespacesWorkItemsDiscussion("group/sub/project", 3_000_000_000L, "discussion_id"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(
                GET, "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/discussions/discussion_id");
    }

    @Test
    void updateNamespacesWorkItemsDiscussion_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/discussions/discussion_id",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabDiscussion.class, "discussion.json")));

        final GitLabDiscussion result = call(api -> api.updateNamespacesWorkItemsDiscussion(
                "group/sub/project",
                3_000_000_000L,
                "discussion_id",
                WorkItemsCatalogFixtures.instanceWorkItemsUpdateNamespacesWorkItemsDiscussionPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.discussion());
        HTTP.verifyRequested(
                PUT, "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/discussions/discussion_id");
        HTTP.verifyBody(
                PUT,
                "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/discussions/discussion_id",
                GitLabApiStubSupport.json(
                        WorkItemsCatalogFixtures.instanceWorkItemsUpdateNamespacesWorkItemsDiscussionPayload()));
        HTTP.verifyHeader(
                PUT,
                "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/discussions/discussion_id",
                "Content-Type",
                "application/json");
    }

    @Test
    void updateNamespacesWorkItemsDiscussion_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/discussions/discussion_id",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabInstanceWorkItemsApi, Object> request = api -> api.updateNamespacesWorkItemsDiscussion(
                "group/sub/project",
                3_000_000_000L,
                "discussion_id",
                WorkItemsCatalogFixtures.instanceWorkItemsUpdateNamespacesWorkItemsDiscussionPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                PUT, "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/discussions/discussion_id");
    }

    @Test
    void listNamespacesWorkItemsNotes_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/notes",
                GitLabApiStubSupport.okJson("[" + FileUtils.readString(GitLabNote.class, "note.json") + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/notes?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson("[" + FileUtils.readString(GitLabNote.class, "note.json") + "]"));

        final List<GitLabNote> items = call(api -> api.listNamespacesWorkItemsNotes("group/sub/project", 3_000_000_000L)
                .all());

        assertThat(items).containsExactly(CommonCatalogFixtures.note(), CommonCatalogFixtures.note());
        HTTP.verifyRequested(GET, "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/notes", 2);
    }

    @Test
    void createNamespacesWorkItemsNote_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/notes",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabNote.class, "note.json")));

        final GitLabNote result = call(api -> api.createNamespacesWorkItemsNote(
                "group/sub/project",
                3_000_000_000L,
                WorkItemsCatalogFixtures.instanceWorkItemsCreateNamespacesWorkItemsNotePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.note());
        HTTP.verifyRequested(POST, "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/notes");
        HTTP.verifyBody(
                POST,
                "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/notes",
                GitLabApiStubSupport.json(
                        WorkItemsCatalogFixtures.instanceWorkItemsCreateNamespacesWorkItemsNotePayload()));
        HTTP.verifyHeader(
                POST,
                "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/notes",
                "Content-Type",
                "application/json");
    }

    @Test
    void createNamespacesWorkItemsNote_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/notes",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabInstanceWorkItemsApi, Object> request = api -> api.createNamespacesWorkItemsNote(
                "group/sub/project",
                3_000_000_000L,
                WorkItemsCatalogFixtures.instanceWorkItemsCreateNamespacesWorkItemsNotePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/notes");
    }

    @Test
    void getNamespacesWorkItemsNote_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/notes/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabNote.class, "note.json")));

        final Optional<GitLabNote> result =
                call(api -> api.getNamespacesWorkItemsNote("group/sub/project", 3_000_000_000L, 3_000_000_000L));

        assertThat(result).contains(CommonCatalogFixtures.note());
        HTTP.verifyRequested(GET, "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/notes/3000000000");
        HTTP.verifyAbsentBody(GET, "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/notes/3000000000");
    }

    @Test
    void getNamespacesWorkItemsNote_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/notes/3000000000",
                GitLabApiStubSupport.notFound());

        final Optional<GitLabNote> result =
                call(api -> api.getNamespacesWorkItemsNote("group/sub/project", 3_000_000_000L, 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/notes/3000000000");
    }

    @Test
    void updateNamespacesWorkItemsNote_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/notes/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabNote.class, "note.json")));

        final GitLabNote result = call(api -> api.updateNamespacesWorkItemsNote(
                "group/sub/project",
                3_000_000_000L,
                3_000_000_000L,
                WorkItemsCatalogFixtures.instanceWorkItemsUpdateNamespacesWorkItemsNotePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.note());
        HTTP.verifyRequested(PUT, "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/notes/3000000000");
        HTTP.verifyBody(
                PUT,
                "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/notes/3000000000",
                GitLabApiStubSupport.json(
                        WorkItemsCatalogFixtures.instanceWorkItemsUpdateNamespacesWorkItemsNotePayload()));
        HTTP.verifyHeader(
                PUT,
                "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/notes/3000000000",
                "Content-Type",
                "application/json");
    }

    @Test
    void updateNamespacesWorkItemsNote_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/notes/3000000000",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabInstanceWorkItemsApi, Object> request = api -> api.updateNamespacesWorkItemsNote(
                "group/sub/project",
                3_000_000_000L,
                3_000_000_000L,
                WorkItemsCatalogFixtures.instanceWorkItemsUpdateNamespacesWorkItemsNotePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/notes/3000000000");
    }

    @Test
    void deleteNamespacesWorkItemsNote_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/notes/3000000000",
                GitLabApiStubSupport.noContent());

        run(api -> api.deleteNamespacesWorkItemsNote("group/sub/project", 3_000_000_000L, 3_000_000_000L));

        HTTP.verifyRequested(
                DELETE, "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/notes/3000000000");
        HTTP.verifyAbsentBody(
                DELETE, "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/notes/3000000000");
    }

    @Test
    void deleteNamespacesWorkItemsNote_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/notes/3000000000",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabInstanceWorkItemsApi> request =
                api -> api.deleteNamespacesWorkItemsNote("group/sub/project", 3_000_000_000L, 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                DELETE, "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/notes/3000000000");
    }

    @Test
    void listNamespacesWorkItemsCurrentUserTodos_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/current_user_todos",
                GitLabApiStubSupport.okJson("[" + FileUtils.readString(GitLabTodo.class, "todo.json") + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/current_user_todos?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson("[" + FileUtils.readString(GitLabTodo.class, "todo.json") + "]"));

        final List<GitLabTodo> items =
                call(api -> api.listNamespacesWorkItemsCurrentUserTodos("group/sub/project", 3_000_000_000L)
                        .all());

        assertThat(items).containsExactly(CommonCatalogFixtures.todo(), CommonCatalogFixtures.todo());
        HTTP.verifyRequested(
                GET, "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/current_user_todos", 2);
    }

    @Test
    void listNamespacesWorkItemsRelatedMergeRequests_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/related_merge_requests",
                GitLabApiStubSupport.okJson("["
                                + FileUtils.readString(GitLabMergeRequestBasic.class, "merge-request-basic.json") + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/related_merge_requests?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitLabMergeRequestBasic.class, "merge-request-basic.json") + "]"));

        final List<GitLabMergeRequestBasic> items =
                call(api -> api.listNamespacesWorkItemsRelatedMergeRequests("group/sub/project", 3_000_000_000L)
                        .all());

        assertThat(items)
                .containsExactly(CommonCatalogFixtures.mergeRequestBasic(), CommonCatalogFixtures.mergeRequestBasic());
        HTTP.verifyRequested(
                GET, "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/related_merge_requests", 2);
    }

    @Test
    void listNamespacesWorkItemsRelatedBranches_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/related_branches",
                GitLabApiStubSupport.okJson("["
                                + FileUtils.readString(
                                        GitLabWorkItemsFeaturesRelatedBranch.class,
                                        "work-items-features-related-branch.json")
                                + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/related_branches?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson("["
                        + FileUtils.readString(
                                GitLabWorkItemsFeaturesRelatedBranch.class, "work-items-features-related-branch.json")
                        + "]"));

        final List<GitLabWorkItemsFeaturesRelatedBranch> items =
                call(api -> api.listNamespacesWorkItemsRelatedBranches("group/sub/project", 3_000_000_000L)
                        .all());

        assertThat(items)
                .containsExactly(
                        WorkItemsCatalogFixtures.workItemsFeaturesRelatedBranch(),
                        WorkItemsCatalogFixtures.workItemsFeaturesRelatedBranch());
        HTTP.verifyRequested(
                GET, "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/related_branches", 2);
    }

    @Test
    void listNamespacesWorkItemsClosingMergeRequests_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/closing_merge_requests",
                GitLabApiStubSupport.okJson("["
                                + FileUtils.readString(
                                        GitLabWorkItemsFeaturesClosingMergeRequest.class,
                                        "work-items-features-closing-merge-request.json")
                                + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/closing_merge_requests?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson("["
                        + FileUtils.readString(
                                GitLabWorkItemsFeaturesClosingMergeRequest.class,
                                "work-items-features-closing-merge-request.json")
                        + "]"));

        final List<GitLabWorkItemsFeaturesClosingMergeRequest> items =
                call(api -> api.listNamespacesWorkItemsClosingMergeRequests("group/sub/project", 3_000_000_000L)
                        .all());

        assertThat(items)
                .containsExactly(
                        WorkItemsCatalogFixtures.workItemsFeaturesClosingMergeRequest(),
                        WorkItemsCatalogFixtures.workItemsFeaturesClosingMergeRequest());
        HTTP.verifyRequested(
                GET, "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/closing_merge_requests", 2);
    }

    @Test
    void listNamespacesWorkItemsResourceLabelEvents_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/resource_label_events",
                GitLabApiStubSupport.okJson(
                                "[" + FileUtils.readString(GitLabResourceLabelEvent.class, "resource-label-event.json")
                                        + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/resource_label_events?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitLabResourceLabelEvent.class, "resource-label-event.json") + "]"));

        final List<GitLabResourceLabelEvent> items =
                call(api -> api.listNamespacesWorkItemsResourceLabelEvents("group/sub/project", 3_000_000_000L)
                        .all());

        assertThat(items)
                .containsExactly(
                        CommonCatalogFixtures.resourceLabelEvent(), CommonCatalogFixtures.resourceLabelEvent());
        HTTP.verifyRequested(
                GET, "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/resource_label_events", 2);
    }

    @Test
    void getNamespacesWorkItemsResourceLabelEvent_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/resource_label_events/3000000000",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabResourceLabelEvent.class, "resource-label-event.json")));

        final Optional<GitLabResourceLabelEvent> result = call(api ->
                api.getNamespacesWorkItemsResourceLabelEvent("group/sub/project", 3_000_000_000L, 3_000_000_000L));

        assertThat(result).contains(CommonCatalogFixtures.resourceLabelEvent());
        HTTP.verifyRequested(
                GET,
                "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/resource_label_events/3000000000");
        HTTP.verifyAbsentBody(
                GET,
                "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/resource_label_events/3000000000");
    }

    @Test
    void getNamespacesWorkItemsResourceLabelEvent_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/resource_label_events/3000000000",
                GitLabApiStubSupport.notFound());

        final Optional<GitLabResourceLabelEvent> result = call(api ->
                api.getNamespacesWorkItemsResourceLabelEvent("group/sub/project", 3_000_000_000L, 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(
                GET,
                "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/resource_label_events/3000000000");
    }

    @Test
    void listNamespacesWorkItemsAwardEmoji_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/award_emoji",
                GitLabApiStubSupport.okJson(
                                "[" + FileUtils.readString(GitLabAwardEmoji.class, "award-emoji.json") + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/award_emoji?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitLabAwardEmoji.class, "award-emoji.json") + "]"));

        final List<GitLabAwardEmoji> items =
                call(api -> api.listNamespacesWorkItemsAwardEmoji("group/sub/project", 3_000_000_000L)
                        .all());

        assertThat(items).containsExactly(CommonCatalogFixtures.awardEmoji(), CommonCatalogFixtures.awardEmoji());
        HTTP.verifyRequested(GET, "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/award_emoji", 2);
    }

    @Test
    void listNamespacesWorkItemsLinkedResources_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/linked_resources",
                GitLabApiStubSupport.okJson("["
                                + FileUtils.readString(
                                        GitLabWorkItemsLinkedResource.class, "work-items-linked-resource.json")
                                + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/linked_resources?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson("["
                        + FileUtils.readString(GitLabWorkItemsLinkedResource.class, "work-items-linked-resource.json")
                        + "]"));

        final List<GitLabWorkItemsLinkedResource> items =
                call(api -> api.listNamespacesWorkItemsLinkedResources("group/sub/project", 3_000_000_000L)
                        .all());

        assertThat(items)
                .containsExactly(
                        WorkItemsCatalogFixtures.workItemsLinkedResource(),
                        WorkItemsCatalogFixtures.workItemsLinkedResource());
        HTTP.verifyRequested(
                GET, "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/linked_resources", 2);
    }

    @Test
    void listNamespacesWorkItemsLinkedItems_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/linked_items",
                GitLabApiStubSupport.okJson("["
                                + FileUtils.readString(
                                        GitLabWorkItemsLinkedWorkItem.class, "work-items-linked-work-item.json")
                                + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/linked_items?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson("["
                        + FileUtils.readString(GitLabWorkItemsLinkedWorkItem.class, "work-items-linked-work-item.json")
                        + "]"));

        final List<GitLabWorkItemsLinkedWorkItem> items =
                call(api -> api.listNamespacesWorkItemsLinkedItems("group/sub/project", 3_000_000_000L)
                        .all());

        assertThat(items)
                .containsExactly(
                        WorkItemsCatalogFixtures.workItemsLinkedWorkItem(),
                        WorkItemsCatalogFixtures.workItemsLinkedWorkItem());
        HTTP.verifyRequested(GET, "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/linked_items", 2);
    }

    @Test
    void listNamespacesWorkItemsChildren_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/children",
                GitLabApiStubSupport.okJson(
                                "[" + FileUtils.readString(GitLabWorkItemBasic.class, "work-item-basic.json") + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/children?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitLabWorkItemBasic.class, "work-item-basic.json") + "]"));

        final List<GitLabWorkItemBasic> items =
                call(api -> api.listNamespacesWorkItemsChildren("group/sub/project", 3_000_000_000L)
                        .all());

        assertThat(items)
                .containsExactly(WorkItemsCatalogFixtures.workItemBasic(), WorkItemsCatalogFixtures.workItemBasic());
        HTTP.verifyRequested(GET, "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/children", 2);
    }

    @Test
    void createNamespacesWorkItemsChildren_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/children/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabWorkItemBasic.class, "work-item-basic.json")));

        final GitLabWorkItemBasic result =
                call(api -> api.createNamespacesWorkItemsChildren("group/sub/project", 3_000_000_000L, 3_000_000_000L));

        assertThat(result).isEqualTo(WorkItemsCatalogFixtures.workItemBasic());
        HTTP.verifyRequested(
                POST, "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/children/3000000000");
        HTTP.verifyAbsentBody(
                POST, "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/children/3000000000");
    }

    @Test
    void createNamespacesWorkItemsChildren_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/children/3000000000",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabInstanceWorkItemsApi, Object> request =
                api -> api.createNamespacesWorkItemsChildren("group/sub/project", 3_000_000_000L, 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                POST, "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/children/3000000000");
    }

    @Test
    void updateNamespacesWorkItemsChildren_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/children/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabWorkItemBasic.class, "work-item-basic.json")));

        final GitLabWorkItemBasic result = call(api -> api.updateNamespacesWorkItemsChildren(
                "group/sub/project",
                3_000_000_000L,
                3_000_000_000L,
                WorkItemsCatalogFixtures.instanceWorkItemsUpdateNamespacesWorkItemsChildrenPayload()));

        assertThat(result).isEqualTo(WorkItemsCatalogFixtures.workItemBasic());
        HTTP.verifyRequested(
                PUT, "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/children/3000000000");
        HTTP.verifyBody(
                PUT,
                "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/children/3000000000",
                GitLabApiStubSupport.json(
                        WorkItemsCatalogFixtures.instanceWorkItemsUpdateNamespacesWorkItemsChildrenPayload()));
        HTTP.verifyHeader(
                PUT,
                "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/children/3000000000",
                "Content-Type",
                "application/json");
    }

    @Test
    void updateNamespacesWorkItemsChildren_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/children/3000000000",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabInstanceWorkItemsApi, Object> request = api -> api.updateNamespacesWorkItemsChildren(
                "group/sub/project",
                3_000_000_000L,
                3_000_000_000L,
                WorkItemsCatalogFixtures.instanceWorkItemsUpdateNamespacesWorkItemsChildrenPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                PUT, "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/children/3000000000");
    }

    @Test
    void updateNamespacesWorkItemsChildrenWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/children/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabWorkItemBasic.class, "work-item-basic.json")));

        final GitLabWorkItemBasic result =
                call(api -> api.updateNamespacesWorkItemsChildren("group/sub/project", 3_000_000_000L, 3_000_000_000L));

        assertThat(result).isEqualTo(WorkItemsCatalogFixtures.workItemBasic());
        HTTP.verifyRequested(
                PUT, "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/children/3000000000");
        HTTP.verifyAbsentBody(
                PUT, "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/children/3000000000");
    }

    @Test
    void updateNamespacesWorkItemsChildrenWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/children/3000000000",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabInstanceWorkItemsApi, Object> request =
                api -> api.updateNamespacesWorkItemsChildren("group/sub/project", 3_000_000_000L, 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                PUT, "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/children/3000000000");
    }

    @Test
    void deleteNamespacesWorkItemsChildren_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/children/3000000000",
                GitLabApiStubSupport.noContent());

        run(api -> api.deleteNamespacesWorkItemsChildren("group/sub/project", 3_000_000_000L, 3_000_000_000L));

        HTTP.verifyRequested(
                DELETE, "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/children/3000000000");
        HTTP.verifyAbsentBody(
                DELETE, "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/children/3000000000");
    }

    @Test
    void deleteNamespacesWorkItemsChildren_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/children/3000000000",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabInstanceWorkItemsApi> request =
                api -> api.deleteNamespacesWorkItemsChildren("group/sub/project", 3_000_000_000L, 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                DELETE, "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/children/3000000000");
    }

    @Test
    void getNamespacesWorkItem_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabWorkItemBasic.class, "work-item-basic.json")));

        final Optional<GitLabWorkItemBasic> result =
                call(api -> api.getNamespacesWorkItem("group/sub/project", 3_000_000_000L));

        assertThat(result).contains(WorkItemsCatalogFixtures.workItemBasic());
        HTTP.verifyRequested(GET, "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000");
        HTTP.verifyNoQueryParam(GET, "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000", "fields");
        HTTP.verifyNoQueryParam(GET, "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000", "features");
        HTTP.verifyAbsentBody(GET, "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000");
    }

    @Test
    void getNamespacesWorkItem_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000",
                GitLabApiStubSupport.notFound());

        final Optional<GitLabWorkItemBasic> result =
                call(api -> api.getNamespacesWorkItem("group/sub/project", 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000");
    }

    @Test
    void updateNamespacesWorkItem_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabWorkItemBasic.class, "work-item-basic.json")));

        final GitLabWorkItemBasic result = call(api -> api.updateNamespacesWorkItem(
                "group/sub/project",
                3_000_000_000L,
                WorkItemsCatalogFixtures.instanceWorkItemsUpdateNamespacesWorkItemPayload()));

        assertThat(result).isEqualTo(WorkItemsCatalogFixtures.workItemBasic());
        HTTP.verifyRequested(PATCH, "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000");
        HTTP.verifyBody(
                PATCH,
                "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000",
                GitLabApiStubSupport.json(WorkItemsCatalogFixtures.instanceWorkItemsUpdateNamespacesWorkItemPayload()));
        HTTP.verifyHeader(
                PATCH,
                "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000",
                "Content-Type",
                "application/json");
    }

    @Test
    void updateNamespacesWorkItem_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PATCH,
                "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabInstanceWorkItemsApi, Object> request = api -> api.updateNamespacesWorkItem(
                "group/sub/project",
                3_000_000_000L,
                WorkItemsCatalogFixtures.instanceWorkItemsUpdateNamespacesWorkItemPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000");
    }

    @Test
    void updateNamespacesWorkItemWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabWorkItemBasic.class, "work-item-basic.json")));

        final GitLabWorkItemBasic result =
                call(api -> api.updateNamespacesWorkItem("group/sub/project", 3_000_000_000L));

        assertThat(result).isEqualTo(WorkItemsCatalogFixtures.workItemBasic());
        HTTP.verifyRequested(PATCH, "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000");
        HTTP.verifyAbsentBody(PATCH, "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000");
    }

    @Test
    void updateNamespacesWorkItemWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PATCH,
                "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabInstanceWorkItemsApi, Object> request =
                api -> api.updateNamespacesWorkItem("group/sub/project", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000");
    }

    @Test
    void deleteNamespacesWorkItem_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000",
                GitLabApiStubSupport.noContent());

        run(api -> api.deleteNamespacesWorkItem("group/sub/project", 3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000");
    }

    @Test
    void deleteNamespacesWorkItem_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabInstanceWorkItemsApi> request =
                api -> api.deleteNamespacesWorkItem("group/sub/project", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000");
    }

    @Test
    void listNamespacesWorkItems_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items",
                GitLabApiStubSupport.okJson(
                                "[" + FileUtils.readString(GitLabWorkItemBasic.class, "work-item-basic.json") + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitLabWorkItemBasic.class, "work-item-basic.json") + "]"));

        final List<GitLabWorkItemBasic> items =
                call(api -> api.listNamespacesWorkItems("group/sub/project").all());

        assertThat(items)
                .containsExactly(WorkItemsCatalogFixtures.workItemBasic(), WorkItemsCatalogFixtures.workItemBasic());
        HTTP.verifyRequested(GET, "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items", 2);
    }

    @Test
    void createNamespacesWorkItem_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabWorkItemBasic.class, "work-item-basic.json")));

        final GitLabWorkItemBasic result = call(api -> api.createNamespacesWorkItem(
                "group/sub/project", WorkItemsCatalogFixtures.instanceWorkItemsCreateNamespacesWorkItemPayload()));

        assertThat(result).isEqualTo(WorkItemsCatalogFixtures.workItemBasic());
        HTTP.verifyRequested(POST, "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items");
        HTTP.verifyBody(
                POST,
                "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items",
                GitLabApiStubSupport.json(WorkItemsCatalogFixtures.instanceWorkItemsCreateNamespacesWorkItemPayload()));
        HTTP.verifyHeader(
                POST, "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items", "Content-Type", "application/json");
    }

    @Test
    void createNamespacesWorkItem_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabInstanceWorkItemsApi, Object> request = api -> api.createNamespacesWorkItem(
                "group/sub/project", WorkItemsCatalogFixtures.instanceWorkItemsCreateNamespacesWorkItemPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/namespaces/group%2Fsub%2Fproject/-/work_items");
    }
}
