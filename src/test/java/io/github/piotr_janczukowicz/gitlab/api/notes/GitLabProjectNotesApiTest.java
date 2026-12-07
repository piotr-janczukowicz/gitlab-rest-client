package io.github.piotr_janczukowicz.gitlab.api.notes;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.gitlab.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabNote;
import io.github.piotr_janczukowicz.gitlab.client.exception.GitLabNotFoundException;
import io.github.piotr_janczukowicz.gitlab.pagination.GitLabKeysetRequest;
import io.github.piotr_janczukowicz.gitlab.pagination.GitLabPage;
import io.github.piotr_janczukowicz.gitlab.pagination.GitLabPageNumberRequest;
import io.github.piotr_janczukowicz.gitlab.pagination.GitLabPageRequest;
import io.github.piotr_janczukowicz.gitlab.test.GitLabApiTestClients;
import io.github.piotr_janczukowicz.http.HttpRequest;
import io.github.piotr_janczukowicz.http.transport.HttpTransport;
import io.github.piotr_janczukowicz.test.http.HttpTransportMocks;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

@UnitTest
class GitLabProjectNotesApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitLabProjectNotesApi api() {
        return new GitLabProjectNotesApi(GitLabApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitLabProjectNotesApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void listIssuesNotes_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitLabNote.class, "note.json") + "]"));

        final GitLabPage<GitLabNote> page = api().listIssuesNotes("group/sub/project", 3_000_000_000L);
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.note());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/notes");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listIssuesNotes_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitLabNote.class, "note.json") + "]"));

        final GitLabPage<GitLabNote> page = api().listIssuesNotes(
                        "group/sub/project", 3_000_000_000L, NotesCatalogFixtures.projectNotesListIssuesNotesFilter());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.note());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/notes");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("order_by", "created_at");
        });
    }

    @Test
    void listIssuesNotes_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitLabNote.class, "note.json") + "]"));

        final GitLabPage<GitLabNote> page =
                api().listIssuesNotes("group/sub/project", 3_000_000_000L, GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.note());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/notes");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listIssuesNotes_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitLabNote.class, "note.json") + "]"));

        final GitLabPage<GitLabNote> page = api().listIssuesNotes(
                        "group/sub/project",
                        3_000_000_000L,
                        NotesCatalogFixtures.projectNotesListIssuesNotesFilter(),
                        GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.note());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/notes");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("order_by", "created_at");
        });
    }

    @Test
    void listIssuesNotes_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitLabProjectNotesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listIssuesNotes(
                "group/sub/project", 3_000_000_000L, (GitLabProjectNotesListIssuesNotesFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listIssuesNotes_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitLabProjectNotesApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.listIssuesNotes("group/sub/project", 3_000_000_000L, (GitLabPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listIssuesNotes_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitLabProjectNotesApi api = api();
        final GitLabPageRequest request = GitLabKeysetRequest.of("id", "asc");

        final Throwable thrown =
                catchThrowable(() -> api.listIssuesNotes("group/sub/project", 3_000_000_000L, request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a KEYSET page request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listIssuesNotes_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectNotesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listIssuesNotes(value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createIssuesNotes_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitLabIssueNoteWithCommandSummary.class, "issue-note-with-command-summary.json")));

        final GitLabIssueNoteWithCommandSummary result = api().createIssuesNotes(
                        "group/sub/project",
                        3_000_000_000L,
                        NotesCatalogFixtures.projectNotesCreateIssuesNotesPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(NotesCatalogFixtures.issueNoteWithCommandSummary());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("POST /api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/notes");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"body\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createIssuesNotes_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createIssuesNotes(
                        "group/sub/project",
                        3_000_000_000L,
                        NotesCatalogFixtures.projectNotesCreateIssuesNotesPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void createIssuesNotes_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectNotesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createIssuesNotes("group/sub/project", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createIssuesNotes_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectNotesApi api = api();
        final GitLabProjectNotesCreateIssuesNotesPayload payload =
                NotesCatalogFixtures.projectNotesCreateIssuesNotesPayload();

        final Throwable thrown = catchThrowable(() -> api.createIssuesNotes(value, 3_000_000_000L, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getIssuesNotes_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any())).thenReturn(response(200, FileUtils.readString(GitLabNote.class, "note.json")));

        final Optional<GitLabNote> result = api().getIssuesNotes("group/sub/project", 3_000_000_000L, 3_000_000_000L);
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(CommonCatalogFixtures.note());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/notes/3000000000");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getIssuesNotes_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitLabNote> result = api().getIssuesNotes("group/sub/project", 3_000_000_000L, 3_000_000_000L);

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getIssuesNotes_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectNotesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getIssuesNotes(value, 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateIssuesNotes_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any())).thenReturn(response(200, FileUtils.readString(GitLabNote.class, "note.json")));

        final GitLabNote result = api().updateIssuesNotes(
                        "group/sub/project",
                        3_000_000_000L,
                        3_000_000_000L,
                        NotesCatalogFixtures.projectNotesUpdateIssuesNotesPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.note());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/notes/3000000000");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"body\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updateIssuesNotes_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updateIssuesNotes(
                        "group/sub/project",
                        3_000_000_000L,
                        3_000_000_000L,
                        NotesCatalogFixtures.projectNotesUpdateIssuesNotesPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void updateIssuesNotes_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectNotesApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.updateIssuesNotes("group/sub/project", 3_000_000_000L, 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateIssuesNotes_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectNotesApi api = api();
        final GitLabProjectNotesUpdateIssuesNotesPayload payload =
                NotesCatalogFixtures.projectNotesUpdateIssuesNotesPayload();

        final Throwable thrown =
                catchThrowable(() -> api.updateIssuesNotes(value, 3_000_000_000L, 3_000_000_000L, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateIssuesNotesWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any())).thenReturn(response(200, FileUtils.readString(GitLabNote.class, "note.json")));

        final GitLabNote result = api().updateIssuesNotes("group/sub/project", 3_000_000_000L, 3_000_000_000L);
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.note());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/notes/3000000000");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void updateIssuesNotesWithoutBody_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().updateIssuesNotes("group/sub/project", 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateIssuesNotesWithoutBody_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectNotesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.updateIssuesNotes(value, 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteIssuesNotes_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteIssuesNotes("group/sub/project", 3_000_000_000L, 3_000_000_000L);

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("DELETE /api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/notes/3000000000");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteIssuesNotes_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().deleteIssuesNotes("group/sub/project", 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deleteIssuesNotes_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectNotesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.deleteIssuesNotes(value, 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listRequestsNotes_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitLabNote.class, "note.json") + "]"));

        final GitLabPage<GitLabNote> page = api().listRequestsNotes("group/sub/project", 3_000_000_000L);
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.note());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/notes");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listRequestsNotes_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitLabNote.class, "note.json") + "]"));

        final GitLabPage<GitLabNote> page = api().listRequestsNotes(
                        "group/sub/project",
                        3_000_000_000L,
                        NotesCatalogFixtures.projectNotesListRequestsNotesFilter());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.note());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/notes");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("order_by", "created_at");
        });
    }

    @Test
    void listRequestsNotes_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitLabNote.class, "note.json") + "]"));

        final GitLabPage<GitLabNote> page =
                api().listRequestsNotes("group/sub/project", 3_000_000_000L, GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.note());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/notes");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listRequestsNotes_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitLabNote.class, "note.json") + "]"));

        final GitLabPage<GitLabNote> page = api().listRequestsNotes(
                        "group/sub/project",
                        3_000_000_000L,
                        NotesCatalogFixtures.projectNotesListRequestsNotesFilter(),
                        GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.note());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/notes");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("order_by", "created_at");
        });
    }

    @Test
    void listRequestsNotes_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitLabProjectNotesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listRequestsNotes(
                "group/sub/project", 3_000_000_000L, (GitLabProjectNotesListRequestsNotesFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listRequestsNotes_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitLabProjectNotesApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.listRequestsNotes("group/sub/project", 3_000_000_000L, (GitLabPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listRequestsNotes_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitLabProjectNotesApi api = api();
        final GitLabPageRequest request = GitLabKeysetRequest.of("id", "asc");

        final Throwable thrown =
                catchThrowable(() -> api.listRequestsNotes("group/sub/project", 3_000_000_000L, request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a KEYSET page request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listRequestsNotes_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectNotesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listRequestsNotes(value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createRequestsNotes_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any())).thenReturn(response(200, FileUtils.readString(GitLabNote.class, "note.json")));

        final GitLabNote result = api().createRequestsNotes(
                        "group/sub/project",
                        3_000_000_000L,
                        NotesCatalogFixtures.projectNotesCreateRequestsNotesPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.note());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("POST /api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/notes");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"body\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createRequestsNotes_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createRequestsNotes(
                        "group/sub/project",
                        3_000_000_000L,
                        NotesCatalogFixtures.projectNotesCreateRequestsNotesPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void createRequestsNotes_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectNotesApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.createRequestsNotes("group/sub/project", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createRequestsNotes_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectNotesApi api = api();
        final GitLabProjectNotesCreateRequestsNotesPayload payload =
                NotesCatalogFixtures.projectNotesCreateRequestsNotesPayload();

        final Throwable thrown = catchThrowable(() -> api.createRequestsNotes(value, 3_000_000_000L, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getRequestsNotes_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any())).thenReturn(response(200, FileUtils.readString(GitLabNote.class, "note.json")));

        final Optional<GitLabNote> result = api().getRequestsNotes("group/sub/project", 3_000_000_000L, 3_000_000_000L);
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(CommonCatalogFixtures.note());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/notes/3000000000");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getRequestsNotes_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitLabNote> result = api().getRequestsNotes("group/sub/project", 3_000_000_000L, 3_000_000_000L);

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getRequestsNotes_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectNotesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getRequestsNotes(value, 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateRequestsNotes_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any())).thenReturn(response(200, FileUtils.readString(GitLabNote.class, "note.json")));

        final GitLabNote result = api().updateRequestsNotes(
                        "group/sub/project",
                        3_000_000_000L,
                        3_000_000_000L,
                        NotesCatalogFixtures.projectNotesUpdateRequestsNotesPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.note());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/notes/3000000000");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"body\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updateRequestsNotes_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updateRequestsNotes(
                        "group/sub/project",
                        3_000_000_000L,
                        3_000_000_000L,
                        NotesCatalogFixtures.projectNotesUpdateRequestsNotesPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void updateRequestsNotes_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectNotesApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.updateRequestsNotes("group/sub/project", 3_000_000_000L, 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateRequestsNotes_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectNotesApi api = api();
        final GitLabProjectNotesUpdateRequestsNotesPayload payload =
                NotesCatalogFixtures.projectNotesUpdateRequestsNotesPayload();

        final Throwable thrown =
                catchThrowable(() -> api.updateRequestsNotes(value, 3_000_000_000L, 3_000_000_000L, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateRequestsNotesWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any())).thenReturn(response(200, FileUtils.readString(GitLabNote.class, "note.json")));

        final GitLabNote result = api().updateRequestsNotes("group/sub/project", 3_000_000_000L, 3_000_000_000L);
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.note());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/notes/3000000000");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void updateRequestsNotesWithoutBody_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().updateRequestsNotes("group/sub/project", 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateRequestsNotesWithoutBody_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectNotesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.updateRequestsNotes(value, 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteRequestsNotes_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteRequestsNotes("group/sub/project", 3_000_000_000L, 3_000_000_000L);

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "DELETE /api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/notes/3000000000");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteRequestsNotes_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().deleteRequestsNotes("group/sub/project", 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deleteRequestsNotes_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectNotesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.deleteRequestsNotes(value, 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listSnippetsNotes_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitLabNote.class, "note.json") + "]"));

        final GitLabPage<GitLabNote> page = api().listSnippetsNotes("group/sub/project", 3_000_000_000L);
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.note());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000/notes");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listSnippetsNotes_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitLabNote.class, "note.json") + "]"));

        final GitLabPage<GitLabNote> page = api().listSnippetsNotes(
                        "group/sub/project",
                        3_000_000_000L,
                        NotesCatalogFixtures.projectNotesListSnippetsNotesFilter());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.note());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000/notes");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("order_by", "created_at");
        });
    }

    @Test
    void listSnippetsNotes_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitLabNote.class, "note.json") + "]"));

        final GitLabPage<GitLabNote> page =
                api().listSnippetsNotes("group/sub/project", 3_000_000_000L, GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.note());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000/notes");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listSnippetsNotes_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitLabNote.class, "note.json") + "]"));

        final GitLabPage<GitLabNote> page = api().listSnippetsNotes(
                        "group/sub/project",
                        3_000_000_000L,
                        NotesCatalogFixtures.projectNotesListSnippetsNotesFilter(),
                        GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.note());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000/notes");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("order_by", "created_at");
        });
    }

    @Test
    void listSnippetsNotes_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitLabProjectNotesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listSnippetsNotes(
                "group/sub/project", 3_000_000_000L, (GitLabProjectNotesListSnippetsNotesFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listSnippetsNotes_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitLabProjectNotesApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.listSnippetsNotes("group/sub/project", 3_000_000_000L, (GitLabPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listSnippetsNotes_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitLabProjectNotesApi api = api();
        final GitLabPageRequest request = GitLabKeysetRequest.of("id", "asc");

        final Throwable thrown =
                catchThrowable(() -> api.listSnippetsNotes("group/sub/project", 3_000_000_000L, request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a KEYSET page request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listSnippetsNotes_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectNotesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listSnippetsNotes(value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createSnippetsNotes_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any())).thenReturn(response(200, FileUtils.readString(GitLabNote.class, "note.json")));

        final GitLabNote result = api().createSnippetsNotes(
                        "group/sub/project",
                        3_000_000_000L,
                        NotesCatalogFixtures.projectNotesCreateSnippetsNotesPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.note());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("POST /api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000/notes");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"body\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createSnippetsNotes_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createSnippetsNotes(
                        "group/sub/project",
                        3_000_000_000L,
                        NotesCatalogFixtures.projectNotesCreateSnippetsNotesPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void createSnippetsNotes_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectNotesApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.createSnippetsNotes("group/sub/project", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createSnippetsNotes_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectNotesApi api = api();
        final GitLabProjectNotesCreateSnippetsNotesPayload payload =
                NotesCatalogFixtures.projectNotesCreateSnippetsNotesPayload();

        final Throwable thrown = catchThrowable(() -> api.createSnippetsNotes(value, 3_000_000_000L, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getSnippetsNotes_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any())).thenReturn(response(200, FileUtils.readString(GitLabNote.class, "note.json")));

        final Optional<GitLabNote> result = api().getSnippetsNotes("group/sub/project", 3_000_000_000L, 3_000_000_000L);
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(CommonCatalogFixtures.note());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000/notes/3000000000");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getSnippetsNotes_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitLabNote> result = api().getSnippetsNotes("group/sub/project", 3_000_000_000L, 3_000_000_000L);

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getSnippetsNotes_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectNotesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getSnippetsNotes(value, 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateSnippetsNotes_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any())).thenReturn(response(200, FileUtils.readString(GitLabNote.class, "note.json")));

        final GitLabNote result = api().updateSnippetsNotes(
                        "group/sub/project",
                        3_000_000_000L,
                        3_000_000_000L,
                        NotesCatalogFixtures.projectNotesUpdateSnippetsNotesPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.note());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000/notes/3000000000");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"body\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updateSnippetsNotes_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updateSnippetsNotes(
                        "group/sub/project",
                        3_000_000_000L,
                        3_000_000_000L,
                        NotesCatalogFixtures.projectNotesUpdateSnippetsNotesPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void updateSnippetsNotes_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectNotesApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.updateSnippetsNotes("group/sub/project", 3_000_000_000L, 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateSnippetsNotes_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectNotesApi api = api();
        final GitLabProjectNotesUpdateSnippetsNotesPayload payload =
                NotesCatalogFixtures.projectNotesUpdateSnippetsNotesPayload();

        final Throwable thrown =
                catchThrowable(() -> api.updateSnippetsNotes(value, 3_000_000_000L, 3_000_000_000L, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateSnippetsNotesWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any())).thenReturn(response(200, FileUtils.readString(GitLabNote.class, "note.json")));

        final GitLabNote result = api().updateSnippetsNotes("group/sub/project", 3_000_000_000L, 3_000_000_000L);
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.note());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000/notes/3000000000");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void updateSnippetsNotesWithoutBody_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().updateSnippetsNotes("group/sub/project", 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateSnippetsNotesWithoutBody_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectNotesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.updateSnippetsNotes(value, 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteSnippetsNotes_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteSnippetsNotes("group/sub/project", 3_000_000_000L, 3_000_000_000L);

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("DELETE /api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000/notes/3000000000");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteSnippetsNotes_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().deleteSnippetsNotes("group/sub/project", 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deleteSnippetsNotes_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectNotesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.deleteSnippetsNotes(value, 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listWikiPagesNotes_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitLabNote.class, "note.json") + "]"));

        final GitLabPage<GitLabNote> page = api().listWikiPagesNotes("group/sub/project", 3_000_000_000L);
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.note());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/wiki_pages/3000000000/notes");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listWikiPagesNotes_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitLabNote.class, "note.json") + "]"));

        final GitLabPage<GitLabNote> page = api().listWikiPagesNotes(
                        "group/sub/project",
                        3_000_000_000L,
                        NotesCatalogFixtures.projectNotesListWikiPagesNotesFilter());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.note());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/wiki_pages/3000000000/notes");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("order_by", "created_at");
        });
    }

    @Test
    void listWikiPagesNotes_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitLabNote.class, "note.json") + "]"));

        final GitLabPage<GitLabNote> page =
                api().listWikiPagesNotes("group/sub/project", 3_000_000_000L, GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.note());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/wiki_pages/3000000000/notes");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listWikiPagesNotes_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitLabNote.class, "note.json") + "]"));

        final GitLabPage<GitLabNote> page = api().listWikiPagesNotes(
                        "group/sub/project",
                        3_000_000_000L,
                        NotesCatalogFixtures.projectNotesListWikiPagesNotesFilter(),
                        GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.note());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/wiki_pages/3000000000/notes");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("order_by", "created_at");
        });
    }

    @Test
    void listWikiPagesNotes_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitLabProjectNotesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listWikiPagesNotes(
                "group/sub/project", 3_000_000_000L, (GitLabProjectNotesListWikiPagesNotesFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listWikiPagesNotes_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitLabProjectNotesApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.listWikiPagesNotes("group/sub/project", 3_000_000_000L, (GitLabPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listWikiPagesNotes_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitLabProjectNotesApi api = api();
        final GitLabPageRequest request = GitLabKeysetRequest.of("id", "asc");

        final Throwable thrown =
                catchThrowable(() -> api.listWikiPagesNotes("group/sub/project", 3_000_000_000L, request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a KEYSET page request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listWikiPagesNotes_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectNotesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listWikiPagesNotes(value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createWikiPagesNote_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any())).thenReturn(response(200, FileUtils.readString(GitLabNote.class, "note.json")));

        final GitLabNote result = api().createWikiPagesNote(
                        "group/sub/project",
                        3_000_000_000L,
                        NotesCatalogFixtures.projectNotesCreateWikiPagesNotePayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.note());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("POST /api/v4/projects/group%2Fsub%2Fproject/wiki_pages/3000000000/notes");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"body\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createWikiPagesNote_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createWikiPagesNote(
                        "group/sub/project",
                        3_000_000_000L,
                        NotesCatalogFixtures.projectNotesCreateWikiPagesNotePayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void createWikiPagesNote_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectNotesApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.createWikiPagesNote("group/sub/project", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createWikiPagesNote_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectNotesApi api = api();
        final GitLabProjectNotesCreateWikiPagesNotePayload payload =
                NotesCatalogFixtures.projectNotesCreateWikiPagesNotePayload();

        final Throwable thrown = catchThrowable(() -> api.createWikiPagesNote(value, 3_000_000_000L, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getWikiPagesNote_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any())).thenReturn(response(200, FileUtils.readString(GitLabNote.class, "note.json")));

        final Optional<GitLabNote> result = api().getWikiPagesNote("group/sub/project", 3_000_000_000L, 3_000_000_000L);
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(CommonCatalogFixtures.note());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/wiki_pages/3000000000/notes/3000000000");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getWikiPagesNote_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitLabNote> result = api().getWikiPagesNote("group/sub/project", 3_000_000_000L, 3_000_000_000L);

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getWikiPagesNote_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectNotesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getWikiPagesNote(value, 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateWikiPagesNote_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any())).thenReturn(response(200, FileUtils.readString(GitLabNote.class, "note.json")));

        final GitLabNote result = api().updateWikiPagesNote(
                        "group/sub/project",
                        3_000_000_000L,
                        3_000_000_000L,
                        NotesCatalogFixtures.projectNotesUpdateWikiPagesNotePayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.note());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/projects/group%2Fsub%2Fproject/wiki_pages/3000000000/notes/3000000000");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"body\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updateWikiPagesNote_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updateWikiPagesNote(
                        "group/sub/project",
                        3_000_000_000L,
                        3_000_000_000L,
                        NotesCatalogFixtures.projectNotesUpdateWikiPagesNotePayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void updateWikiPagesNote_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectNotesApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.updateWikiPagesNote("group/sub/project", 3_000_000_000L, 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateWikiPagesNote_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectNotesApi api = api();
        final GitLabProjectNotesUpdateWikiPagesNotePayload payload =
                NotesCatalogFixtures.projectNotesUpdateWikiPagesNotePayload();

        final Throwable thrown =
                catchThrowable(() -> api.updateWikiPagesNote(value, 3_000_000_000L, 3_000_000_000L, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateWikiPagesNoteWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any())).thenReturn(response(200, FileUtils.readString(GitLabNote.class, "note.json")));

        final GitLabNote result = api().updateWikiPagesNote("group/sub/project", 3_000_000_000L, 3_000_000_000L);
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.note());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/projects/group%2Fsub%2Fproject/wiki_pages/3000000000/notes/3000000000");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void updateWikiPagesNoteWithoutBody_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().updateWikiPagesNote("group/sub/project", 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateWikiPagesNoteWithoutBody_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectNotesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.updateWikiPagesNote(value, 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteWikiPagesNote_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any())).thenReturn(response(200, FileUtils.readString(GitLabNote.class, "note.json")));

        final Optional<GitLabNote> result =
                api().deleteWikiPagesNote("group/sub/project", 3_000_000_000L, 3_000_000_000L);
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(CommonCatalogFixtures.note());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("DELETE /api/v4/projects/group%2Fsub%2Fproject/wiki_pages/3000000000/notes/3000000000");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteWikiPagesNote_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().deleteWikiPagesNote("group/sub/project", 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void deleteWikiPagesNote_shouldReturnEmpty_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        final Optional<GitLabNote> result =
                api().deleteWikiPagesNote("group/sub/project", 3_000_000_000L, 3_000_000_000L);

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deleteWikiPagesNote_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectNotesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.deleteWikiPagesNote(value, 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listIssuesDiscussionsNotes_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitLabNote.class, "note.json") + "]"));

        final List<GitLabNote> result =
                api().listIssuesDiscussionsNotes("group/sub/project", 3_000_000_000L, "discussion_id");
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).containsExactly(CommonCatalogFixtures.note());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "GET /api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/discussions/discussion_id/notes");
        });
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listIssuesDiscussionsNotes_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectNotesApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listIssuesDiscussionsNotes(value, 3_000_000_000L, "discussion_id"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createIssuesDiscussionsNotes_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any())).thenReturn(response(200, FileUtils.readString(GitLabNote.class, "note.json")));

        final GitLabNote result = api().createIssuesDiscussionsNotes(
                        "group/sub/project",
                        3_000_000_000L,
                        "discussion_id",
                        NotesCatalogFixtures.projectNotesCreateIssuesDiscussionsNotesPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.note());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "POST /api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/discussions/discussion_id/notes");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"body\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createIssuesDiscussionsNotes_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createIssuesDiscussionsNotes(
                        "group/sub/project",
                        3_000_000_000L,
                        "discussion_id",
                        NotesCatalogFixtures.projectNotesCreateIssuesDiscussionsNotesPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void createIssuesDiscussionsNotes_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectNotesApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.createIssuesDiscussionsNotes("group/sub/project", 3_000_000_000L, "discussion_id", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createIssuesDiscussionsNotes_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectNotesApi api = api();
        final GitLabProjectNotesCreateIssuesDiscussionsNotesPayload payload =
                NotesCatalogFixtures.projectNotesCreateIssuesDiscussionsNotesPayload();

        final Throwable thrown =
                catchThrowable(() -> api.createIssuesDiscussionsNotes(value, 3_000_000_000L, "discussion_id", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getIssuesDiscussionsNotes_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any())).thenReturn(response(200, FileUtils.readString(GitLabNote.class, "note.json")));

        final Optional<GitLabNote> result =
                api().getIssuesDiscussionsNotes("group/sub/project", 3_000_000_000L, "discussion_id", 3_000_000_000L);
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(CommonCatalogFixtures.note());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "GET /api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/discussions/discussion_id/notes/3000000000");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getIssuesDiscussionsNotes_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitLabNote> result =
                api().getIssuesDiscussionsNotes("group/sub/project", 3_000_000_000L, "discussion_id", 3_000_000_000L);

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getIssuesDiscussionsNotes_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectNotesApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.getIssuesDiscussionsNotes(value, 3_000_000_000L, "discussion_id", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateIssuesDiscussionsNotes_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any())).thenReturn(response(200, FileUtils.readString(GitLabNote.class, "note.json")));

        final GitLabNote result = api().updateIssuesDiscussionsNotes(
                        "group/sub/project",
                        3_000_000_000L,
                        "discussion_id",
                        3_000_000_000L,
                        NotesCatalogFixtures.projectNotesUpdateIssuesDiscussionsNotesPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.note());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "PUT /api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/discussions/discussion_id/notes/3000000000");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"body\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updateIssuesDiscussionsNotes_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updateIssuesDiscussionsNotes(
                        "group/sub/project",
                        3_000_000_000L,
                        "discussion_id",
                        3_000_000_000L,
                        NotesCatalogFixtures.projectNotesUpdateIssuesDiscussionsNotesPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void updateIssuesDiscussionsNotes_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectNotesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.updateIssuesDiscussionsNotes(
                "group/sub/project", 3_000_000_000L, "discussion_id", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateIssuesDiscussionsNotes_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectNotesApi api = api();
        final GitLabProjectNotesUpdateIssuesDiscussionsNotesPayload payload =
                NotesCatalogFixtures.projectNotesUpdateIssuesDiscussionsNotesPayload();

        final Throwable thrown = catchThrowable(() ->
                api.updateIssuesDiscussionsNotes(value, 3_000_000_000L, "discussion_id", 3_000_000_000L, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateIssuesDiscussionsNotesWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any())).thenReturn(response(200, FileUtils.readString(GitLabNote.class, "note.json")));

        final GitLabNote result = api().updateIssuesDiscussionsNotes(
                        "group/sub/project", 3_000_000_000L, "discussion_id", 3_000_000_000L);
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.note());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "PUT /api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/discussions/discussion_id/notes/3000000000");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void updateIssuesDiscussionsNotesWithoutBody_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updateIssuesDiscussionsNotes(
                        "group/sub/project", 3_000_000_000L, "discussion_id", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateIssuesDiscussionsNotesWithoutBody_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitLabProjectNotesApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.updateIssuesDiscussionsNotes(value, 3_000_000_000L, "discussion_id", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteIssuesDiscussionsNotes_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteIssuesDiscussionsNotes("group/sub/project", 3_000_000_000L, "discussion_id", 3_000_000_000L);

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "DELETE /api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/discussions/discussion_id/notes/3000000000");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteIssuesDiscussionsNotes_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().deleteIssuesDiscussionsNotes(
                        "group/sub/project", 3_000_000_000L, "discussion_id", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deleteIssuesDiscussionsNotes_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectNotesApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.deleteIssuesDiscussionsNotes(value, 3_000_000_000L, "discussion_id", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listSnippetsDiscussionsNotes_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitLabNote.class, "note.json") + "]"));

        final List<GitLabNote> result =
                api().listSnippetsDiscussionsNotes("group/sub/project", 3_000_000_000L, "discussion_id");
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).containsExactly(CommonCatalogFixtures.note());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "GET /api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000/discussions/discussion_id/notes");
        });
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listSnippetsDiscussionsNotes_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectNotesApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listSnippetsDiscussionsNotes(value, 3_000_000_000L, "discussion_id"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createSnippetsDiscussionsNotes_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any())).thenReturn(response(200, FileUtils.readString(GitLabNote.class, "note.json")));

        final GitLabNote result = api().createSnippetsDiscussionsNotes(
                        "group/sub/project",
                        3_000_000_000L,
                        "discussion_id",
                        NotesCatalogFixtures.projectNotesCreateSnippetsDiscussionsNotesPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.note());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "POST /api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000/discussions/discussion_id/notes");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"body\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createSnippetsDiscussionsNotes_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createSnippetsDiscussionsNotes(
                        "group/sub/project",
                        3_000_000_000L,
                        "discussion_id",
                        NotesCatalogFixtures.projectNotesCreateSnippetsDiscussionsNotesPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void createSnippetsDiscussionsNotes_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectNotesApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.createSnippetsDiscussionsNotes("group/sub/project", 3_000_000_000L, "discussion_id", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createSnippetsDiscussionsNotes_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectNotesApi api = api();
        final GitLabProjectNotesCreateSnippetsDiscussionsNotesPayload payload =
                NotesCatalogFixtures.projectNotesCreateSnippetsDiscussionsNotesPayload();

        final Throwable thrown = catchThrowable(
                () -> api.createSnippetsDiscussionsNotes(value, 3_000_000_000L, "discussion_id", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getSnippetsDiscussionsNotes_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any())).thenReturn(response(200, FileUtils.readString(GitLabNote.class, "note.json")));

        final Optional<GitLabNote> result =
                api().getSnippetsDiscussionsNotes("group/sub/project", 3_000_000_000L, "discussion_id", 3_000_000_000L);
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(CommonCatalogFixtures.note());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "GET /api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000/discussions/discussion_id/notes/3000000000");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getSnippetsDiscussionsNotes_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitLabNote> result =
                api().getSnippetsDiscussionsNotes("group/sub/project", 3_000_000_000L, "discussion_id", 3_000_000_000L);

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getSnippetsDiscussionsNotes_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectNotesApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.getSnippetsDiscussionsNotes(value, 3_000_000_000L, "discussion_id", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateSnippetsDiscussionsNotes_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any())).thenReturn(response(200, FileUtils.readString(GitLabNote.class, "note.json")));

        final GitLabNote result = api().updateSnippetsDiscussionsNotes(
                        "group/sub/project",
                        3_000_000_000L,
                        "discussion_id",
                        3_000_000_000L,
                        NotesCatalogFixtures.projectNotesUpdateSnippetsDiscussionsNotesPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.note());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "PUT /api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000/discussions/discussion_id/notes/3000000000");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"body\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updateSnippetsDiscussionsNotes_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updateSnippetsDiscussionsNotes(
                        "group/sub/project",
                        3_000_000_000L,
                        "discussion_id",
                        3_000_000_000L,
                        NotesCatalogFixtures.projectNotesUpdateSnippetsDiscussionsNotesPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void updateSnippetsDiscussionsNotes_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectNotesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.updateSnippetsDiscussionsNotes(
                "group/sub/project", 3_000_000_000L, "discussion_id", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateSnippetsDiscussionsNotes_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectNotesApi api = api();
        final GitLabProjectNotesUpdateSnippetsDiscussionsNotesPayload payload =
                NotesCatalogFixtures.projectNotesUpdateSnippetsDiscussionsNotesPayload();

        final Throwable thrown = catchThrowable(() ->
                api.updateSnippetsDiscussionsNotes(value, 3_000_000_000L, "discussion_id", 3_000_000_000L, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateSnippetsDiscussionsNotesWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any())).thenReturn(response(200, FileUtils.readString(GitLabNote.class, "note.json")));

        final GitLabNote result = api().updateSnippetsDiscussionsNotes(
                        "group/sub/project", 3_000_000_000L, "discussion_id", 3_000_000_000L);
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.note());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "PUT /api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000/discussions/discussion_id/notes/3000000000");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void updateSnippetsDiscussionsNotesWithoutBody_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updateSnippetsDiscussionsNotes(
                        "group/sub/project", 3_000_000_000L, "discussion_id", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateSnippetsDiscussionsNotesWithoutBody_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitLabProjectNotesApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.updateSnippetsDiscussionsNotes(value, 3_000_000_000L, "discussion_id", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteSnippetsDiscussionsNotes_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any())).thenReturn(response(200, FileUtils.readString(GitLabNote.class, "note.json")));

        final Optional<GitLabNote> result = api().deleteSnippetsDiscussionsNotes(
                        "group/sub/project", 3_000_000_000L, "discussion_id", 3_000_000_000L);
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(CommonCatalogFixtures.note());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "DELETE /api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000/discussions/discussion_id/notes/3000000000");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteSnippetsDiscussionsNotes_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().deleteSnippetsDiscussionsNotes(
                        "group/sub/project", 3_000_000_000L, "discussion_id", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void deleteSnippetsDiscussionsNotes_shouldReturnEmpty_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        final Optional<GitLabNote> result = api().deleteSnippetsDiscussionsNotes(
                        "group/sub/project", 3_000_000_000L, "discussion_id", 3_000_000_000L);

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deleteSnippetsDiscussionsNotes_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectNotesApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.deleteSnippetsDiscussionsNotes(value, 3_000_000_000L, "discussion_id", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listRequestsDiscussionsNotes_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitLabNote.class, "note.json") + "]"));

        final List<GitLabNote> result =
                api().listRequestsDiscussionsNotes("group/sub/project", 3_000_000_000L, "discussion_id");
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).containsExactly(CommonCatalogFixtures.note());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "GET /api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/discussions/discussion_id/notes");
        });
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listRequestsDiscussionsNotes_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectNotesApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listRequestsDiscussionsNotes(value, 3_000_000_000L, "discussion_id"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createRequestsDiscussionsNotes_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any())).thenReturn(response(200, FileUtils.readString(GitLabNote.class, "note.json")));

        final GitLabNote result = api().createRequestsDiscussionsNotes(
                        "group/sub/project",
                        3_000_000_000L,
                        "discussion_id",
                        NotesCatalogFixtures.projectNotesCreateRequestsDiscussionsNotesPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.note());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "POST /api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/discussions/discussion_id/notes");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"body\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createRequestsDiscussionsNotes_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createRequestsDiscussionsNotes(
                        "group/sub/project",
                        3_000_000_000L,
                        "discussion_id",
                        NotesCatalogFixtures.projectNotesCreateRequestsDiscussionsNotesPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void createRequestsDiscussionsNotes_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectNotesApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.createRequestsDiscussionsNotes("group/sub/project", 3_000_000_000L, "discussion_id", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createRequestsDiscussionsNotes_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectNotesApi api = api();
        final GitLabProjectNotesCreateRequestsDiscussionsNotesPayload payload =
                NotesCatalogFixtures.projectNotesCreateRequestsDiscussionsNotesPayload();

        final Throwable thrown = catchThrowable(
                () -> api.createRequestsDiscussionsNotes(value, 3_000_000_000L, "discussion_id", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getRequestsDiscussionsNotes_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any())).thenReturn(response(200, FileUtils.readString(GitLabNote.class, "note.json")));

        final Optional<GitLabNote> result =
                api().getRequestsDiscussionsNotes("group/sub/project", 3_000_000_000L, "discussion_id", 3_000_000_000L);
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(CommonCatalogFixtures.note());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "GET /api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/discussions/discussion_id/notes/3000000000");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getRequestsDiscussionsNotes_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitLabNote> result =
                api().getRequestsDiscussionsNotes("group/sub/project", 3_000_000_000L, "discussion_id", 3_000_000_000L);

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getRequestsDiscussionsNotes_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectNotesApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.getRequestsDiscussionsNotes(value, 3_000_000_000L, "discussion_id", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateRequestsDiscussionsNotes_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any())).thenReturn(response(200, FileUtils.readString(GitLabNote.class, "note.json")));

        final GitLabNote result = api().updateRequestsDiscussionsNotes(
                        "group/sub/project",
                        3_000_000_000L,
                        "discussion_id",
                        3_000_000_000L,
                        NotesCatalogFixtures.projectNotesUpdateRequestsDiscussionsNotesPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.note());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "PUT /api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/discussions/discussion_id/notes/3000000000");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"body\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updateRequestsDiscussionsNotes_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updateRequestsDiscussionsNotes(
                        "group/sub/project",
                        3_000_000_000L,
                        "discussion_id",
                        3_000_000_000L,
                        NotesCatalogFixtures.projectNotesUpdateRequestsDiscussionsNotesPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void updateRequestsDiscussionsNotes_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectNotesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.updateRequestsDiscussionsNotes(
                "group/sub/project", 3_000_000_000L, "discussion_id", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateRequestsDiscussionsNotes_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectNotesApi api = api();
        final GitLabProjectNotesUpdateRequestsDiscussionsNotesPayload payload =
                NotesCatalogFixtures.projectNotesUpdateRequestsDiscussionsNotesPayload();

        final Throwable thrown = catchThrowable(() ->
                api.updateRequestsDiscussionsNotes(value, 3_000_000_000L, "discussion_id", 3_000_000_000L, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateRequestsDiscussionsNotesWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any())).thenReturn(response(200, FileUtils.readString(GitLabNote.class, "note.json")));

        final GitLabNote result = api().updateRequestsDiscussionsNotes(
                        "group/sub/project", 3_000_000_000L, "discussion_id", 3_000_000_000L);
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.note());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "PUT /api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/discussions/discussion_id/notes/3000000000");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void updateRequestsDiscussionsNotesWithoutBody_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updateRequestsDiscussionsNotes(
                        "group/sub/project", 3_000_000_000L, "discussion_id", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateRequestsDiscussionsNotesWithoutBody_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitLabProjectNotesApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.updateRequestsDiscussionsNotes(value, 3_000_000_000L, "discussion_id", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteRequestsDiscussionsNotes_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any())).thenReturn(response(200, FileUtils.readString(GitLabNote.class, "note.json")));

        final Optional<GitLabNote> result = api().deleteRequestsDiscussionsNotes(
                        "group/sub/project", 3_000_000_000L, "discussion_id", 3_000_000_000L);
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(CommonCatalogFixtures.note());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "DELETE /api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/discussions/discussion_id/notes/3000000000");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteRequestsDiscussionsNotes_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().deleteRequestsDiscussionsNotes(
                        "group/sub/project", 3_000_000_000L, "discussion_id", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void deleteRequestsDiscussionsNotes_shouldReturnEmpty_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        final Optional<GitLabNote> result = api().deleteRequestsDiscussionsNotes(
                        "group/sub/project", 3_000_000_000L, "discussion_id", 3_000_000_000L);

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deleteRequestsDiscussionsNotes_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectNotesApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.deleteRequestsDiscussionsNotes(value, 3_000_000_000L, "discussion_id", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }
}
