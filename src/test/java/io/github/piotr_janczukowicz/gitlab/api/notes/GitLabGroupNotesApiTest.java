package io.github.piotr_janczukowicz.gitlab.api.notes;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.gitlab.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabAwardEmoji;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabNote;
import io.github.piotr_janczukowicz.gitlab.client.GitLabTier;
import io.github.piotr_janczukowicz.gitlab.client.exception.GitLabNotFoundException;
import io.github.piotr_janczukowicz.gitlab.client.exception.GitLabTierException;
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
class GitLabGroupNotesApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitLabGroupNotesApi api() {
        return new GitLabGroupNotesApi(GitLabApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitLabGroupNotesApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void listEpicsNotes_shouldRefuse_whenTheTierIsTooLow() {
        final GitLabGroupNotesApi lowTier =
                new GitLabGroupNotesApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.listEpicsNotes("group/sub/project", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitLabTierException.class);
    }

    @Test
    void listEpicsNotes_shouldSendNoRequest_whenTheTierIsTooLow() throws Exception {
        final GitLabGroupNotesApi lowTier =
                new GitLabGroupNotesApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.listEpicsNotes("group/sub/project", 3_000_000_000L));

        GitLabApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void listEpicsNotes_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitLabNote.class, "note.json") + "]"));

        final GitLabPage<GitLabNote> page = api().listEpicsNotes("group/sub/project", 3_000_000_000L);
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.note());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/notes");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listEpicsNotes_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitLabNote.class, "note.json") + "]"));

        final GitLabPage<GitLabNote> page = api().listEpicsNotes(
                        "group/sub/project", 3_000_000_000L, NotesCatalogFixtures.groupNotesListEpicsNotesFilter());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.note());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/notes");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("order_by", "created_at");
        });
    }

    @Test
    void listEpicsNotes_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitLabNote.class, "note.json") + "]"));

        final GitLabPage<GitLabNote> page =
                api().listEpicsNotes("group/sub/project", 3_000_000_000L, GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.note());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/notes");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listEpicsNotes_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitLabNote.class, "note.json") + "]"));

        final GitLabPage<GitLabNote> page = api().listEpicsNotes(
                        "group/sub/project",
                        3_000_000_000L,
                        NotesCatalogFixtures.groupNotesListEpicsNotesFilter(),
                        GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.note());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/notes");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("order_by", "created_at");
        });
    }

    @Test
    void listEpicsNotes_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitLabGroupNotesApi api = api();

        final Throwable thrown = catchThrowable(() ->
                api.listEpicsNotes("group/sub/project", 3_000_000_000L, (GitLabGroupNotesListEpicsNotesFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listEpicsNotes_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitLabGroupNotesApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listEpicsNotes("group/sub/project", 3_000_000_000L, (GitLabPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listEpicsNotes_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitLabGroupNotesApi api = api();
        final GitLabPageRequest request = GitLabKeysetRequest.of("id", "asc");

        final Throwable thrown = catchThrowable(() -> api.listEpicsNotes("group/sub/project", 3_000_000_000L, request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a KEYSET page request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listEpicsNotes_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabGroupNotesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listEpicsNotes(value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createEpicsNotes_shouldRefuse_whenTheTierIsTooLow() {
        final GitLabGroupNotesApi lowTier =
                new GitLabGroupNotesApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.createEpicsNotes(
                "group/sub/project", 3_000_000_000L, NotesCatalogFixtures.groupNotesCreateEpicsNotesPayload()));

        assertThat(thrown).isInstanceOf(GitLabTierException.class);
    }

    @Test
    void createEpicsNotes_shouldSendNoRequest_whenTheTierIsTooLow() throws Exception {
        final GitLabGroupNotesApi lowTier =
                new GitLabGroupNotesApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.createEpicsNotes(
                "group/sub/project", 3_000_000_000L, NotesCatalogFixtures.groupNotesCreateEpicsNotesPayload()));

        GitLabApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void createEpicsNotes_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any())).thenReturn(response(200, FileUtils.readString(GitLabNote.class, "note.json")));

        final GitLabNote result = api().createEpicsNotes(
                        "group/sub/project", 3_000_000_000L, NotesCatalogFixtures.groupNotesCreateEpicsNotesPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.note());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("POST /api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/notes");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"body\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createEpicsNotes_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createEpicsNotes(
                        "group/sub/project", 3_000_000_000L, NotesCatalogFixtures.groupNotesCreateEpicsNotesPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void createEpicsNotes_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabGroupNotesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createEpicsNotes("group/sub/project", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createEpicsNotes_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabGroupNotesApi api = api();
        final GitLabGroupNotesCreateEpicsNotesPayload payload =
                NotesCatalogFixtures.groupNotesCreateEpicsNotesPayload();

        final Throwable thrown = catchThrowable(() -> api.createEpicsNotes(value, 3_000_000_000L, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getEpicsNotes_shouldRefuse_whenTheTierIsTooLow() {
        final GitLabGroupNotesApi lowTier =
                new GitLabGroupNotesApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown =
                catchThrowable(() -> lowTier.getEpicsNotes("group/sub/project", 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitLabTierException.class);
    }

    @Test
    void getEpicsNotes_shouldSendNoRequest_whenTheTierIsTooLow() throws Exception {
        final GitLabGroupNotesApi lowTier =
                new GitLabGroupNotesApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown =
                catchThrowable(() -> lowTier.getEpicsNotes("group/sub/project", 3_000_000_000L, 3_000_000_000L));

        GitLabApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getEpicsNotes_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any())).thenReturn(response(200, FileUtils.readString(GitLabNote.class, "note.json")));

        final Optional<GitLabNote> result = api().getEpicsNotes("group/sub/project", 3_000_000_000L, 3_000_000_000L);
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(CommonCatalogFixtures.note());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/notes/3000000000");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getEpicsNotes_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitLabNote> result = api().getEpicsNotes("group/sub/project", 3_000_000_000L, 3_000_000_000L);

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getEpicsNotes_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabGroupNotesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getEpicsNotes(value, 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateEpicsNotes_shouldRefuse_whenTheTierIsTooLow() {
        final GitLabGroupNotesApi lowTier =
                new GitLabGroupNotesApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.updateEpicsNotes(
                "group/sub/project",
                3_000_000_000L,
                3_000_000_000L,
                NotesCatalogFixtures.groupNotesUpdateEpicsNotesPayload()));

        assertThat(thrown).isInstanceOf(GitLabTierException.class);
    }

    @Test
    void updateEpicsNotes_shouldSendNoRequest_whenTheTierIsTooLow() throws Exception {
        final GitLabGroupNotesApi lowTier =
                new GitLabGroupNotesApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.updateEpicsNotes(
                "group/sub/project",
                3_000_000_000L,
                3_000_000_000L,
                NotesCatalogFixtures.groupNotesUpdateEpicsNotesPayload()));

        GitLabApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void updateEpicsNotes_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any())).thenReturn(response(200, FileUtils.readString(GitLabNote.class, "note.json")));

        final GitLabNote result = api().updateEpicsNotes(
                        "group/sub/project",
                        3_000_000_000L,
                        3_000_000_000L,
                        NotesCatalogFixtures.groupNotesUpdateEpicsNotesPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.note());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/notes/3000000000");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"body\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updateEpicsNotes_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updateEpicsNotes(
                        "group/sub/project",
                        3_000_000_000L,
                        3_000_000_000L,
                        NotesCatalogFixtures.groupNotesUpdateEpicsNotesPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void updateEpicsNotes_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabGroupNotesApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.updateEpicsNotes("group/sub/project", 3_000_000_000L, 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateEpicsNotes_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabGroupNotesApi api = api();
        final GitLabGroupNotesUpdateEpicsNotesPayload payload =
                NotesCatalogFixtures.groupNotesUpdateEpicsNotesPayload();

        final Throwable thrown =
                catchThrowable(() -> api.updateEpicsNotes(value, 3_000_000_000L, 3_000_000_000L, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateEpicsNotesWithoutBody_shouldRefuse_whenTheTierIsTooLow() {
        final GitLabGroupNotesApi lowTier =
                new GitLabGroupNotesApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown =
                catchThrowable(() -> lowTier.updateEpicsNotes("group/sub/project", 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitLabTierException.class);
    }

    @Test
    void updateEpicsNotesWithoutBody_shouldSendNoRequest_whenTheTierIsTooLow() throws Exception {
        final GitLabGroupNotesApi lowTier =
                new GitLabGroupNotesApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown =
                catchThrowable(() -> lowTier.updateEpicsNotes("group/sub/project", 3_000_000_000L, 3_000_000_000L));

        GitLabApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void updateEpicsNotesWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any())).thenReturn(response(200, FileUtils.readString(GitLabNote.class, "note.json")));

        final GitLabNote result = api().updateEpicsNotes("group/sub/project", 3_000_000_000L, 3_000_000_000L);
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.note());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/notes/3000000000");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void updateEpicsNotesWithoutBody_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().updateEpicsNotes("group/sub/project", 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateEpicsNotesWithoutBody_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabGroupNotesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.updateEpicsNotes(value, 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteEpicsNotes_shouldRefuse_whenTheTierIsTooLow() {
        final GitLabGroupNotesApi lowTier =
                new GitLabGroupNotesApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown =
                catchThrowable(() -> lowTier.deleteEpicsNotes("group/sub/project", 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitLabTierException.class);
    }

    @Test
    void deleteEpicsNotes_shouldSendNoRequest_whenTheTierIsTooLow() throws Exception {
        final GitLabGroupNotesApi lowTier =
                new GitLabGroupNotesApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown =
                catchThrowable(() -> lowTier.deleteEpicsNotes("group/sub/project", 3_000_000_000L, 3_000_000_000L));

        GitLabApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void deleteEpicsNotes_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any())).thenReturn(response(200, FileUtils.readString(GitLabNote.class, "note.json")));

        final Optional<GitLabNote> result = api().deleteEpicsNotes("group/sub/project", 3_000_000_000L, 3_000_000_000L);
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(CommonCatalogFixtures.note());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("DELETE /api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/notes/3000000000");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteEpicsNotes_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().deleteEpicsNotes("group/sub/project", 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void deleteEpicsNotes_shouldReturnEmpty_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        final Optional<GitLabNote> result = api().deleteEpicsNotes("group/sub/project", 3_000_000_000L, 3_000_000_000L);

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deleteEpicsNotes_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabGroupNotesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.deleteEpicsNotes(value, 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listWikiPagesNotes_shouldRefuse_whenTheTierIsTooLow() {
        final GitLabGroupNotesApi lowTier =
                new GitLabGroupNotesApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.listWikiPagesNotes("group/sub/project", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitLabTierException.class);
    }

    @Test
    void listWikiPagesNotes_shouldSendNoRequest_whenTheTierIsTooLow() throws Exception {
        final GitLabGroupNotesApi lowTier =
                new GitLabGroupNotesApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.listWikiPagesNotes("group/sub/project", 3_000_000_000L));

        GitLabApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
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
                    .isEqualTo("GET /api/v4/groups/group%2Fsub%2Fproject/wiki_pages/3000000000/notes");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listWikiPagesNotes_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitLabNote.class, "note.json") + "]"));

        final GitLabPage<GitLabNote> page = api().listWikiPagesNotes(
                        "group/sub/project", 3_000_000_000L, NotesCatalogFixtures.groupNotesListWikiPagesNotesFilter());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.note());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/groups/group%2Fsub%2Fproject/wiki_pages/3000000000/notes");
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
                    .isEqualTo("GET /api/v4/groups/group%2Fsub%2Fproject/wiki_pages/3000000000/notes");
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
                        NotesCatalogFixtures.groupNotesListWikiPagesNotesFilter(),
                        GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.note());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/groups/group%2Fsub%2Fproject/wiki_pages/3000000000/notes");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("order_by", "created_at");
        });
    }

    @Test
    void listWikiPagesNotes_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitLabGroupNotesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listWikiPagesNotes(
                "group/sub/project", 3_000_000_000L, (GitLabGroupNotesListWikiPagesNotesFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listWikiPagesNotes_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitLabGroupNotesApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.listWikiPagesNotes("group/sub/project", 3_000_000_000L, (GitLabPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listWikiPagesNotes_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitLabGroupNotesApi api = api();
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
        final GitLabGroupNotesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listWikiPagesNotes(value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createWikiPagesNote_shouldRefuse_whenTheTierIsTooLow() {
        final GitLabGroupNotesApi lowTier =
                new GitLabGroupNotesApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.createWikiPagesNote(
                "group/sub/project", 3_000_000_000L, NotesCatalogFixtures.groupNotesCreateWikiPagesNotePayload()));

        assertThat(thrown).isInstanceOf(GitLabTierException.class);
    }

    @Test
    void createWikiPagesNote_shouldSendNoRequest_whenTheTierIsTooLow() throws Exception {
        final GitLabGroupNotesApi lowTier =
                new GitLabGroupNotesApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.createWikiPagesNote(
                "group/sub/project", 3_000_000_000L, NotesCatalogFixtures.groupNotesCreateWikiPagesNotePayload()));

        GitLabApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void createWikiPagesNote_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any())).thenReturn(response(200, FileUtils.readString(GitLabNote.class, "note.json")));

        final GitLabNote result = api().createWikiPagesNote(
                        "group/sub/project",
                        3_000_000_000L,
                        NotesCatalogFixtures.groupNotesCreateWikiPagesNotePayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.note());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("POST /api/v4/groups/group%2Fsub%2Fproject/wiki_pages/3000000000/notes");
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
                        NotesCatalogFixtures.groupNotesCreateWikiPagesNotePayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void createWikiPagesNote_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabGroupNotesApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.createWikiPagesNote("group/sub/project", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createWikiPagesNote_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabGroupNotesApi api = api();
        final GitLabGroupNotesCreateWikiPagesNotePayload payload =
                NotesCatalogFixtures.groupNotesCreateWikiPagesNotePayload();

        final Throwable thrown = catchThrowable(() -> api.createWikiPagesNote(value, 3_000_000_000L, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getWikiPagesNote_shouldRefuse_whenTheTierIsTooLow() {
        final GitLabGroupNotesApi lowTier =
                new GitLabGroupNotesApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown =
                catchThrowable(() -> lowTier.getWikiPagesNote("group/sub/project", 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitLabTierException.class);
    }

    @Test
    void getWikiPagesNote_shouldSendNoRequest_whenTheTierIsTooLow() throws Exception {
        final GitLabGroupNotesApi lowTier =
                new GitLabGroupNotesApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown =
                catchThrowable(() -> lowTier.getWikiPagesNote("group/sub/project", 3_000_000_000L, 3_000_000_000L));

        GitLabApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getWikiPagesNote_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any())).thenReturn(response(200, FileUtils.readString(GitLabNote.class, "note.json")));

        final Optional<GitLabNote> result = api().getWikiPagesNote("group/sub/project", 3_000_000_000L, 3_000_000_000L);
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(CommonCatalogFixtures.note());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/groups/group%2Fsub%2Fproject/wiki_pages/3000000000/notes/3000000000");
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
        final GitLabGroupNotesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getWikiPagesNote(value, 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateWikiPagesNote_shouldRefuse_whenTheTierIsTooLow() {
        final GitLabGroupNotesApi lowTier =
                new GitLabGroupNotesApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.updateWikiPagesNote(
                "group/sub/project",
                3_000_000_000L,
                3_000_000_000L,
                NotesCatalogFixtures.groupNotesUpdateWikiPagesNotePayload()));

        assertThat(thrown).isInstanceOf(GitLabTierException.class);
    }

    @Test
    void updateWikiPagesNote_shouldSendNoRequest_whenTheTierIsTooLow() throws Exception {
        final GitLabGroupNotesApi lowTier =
                new GitLabGroupNotesApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.updateWikiPagesNote(
                "group/sub/project",
                3_000_000_000L,
                3_000_000_000L,
                NotesCatalogFixtures.groupNotesUpdateWikiPagesNotePayload()));

        GitLabApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void updateWikiPagesNote_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any())).thenReturn(response(200, FileUtils.readString(GitLabNote.class, "note.json")));

        final GitLabNote result = api().updateWikiPagesNote(
                        "group/sub/project",
                        3_000_000_000L,
                        3_000_000_000L,
                        NotesCatalogFixtures.groupNotesUpdateWikiPagesNotePayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.note());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/groups/group%2Fsub%2Fproject/wiki_pages/3000000000/notes/3000000000");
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
                        NotesCatalogFixtures.groupNotesUpdateWikiPagesNotePayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void updateWikiPagesNote_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabGroupNotesApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.updateWikiPagesNote("group/sub/project", 3_000_000_000L, 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateWikiPagesNote_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabGroupNotesApi api = api();
        final GitLabGroupNotesUpdateWikiPagesNotePayload payload =
                NotesCatalogFixtures.groupNotesUpdateWikiPagesNotePayload();

        final Throwable thrown =
                catchThrowable(() -> api.updateWikiPagesNote(value, 3_000_000_000L, 3_000_000_000L, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateWikiPagesNoteWithoutBody_shouldRefuse_whenTheTierIsTooLow() {
        final GitLabGroupNotesApi lowTier =
                new GitLabGroupNotesApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown =
                catchThrowable(() -> lowTier.updateWikiPagesNote("group/sub/project", 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitLabTierException.class);
    }

    @Test
    void updateWikiPagesNoteWithoutBody_shouldSendNoRequest_whenTheTierIsTooLow() throws Exception {
        final GitLabGroupNotesApi lowTier =
                new GitLabGroupNotesApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown =
                catchThrowable(() -> lowTier.updateWikiPagesNote("group/sub/project", 3_000_000_000L, 3_000_000_000L));

        GitLabApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void updateWikiPagesNoteWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any())).thenReturn(response(200, FileUtils.readString(GitLabNote.class, "note.json")));

        final GitLabNote result = api().updateWikiPagesNote("group/sub/project", 3_000_000_000L, 3_000_000_000L);
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.note());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/groups/group%2Fsub%2Fproject/wiki_pages/3000000000/notes/3000000000");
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
        final GitLabGroupNotesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.updateWikiPagesNote(value, 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteWikiPagesNote_shouldRefuse_whenTheTierIsTooLow() {
        final GitLabGroupNotesApi lowTier =
                new GitLabGroupNotesApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown =
                catchThrowable(() -> lowTier.deleteWikiPagesNote("group/sub/project", 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitLabTierException.class);
    }

    @Test
    void deleteWikiPagesNote_shouldSendNoRequest_whenTheTierIsTooLow() throws Exception {
        final GitLabGroupNotesApi lowTier =
                new GitLabGroupNotesApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown =
                catchThrowable(() -> lowTier.deleteWikiPagesNote("group/sub/project", 3_000_000_000L, 3_000_000_000L));

        GitLabApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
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
                    .isEqualTo("DELETE /api/v4/groups/group%2Fsub%2Fproject/wiki_pages/3000000000/notes/3000000000");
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
        final GitLabGroupNotesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.deleteWikiPagesNote(value, 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listDiscussionsNotes_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitLabNote.class, "note.json") + "]"));

        final List<GitLabNote> result =
                api().listDiscussionsNotes("group/sub/project", 3_000_000_000L, "discussion_id");
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).containsExactly(CommonCatalogFixtures.note());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "GET /api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/discussions/discussion_id/notes");
        });
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listDiscussionsNotes_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabGroupNotesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listDiscussionsNotes(value, 3_000_000_000L, "discussion_id"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createDiscussionsNotes_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any())).thenReturn(response(200, FileUtils.readString(GitLabNote.class, "note.json")));

        final GitLabNote result = api().createDiscussionsNotes(
                        "group/sub/project",
                        3_000_000_000L,
                        "discussion_id",
                        NotesCatalogFixtures.groupNotesCreateDiscussionsNotesPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.note());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "POST /api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/discussions/discussion_id/notes");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"body\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createDiscussionsNotes_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createDiscussionsNotes(
                        "group/sub/project",
                        3_000_000_000L,
                        "discussion_id",
                        NotesCatalogFixtures.groupNotesCreateDiscussionsNotesPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void createDiscussionsNotes_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabGroupNotesApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.createDiscussionsNotes("group/sub/project", 3_000_000_000L, "discussion_id", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createDiscussionsNotes_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabGroupNotesApi api = api();
        final GitLabGroupNotesCreateDiscussionsNotesPayload payload =
                NotesCatalogFixtures.groupNotesCreateDiscussionsNotesPayload();

        final Throwable thrown =
                catchThrowable(() -> api.createDiscussionsNotes(value, 3_000_000_000L, "discussion_id", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getDiscussionsNotes_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any())).thenReturn(response(200, FileUtils.readString(GitLabNote.class, "note.json")));

        final Optional<GitLabNote> result =
                api().getDiscussionsNotes("group/sub/project", 3_000_000_000L, "discussion_id", 3_000_000_000L);
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(CommonCatalogFixtures.note());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "GET /api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/discussions/discussion_id/notes/3000000000");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getDiscussionsNotes_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitLabNote> result =
                api().getDiscussionsNotes("group/sub/project", 3_000_000_000L, "discussion_id", 3_000_000_000L);

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getDiscussionsNotes_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabGroupNotesApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.getDiscussionsNotes(value, 3_000_000_000L, "discussion_id", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateDiscussionsNotes_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any())).thenReturn(response(200, FileUtils.readString(GitLabNote.class, "note.json")));

        final GitLabNote result = api().updateDiscussionsNotes(
                        "group/sub/project",
                        3_000_000_000L,
                        "discussion_id",
                        3_000_000_000L,
                        NotesCatalogFixtures.groupNotesUpdateDiscussionsNotesPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.note());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "PUT /api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/discussions/discussion_id/notes/3000000000");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"body\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updateDiscussionsNotes_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updateDiscussionsNotes(
                        "group/sub/project",
                        3_000_000_000L,
                        "discussion_id",
                        3_000_000_000L,
                        NotesCatalogFixtures.groupNotesUpdateDiscussionsNotesPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void updateDiscussionsNotes_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabGroupNotesApi api = api();

        final Throwable thrown = catchThrowable(() ->
                api.updateDiscussionsNotes("group/sub/project", 3_000_000_000L, "discussion_id", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateDiscussionsNotes_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabGroupNotesApi api = api();
        final GitLabGroupNotesUpdateDiscussionsNotesPayload payload =
                NotesCatalogFixtures.groupNotesUpdateDiscussionsNotesPayload();

        final Throwable thrown = catchThrowable(
                () -> api.updateDiscussionsNotes(value, 3_000_000_000L, "discussion_id", 3_000_000_000L, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateDiscussionsNotesWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any())).thenReturn(response(200, FileUtils.readString(GitLabNote.class, "note.json")));

        final GitLabNote result =
                api().updateDiscussionsNotes("group/sub/project", 3_000_000_000L, "discussion_id", 3_000_000_000L);
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.note());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "PUT /api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/discussions/discussion_id/notes/3000000000");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void updateDiscussionsNotesWithoutBody_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() ->
                api().updateDiscussionsNotes("group/sub/project", 3_000_000_000L, "discussion_id", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateDiscussionsNotesWithoutBody_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabGroupNotesApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.updateDiscussionsNotes(value, 3_000_000_000L, "discussion_id", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteDiscussionsNotes_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any())).thenReturn(response(200, FileUtils.readString(GitLabNote.class, "note.json")));

        final Optional<GitLabNote> result =
                api().deleteDiscussionsNotes("group/sub/project", 3_000_000_000L, "discussion_id", 3_000_000_000L);
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(CommonCatalogFixtures.note());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "DELETE /api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/discussions/discussion_id/notes/3000000000");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteDiscussionsNotes_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() ->
                api().deleteDiscussionsNotes("group/sub/project", 3_000_000_000L, "discussion_id", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void deleteDiscussionsNotes_shouldReturnEmpty_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        final Optional<GitLabNote> result =
                api().deleteDiscussionsNotes("group/sub/project", 3_000_000_000L, "discussion_id", 3_000_000_000L);

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deleteDiscussionsNotes_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabGroupNotesApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.deleteDiscussionsNotes(value, 3_000_000_000L, "discussion_id", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listAwardEmoji_shouldRefuse_whenTheTierIsTooLow() {
        final GitLabGroupNotesApi lowTier =
                new GitLabGroupNotesApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown =
                catchThrowable(() -> lowTier.listAwardEmoji("group/sub/project", 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitLabTierException.class);
    }

    @Test
    void listAwardEmoji_shouldSendNoRequest_whenTheTierIsTooLow() throws Exception {
        final GitLabGroupNotesApi lowTier =
                new GitLabGroupNotesApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown =
                catchThrowable(() -> lowTier.listAwardEmoji("group/sub/project", 3_000_000_000L, 3_000_000_000L));

        GitLabApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void listAwardEmoji_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, "[" + FileUtils.readString(GitLabAwardEmoji.class, "award-emoji.json") + "]"));

        final GitLabPage<GitLabAwardEmoji> page =
                api().listAwardEmoji("group/sub/project", 3_000_000_000L, 3_000_000_000L);
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.awardEmoji());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "GET /api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/notes/3000000000/award_emoji");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listAwardEmoji_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, "[" + FileUtils.readString(GitLabAwardEmoji.class, "award-emoji.json") + "]"));

        final GitLabPage<GitLabAwardEmoji> page = api().listAwardEmoji(
                        "group/sub/project", 3_000_000_000L, 3_000_000_000L, GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.awardEmoji());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "GET /api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/notes/3000000000/award_emoji");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listAwardEmoji_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitLabGroupNotesApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listAwardEmoji("group/sub/project", 3_000_000_000L, 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listAwardEmoji_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitLabGroupNotesApi api = api();
        final GitLabPageRequest request = GitLabKeysetRequest.of("id", "asc");

        final Throwable thrown =
                catchThrowable(() -> api.listAwardEmoji("group/sub/project", 3_000_000_000L, 3_000_000_000L, request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a KEYSET page request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listAwardEmoji_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabGroupNotesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listAwardEmoji(value, 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createAwardEmoji_shouldRefuse_whenTheTierIsTooLow() {
        final GitLabGroupNotesApi lowTier =
                new GitLabGroupNotesApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.createAwardEmoji(
                "group/sub/project",
                3_000_000_000L,
                3_000_000_000L,
                NotesCatalogFixtures.groupNotesCreateAwardEmojiPayload()));

        assertThat(thrown).isInstanceOf(GitLabTierException.class);
    }

    @Test
    void createAwardEmoji_shouldSendNoRequest_whenTheTierIsTooLow() throws Exception {
        final GitLabGroupNotesApi lowTier =
                new GitLabGroupNotesApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.createAwardEmoji(
                "group/sub/project",
                3_000_000_000L,
                3_000_000_000L,
                NotesCatalogFixtures.groupNotesCreateAwardEmojiPayload()));

        GitLabApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void createAwardEmoji_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitLabAwardEmoji.class, "award-emoji.json")));

        final GitLabAwardEmoji result = api().createAwardEmoji(
                        "group/sub/project",
                        3_000_000_000L,
                        3_000_000_000L,
                        NotesCatalogFixtures.groupNotesCreateAwardEmojiPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.awardEmoji());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "POST /api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/notes/3000000000/award_emoji");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"name\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createAwardEmoji_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createAwardEmoji(
                        "group/sub/project",
                        3_000_000_000L,
                        3_000_000_000L,
                        NotesCatalogFixtures.groupNotesCreateAwardEmojiPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void createAwardEmoji_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabGroupNotesApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.createAwardEmoji("group/sub/project", 3_000_000_000L, 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createAwardEmoji_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabGroupNotesApi api = api();
        final GitLabGroupNotesCreateAwardEmojiPayload payload =
                NotesCatalogFixtures.groupNotesCreateAwardEmojiPayload();

        final Throwable thrown =
                catchThrowable(() -> api.createAwardEmoji(value, 3_000_000_000L, 3_000_000_000L, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getAwardEmoji_shouldRefuse_whenTheTierIsTooLow() {
        final GitLabGroupNotesApi lowTier =
                new GitLabGroupNotesApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(
                () -> lowTier.getAwardEmoji("group/sub/project", 3_000_000_000L, 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitLabTierException.class);
    }

    @Test
    void getAwardEmoji_shouldSendNoRequest_whenTheTierIsTooLow() throws Exception {
        final GitLabGroupNotesApi lowTier =
                new GitLabGroupNotesApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(
                () -> lowTier.getAwardEmoji("group/sub/project", 3_000_000_000L, 3_000_000_000L, 3_000_000_000L));

        GitLabApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getAwardEmoji_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitLabAwardEmoji.class, "award-emoji.json")));

        final Optional<GitLabAwardEmoji> result =
                api().getAwardEmoji("group/sub/project", 3_000_000_000L, 3_000_000_000L, 3_000_000_000L);
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(CommonCatalogFixtures.awardEmoji());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "GET /api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/notes/3000000000/award_emoji/3000000000");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getAwardEmoji_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitLabAwardEmoji> result =
                api().getAwardEmoji("group/sub/project", 3_000_000_000L, 3_000_000_000L, 3_000_000_000L);

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getAwardEmoji_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabGroupNotesApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.getAwardEmoji(value, 3_000_000_000L, 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteAwardEmoji_shouldRefuse_whenTheTierIsTooLow() {
        final GitLabGroupNotesApi lowTier =
                new GitLabGroupNotesApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(
                () -> lowTier.deleteAwardEmoji("group/sub/project", 3_000_000_000L, 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitLabTierException.class);
    }

    @Test
    void deleteAwardEmoji_shouldSendNoRequest_whenTheTierIsTooLow() throws Exception {
        final GitLabGroupNotesApi lowTier =
                new GitLabGroupNotesApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(
                () -> lowTier.deleteAwardEmoji("group/sub/project", 3_000_000_000L, 3_000_000_000L, 3_000_000_000L));

        GitLabApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void deleteAwardEmoji_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteAwardEmoji("group/sub/project", 3_000_000_000L, 3_000_000_000L, 3_000_000_000L);

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "DELETE /api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/notes/3000000000/award_emoji/3000000000");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteAwardEmoji_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().deleteAwardEmoji("group/sub/project", 3_000_000_000L, 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deleteAwardEmoji_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabGroupNotesApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.deleteAwardEmoji(value, 3_000_000_000L, 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }
}
