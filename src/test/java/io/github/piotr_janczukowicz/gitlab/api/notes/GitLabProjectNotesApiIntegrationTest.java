package io.github.piotr_janczukowicz.gitlab.api.notes;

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
import io.github.piotr_janczukowicz.testsupport.IoConsumer;
import io.github.piotr_janczukowicz.testsupport.IoFunction;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.io.IOException;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitLabProjectNotesApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabProjectNotesApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabProjectNotesApi(GitLabCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitLabProjectNotesApi> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            request.accept(new GitLabProjectNotesApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void listIssuesNotes_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/notes",
                GitLabApiStubSupport.okJson("[" + FileUtils.readString(GitLabNote.class, "note.json") + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/notes?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson("[" + FileUtils.readString(GitLabNote.class, "note.json") + "]"));

        final List<GitLabNote> items = call(
                api -> api.listIssuesNotes("group/sub/project", 3_000_000_000L).all());

        assertThat(items).containsExactly(CommonCatalogFixtures.note(), CommonCatalogFixtures.note());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/notes", 2);
    }

    @Test
    void createIssuesNotes_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/notes",
                GitLabApiStubSupport.okJson(FileUtils.readString(
                        GitLabIssueNoteWithCommandSummary.class, "issue-note-with-command-summary.json")));

        final GitLabIssueNoteWithCommandSummary result = call(api -> api.createIssuesNotes(
                "group/sub/project", 3_000_000_000L, NotesCatalogFixtures.projectNotesCreateIssuesNotesPayload()));

        assertThat(result).isEqualTo(NotesCatalogFixtures.issueNoteWithCommandSummary());
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/notes");
        HTTP.verifyBody(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/notes",
                GitLabApiStubSupport.json(NotesCatalogFixtures.projectNotesCreateIssuesNotesPayload()));
        HTTP.verifyHeader(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/notes",
                "Content-Type",
                "application/json");
    }

    @Test
    void createIssuesNotes_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/notes",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectNotesApi, Object> request = api -> api.createIssuesNotes(
                "group/sub/project", 3_000_000_000L, NotesCatalogFixtures.projectNotesCreateIssuesNotesPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/notes");
    }

    @Test
    void getIssuesNotes_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/notes/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabNote.class, "note.json")));

        final Optional<GitLabNote> result =
                call(api -> api.getIssuesNotes("group/sub/project", 3_000_000_000L, 3_000_000_000L));

        assertThat(result).contains(CommonCatalogFixtures.note());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/notes/3000000000");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/notes/3000000000");
    }

    @Test
    void getIssuesNotes_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/notes/3000000000",
                GitLabApiStubSupport.notFound());

        final Optional<GitLabNote> result =
                call(api -> api.getIssuesNotes("group/sub/project", 3_000_000_000L, 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/notes/3000000000");
    }

    @Test
    void updateIssuesNotes_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/notes/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabNote.class, "note.json")));

        final GitLabNote result = call(api -> api.updateIssuesNotes(
                "group/sub/project",
                3_000_000_000L,
                3_000_000_000L,
                NotesCatalogFixtures.projectNotesUpdateIssuesNotesPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.note());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/notes/3000000000");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/notes/3000000000",
                GitLabApiStubSupport.json(NotesCatalogFixtures.projectNotesUpdateIssuesNotesPayload()));
        HTTP.verifyHeader(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/notes/3000000000",
                "Content-Type",
                "application/json");
    }

    @Test
    void updateIssuesNotes_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/notes/3000000000",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectNotesApi, Object> request = api -> api.updateIssuesNotes(
                "group/sub/project",
                3_000_000_000L,
                3_000_000_000L,
                NotesCatalogFixtures.projectNotesUpdateIssuesNotesPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/notes/3000000000");
    }

    @Test
    void updateIssuesNotesWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/notes/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabNote.class, "note.json")));

        final GitLabNote result =
                call(api -> api.updateIssuesNotes("group/sub/project", 3_000_000_000L, 3_000_000_000L));

        assertThat(result).isEqualTo(CommonCatalogFixtures.note());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/notes/3000000000");
        HTTP.verifyAbsentBody(PUT, "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/notes/3000000000");
    }

    @Test
    void updateIssuesNotesWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/notes/3000000000",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectNotesApi, Object> request =
                api -> api.updateIssuesNotes("group/sub/project", 3_000_000_000L, 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/notes/3000000000");
    }

    @Test
    void deleteIssuesNotes_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/notes/3000000000",
                GitLabApiStubSupport.noContent());

        run(api -> api.deleteIssuesNotes("group/sub/project", 3_000_000_000L, 3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/notes/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/notes/3000000000");
    }

    @Test
    void deleteIssuesNotes_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/notes/3000000000",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectNotesApi> request =
                api -> api.deleteIssuesNotes("group/sub/project", 3_000_000_000L, 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/notes/3000000000");
    }

    @Test
    void listRequestsNotes_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/notes",
                GitLabApiStubSupport.okJson("[" + FileUtils.readString(GitLabNote.class, "note.json") + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/notes?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson("[" + FileUtils.readString(GitLabNote.class, "note.json") + "]"));

        final List<GitLabNote> items = call(api ->
                api.listRequestsNotes("group/sub/project", 3_000_000_000L).all());

        assertThat(items).containsExactly(CommonCatalogFixtures.note(), CommonCatalogFixtures.note());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/notes", 2);
    }

    @Test
    void createRequestsNotes_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/notes",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabNote.class, "note.json")));

        final GitLabNote result = call(api -> api.createRequestsNotes(
                "group/sub/project", 3_000_000_000L, NotesCatalogFixtures.projectNotesCreateRequestsNotesPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.note());
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/notes");
        HTTP.verifyBody(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/notes",
                GitLabApiStubSupport.json(NotesCatalogFixtures.projectNotesCreateRequestsNotesPayload()));
        HTTP.verifyHeader(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/notes",
                "Content-Type",
                "application/json");
    }

    @Test
    void createRequestsNotes_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/notes",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectNotesApi, Object> request = api -> api.createRequestsNotes(
                "group/sub/project", 3_000_000_000L, NotesCatalogFixtures.projectNotesCreateRequestsNotesPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/notes");
    }

    @Test
    void getRequestsNotes_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/notes/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabNote.class, "note.json")));

        final Optional<GitLabNote> result =
                call(api -> api.getRequestsNotes("group/sub/project", 3_000_000_000L, 3_000_000_000L));

        assertThat(result).contains(CommonCatalogFixtures.note());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/notes/3000000000");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/notes/3000000000");
    }

    @Test
    void getRequestsNotes_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/notes/3000000000",
                GitLabApiStubSupport.notFound());

        final Optional<GitLabNote> result =
                call(api -> api.getRequestsNotes("group/sub/project", 3_000_000_000L, 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/notes/3000000000");
    }

    @Test
    void updateRequestsNotes_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/notes/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabNote.class, "note.json")));

        final GitLabNote result = call(api -> api.updateRequestsNotes(
                "group/sub/project",
                3_000_000_000L,
                3_000_000_000L,
                NotesCatalogFixtures.projectNotesUpdateRequestsNotesPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.note());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/notes/3000000000");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/notes/3000000000",
                GitLabApiStubSupport.json(NotesCatalogFixtures.projectNotesUpdateRequestsNotesPayload()));
        HTTP.verifyHeader(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/notes/3000000000",
                "Content-Type",
                "application/json");
    }

    @Test
    void updateRequestsNotes_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/notes/3000000000",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectNotesApi, Object> request = api -> api.updateRequestsNotes(
                "group/sub/project",
                3_000_000_000L,
                3_000_000_000L,
                NotesCatalogFixtures.projectNotesUpdateRequestsNotesPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/notes/3000000000");
    }

    @Test
    void updateRequestsNotesWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/notes/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabNote.class, "note.json")));

        final GitLabNote result =
                call(api -> api.updateRequestsNotes("group/sub/project", 3_000_000_000L, 3_000_000_000L));

        assertThat(result).isEqualTo(CommonCatalogFixtures.note());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/notes/3000000000");
        HTTP.verifyAbsentBody(PUT, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/notes/3000000000");
    }

    @Test
    void updateRequestsNotesWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/notes/3000000000",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectNotesApi, Object> request =
                api -> api.updateRequestsNotes("group/sub/project", 3_000_000_000L, 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/notes/3000000000");
    }

    @Test
    void deleteRequestsNotes_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/notes/3000000000",
                GitLabApiStubSupport.noContent());

        run(api -> api.deleteRequestsNotes("group/sub/project", 3_000_000_000L, 3_000_000_000L));

        HTTP.verifyRequested(
                DELETE, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/notes/3000000000");
        HTTP.verifyAbsentBody(
                DELETE, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/notes/3000000000");
    }

    @Test
    void deleteRequestsNotes_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/notes/3000000000",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectNotesApi> request =
                api -> api.deleteRequestsNotes("group/sub/project", 3_000_000_000L, 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                DELETE, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/notes/3000000000");
    }

    @Test
    void listSnippetsNotes_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000/notes",
                GitLabApiStubSupport.okJson("[" + FileUtils.readString(GitLabNote.class, "note.json") + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000/notes?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson("[" + FileUtils.readString(GitLabNote.class, "note.json") + "]"));

        final List<GitLabNote> items = call(api ->
                api.listSnippetsNotes("group/sub/project", 3_000_000_000L).all());

        assertThat(items).containsExactly(CommonCatalogFixtures.note(), CommonCatalogFixtures.note());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000/notes", 2);
    }

    @Test
    void createSnippetsNotes_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000/notes",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabNote.class, "note.json")));

        final GitLabNote result = call(api -> api.createSnippetsNotes(
                "group/sub/project", 3_000_000_000L, NotesCatalogFixtures.projectNotesCreateSnippetsNotesPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.note());
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000/notes");
        HTTP.verifyBody(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000/notes",
                GitLabApiStubSupport.json(NotesCatalogFixtures.projectNotesCreateSnippetsNotesPayload()));
        HTTP.verifyHeader(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000/notes",
                "Content-Type",
                "application/json");
    }

    @Test
    void createSnippetsNotes_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000/notes",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectNotesApi, Object> request = api -> api.createSnippetsNotes(
                "group/sub/project", 3_000_000_000L, NotesCatalogFixtures.projectNotesCreateSnippetsNotesPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000/notes");
    }

    @Test
    void getSnippetsNotes_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000/notes/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabNote.class, "note.json")));

        final Optional<GitLabNote> result =
                call(api -> api.getSnippetsNotes("group/sub/project", 3_000_000_000L, 3_000_000_000L));

        assertThat(result).contains(CommonCatalogFixtures.note());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000/notes/3000000000");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000/notes/3000000000");
    }

    @Test
    void getSnippetsNotes_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000/notes/3000000000",
                GitLabApiStubSupport.notFound());

        final Optional<GitLabNote> result =
                call(api -> api.getSnippetsNotes("group/sub/project", 3_000_000_000L, 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000/notes/3000000000");
    }

    @Test
    void updateSnippetsNotes_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000/notes/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabNote.class, "note.json")));

        final GitLabNote result = call(api -> api.updateSnippetsNotes(
                "group/sub/project",
                3_000_000_000L,
                3_000_000_000L,
                NotesCatalogFixtures.projectNotesUpdateSnippetsNotesPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.note());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000/notes/3000000000");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000/notes/3000000000",
                GitLabApiStubSupport.json(NotesCatalogFixtures.projectNotesUpdateSnippetsNotesPayload()));
        HTTP.verifyHeader(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000/notes/3000000000",
                "Content-Type",
                "application/json");
    }

    @Test
    void updateSnippetsNotes_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000/notes/3000000000",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectNotesApi, Object> request = api -> api.updateSnippetsNotes(
                "group/sub/project",
                3_000_000_000L,
                3_000_000_000L,
                NotesCatalogFixtures.projectNotesUpdateSnippetsNotesPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000/notes/3000000000");
    }

    @Test
    void updateSnippetsNotesWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000/notes/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabNote.class, "note.json")));

        final GitLabNote result =
                call(api -> api.updateSnippetsNotes("group/sub/project", 3_000_000_000L, 3_000_000_000L));

        assertThat(result).isEqualTo(CommonCatalogFixtures.note());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000/notes/3000000000");
        HTTP.verifyAbsentBody(PUT, "/api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000/notes/3000000000");
    }

    @Test
    void updateSnippetsNotesWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000/notes/3000000000",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectNotesApi, Object> request =
                api -> api.updateSnippetsNotes("group/sub/project", 3_000_000_000L, 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000/notes/3000000000");
    }

    @Test
    void deleteSnippetsNotes_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000/notes/3000000000",
                GitLabApiStubSupport.noContent());

        run(api -> api.deleteSnippetsNotes("group/sub/project", 3_000_000_000L, 3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000/notes/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000/notes/3000000000");
    }

    @Test
    void deleteSnippetsNotes_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000/notes/3000000000",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectNotesApi> request =
                api -> api.deleteSnippetsNotes("group/sub/project", 3_000_000_000L, 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000/notes/3000000000");
    }

    @Test
    void listWikiPagesNotes_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/wiki_pages/3000000000/notes",
                GitLabApiStubSupport.okJson("[" + FileUtils.readString(GitLabNote.class, "note.json") + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/api/v4/projects/group%2Fsub%2Fproject/wiki_pages/3000000000/notes?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson("[" + FileUtils.readString(GitLabNote.class, "note.json") + "]"));

        final List<GitLabNote> items = call(api ->
                api.listWikiPagesNotes("group/sub/project", 3_000_000_000L).all());

        assertThat(items).containsExactly(CommonCatalogFixtures.note(), CommonCatalogFixtures.note());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/wiki_pages/3000000000/notes", 2);
    }

    @Test
    void createWikiPagesNote_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/wiki_pages/3000000000/notes",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabNote.class, "note.json")));

        final GitLabNote result = call(api -> api.createWikiPagesNote(
                "group/sub/project", 3_000_000_000L, NotesCatalogFixtures.projectNotesCreateWikiPagesNotePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.note());
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/wiki_pages/3000000000/notes");
        HTTP.verifyBody(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/wiki_pages/3000000000/notes",
                GitLabApiStubSupport.json(NotesCatalogFixtures.projectNotesCreateWikiPagesNotePayload()));
        HTTP.verifyHeader(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/wiki_pages/3000000000/notes",
                "Content-Type",
                "application/json");
    }

    @Test
    void createWikiPagesNote_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/wiki_pages/3000000000/notes",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectNotesApi, Object> request = api -> api.createWikiPagesNote(
                "group/sub/project", 3_000_000_000L, NotesCatalogFixtures.projectNotesCreateWikiPagesNotePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/wiki_pages/3000000000/notes");
    }

    @Test
    void getWikiPagesNote_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/wiki_pages/3000000000/notes/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabNote.class, "note.json")));

        final Optional<GitLabNote> result =
                call(api -> api.getWikiPagesNote("group/sub/project", 3_000_000_000L, 3_000_000_000L));

        assertThat(result).contains(CommonCatalogFixtures.note());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/wiki_pages/3000000000/notes/3000000000");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/wiki_pages/3000000000/notes/3000000000");
    }

    @Test
    void getWikiPagesNote_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/wiki_pages/3000000000/notes/3000000000",
                GitLabApiStubSupport.notFound());

        final Optional<GitLabNote> result =
                call(api -> api.getWikiPagesNote("group/sub/project", 3_000_000_000L, 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/wiki_pages/3000000000/notes/3000000000");
    }

    @Test
    void updateWikiPagesNote_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/wiki_pages/3000000000/notes/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabNote.class, "note.json")));

        final GitLabNote result = call(api -> api.updateWikiPagesNote(
                "group/sub/project",
                3_000_000_000L,
                3_000_000_000L,
                NotesCatalogFixtures.projectNotesUpdateWikiPagesNotePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.note());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/wiki_pages/3000000000/notes/3000000000");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/wiki_pages/3000000000/notes/3000000000",
                GitLabApiStubSupport.json(NotesCatalogFixtures.projectNotesUpdateWikiPagesNotePayload()));
        HTTP.verifyHeader(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/wiki_pages/3000000000/notes/3000000000",
                "Content-Type",
                "application/json");
    }

    @Test
    void updateWikiPagesNote_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/wiki_pages/3000000000/notes/3000000000",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectNotesApi, Object> request = api -> api.updateWikiPagesNote(
                "group/sub/project",
                3_000_000_000L,
                3_000_000_000L,
                NotesCatalogFixtures.projectNotesUpdateWikiPagesNotePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/wiki_pages/3000000000/notes/3000000000");
    }

    @Test
    void updateWikiPagesNoteWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/wiki_pages/3000000000/notes/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabNote.class, "note.json")));

        final GitLabNote result =
                call(api -> api.updateWikiPagesNote("group/sub/project", 3_000_000_000L, 3_000_000_000L));

        assertThat(result).isEqualTo(CommonCatalogFixtures.note());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/wiki_pages/3000000000/notes/3000000000");
        HTTP.verifyAbsentBody(PUT, "/api/v4/projects/group%2Fsub%2Fproject/wiki_pages/3000000000/notes/3000000000");
    }

    @Test
    void updateWikiPagesNoteWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/wiki_pages/3000000000/notes/3000000000",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectNotesApi, Object> request =
                api -> api.updateWikiPagesNote("group/sub/project", 3_000_000_000L, 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/wiki_pages/3000000000/notes/3000000000");
    }

    @Test
    void deleteWikiPagesNote_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/wiki_pages/3000000000/notes/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabNote.class, "note.json")));

        final Optional<GitLabNote> result =
                call(api -> api.deleteWikiPagesNote("group/sub/project", 3_000_000_000L, 3_000_000_000L));

        assertThat(result).contains(CommonCatalogFixtures.note());
        HTTP.verifyRequested(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/wiki_pages/3000000000/notes/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/wiki_pages/3000000000/notes/3000000000");
    }

    @Test
    void deleteWikiPagesNote_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/wiki_pages/3000000000/notes/3000000000",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectNotesApi, Object> request =
                api -> api.deleteWikiPagesNote("group/sub/project", 3_000_000_000L, 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/wiki_pages/3000000000/notes/3000000000");
    }

    @Test
    void deleteWikiPagesNote_shouldReturnEmpty_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/wiki_pages/3000000000/notes/3000000000",
                GitLabApiStubSupport.noContent());

        final Optional<GitLabNote> result =
                call(api -> api.deleteWikiPagesNote("group/sub/project", 3_000_000_000L, 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/wiki_pages/3000000000/notes/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/wiki_pages/3000000000/notes/3000000000");
    }

    @Test
    void listIssuesDiscussionsNotes_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/discussions/discussion_id/notes",
                GitLabApiStubSupport.okJson("[" + FileUtils.readString(GitLabNote.class, "note.json") + "]"));

        final List<GitLabNote> result =
                call(api -> api.listIssuesDiscussionsNotes("group/sub/project", 3_000_000_000L, "discussion_id"));

        assertThat(result).containsExactly(CommonCatalogFixtures.note());
        HTTP.verifyRequested(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/discussions/discussion_id/notes");
        HTTP.verifyAbsentBody(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/discussions/discussion_id/notes");
    }

    @Test
    void createIssuesDiscussionsNotes_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/discussions/discussion_id/notes",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabNote.class, "note.json")));

        final GitLabNote result = call(api -> api.createIssuesDiscussionsNotes(
                "group/sub/project",
                3_000_000_000L,
                "discussion_id",
                NotesCatalogFixtures.projectNotesCreateIssuesDiscussionsNotesPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.note());
        HTTP.verifyRequested(
                POST, "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/discussions/discussion_id/notes");
        HTTP.verifyBody(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/discussions/discussion_id/notes",
                GitLabApiStubSupport.json(NotesCatalogFixtures.projectNotesCreateIssuesDiscussionsNotesPayload()));
        HTTP.verifyHeader(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/discussions/discussion_id/notes",
                "Content-Type",
                "application/json");
    }

    @Test
    void createIssuesDiscussionsNotes_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/discussions/discussion_id/notes",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectNotesApi, Object> request = api -> api.createIssuesDiscussionsNotes(
                "group/sub/project",
                3_000_000_000L,
                "discussion_id",
                NotesCatalogFixtures.projectNotesCreateIssuesDiscussionsNotesPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                POST, "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/discussions/discussion_id/notes");
    }

    @Test
    void getIssuesDiscussionsNotes_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/discussions/discussion_id/notes/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabNote.class, "note.json")));

        final Optional<GitLabNote> result = call(api ->
                api.getIssuesDiscussionsNotes("group/sub/project", 3_000_000_000L, "discussion_id", 3_000_000_000L));

        assertThat(result).contains(CommonCatalogFixtures.note());
        HTTP.verifyRequested(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/discussions/discussion_id/notes/3000000000");
        HTTP.verifyAbsentBody(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/discussions/discussion_id/notes/3000000000");
    }

    @Test
    void getIssuesDiscussionsNotes_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/discussions/discussion_id/notes/3000000000",
                GitLabApiStubSupport.notFound());

        final Optional<GitLabNote> result = call(api ->
                api.getIssuesDiscussionsNotes("group/sub/project", 3_000_000_000L, "discussion_id", 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/discussions/discussion_id/notes/3000000000");
    }

    @Test
    void updateIssuesDiscussionsNotes_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/discussions/discussion_id/notes/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabNote.class, "note.json")));

        final GitLabNote result = call(api -> api.updateIssuesDiscussionsNotes(
                "group/sub/project",
                3_000_000_000L,
                "discussion_id",
                3_000_000_000L,
                NotesCatalogFixtures.projectNotesUpdateIssuesDiscussionsNotesPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.note());
        HTTP.verifyRequested(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/discussions/discussion_id/notes/3000000000");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/discussions/discussion_id/notes/3000000000",
                GitLabApiStubSupport.json(NotesCatalogFixtures.projectNotesUpdateIssuesDiscussionsNotesPayload()));
        HTTP.verifyHeader(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/discussions/discussion_id/notes/3000000000",
                "Content-Type",
                "application/json");
    }

    @Test
    void updateIssuesDiscussionsNotes_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/discussions/discussion_id/notes/3000000000",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectNotesApi, Object> request = api -> api.updateIssuesDiscussionsNotes(
                "group/sub/project",
                3_000_000_000L,
                "discussion_id",
                3_000_000_000L,
                NotesCatalogFixtures.projectNotesUpdateIssuesDiscussionsNotesPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/discussions/discussion_id/notes/3000000000");
    }

    @Test
    void updateIssuesDiscussionsNotesWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/discussions/discussion_id/notes/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabNote.class, "note.json")));

        final GitLabNote result = call(api ->
                api.updateIssuesDiscussionsNotes("group/sub/project", 3_000_000_000L, "discussion_id", 3_000_000_000L));

        assertThat(result).isEqualTo(CommonCatalogFixtures.note());
        HTTP.verifyRequested(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/discussions/discussion_id/notes/3000000000");
        HTTP.verifyAbsentBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/discussions/discussion_id/notes/3000000000");
    }

    @Test
    void updateIssuesDiscussionsNotesWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/discussions/discussion_id/notes/3000000000",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectNotesApi, Object> request = api ->
                api.updateIssuesDiscussionsNotes("group/sub/project", 3_000_000_000L, "discussion_id", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/discussions/discussion_id/notes/3000000000");
    }

    @Test
    void deleteIssuesDiscussionsNotes_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/discussions/discussion_id/notes/3000000000",
                GitLabApiStubSupport.noContent());

        run(api ->
                api.deleteIssuesDiscussionsNotes("group/sub/project", 3_000_000_000L, "discussion_id", 3_000_000_000L));

        HTTP.verifyRequested(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/discussions/discussion_id/notes/3000000000");
        HTTP.verifyAbsentBody(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/discussions/discussion_id/notes/3000000000");
    }

    @Test
    void deleteIssuesDiscussionsNotes_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/discussions/discussion_id/notes/3000000000",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectNotesApi> request = api ->
                api.deleteIssuesDiscussionsNotes("group/sub/project", 3_000_000_000L, "discussion_id", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/discussions/discussion_id/notes/3000000000");
    }

    @Test
    void listSnippetsDiscussionsNotes_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000/discussions/discussion_id/notes",
                GitLabApiStubSupport.okJson("[" + FileUtils.readString(GitLabNote.class, "note.json") + "]"));

        final List<GitLabNote> result =
                call(api -> api.listSnippetsDiscussionsNotes("group/sub/project", 3_000_000_000L, "discussion_id"));

        assertThat(result).containsExactly(CommonCatalogFixtures.note());
        HTTP.verifyRequested(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000/discussions/discussion_id/notes");
        HTTP.verifyAbsentBody(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000/discussions/discussion_id/notes");
    }

    @Test
    void createSnippetsDiscussionsNotes_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000/discussions/discussion_id/notes",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabNote.class, "note.json")));

        final GitLabNote result = call(api -> api.createSnippetsDiscussionsNotes(
                "group/sub/project",
                3_000_000_000L,
                "discussion_id",
                NotesCatalogFixtures.projectNotesCreateSnippetsDiscussionsNotesPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.note());
        HTTP.verifyRequested(
                POST, "/api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000/discussions/discussion_id/notes");
        HTTP.verifyBody(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000/discussions/discussion_id/notes",
                GitLabApiStubSupport.json(NotesCatalogFixtures.projectNotesCreateSnippetsDiscussionsNotesPayload()));
        HTTP.verifyHeader(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000/discussions/discussion_id/notes",
                "Content-Type",
                "application/json");
    }

    @Test
    void createSnippetsDiscussionsNotes_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000/discussions/discussion_id/notes",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectNotesApi, Object> request = api -> api.createSnippetsDiscussionsNotes(
                "group/sub/project",
                3_000_000_000L,
                "discussion_id",
                NotesCatalogFixtures.projectNotesCreateSnippetsDiscussionsNotesPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                POST, "/api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000/discussions/discussion_id/notes");
    }

    @Test
    void getSnippetsDiscussionsNotes_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000/discussions/discussion_id/notes/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabNote.class, "note.json")));

        final Optional<GitLabNote> result = call(api ->
                api.getSnippetsDiscussionsNotes("group/sub/project", 3_000_000_000L, "discussion_id", 3_000_000_000L));

        assertThat(result).contains(CommonCatalogFixtures.note());
        HTTP.verifyRequested(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000/discussions/discussion_id/notes/3000000000");
        HTTP.verifyAbsentBody(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000/discussions/discussion_id/notes/3000000000");
    }

    @Test
    void getSnippetsDiscussionsNotes_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000/discussions/discussion_id/notes/3000000000",
                GitLabApiStubSupport.notFound());

        final Optional<GitLabNote> result = call(api ->
                api.getSnippetsDiscussionsNotes("group/sub/project", 3_000_000_000L, "discussion_id", 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000/discussions/discussion_id/notes/3000000000");
    }

    @Test
    void updateSnippetsDiscussionsNotes_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000/discussions/discussion_id/notes/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabNote.class, "note.json")));

        final GitLabNote result = call(api -> api.updateSnippetsDiscussionsNotes(
                "group/sub/project",
                3_000_000_000L,
                "discussion_id",
                3_000_000_000L,
                NotesCatalogFixtures.projectNotesUpdateSnippetsDiscussionsNotesPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.note());
        HTTP.verifyRequested(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000/discussions/discussion_id/notes/3000000000");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000/discussions/discussion_id/notes/3000000000",
                GitLabApiStubSupport.json(NotesCatalogFixtures.projectNotesUpdateSnippetsDiscussionsNotesPayload()));
        HTTP.verifyHeader(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000/discussions/discussion_id/notes/3000000000",
                "Content-Type",
                "application/json");
    }

    @Test
    void updateSnippetsDiscussionsNotes_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000/discussions/discussion_id/notes/3000000000",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectNotesApi, Object> request = api -> api.updateSnippetsDiscussionsNotes(
                "group/sub/project",
                3_000_000_000L,
                "discussion_id",
                3_000_000_000L,
                NotesCatalogFixtures.projectNotesUpdateSnippetsDiscussionsNotesPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000/discussions/discussion_id/notes/3000000000");
    }

    @Test
    void updateSnippetsDiscussionsNotesWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000/discussions/discussion_id/notes/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabNote.class, "note.json")));

        final GitLabNote result = call(api -> api.updateSnippetsDiscussionsNotes(
                "group/sub/project", 3_000_000_000L, "discussion_id", 3_000_000_000L));

        assertThat(result).isEqualTo(CommonCatalogFixtures.note());
        HTTP.verifyRequested(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000/discussions/discussion_id/notes/3000000000");
        HTTP.verifyAbsentBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000/discussions/discussion_id/notes/3000000000");
    }

    @Test
    void updateSnippetsDiscussionsNotesWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000/discussions/discussion_id/notes/3000000000",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectNotesApi, Object> request = api -> api.updateSnippetsDiscussionsNotes(
                "group/sub/project", 3_000_000_000L, "discussion_id", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000/discussions/discussion_id/notes/3000000000");
    }

    @Test
    void deleteSnippetsDiscussionsNotes_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000/discussions/discussion_id/notes/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabNote.class, "note.json")));

        final Optional<GitLabNote> result = call(api -> api.deleteSnippetsDiscussionsNotes(
                "group/sub/project", 3_000_000_000L, "discussion_id", 3_000_000_000L));

        assertThat(result).contains(CommonCatalogFixtures.note());
        HTTP.verifyRequested(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000/discussions/discussion_id/notes/3000000000");
        HTTP.verifyAbsentBody(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000/discussions/discussion_id/notes/3000000000");
    }

    @Test
    void deleteSnippetsDiscussionsNotes_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000/discussions/discussion_id/notes/3000000000",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectNotesApi, Object> request = api -> api.deleteSnippetsDiscussionsNotes(
                "group/sub/project", 3_000_000_000L, "discussion_id", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000/discussions/discussion_id/notes/3000000000");
    }

    @Test
    void deleteSnippetsDiscussionsNotes_shouldReturnEmpty_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000/discussions/discussion_id/notes/3000000000",
                GitLabApiStubSupport.noContent());

        final Optional<GitLabNote> result = call(api -> api.deleteSnippetsDiscussionsNotes(
                "group/sub/project", 3_000_000_000L, "discussion_id", 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000/discussions/discussion_id/notes/3000000000");
        HTTP.verifyAbsentBody(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000/discussions/discussion_id/notes/3000000000");
    }

    @Test
    void listRequestsDiscussionsNotes_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/discussions/discussion_id/notes",
                GitLabApiStubSupport.okJson("[" + FileUtils.readString(GitLabNote.class, "note.json") + "]"));

        final List<GitLabNote> result =
                call(api -> api.listRequestsDiscussionsNotes("group/sub/project", 3_000_000_000L, "discussion_id"));

        assertThat(result).containsExactly(CommonCatalogFixtures.note());
        HTTP.verifyRequested(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/discussions/discussion_id/notes");
        HTTP.verifyAbsentBody(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/discussions/discussion_id/notes");
    }

    @Test
    void createRequestsDiscussionsNotes_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/discussions/discussion_id/notes",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabNote.class, "note.json")));

        final GitLabNote result = call(api -> api.createRequestsDiscussionsNotes(
                "group/sub/project",
                3_000_000_000L,
                "discussion_id",
                NotesCatalogFixtures.projectNotesCreateRequestsDiscussionsNotesPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.note());
        HTTP.verifyRequested(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/discussions/discussion_id/notes");
        HTTP.verifyBody(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/discussions/discussion_id/notes",
                GitLabApiStubSupport.json(NotesCatalogFixtures.projectNotesCreateRequestsDiscussionsNotesPayload()));
        HTTP.verifyHeader(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/discussions/discussion_id/notes",
                "Content-Type",
                "application/json");
    }

    @Test
    void createRequestsDiscussionsNotes_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/discussions/discussion_id/notes",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectNotesApi, Object> request = api -> api.createRequestsDiscussionsNotes(
                "group/sub/project",
                3_000_000_000L,
                "discussion_id",
                NotesCatalogFixtures.projectNotesCreateRequestsDiscussionsNotesPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/discussions/discussion_id/notes");
    }

    @Test
    void getRequestsDiscussionsNotes_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/discussions/discussion_id/notes/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabNote.class, "note.json")));

        final Optional<GitLabNote> result = call(api ->
                api.getRequestsDiscussionsNotes("group/sub/project", 3_000_000_000L, "discussion_id", 3_000_000_000L));

        assertThat(result).contains(CommonCatalogFixtures.note());
        HTTP.verifyRequested(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/discussions/discussion_id/notes/3000000000");
        HTTP.verifyAbsentBody(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/discussions/discussion_id/notes/3000000000");
    }

    @Test
    void getRequestsDiscussionsNotes_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/discussions/discussion_id/notes/3000000000",
                GitLabApiStubSupport.notFound());

        final Optional<GitLabNote> result = call(api ->
                api.getRequestsDiscussionsNotes("group/sub/project", 3_000_000_000L, "discussion_id", 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/discussions/discussion_id/notes/3000000000");
    }

    @Test
    void updateRequestsDiscussionsNotes_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/discussions/discussion_id/notes/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabNote.class, "note.json")));

        final GitLabNote result = call(api -> api.updateRequestsDiscussionsNotes(
                "group/sub/project",
                3_000_000_000L,
                "discussion_id",
                3_000_000_000L,
                NotesCatalogFixtures.projectNotesUpdateRequestsDiscussionsNotesPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.note());
        HTTP.verifyRequested(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/discussions/discussion_id/notes/3000000000");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/discussions/discussion_id/notes/3000000000",
                GitLabApiStubSupport.json(NotesCatalogFixtures.projectNotesUpdateRequestsDiscussionsNotesPayload()));
        HTTP.verifyHeader(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/discussions/discussion_id/notes/3000000000",
                "Content-Type",
                "application/json");
    }

    @Test
    void updateRequestsDiscussionsNotes_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/discussions/discussion_id/notes/3000000000",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectNotesApi, Object> request = api -> api.updateRequestsDiscussionsNotes(
                "group/sub/project",
                3_000_000_000L,
                "discussion_id",
                3_000_000_000L,
                NotesCatalogFixtures.projectNotesUpdateRequestsDiscussionsNotesPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/discussions/discussion_id/notes/3000000000");
    }

    @Test
    void updateRequestsDiscussionsNotesWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/discussions/discussion_id/notes/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabNote.class, "note.json")));

        final GitLabNote result = call(api -> api.updateRequestsDiscussionsNotes(
                "group/sub/project", 3_000_000_000L, "discussion_id", 3_000_000_000L));

        assertThat(result).isEqualTo(CommonCatalogFixtures.note());
        HTTP.verifyRequested(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/discussions/discussion_id/notes/3000000000");
        HTTP.verifyAbsentBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/discussions/discussion_id/notes/3000000000");
    }

    @Test
    void updateRequestsDiscussionsNotesWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/discussions/discussion_id/notes/3000000000",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectNotesApi, Object> request = api -> api.updateRequestsDiscussionsNotes(
                "group/sub/project", 3_000_000_000L, "discussion_id", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/discussions/discussion_id/notes/3000000000");
    }

    @Test
    void deleteRequestsDiscussionsNotes_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/discussions/discussion_id/notes/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabNote.class, "note.json")));

        final Optional<GitLabNote> result = call(api -> api.deleteRequestsDiscussionsNotes(
                "group/sub/project", 3_000_000_000L, "discussion_id", 3_000_000_000L));

        assertThat(result).contains(CommonCatalogFixtures.note());
        HTTP.verifyRequested(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/discussions/discussion_id/notes/3000000000");
        HTTP.verifyAbsentBody(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/discussions/discussion_id/notes/3000000000");
    }

    @Test
    void deleteRequestsDiscussionsNotes_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/discussions/discussion_id/notes/3000000000",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectNotesApi, Object> request = api -> api.deleteRequestsDiscussionsNotes(
                "group/sub/project", 3_000_000_000L, "discussion_id", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/discussions/discussion_id/notes/3000000000");
    }

    @Test
    void deleteRequestsDiscussionsNotes_shouldReturnEmpty_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/discussions/discussion_id/notes/3000000000",
                GitLabApiStubSupport.noContent());

        final Optional<GitLabNote> result = call(api -> api.deleteRequestsDiscussionsNotes(
                "group/sub/project", 3_000_000_000L, "discussion_id", 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/discussions/discussion_id/notes/3000000000");
        HTTP.verifyAbsentBody(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/discussions/discussion_id/notes/3000000000");
    }
}
