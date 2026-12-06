package io.github.piotr_janczukowicz.gitlab.api.draftnotes;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static io.github.piotr_janczukowicz.http.HttpMethod.PUT;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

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
class GitLabProjectDraftNotesApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabProjectDraftNotesApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabProjectDraftNotesApi(GitLabCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitLabProjectDraftNotesApi> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            request.accept(new GitLabProjectDraftNotesApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void list_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/draft_notes",
                GitLabApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitLabDraftNote.class, "draft-note.json") + "]"));

        final List<GitLabDraftNote> result = call(api -> api.list("group/sub/project", 3_000_000_000L));

        assertThat(result).containsExactly(DraftNotesCatalogFixtures.draftNote());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/draft_notes");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/draft_notes");
    }

    @Test
    void create_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/draft_notes",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabDraftNote.class, "draft-note.json")));

        final GitLabDraftNote result = call(api -> api.create(
                "group/sub/project", 3_000_000_000L, DraftNotesCatalogFixtures.projectDraftNotesCreatePayload()));

        assertThat(result).isEqualTo(DraftNotesCatalogFixtures.draftNote());
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/draft_notes");
        HTTP.verifyBody(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/draft_notes",
                GitLabApiStubSupport.json(DraftNotesCatalogFixtures.projectDraftNotesCreatePayload()));
        HTTP.verifyHeader(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/draft_notes",
                "Content-Type",
                "application/json");
    }

    @Test
    void create_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/draft_notes",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectDraftNotesApi, Object> request = api -> api.create(
                "group/sub/project", 3_000_000_000L, DraftNotesCatalogFixtures.projectDraftNotesCreatePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/draft_notes");
    }

    @Test
    void get_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/draft_notes/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabDraftNote.class, "draft-note.json")));

        final Optional<GitLabDraftNote> result =
                call(api -> api.get("group/sub/project", 3_000_000_000L, 3_000_000_000L));

        assertThat(result).contains(DraftNotesCatalogFixtures.draftNote());
        HTTP.verifyRequested(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/draft_notes/3000000000");
        HTTP.verifyAbsentBody(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/draft_notes/3000000000");
    }

    @Test
    void get_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/draft_notes/3000000000",
                GitLabApiStubSupport.notFound());

        final Optional<GitLabDraftNote> result =
                call(api -> api.get("group/sub/project", 3_000_000_000L, 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/draft_notes/3000000000");
    }

    @Test
    void update_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/draft_notes/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabDraftNote.class, "draft-note.json")));

        final GitLabDraftNote result = call(api -> api.update(
                "group/sub/project",
                3_000_000_000L,
                3_000_000_000L,
                DraftNotesCatalogFixtures.projectDraftNotesUpdatePayload()));

        assertThat(result).isEqualTo(DraftNotesCatalogFixtures.draftNote());
        HTTP.verifyRequested(
                PUT, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/draft_notes/3000000000");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/draft_notes/3000000000",
                GitLabApiStubSupport.json(DraftNotesCatalogFixtures.projectDraftNotesUpdatePayload()));
        HTTP.verifyHeader(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/draft_notes/3000000000",
                "Content-Type",
                "application/json");
    }

    @Test
    void update_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/draft_notes/3000000000",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectDraftNotesApi, Object> request = api -> api.update(
                "group/sub/project",
                3_000_000_000L,
                3_000_000_000L,
                DraftNotesCatalogFixtures.projectDraftNotesUpdatePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                PUT, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/draft_notes/3000000000");
    }

    @Test
    void updateWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/draft_notes/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabDraftNote.class, "draft-note.json")));

        final GitLabDraftNote result = call(api -> api.update("group/sub/project", 3_000_000_000L, 3_000_000_000L));

        assertThat(result).isEqualTo(DraftNotesCatalogFixtures.draftNote());
        HTTP.verifyRequested(
                PUT, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/draft_notes/3000000000");
        HTTP.verifyAbsentBody(
                PUT, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/draft_notes/3000000000");
    }

    @Test
    void updateWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/draft_notes/3000000000",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectDraftNotesApi, Object> request =
                api -> api.update("group/sub/project", 3_000_000_000L, 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                PUT, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/draft_notes/3000000000");
    }

    @Test
    void delete_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/draft_notes/3000000000",
                GitLabApiStubSupport.noContent());

        run(api -> api.delete("group/sub/project", 3_000_000_000L, 3_000_000_000L));

        HTTP.verifyRequested(
                DELETE, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/draft_notes/3000000000");
        HTTP.verifyAbsentBody(
                DELETE, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/draft_notes/3000000000");
    }

    @Test
    void delete_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/draft_notes/3000000000",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectDraftNotesApi> request =
                api -> api.delete("group/sub/project", 3_000_000_000L, 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                DELETE, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/draft_notes/3000000000");
    }

    @Test
    void publish_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/draft_notes/3000000000/publish",
                GitLabApiStubSupport.noContent());

        run(api -> api.publish("group/sub/project", 3_000_000_000L, 3_000_000_000L));

        HTTP.verifyRequested(
                PUT, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/draft_notes/3000000000/publish");
        HTTP.verifyAbsentBody(
                PUT, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/draft_notes/3000000000/publish");
    }

    @Test
    void publish_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/draft_notes/3000000000/publish",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectDraftNotesApi> request =
                api -> api.publish("group/sub/project", 3_000_000_000L, 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                PUT, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/draft_notes/3000000000/publish");
    }

    @Test
    void bulkPublish_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/draft_notes/bulk_publish",
                GitLabApiStubSupport.noContent());

        run(api -> api.bulkPublish(
                "group/sub/project", 3_000_000_000L, DraftNotesCatalogFixtures.projectDraftNotesBulkPublishPayload()));

        HTTP.verifyRequested(
                POST, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/draft_notes/bulk_publish");
        HTTP.verifyBody(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/draft_notes/bulk_publish",
                GitLabApiStubSupport.json(DraftNotesCatalogFixtures.projectDraftNotesBulkPublishPayload()));
        HTTP.verifyHeader(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/draft_notes/bulk_publish",
                "Content-Type",
                "application/json");
    }

    @Test
    void bulkPublish_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/draft_notes/bulk_publish",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectDraftNotesApi> request = api -> api.bulkPublish(
                "group/sub/project", 3_000_000_000L, DraftNotesCatalogFixtures.projectDraftNotesBulkPublishPayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                POST, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/draft_notes/bulk_publish");
    }

    @Test
    void bulkPublishWithoutBody_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/draft_notes/bulk_publish",
                GitLabApiStubSupport.noContent());

        run(api -> api.bulkPublish("group/sub/project", 3_000_000_000L));

        HTTP.verifyRequested(
                POST, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/draft_notes/bulk_publish");
        HTTP.verifyAbsentBody(
                POST, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/draft_notes/bulk_publish");
    }

    @Test
    void bulkPublishWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/draft_notes/bulk_publish",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectDraftNotesApi> request =
                api -> api.bulkPublish("group/sub/project", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                POST, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/draft_notes/bulk_publish");
    }
}
