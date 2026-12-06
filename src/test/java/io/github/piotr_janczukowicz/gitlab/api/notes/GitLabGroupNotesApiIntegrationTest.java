package io.github.piotr_janczukowicz.gitlab.api.notes;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static io.github.piotr_janczukowicz.http.HttpMethod.PUT;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.gitlab.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabAwardEmoji;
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
class GitLabGroupNotesApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabGroupNotesApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabGroupNotesApi(GitLabCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitLabGroupNotesApi> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            request.accept(new GitLabGroupNotesApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void listEpicsNotes_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/notes",
                GitLabApiStubSupport.okJson("[" + FileUtils.readString(GitLabNote.class, "note.json") + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/notes?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson("[" + FileUtils.readString(GitLabNote.class, "note.json") + "]"));

        final List<GitLabNote> items = call(
                api -> api.listEpicsNotes("group/sub/project", 3_000_000_000L).all());

        assertThat(items).containsExactly(CommonCatalogFixtures.note(), CommonCatalogFixtures.note());
        HTTP.verifyRequested(GET, "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/notes", 2);
    }

    @Test
    void createEpicsNotes_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/notes",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabNote.class, "note.json")));

        final GitLabNote result = call(api -> api.createEpicsNotes(
                "group/sub/project", 3_000_000_000L, NotesCatalogFixtures.groupNotesCreateEpicsNotesPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.note());
        HTTP.verifyRequested(POST, "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/notes");
        HTTP.verifyBody(
                POST,
                "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/notes",
                GitLabApiStubSupport.json(NotesCatalogFixtures.groupNotesCreateEpicsNotesPayload()));
        HTTP.verifyHeader(
                POST,
                "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/notes",
                "Content-Type",
                "application/json");
    }

    @Test
    void createEpicsNotes_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/notes", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabGroupNotesApi, Object> request = api -> api.createEpicsNotes(
                "group/sub/project", 3_000_000_000L, NotesCatalogFixtures.groupNotesCreateEpicsNotesPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/notes");
    }

    @Test
    void getEpicsNotes_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/notes/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabNote.class, "note.json")));

        final Optional<GitLabNote> result =
                call(api -> api.getEpicsNotes("group/sub/project", 3_000_000_000L, 3_000_000_000L));

        assertThat(result).contains(CommonCatalogFixtures.note());
        HTTP.verifyRequested(GET, "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/notes/3000000000");
        HTTP.verifyAbsentBody(GET, "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/notes/3000000000");
    }

    @Test
    void getEpicsNotes_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/notes/3000000000",
                GitLabApiStubSupport.notFound());

        final Optional<GitLabNote> result =
                call(api -> api.getEpicsNotes("group/sub/project", 3_000_000_000L, 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/notes/3000000000");
    }

    @Test
    void updateEpicsNotes_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/notes/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabNote.class, "note.json")));

        final GitLabNote result = call(api -> api.updateEpicsNotes(
                "group/sub/project",
                3_000_000_000L,
                3_000_000_000L,
                NotesCatalogFixtures.groupNotesUpdateEpicsNotesPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.note());
        HTTP.verifyRequested(PUT, "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/notes/3000000000");
        HTTP.verifyBody(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/notes/3000000000",
                GitLabApiStubSupport.json(NotesCatalogFixtures.groupNotesUpdateEpicsNotesPayload()));
        HTTP.verifyHeader(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/notes/3000000000",
                "Content-Type",
                "application/json");
    }

    @Test
    void updateEpicsNotes_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/notes/3000000000",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabGroupNotesApi, Object> request = api -> api.updateEpicsNotes(
                "group/sub/project",
                3_000_000_000L,
                3_000_000_000L,
                NotesCatalogFixtures.groupNotesUpdateEpicsNotesPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/notes/3000000000");
    }

    @Test
    void updateEpicsNotesWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/notes/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabNote.class, "note.json")));

        final GitLabNote result =
                call(api -> api.updateEpicsNotes("group/sub/project", 3_000_000_000L, 3_000_000_000L));

        assertThat(result).isEqualTo(CommonCatalogFixtures.note());
        HTTP.verifyRequested(PUT, "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/notes/3000000000");
        HTTP.verifyAbsentBody(PUT, "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/notes/3000000000");
    }

    @Test
    void updateEpicsNotesWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/notes/3000000000",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabGroupNotesApi, Object> request =
                api -> api.updateEpicsNotes("group/sub/project", 3_000_000_000L, 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/notes/3000000000");
    }

    @Test
    void deleteEpicsNotes_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                DELETE,
                "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/notes/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabNote.class, "note.json")));

        final Optional<GitLabNote> result =
                call(api -> api.deleteEpicsNotes("group/sub/project", 3_000_000_000L, 3_000_000_000L));

        assertThat(result).contains(CommonCatalogFixtures.note());
        HTTP.verifyRequested(DELETE, "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/notes/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/notes/3000000000");
    }

    @Test
    void deleteEpicsNotes_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/notes/3000000000",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabGroupNotesApi, Object> request =
                api -> api.deleteEpicsNotes("group/sub/project", 3_000_000_000L, 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/notes/3000000000");
    }

    @Test
    void deleteEpicsNotes_shouldReturnEmpty_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/notes/3000000000",
                GitLabApiStubSupport.noContent());

        final Optional<GitLabNote> result =
                call(api -> api.deleteEpicsNotes("group/sub/project", 3_000_000_000L, 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(DELETE, "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/notes/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/notes/3000000000");
    }

    @Test
    void listWikiPagesNotes_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/groups/group%2Fsub%2Fproject/wiki_pages/3000000000/notes",
                GitLabApiStubSupport.okJson("[" + FileUtils.readString(GitLabNote.class, "note.json") + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/api/v4/groups/group%2Fsub%2Fproject/wiki_pages/3000000000/notes?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson("[" + FileUtils.readString(GitLabNote.class, "note.json") + "]"));

        final List<GitLabNote> items = call(api ->
                api.listWikiPagesNotes("group/sub/project", 3_000_000_000L).all());

        assertThat(items).containsExactly(CommonCatalogFixtures.note(), CommonCatalogFixtures.note());
        HTTP.verifyRequested(GET, "/api/v4/groups/group%2Fsub%2Fproject/wiki_pages/3000000000/notes", 2);
    }

    @Test
    void createWikiPagesNote_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/groups/group%2Fsub%2Fproject/wiki_pages/3000000000/notes",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabNote.class, "note.json")));

        final GitLabNote result = call(api -> api.createWikiPagesNote(
                "group/sub/project", 3_000_000_000L, NotesCatalogFixtures.groupNotesCreateWikiPagesNotePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.note());
        HTTP.verifyRequested(POST, "/api/v4/groups/group%2Fsub%2Fproject/wiki_pages/3000000000/notes");
        HTTP.verifyBody(
                POST,
                "/api/v4/groups/group%2Fsub%2Fproject/wiki_pages/3000000000/notes",
                GitLabApiStubSupport.json(NotesCatalogFixtures.groupNotesCreateWikiPagesNotePayload()));
        HTTP.verifyHeader(
                POST,
                "/api/v4/groups/group%2Fsub%2Fproject/wiki_pages/3000000000/notes",
                "Content-Type",
                "application/json");
    }

    @Test
    void createWikiPagesNote_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/groups/group%2Fsub%2Fproject/wiki_pages/3000000000/notes",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabGroupNotesApi, Object> request = api -> api.createWikiPagesNote(
                "group/sub/project", 3_000_000_000L, NotesCatalogFixtures.groupNotesCreateWikiPagesNotePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/groups/group%2Fsub%2Fproject/wiki_pages/3000000000/notes");
    }

    @Test
    void getWikiPagesNote_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/groups/group%2Fsub%2Fproject/wiki_pages/3000000000/notes/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabNote.class, "note.json")));

        final Optional<GitLabNote> result =
                call(api -> api.getWikiPagesNote("group/sub/project", 3_000_000_000L, 3_000_000_000L));

        assertThat(result).contains(CommonCatalogFixtures.note());
        HTTP.verifyRequested(GET, "/api/v4/groups/group%2Fsub%2Fproject/wiki_pages/3000000000/notes/3000000000");
        HTTP.verifyAbsentBody(GET, "/api/v4/groups/group%2Fsub%2Fproject/wiki_pages/3000000000/notes/3000000000");
    }

    @Test
    void getWikiPagesNote_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/groups/group%2Fsub%2Fproject/wiki_pages/3000000000/notes/3000000000",
                GitLabApiStubSupport.notFound());

        final Optional<GitLabNote> result =
                call(api -> api.getWikiPagesNote("group/sub/project", 3_000_000_000L, 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/api/v4/groups/group%2Fsub%2Fproject/wiki_pages/3000000000/notes/3000000000");
    }

    @Test
    void updateWikiPagesNote_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/wiki_pages/3000000000/notes/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabNote.class, "note.json")));

        final GitLabNote result = call(api -> api.updateWikiPagesNote(
                "group/sub/project",
                3_000_000_000L,
                3_000_000_000L,
                NotesCatalogFixtures.groupNotesUpdateWikiPagesNotePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.note());
        HTTP.verifyRequested(PUT, "/api/v4/groups/group%2Fsub%2Fproject/wiki_pages/3000000000/notes/3000000000");
        HTTP.verifyBody(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/wiki_pages/3000000000/notes/3000000000",
                GitLabApiStubSupport.json(NotesCatalogFixtures.groupNotesUpdateWikiPagesNotePayload()));
        HTTP.verifyHeader(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/wiki_pages/3000000000/notes/3000000000",
                "Content-Type",
                "application/json");
    }

    @Test
    void updateWikiPagesNote_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/wiki_pages/3000000000/notes/3000000000",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabGroupNotesApi, Object> request = api -> api.updateWikiPagesNote(
                "group/sub/project",
                3_000_000_000L,
                3_000_000_000L,
                NotesCatalogFixtures.groupNotesUpdateWikiPagesNotePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/groups/group%2Fsub%2Fproject/wiki_pages/3000000000/notes/3000000000");
    }

    @Test
    void updateWikiPagesNoteWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/wiki_pages/3000000000/notes/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabNote.class, "note.json")));

        final GitLabNote result =
                call(api -> api.updateWikiPagesNote("group/sub/project", 3_000_000_000L, 3_000_000_000L));

        assertThat(result).isEqualTo(CommonCatalogFixtures.note());
        HTTP.verifyRequested(PUT, "/api/v4/groups/group%2Fsub%2Fproject/wiki_pages/3000000000/notes/3000000000");
        HTTP.verifyAbsentBody(PUT, "/api/v4/groups/group%2Fsub%2Fproject/wiki_pages/3000000000/notes/3000000000");
    }

    @Test
    void updateWikiPagesNoteWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/wiki_pages/3000000000/notes/3000000000",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabGroupNotesApi, Object> request =
                api -> api.updateWikiPagesNote("group/sub/project", 3_000_000_000L, 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/groups/group%2Fsub%2Fproject/wiki_pages/3000000000/notes/3000000000");
    }

    @Test
    void deleteWikiPagesNote_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                DELETE,
                "/api/v4/groups/group%2Fsub%2Fproject/wiki_pages/3000000000/notes/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabNote.class, "note.json")));

        final Optional<GitLabNote> result =
                call(api -> api.deleteWikiPagesNote("group/sub/project", 3_000_000_000L, 3_000_000_000L));

        assertThat(result).contains(CommonCatalogFixtures.note());
        HTTP.verifyRequested(DELETE, "/api/v4/groups/group%2Fsub%2Fproject/wiki_pages/3000000000/notes/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/api/v4/groups/group%2Fsub%2Fproject/wiki_pages/3000000000/notes/3000000000");
    }

    @Test
    void deleteWikiPagesNote_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/api/v4/groups/group%2Fsub%2Fproject/wiki_pages/3000000000/notes/3000000000",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabGroupNotesApi, Object> request =
                api -> api.deleteWikiPagesNote("group/sub/project", 3_000_000_000L, 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/api/v4/groups/group%2Fsub%2Fproject/wiki_pages/3000000000/notes/3000000000");
    }

    @Test
    void deleteWikiPagesNote_shouldReturnEmpty_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/api/v4/groups/group%2Fsub%2Fproject/wiki_pages/3000000000/notes/3000000000",
                GitLabApiStubSupport.noContent());

        final Optional<GitLabNote> result =
                call(api -> api.deleteWikiPagesNote("group/sub/project", 3_000_000_000L, 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(DELETE, "/api/v4/groups/group%2Fsub%2Fproject/wiki_pages/3000000000/notes/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/api/v4/groups/group%2Fsub%2Fproject/wiki_pages/3000000000/notes/3000000000");
    }

    @Test
    void listDiscussionsNotes_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/discussions/discussion_id/notes",
                GitLabApiStubSupport.okJson("[" + FileUtils.readString(GitLabNote.class, "note.json") + "]"));

        final List<GitLabNote> result =
                call(api -> api.listDiscussionsNotes("group/sub/project", 3_000_000_000L, "discussion_id"));

        assertThat(result).containsExactly(CommonCatalogFixtures.note());
        HTTP.verifyRequested(
                GET, "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/discussions/discussion_id/notes");
        HTTP.verifyAbsentBody(
                GET, "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/discussions/discussion_id/notes");
    }

    @Test
    void createDiscussionsNotes_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/discussions/discussion_id/notes",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabNote.class, "note.json")));

        final GitLabNote result = call(api -> api.createDiscussionsNotes(
                "group/sub/project",
                3_000_000_000L,
                "discussion_id",
                NotesCatalogFixtures.groupNotesCreateDiscussionsNotesPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.note());
        HTTP.verifyRequested(
                POST, "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/discussions/discussion_id/notes");
        HTTP.verifyBody(
                POST,
                "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/discussions/discussion_id/notes",
                GitLabApiStubSupport.json(NotesCatalogFixtures.groupNotesCreateDiscussionsNotesPayload()));
        HTTP.verifyHeader(
                POST,
                "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/discussions/discussion_id/notes",
                "Content-Type",
                "application/json");
    }

    @Test
    void createDiscussionsNotes_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/discussions/discussion_id/notes",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabGroupNotesApi, Object> request = api -> api.createDiscussionsNotes(
                "group/sub/project",
                3_000_000_000L,
                "discussion_id",
                NotesCatalogFixtures.groupNotesCreateDiscussionsNotesPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                POST, "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/discussions/discussion_id/notes");
    }

    @Test
    void getDiscussionsNotes_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/discussions/discussion_id/notes/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabNote.class, "note.json")));

        final Optional<GitLabNote> result = call(
                api -> api.getDiscussionsNotes("group/sub/project", 3_000_000_000L, "discussion_id", 3_000_000_000L));

        assertThat(result).contains(CommonCatalogFixtures.note());
        HTTP.verifyRequested(
                GET,
                "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/discussions/discussion_id/notes/3000000000");
        HTTP.verifyAbsentBody(
                GET,
                "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/discussions/discussion_id/notes/3000000000");
    }

    @Test
    void getDiscussionsNotes_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/discussions/discussion_id/notes/3000000000",
                GitLabApiStubSupport.notFound());

        final Optional<GitLabNote> result = call(
                api -> api.getDiscussionsNotes("group/sub/project", 3_000_000_000L, "discussion_id", 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(
                GET,
                "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/discussions/discussion_id/notes/3000000000");
    }

    @Test
    void updateDiscussionsNotes_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/discussions/discussion_id/notes/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabNote.class, "note.json")));

        final GitLabNote result = call(api -> api.updateDiscussionsNotes(
                "group/sub/project",
                3_000_000_000L,
                "discussion_id",
                3_000_000_000L,
                NotesCatalogFixtures.groupNotesUpdateDiscussionsNotesPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.note());
        HTTP.verifyRequested(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/discussions/discussion_id/notes/3000000000");
        HTTP.verifyBody(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/discussions/discussion_id/notes/3000000000",
                GitLabApiStubSupport.json(NotesCatalogFixtures.groupNotesUpdateDiscussionsNotesPayload()));
        HTTP.verifyHeader(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/discussions/discussion_id/notes/3000000000",
                "Content-Type",
                "application/json");
    }

    @Test
    void updateDiscussionsNotes_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/discussions/discussion_id/notes/3000000000",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabGroupNotesApi, Object> request = api -> api.updateDiscussionsNotes(
                "group/sub/project",
                3_000_000_000L,
                "discussion_id",
                3_000_000_000L,
                NotesCatalogFixtures.groupNotesUpdateDiscussionsNotesPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/discussions/discussion_id/notes/3000000000");
    }

    @Test
    void updateDiscussionsNotesWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/discussions/discussion_id/notes/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabNote.class, "note.json")));

        final GitLabNote result = call(api ->
                api.updateDiscussionsNotes("group/sub/project", 3_000_000_000L, "discussion_id", 3_000_000_000L));

        assertThat(result).isEqualTo(CommonCatalogFixtures.note());
        HTTP.verifyRequested(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/discussions/discussion_id/notes/3000000000");
        HTTP.verifyAbsentBody(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/discussions/discussion_id/notes/3000000000");
    }

    @Test
    void updateDiscussionsNotesWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/discussions/discussion_id/notes/3000000000",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabGroupNotesApi, Object> request =
                api -> api.updateDiscussionsNotes("group/sub/project", 3_000_000_000L, "discussion_id", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/discussions/discussion_id/notes/3000000000");
    }

    @Test
    void deleteDiscussionsNotes_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                DELETE,
                "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/discussions/discussion_id/notes/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabNote.class, "note.json")));

        final Optional<GitLabNote> result = call(api ->
                api.deleteDiscussionsNotes("group/sub/project", 3_000_000_000L, "discussion_id", 3_000_000_000L));

        assertThat(result).contains(CommonCatalogFixtures.note());
        HTTP.verifyRequested(
                DELETE,
                "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/discussions/discussion_id/notes/3000000000");
        HTTP.verifyAbsentBody(
                DELETE,
                "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/discussions/discussion_id/notes/3000000000");
    }

    @Test
    void deleteDiscussionsNotes_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/discussions/discussion_id/notes/3000000000",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabGroupNotesApi, Object> request =
                api -> api.deleteDiscussionsNotes("group/sub/project", 3_000_000_000L, "discussion_id", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                DELETE,
                "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/discussions/discussion_id/notes/3000000000");
    }

    @Test
    void deleteDiscussionsNotes_shouldReturnEmpty_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/discussions/discussion_id/notes/3000000000",
                GitLabApiStubSupport.noContent());

        final Optional<GitLabNote> result = call(api ->
                api.deleteDiscussionsNotes("group/sub/project", 3_000_000_000L, "discussion_id", 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(
                DELETE,
                "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/discussions/discussion_id/notes/3000000000");
        HTTP.verifyAbsentBody(
                DELETE,
                "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/discussions/discussion_id/notes/3000000000");
    }

    @Test
    void listAwardEmoji_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/notes/3000000000/award_emoji",
                GitLabApiStubSupport.okJson(
                                "[" + FileUtils.readString(GitLabAwardEmoji.class, "award-emoji.json") + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/notes/3000000000/award_emoji?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitLabAwardEmoji.class, "award-emoji.json") + "]"));

        final List<GitLabAwardEmoji> items =
                call(api -> api.listAwardEmoji("group/sub/project", 3_000_000_000L, 3_000_000_000L)
                        .all());

        assertThat(items).containsExactly(CommonCatalogFixtures.awardEmoji(), CommonCatalogFixtures.awardEmoji());
        HTTP.verifyRequested(
                GET, "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/notes/3000000000/award_emoji", 2);
    }

    @Test
    void createAwardEmoji_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/notes/3000000000/award_emoji",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabAwardEmoji.class, "award-emoji.json")));

        final GitLabAwardEmoji result = call(api -> api.createAwardEmoji(
                "group/sub/project",
                3_000_000_000L,
                3_000_000_000L,
                NotesCatalogFixtures.groupNotesCreateAwardEmojiPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.awardEmoji());
        HTTP.verifyRequested(
                POST, "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/notes/3000000000/award_emoji");
        HTTP.verifyBody(
                POST,
                "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/notes/3000000000/award_emoji",
                GitLabApiStubSupport.json(NotesCatalogFixtures.groupNotesCreateAwardEmojiPayload()));
        HTTP.verifyHeader(
                POST,
                "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/notes/3000000000/award_emoji",
                "Content-Type",
                "application/json");
    }

    @Test
    void createAwardEmoji_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/notes/3000000000/award_emoji",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabGroupNotesApi, Object> request = api -> api.createAwardEmoji(
                "group/sub/project",
                3_000_000_000L,
                3_000_000_000L,
                NotesCatalogFixtures.groupNotesCreateAwardEmojiPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                POST, "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/notes/3000000000/award_emoji");
    }

    @Test
    void getAwardEmoji_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/notes/3000000000/award_emoji/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabAwardEmoji.class, "award-emoji.json")));

        final Optional<GitLabAwardEmoji> result =
                call(api -> api.getAwardEmoji("group/sub/project", 3_000_000_000L, 3_000_000_000L, 3_000_000_000L));

        assertThat(result).contains(CommonCatalogFixtures.awardEmoji());
        HTTP.verifyRequested(
                GET, "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/notes/3000000000/award_emoji/3000000000");
        HTTP.verifyAbsentBody(
                GET, "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/notes/3000000000/award_emoji/3000000000");
    }

    @Test
    void getAwardEmoji_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/notes/3000000000/award_emoji/3000000000",
                GitLabApiStubSupport.notFound());

        final Optional<GitLabAwardEmoji> result =
                call(api -> api.getAwardEmoji("group/sub/project", 3_000_000_000L, 3_000_000_000L, 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(
                GET, "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/notes/3000000000/award_emoji/3000000000");
    }

    @Test
    void deleteAwardEmoji_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/notes/3000000000/award_emoji/3000000000",
                GitLabApiStubSupport.noContent());

        run(api -> api.deleteAwardEmoji("group/sub/project", 3_000_000_000L, 3_000_000_000L, 3_000_000_000L));

        HTTP.verifyRequested(
                DELETE,
                "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/notes/3000000000/award_emoji/3000000000");
        HTTP.verifyAbsentBody(
                DELETE,
                "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/notes/3000000000/award_emoji/3000000000");
    }

    @Test
    void deleteAwardEmoji_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/notes/3000000000/award_emoji/3000000000",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabGroupNotesApi> request =
                api -> api.deleteAwardEmoji("group/sub/project", 3_000_000_000L, 3_000_000_000L, 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                DELETE,
                "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/notes/3000000000/award_emoji/3000000000");
    }
}
