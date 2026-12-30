package io.github.piotr_janczukowicz.gitlab.api.workitems;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.gitlab.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabAwardEmoji;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabDiscussion;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabMergeRequestBasic;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabNote;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabResourceLabelEvent;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabTodo;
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
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

@UnitTest
class GitLabProjectWorkItemsApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitLabProjectWorkItemsApi api() {
        return new GitLabProjectWorkItemsApi(GitLabApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitLabProjectWorkItemsApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void listWorkItemsFeatureFlags_shouldRefuse_whenTheTierIsTooLow() {
        final GitLabProjectWorkItemsApi lowTier =
                new GitLabProjectWorkItemsApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown =
                catchThrowable(() -> lowTier.listWorkItemsFeatureFlags("group/sub/project", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitLabTierException.class);
    }

    @Test
    void listWorkItemsFeatureFlags_shouldSendNoRequest_whenTheTierIsTooLow() throws Exception {
        final GitLabProjectWorkItemsApi lowTier =
                new GitLabProjectWorkItemsApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown =
                catchThrowable(() -> lowTier.listWorkItemsFeatureFlags("group/sub/project", 3_000_000_000L));

        GitLabApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void listWorkItemsFeatureFlags_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitLabWorkItemsFeaturesFeatureFlag.class,
                                        "work-items-features-feature-flag.json")
                                + "]"));

        final GitLabPage<GitLabWorkItemsFeaturesFeatureFlag> page =
                api().listWorkItemsFeatureFlags("group/sub/project", 3_000_000_000L);
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(WorkItemsCatalogFixtures.workItemsFeaturesFeatureFlag());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/feature_flags");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listWorkItemsFeatureFlags_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitLabWorkItemsFeaturesFeatureFlag.class,
                                        "work-items-features-feature-flag.json")
                                + "]"));

        final GitLabPage<GitLabWorkItemsFeaturesFeatureFlag> page = api().listWorkItemsFeatureFlags(
                        "group/sub/project",
                        3_000_000_000L,
                        WorkItemsCatalogFixtures.projectWorkItemsListWorkItemsFeatureFlagsFilter());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(WorkItemsCatalogFixtures.workItemsFeaturesFeatureFlag());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/feature_flags");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("cursor", "cursor");
        });
    }

    @Test
    void listWorkItemsFeatureFlags_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitLabWorkItemsFeaturesFeatureFlag.class,
                                        "work-items-features-feature-flag.json")
                                + "]"));

        final GitLabPage<GitLabWorkItemsFeaturesFeatureFlag> page =
                api().listWorkItemsFeatureFlags("group/sub/project", 3_000_000_000L, GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(WorkItemsCatalogFixtures.workItemsFeaturesFeatureFlag());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/feature_flags");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listWorkItemsFeatureFlags_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitLabWorkItemsFeaturesFeatureFlag.class,
                                        "work-items-features-feature-flag.json")
                                + "]"));

        final GitLabPage<GitLabWorkItemsFeaturesFeatureFlag> page = api().listWorkItemsFeatureFlags(
                        "group/sub/project",
                        3_000_000_000L,
                        WorkItemsCatalogFixtures.projectWorkItemsListWorkItemsFeatureFlagsFilter(),
                        GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(WorkItemsCatalogFixtures.workItemsFeaturesFeatureFlag());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/feature_flags");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("cursor", "cursor");
        });
    }

    @Test
    void listWorkItemsFeatureFlags_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitLabProjectWorkItemsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listWorkItemsFeatureFlags(
                "group/sub/project", 3_000_000_000L, (GitLabProjectWorkItemsListWorkItemsFeatureFlagsFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listWorkItemsFeatureFlags_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitLabProjectWorkItemsApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.listWorkItemsFeatureFlags("group/sub/project", 3_000_000_000L, (GitLabPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listWorkItemsFeatureFlags_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitLabProjectWorkItemsApi api = api();
        final GitLabPageRequest request = GitLabKeysetRequest.of("id", "asc");

        final Throwable thrown =
                catchThrowable(() -> api.listWorkItemsFeatureFlags("group/sub/project", 3_000_000_000L, request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a KEYSET page request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listWorkItemsFeatureFlags_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectWorkItemsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listWorkItemsFeatureFlags(value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listWorkItemsEmailParticipants_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitLabWorkItemsEmailParticipant.class, "work-items-email-participant.json")
                                + "]"));

        final GitLabPage<GitLabWorkItemsEmailParticipant> page =
                api().listWorkItemsEmailParticipants("group/sub/project", 3_000_000_000L);
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(WorkItemsCatalogFixtures.workItemsEmailParticipant());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/email_participants");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listWorkItemsEmailParticipants_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitLabWorkItemsEmailParticipant.class, "work-items-email-participant.json")
                                + "]"));

        final GitLabPage<GitLabWorkItemsEmailParticipant> page = api().listWorkItemsEmailParticipants(
                        "group/sub/project",
                        3_000_000_000L,
                        WorkItemsCatalogFixtures.projectWorkItemsListWorkItemsEmailParticipantsFilter());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(WorkItemsCatalogFixtures.workItemsEmailParticipant());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/email_participants");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("fields", "fields");
        });
    }

    @Test
    void listWorkItemsEmailParticipants_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitLabWorkItemsEmailParticipant.class, "work-items-email-participant.json")
                                + "]"));

        final GitLabPage<GitLabWorkItemsEmailParticipant> page = api().listWorkItemsEmailParticipants(
                        "group/sub/project", 3_000_000_000L, GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(WorkItemsCatalogFixtures.workItemsEmailParticipant());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/email_participants");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listWorkItemsEmailParticipants_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitLabWorkItemsEmailParticipant.class, "work-items-email-participant.json")
                                + "]"));

        final GitLabPage<GitLabWorkItemsEmailParticipant> page = api().listWorkItemsEmailParticipants(
                        "group/sub/project",
                        3_000_000_000L,
                        WorkItemsCatalogFixtures.projectWorkItemsListWorkItemsEmailParticipantsFilter(),
                        GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(WorkItemsCatalogFixtures.workItemsEmailParticipant());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/email_participants");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("fields", "fields");
        });
    }

    @Test
    void listWorkItemsEmailParticipants_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitLabProjectWorkItemsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listWorkItemsEmailParticipants(
                "group/sub/project", 3_000_000_000L, (GitLabProjectWorkItemsListWorkItemsEmailParticipantsFilter)
                        null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listWorkItemsEmailParticipants_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitLabProjectWorkItemsApi api = api();

        final Throwable thrown = catchThrowable(() ->
                api.listWorkItemsEmailParticipants("group/sub/project", 3_000_000_000L, (GitLabPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listWorkItemsEmailParticipants_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitLabProjectWorkItemsApi api = api();
        final GitLabPageRequest request = GitLabKeysetRequest.of("id", "asc");

        final Throwable thrown =
                catchThrowable(() -> api.listWorkItemsEmailParticipants("group/sub/project", 3_000_000_000L, request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a KEYSET page request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listWorkItemsEmailParticipants_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectWorkItemsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listWorkItemsEmailParticipants(value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listWorkItemsDiscussionsNotes_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitLabNote.class, "note.json") + "]"));

        final GitLabPage<GitLabNote> page =
                api().listWorkItemsDiscussionsNotes("group/sub/project", 3_000_000_000L, "discussion_id");
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.note());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "GET /api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/discussions/discussion_id/notes");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listWorkItemsDiscussionsNotes_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitLabNote.class, "note.json") + "]"));

        final GitLabPage<GitLabNote> page = api().listWorkItemsDiscussionsNotes(
                        "group/sub/project",
                        3_000_000_000L,
                        "discussion_id",
                        WorkItemsCatalogFixtures.projectWorkItemsListWorkItemsDiscussionsNotesFilter());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.note());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "GET /api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/discussions/discussion_id/notes");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("cursor", "cursor");
        });
    }

    @Test
    void listWorkItemsDiscussionsNotes_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitLabNote.class, "note.json") + "]"));

        final GitLabPage<GitLabNote> page = api().listWorkItemsDiscussionsNotes(
                        "group/sub/project", 3_000_000_000L, "discussion_id", GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.note());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "GET /api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/discussions/discussion_id/notes");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listWorkItemsDiscussionsNotes_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitLabNote.class, "note.json") + "]"));

        final GitLabPage<GitLabNote> page = api().listWorkItemsDiscussionsNotes(
                        "group/sub/project",
                        3_000_000_000L,
                        "discussion_id",
                        WorkItemsCatalogFixtures.projectWorkItemsListWorkItemsDiscussionsNotesFilter(),
                        GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.note());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "GET /api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/discussions/discussion_id/notes");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("cursor", "cursor");
        });
    }

    @Test
    void listWorkItemsDiscussionsNotes_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitLabProjectWorkItemsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listWorkItemsDiscussionsNotes(
                "group/sub/project",
                3_000_000_000L,
                "discussion_id",
                (GitLabProjectWorkItemsListWorkItemsDiscussionsNotesFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listWorkItemsDiscussionsNotes_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitLabProjectWorkItemsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listWorkItemsDiscussionsNotes(
                "group/sub/project", 3_000_000_000L, "discussion_id", (GitLabPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listWorkItemsDiscussionsNotes_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitLabProjectWorkItemsApi api = api();
        final GitLabPageRequest request = GitLabKeysetRequest.of("id", "asc");

        final Throwable thrown = catchThrowable(
                () -> api.listWorkItemsDiscussionsNotes("group/sub/project", 3_000_000_000L, "discussion_id", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a KEYSET page request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listWorkItemsDiscussionsNotes_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectWorkItemsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listWorkItemsDiscussionsNotes(value, 3_000_000_000L, "discussion_id"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createWorkItemsDiscussionsNote_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any())).thenReturn(response(200, FileUtils.readString(GitLabNote.class, "note.json")));

        final GitLabNote result = api().createWorkItemsDiscussionsNote(
                        "group/sub/project",
                        3_000_000_000L,
                        "discussion_id",
                        WorkItemsCatalogFixtures.projectWorkItemsCreateWorkItemsDiscussionsNotePayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.note());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "POST /api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/discussions/discussion_id/notes");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"body\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createWorkItemsDiscussionsNote_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createWorkItemsDiscussionsNote(
                        "group/sub/project",
                        3_000_000_000L,
                        "discussion_id",
                        WorkItemsCatalogFixtures.projectWorkItemsCreateWorkItemsDiscussionsNotePayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void createWorkItemsDiscussionsNote_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectWorkItemsApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.createWorkItemsDiscussionsNote("group/sub/project", 3_000_000_000L, "discussion_id", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createWorkItemsDiscussionsNote_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectWorkItemsApi api = api();
        final GitLabProjectWorkItemsCreateWorkItemsDiscussionsNotePayload payload =
                WorkItemsCatalogFixtures.projectWorkItemsCreateWorkItemsDiscussionsNotePayload();

        final Throwable thrown = catchThrowable(
                () -> api.createWorkItemsDiscussionsNote(value, 3_000_000_000L, "discussion_id", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getWorkItemsDiscussionsNote_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any())).thenReturn(response(200, FileUtils.readString(GitLabNote.class, "note.json")));

        final Optional<GitLabNote> result =
                api().getWorkItemsDiscussionsNote("group/sub/project", 3_000_000_000L, "discussion_id", 3_000_000_000L);
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(CommonCatalogFixtures.note());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "GET /api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/discussions/discussion_id/notes/3000000000");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getWorkItemsDiscussionsNote_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitLabNote> result =
                api().getWorkItemsDiscussionsNote("group/sub/project", 3_000_000_000L, "discussion_id", 3_000_000_000L);

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getWorkItemsDiscussionsNote_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectWorkItemsApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.getWorkItemsDiscussionsNote(value, 3_000_000_000L, "discussion_id", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateWorkItemsDiscussionsNote_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any())).thenReturn(response(200, FileUtils.readString(GitLabNote.class, "note.json")));

        final GitLabNote result = api().updateWorkItemsDiscussionsNote(
                        "group/sub/project",
                        3_000_000_000L,
                        "discussion_id",
                        3_000_000_000L,
                        WorkItemsCatalogFixtures.projectWorkItemsUpdateWorkItemsDiscussionsNotePayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.note());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "PUT /api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/discussions/discussion_id/notes/3000000000");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"body\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updateWorkItemsDiscussionsNote_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updateWorkItemsDiscussionsNote(
                        "group/sub/project",
                        3_000_000_000L,
                        "discussion_id",
                        3_000_000_000L,
                        WorkItemsCatalogFixtures.projectWorkItemsUpdateWorkItemsDiscussionsNotePayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void updateWorkItemsDiscussionsNote_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectWorkItemsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.updateWorkItemsDiscussionsNote(
                "group/sub/project", 3_000_000_000L, "discussion_id", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateWorkItemsDiscussionsNote_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectWorkItemsApi api = api();
        final GitLabProjectWorkItemsUpdateWorkItemsDiscussionsNotePayload payload =
                WorkItemsCatalogFixtures.projectWorkItemsUpdateWorkItemsDiscussionsNotePayload();

        final Throwable thrown = catchThrowable(() ->
                api.updateWorkItemsDiscussionsNote(value, 3_000_000_000L, "discussion_id", 3_000_000_000L, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateWorkItemsDiscussionsNoteWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any())).thenReturn(response(200, FileUtils.readString(GitLabNote.class, "note.json")));

        final GitLabNote result = api().updateWorkItemsDiscussionsNote(
                        "group/sub/project", 3_000_000_000L, "discussion_id", 3_000_000_000L);
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.note());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "PUT /api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/discussions/discussion_id/notes/3000000000");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void updateWorkItemsDiscussionsNoteWithoutBody_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updateWorkItemsDiscussionsNote(
                        "group/sub/project", 3_000_000_000L, "discussion_id", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateWorkItemsDiscussionsNoteWithoutBody_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitLabProjectWorkItemsApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.updateWorkItemsDiscussionsNote(value, 3_000_000_000L, "discussion_id", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteWorkItemsDiscussionsNote_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteWorkItemsDiscussionsNote("group/sub/project", 3_000_000_000L, "discussion_id", 3_000_000_000L);

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "DELETE /api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/discussions/discussion_id/notes/3000000000");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteWorkItemsDiscussionsNote_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().deleteWorkItemsDiscussionsNote(
                        "group/sub/project", 3_000_000_000L, "discussion_id", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deleteWorkItemsDiscussionsNote_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectWorkItemsApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.deleteWorkItemsDiscussionsNote(value, 3_000_000_000L, "discussion_id", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listWorkItemsDiscussions_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitLabDiscussion.class, "discussion.json") + "]"));

        final GitLabPage<GitLabDiscussion> page = api().listWorkItemsDiscussions("group/sub/project", 3_000_000_000L);
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.discussion());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/discussions");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listWorkItemsDiscussions_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitLabDiscussion.class, "discussion.json") + "]"));

        final GitLabPage<GitLabDiscussion> page = api().listWorkItemsDiscussions(
                        "group/sub/project",
                        3_000_000_000L,
                        WorkItemsCatalogFixtures.projectWorkItemsListWorkItemsDiscussionsFilter());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.discussion());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/discussions");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("sort", "asc");
        });
    }

    @Test
    void listWorkItemsDiscussions_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitLabDiscussion.class, "discussion.json") + "]"));

        final GitLabPage<GitLabDiscussion> page =
                api().listWorkItemsDiscussions("group/sub/project", 3_000_000_000L, GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.discussion());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/discussions");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listWorkItemsDiscussions_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitLabDiscussion.class, "discussion.json") + "]"));

        final GitLabPage<GitLabDiscussion> page = api().listWorkItemsDiscussions(
                        "group/sub/project",
                        3_000_000_000L,
                        WorkItemsCatalogFixtures.projectWorkItemsListWorkItemsDiscussionsFilter(),
                        GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.discussion());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/discussions");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("sort", "asc");
        });
    }

    @Test
    void listWorkItemsDiscussions_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitLabProjectWorkItemsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listWorkItemsDiscussions(
                "group/sub/project", 3_000_000_000L, (GitLabProjectWorkItemsListWorkItemsDiscussionsFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listWorkItemsDiscussions_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitLabProjectWorkItemsApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.listWorkItemsDiscussions("group/sub/project", 3_000_000_000L, (GitLabPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listWorkItemsDiscussions_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitLabProjectWorkItemsApi api = api();
        final GitLabPageRequest request = GitLabKeysetRequest.of("id", "asc");

        final Throwable thrown =
                catchThrowable(() -> api.listWorkItemsDiscussions("group/sub/project", 3_000_000_000L, request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a KEYSET page request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listWorkItemsDiscussions_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectWorkItemsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listWorkItemsDiscussions(value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createWorkItemsDiscussion_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitLabDiscussion.class, "discussion.json")));

        final GitLabDiscussion result = api().createWorkItemsDiscussion(
                        "group/sub/project",
                        3_000_000_000L,
                        WorkItemsCatalogFixtures.projectWorkItemsCreateWorkItemsDiscussionPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.discussion());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("POST /api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/discussions");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"body\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createWorkItemsDiscussion_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createWorkItemsDiscussion(
                        "group/sub/project",
                        3_000_000_000L,
                        WorkItemsCatalogFixtures.projectWorkItemsCreateWorkItemsDiscussionPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void createWorkItemsDiscussion_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectWorkItemsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.createWorkItemsDiscussion("group/sub/project", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createWorkItemsDiscussion_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectWorkItemsApi api = api();
        final GitLabProjectWorkItemsCreateWorkItemsDiscussionPayload payload =
                WorkItemsCatalogFixtures.projectWorkItemsCreateWorkItemsDiscussionPayload();

        final Throwable thrown = catchThrowable(() -> api.createWorkItemsDiscussion(value, 3_000_000_000L, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getWorkItemsDiscussion_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitLabDiscussion.class, "discussion.json")));

        final Optional<GitLabDiscussion> result =
                api().getWorkItemsDiscussion("group/sub/project", 3_000_000_000L, "discussion_id");
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(CommonCatalogFixtures.discussion());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "GET /api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/discussions/discussion_id");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getWorkItemsDiscussion_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitLabDiscussion> result =
                api().getWorkItemsDiscussion("group/sub/project", 3_000_000_000L, "discussion_id");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getWorkItemsDiscussion_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectWorkItemsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.getWorkItemsDiscussion(value, 3_000_000_000L, "discussion_id"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateWorkItemsDiscussion_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitLabDiscussion.class, "discussion.json")));

        final GitLabDiscussion result = api().updateWorkItemsDiscussion(
                        "group/sub/project",
                        3_000_000_000L,
                        "discussion_id",
                        WorkItemsCatalogFixtures.projectWorkItemsUpdateWorkItemsDiscussionPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.discussion());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "PUT /api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/discussions/discussion_id");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"resolved\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updateWorkItemsDiscussion_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updateWorkItemsDiscussion(
                        "group/sub/project",
                        3_000_000_000L,
                        "discussion_id",
                        WorkItemsCatalogFixtures.projectWorkItemsUpdateWorkItemsDiscussionPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void updateWorkItemsDiscussion_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectWorkItemsApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.updateWorkItemsDiscussion("group/sub/project", 3_000_000_000L, "discussion_id", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateWorkItemsDiscussion_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectWorkItemsApi api = api();
        final GitLabProjectWorkItemsUpdateWorkItemsDiscussionPayload payload =
                WorkItemsCatalogFixtures.projectWorkItemsUpdateWorkItemsDiscussionPayload();

        final Throwable thrown =
                catchThrowable(() -> api.updateWorkItemsDiscussion(value, 3_000_000_000L, "discussion_id", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listWorkItemsNotes_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitLabNote.class, "note.json") + "]"));

        final GitLabPage<GitLabNote> page = api().listWorkItemsNotes("group/sub/project", 3_000_000_000L);
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.note());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/notes");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listWorkItemsNotes_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitLabNote.class, "note.json") + "]"));

        final GitLabPage<GitLabNote> page = api().listWorkItemsNotes(
                        "group/sub/project",
                        3_000_000_000L,
                        WorkItemsCatalogFixtures.projectWorkItemsListWorkItemsNotesFilter());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.note());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/notes");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("order_by", "created_at");
        });
    }

    @Test
    void listWorkItemsNotes_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitLabNote.class, "note.json") + "]"));

        final GitLabPage<GitLabNote> page =
                api().listWorkItemsNotes("group/sub/project", 3_000_000_000L, GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.note());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/notes");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listWorkItemsNotes_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitLabNote.class, "note.json") + "]"));

        final GitLabPage<GitLabNote> page = api().listWorkItemsNotes(
                        "group/sub/project",
                        3_000_000_000L,
                        WorkItemsCatalogFixtures.projectWorkItemsListWorkItemsNotesFilter(),
                        GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.note());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/notes");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("order_by", "created_at");
        });
    }

    @Test
    void listWorkItemsNotes_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitLabProjectWorkItemsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listWorkItemsNotes(
                "group/sub/project", 3_000_000_000L, (GitLabProjectWorkItemsListWorkItemsNotesFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listWorkItemsNotes_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitLabProjectWorkItemsApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.listWorkItemsNotes("group/sub/project", 3_000_000_000L, (GitLabPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listWorkItemsNotes_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitLabProjectWorkItemsApi api = api();
        final GitLabPageRequest request = GitLabKeysetRequest.of("id", "asc");

        final Throwable thrown =
                catchThrowable(() -> api.listWorkItemsNotes("group/sub/project", 3_000_000_000L, request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a KEYSET page request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listWorkItemsNotes_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectWorkItemsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listWorkItemsNotes(value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createWorkItemsNote_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any())).thenReturn(response(200, FileUtils.readString(GitLabNote.class, "note.json")));

        final GitLabNote result = api().createWorkItemsNote(
                        "group/sub/project",
                        3_000_000_000L,
                        WorkItemsCatalogFixtures.projectWorkItemsCreateWorkItemsNotePayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.note());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("POST /api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/notes");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"body\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createWorkItemsNote_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createWorkItemsNote(
                        "group/sub/project",
                        3_000_000_000L,
                        WorkItemsCatalogFixtures.projectWorkItemsCreateWorkItemsNotePayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void createWorkItemsNote_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectWorkItemsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.createWorkItemsNote("group/sub/project", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createWorkItemsNote_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectWorkItemsApi api = api();
        final GitLabProjectWorkItemsCreateWorkItemsNotePayload payload =
                WorkItemsCatalogFixtures.projectWorkItemsCreateWorkItemsNotePayload();

        final Throwable thrown = catchThrowable(() -> api.createWorkItemsNote(value, 3_000_000_000L, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getWorkItemsNote_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any())).thenReturn(response(200, FileUtils.readString(GitLabNote.class, "note.json")));

        final Optional<GitLabNote> result = api().getWorkItemsNote("group/sub/project", 3_000_000_000L, 3_000_000_000L);
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(CommonCatalogFixtures.note());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/notes/3000000000");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getWorkItemsNote_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitLabNote> result = api().getWorkItemsNote("group/sub/project", 3_000_000_000L, 3_000_000_000L);

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getWorkItemsNote_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectWorkItemsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getWorkItemsNote(value, 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateWorkItemsNote_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any())).thenReturn(response(200, FileUtils.readString(GitLabNote.class, "note.json")));

        final GitLabNote result = api().updateWorkItemsNote(
                        "group/sub/project",
                        3_000_000_000L,
                        3_000_000_000L,
                        WorkItemsCatalogFixtures.projectWorkItemsUpdateWorkItemsNotePayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.note());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/notes/3000000000");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"body\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updateWorkItemsNote_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updateWorkItemsNote(
                        "group/sub/project",
                        3_000_000_000L,
                        3_000_000_000L,
                        WorkItemsCatalogFixtures.projectWorkItemsUpdateWorkItemsNotePayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void updateWorkItemsNote_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectWorkItemsApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.updateWorkItemsNote("group/sub/project", 3_000_000_000L, 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateWorkItemsNote_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectWorkItemsApi api = api();
        final GitLabProjectWorkItemsUpdateWorkItemsNotePayload payload =
                WorkItemsCatalogFixtures.projectWorkItemsUpdateWorkItemsNotePayload();

        final Throwable thrown =
                catchThrowable(() -> api.updateWorkItemsNote(value, 3_000_000_000L, 3_000_000_000L, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteWorkItemsNote_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteWorkItemsNote("group/sub/project", 3_000_000_000L, 3_000_000_000L);

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "DELETE /api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/notes/3000000000");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteWorkItemsNote_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().deleteWorkItemsNote("group/sub/project", 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deleteWorkItemsNote_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectWorkItemsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.deleteWorkItemsNote(value, 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listWorkItemsCurrentUserTodos_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitLabTodo.class, "todo.json") + "]"));

        final GitLabPage<GitLabTodo> page = api().listWorkItemsCurrentUserTodos("group/sub/project", 3_000_000_000L);
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.todo());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/current_user_todos");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listWorkItemsCurrentUserTodos_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitLabTodo.class, "todo.json") + "]"));

        final GitLabPage<GitLabTodo> page = api().listWorkItemsCurrentUserTodos(
                        "group/sub/project",
                        3_000_000_000L,
                        WorkItemsCatalogFixtures.projectWorkItemsListWorkItemsCurrentUserTodosFilter());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.todo());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/current_user_todos");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("state", "pending");
        });
    }

    @Test
    void listWorkItemsCurrentUserTodos_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitLabTodo.class, "todo.json") + "]"));

        final GitLabPage<GitLabTodo> page =
                api().listWorkItemsCurrentUserTodos("group/sub/project", 3_000_000_000L, GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.todo());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/current_user_todos");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listWorkItemsCurrentUserTodos_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitLabTodo.class, "todo.json") + "]"));

        final GitLabPage<GitLabTodo> page = api().listWorkItemsCurrentUserTodos(
                        "group/sub/project",
                        3_000_000_000L,
                        WorkItemsCatalogFixtures.projectWorkItemsListWorkItemsCurrentUserTodosFilter(),
                        GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.todo());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/current_user_todos");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("state", "pending");
        });
    }

    @Test
    void listWorkItemsCurrentUserTodos_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitLabProjectWorkItemsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listWorkItemsCurrentUserTodos(
                "group/sub/project", 3_000_000_000L, (GitLabProjectWorkItemsListWorkItemsCurrentUserTodosFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listWorkItemsCurrentUserTodos_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitLabProjectWorkItemsApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.listWorkItemsCurrentUserTodos("group/sub/project", 3_000_000_000L, (GitLabPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listWorkItemsCurrentUserTodos_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitLabProjectWorkItemsApi api = api();
        final GitLabPageRequest request = GitLabKeysetRequest.of("id", "asc");

        final Throwable thrown =
                catchThrowable(() -> api.listWorkItemsCurrentUserTodos("group/sub/project", 3_000_000_000L, request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a KEYSET page request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listWorkItemsCurrentUserTodos_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectWorkItemsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listWorkItemsCurrentUserTodos(value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listWorkItemsRelatedMergeRequests_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitLabMergeRequestBasic.class, "merge-request-basic.json") + "]"));

        final GitLabPage<GitLabMergeRequestBasic> page =
                api().listWorkItemsRelatedMergeRequests("group/sub/project", 3_000_000_000L);
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.mergeRequestBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "GET /api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/related_merge_requests");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listWorkItemsRelatedMergeRequests_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitLabMergeRequestBasic.class, "merge-request-basic.json") + "]"));

        final GitLabPage<GitLabMergeRequestBasic> page = api().listWorkItemsRelatedMergeRequests(
                        "group/sub/project",
                        3_000_000_000L,
                        WorkItemsCatalogFixtures.projectWorkItemsListWorkItemsRelatedMergeRequestsFilter());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.mergeRequestBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "GET /api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/related_merge_requests");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("cursor", "cursor");
        });
    }

    @Test
    void listWorkItemsRelatedMergeRequests_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitLabMergeRequestBasic.class, "merge-request-basic.json") + "]"));

        final GitLabPage<GitLabMergeRequestBasic> page = api().listWorkItemsRelatedMergeRequests(
                        "group/sub/project", 3_000_000_000L, GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.mergeRequestBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "GET /api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/related_merge_requests");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listWorkItemsRelatedMergeRequests_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven()
            throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitLabMergeRequestBasic.class, "merge-request-basic.json") + "]"));

        final GitLabPage<GitLabMergeRequestBasic> page = api().listWorkItemsRelatedMergeRequests(
                        "group/sub/project",
                        3_000_000_000L,
                        WorkItemsCatalogFixtures.projectWorkItemsListWorkItemsRelatedMergeRequestsFilter(),
                        GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.mergeRequestBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "GET /api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/related_merge_requests");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("cursor", "cursor");
        });
    }

    @Test
    void listWorkItemsRelatedMergeRequests_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitLabProjectWorkItemsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listWorkItemsRelatedMergeRequests(
                "group/sub/project", 3_000_000_000L, (GitLabProjectWorkItemsListWorkItemsRelatedMergeRequestsFilter)
                        null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listWorkItemsRelatedMergeRequests_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitLabProjectWorkItemsApi api = api();

        final Throwable thrown = catchThrowable(() ->
                api.listWorkItemsRelatedMergeRequests("group/sub/project", 3_000_000_000L, (GitLabPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listWorkItemsRelatedMergeRequests_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitLabProjectWorkItemsApi api = api();
        final GitLabPageRequest request = GitLabKeysetRequest.of("id", "asc");

        final Throwable thrown = catchThrowable(
                () -> api.listWorkItemsRelatedMergeRequests("group/sub/project", 3_000_000_000L, request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a KEYSET page request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listWorkItemsRelatedMergeRequests_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectWorkItemsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listWorkItemsRelatedMergeRequests(value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listWorkItemsRelatedBranches_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitLabWorkItemsFeaturesRelatedBranch.class,
                                        "work-items-features-related-branch.json")
                                + "]"));

        final GitLabPage<GitLabWorkItemsFeaturesRelatedBranch> page =
                api().listWorkItemsRelatedBranches("group/sub/project", 3_000_000_000L);
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(WorkItemsCatalogFixtures.workItemsFeaturesRelatedBranch());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/related_branches");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listWorkItemsRelatedBranches_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitLabWorkItemsFeaturesRelatedBranch.class,
                                        "work-items-features-related-branch.json")
                                + "]"));

        final GitLabPage<GitLabWorkItemsFeaturesRelatedBranch> page = api().listWorkItemsRelatedBranches(
                        "group/sub/project",
                        3_000_000_000L,
                        WorkItemsCatalogFixtures.projectWorkItemsListWorkItemsRelatedBranchesFilter());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(WorkItemsCatalogFixtures.workItemsFeaturesRelatedBranch());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/related_branches");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("cursor", "cursor");
        });
    }

    @Test
    void listWorkItemsRelatedBranches_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitLabWorkItemsFeaturesRelatedBranch.class,
                                        "work-items-features-related-branch.json")
                                + "]"));

        final GitLabPage<GitLabWorkItemsFeaturesRelatedBranch> page =
                api().listWorkItemsRelatedBranches("group/sub/project", 3_000_000_000L, GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(WorkItemsCatalogFixtures.workItemsFeaturesRelatedBranch());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/related_branches");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listWorkItemsRelatedBranches_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitLabWorkItemsFeaturesRelatedBranch.class,
                                        "work-items-features-related-branch.json")
                                + "]"));

        final GitLabPage<GitLabWorkItemsFeaturesRelatedBranch> page = api().listWorkItemsRelatedBranches(
                        "group/sub/project",
                        3_000_000_000L,
                        WorkItemsCatalogFixtures.projectWorkItemsListWorkItemsRelatedBranchesFilter(),
                        GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(WorkItemsCatalogFixtures.workItemsFeaturesRelatedBranch());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/related_branches");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("cursor", "cursor");
        });
    }

    @Test
    void listWorkItemsRelatedBranches_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitLabProjectWorkItemsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listWorkItemsRelatedBranches(
                "group/sub/project", 3_000_000_000L, (GitLabProjectWorkItemsListWorkItemsRelatedBranchesFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listWorkItemsRelatedBranches_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitLabProjectWorkItemsApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.listWorkItemsRelatedBranches("group/sub/project", 3_000_000_000L, (GitLabPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listWorkItemsRelatedBranches_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitLabProjectWorkItemsApi api = api();
        final GitLabPageRequest request = GitLabKeysetRequest.of("id", "asc");

        final Throwable thrown =
                catchThrowable(() -> api.listWorkItemsRelatedBranches("group/sub/project", 3_000_000_000L, request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a KEYSET page request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listWorkItemsRelatedBranches_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectWorkItemsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listWorkItemsRelatedBranches(value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listWorkItemsClosingMergeRequests_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitLabWorkItemsFeaturesClosingMergeRequest.class,
                                        "work-items-features-closing-merge-request.json")
                                + "]"));

        final GitLabPage<GitLabWorkItemsFeaturesClosingMergeRequest> page =
                api().listWorkItemsClosingMergeRequests("group/sub/project", 3_000_000_000L);
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactly(WorkItemsCatalogFixtures.workItemsFeaturesClosingMergeRequest());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "GET /api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/closing_merge_requests");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listWorkItemsClosingMergeRequests_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitLabWorkItemsFeaturesClosingMergeRequest.class,
                                        "work-items-features-closing-merge-request.json")
                                + "]"));

        final GitLabPage<GitLabWorkItemsFeaturesClosingMergeRequest> page = api().listWorkItemsClosingMergeRequests(
                        "group/sub/project",
                        3_000_000_000L,
                        WorkItemsCatalogFixtures.projectWorkItemsListWorkItemsClosingMergeRequestsFilter());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactly(WorkItemsCatalogFixtures.workItemsFeaturesClosingMergeRequest());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "GET /api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/closing_merge_requests");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("cursor", "cursor");
        });
    }

    @Test
    void listWorkItemsClosingMergeRequests_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitLabWorkItemsFeaturesClosingMergeRequest.class,
                                        "work-items-features-closing-merge-request.json")
                                + "]"));

        final GitLabPage<GitLabWorkItemsFeaturesClosingMergeRequest> page = api().listWorkItemsClosingMergeRequests(
                        "group/sub/project", 3_000_000_000L, GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactly(WorkItemsCatalogFixtures.workItemsFeaturesClosingMergeRequest());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "GET /api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/closing_merge_requests");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listWorkItemsClosingMergeRequests_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven()
            throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitLabWorkItemsFeaturesClosingMergeRequest.class,
                                        "work-items-features-closing-merge-request.json")
                                + "]"));

        final GitLabPage<GitLabWorkItemsFeaturesClosingMergeRequest> page = api().listWorkItemsClosingMergeRequests(
                        "group/sub/project",
                        3_000_000_000L,
                        WorkItemsCatalogFixtures.projectWorkItemsListWorkItemsClosingMergeRequestsFilter(),
                        GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactly(WorkItemsCatalogFixtures.workItemsFeaturesClosingMergeRequest());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "GET /api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/closing_merge_requests");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("cursor", "cursor");
        });
    }

    @Test
    void listWorkItemsClosingMergeRequests_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitLabProjectWorkItemsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listWorkItemsClosingMergeRequests(
                "group/sub/project", 3_000_000_000L, (GitLabProjectWorkItemsListWorkItemsClosingMergeRequestsFilter)
                        null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listWorkItemsClosingMergeRequests_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitLabProjectWorkItemsApi api = api();

        final Throwable thrown = catchThrowable(() ->
                api.listWorkItemsClosingMergeRequests("group/sub/project", 3_000_000_000L, (GitLabPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listWorkItemsClosingMergeRequests_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitLabProjectWorkItemsApi api = api();
        final GitLabPageRequest request = GitLabKeysetRequest.of("id", "asc");

        final Throwable thrown = catchThrowable(
                () -> api.listWorkItemsClosingMergeRequests("group/sub/project", 3_000_000_000L, request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a KEYSET page request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listWorkItemsClosingMergeRequests_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectWorkItemsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listWorkItemsClosingMergeRequests(value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listWorkItemsResourceLabelEvents_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitLabResourceLabelEvent.class, "resource-label-event.json") + "]"));

        final GitLabPage<GitLabResourceLabelEvent> page =
                api().listWorkItemsResourceLabelEvents("group/sub/project", 3_000_000_000L);
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.resourceLabelEvent());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "GET /api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/resource_label_events");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listWorkItemsResourceLabelEvents_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitLabResourceLabelEvent.class, "resource-label-event.json") + "]"));

        final GitLabPage<GitLabResourceLabelEvent> page = api().listWorkItemsResourceLabelEvents(
                        "group/sub/project",
                        3_000_000_000L,
                        WorkItemsCatalogFixtures.projectWorkItemsListWorkItemsResourceLabelEventsFilter());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.resourceLabelEvent());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "GET /api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/resource_label_events");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("cursor", "cursor");
        });
    }

    @Test
    void listWorkItemsResourceLabelEvents_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitLabResourceLabelEvent.class, "resource-label-event.json") + "]"));

        final GitLabPage<GitLabResourceLabelEvent> page = api().listWorkItemsResourceLabelEvents(
                        "group/sub/project", 3_000_000_000L, GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.resourceLabelEvent());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "GET /api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/resource_label_events");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listWorkItemsResourceLabelEvents_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven()
            throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitLabResourceLabelEvent.class, "resource-label-event.json") + "]"));

        final GitLabPage<GitLabResourceLabelEvent> page = api().listWorkItemsResourceLabelEvents(
                        "group/sub/project",
                        3_000_000_000L,
                        WorkItemsCatalogFixtures.projectWorkItemsListWorkItemsResourceLabelEventsFilter(),
                        GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.resourceLabelEvent());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "GET /api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/resource_label_events");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("cursor", "cursor");
        });
    }

    @Test
    void listWorkItemsResourceLabelEvents_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitLabProjectWorkItemsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listWorkItemsResourceLabelEvents(
                "group/sub/project", 3_000_000_000L, (GitLabProjectWorkItemsListWorkItemsResourceLabelEventsFilter)
                        null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listWorkItemsResourceLabelEvents_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitLabProjectWorkItemsApi api = api();

        final Throwable thrown = catchThrowable(() ->
                api.listWorkItemsResourceLabelEvents("group/sub/project", 3_000_000_000L, (GitLabPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listWorkItemsResourceLabelEvents_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitLabProjectWorkItemsApi api = api();
        final GitLabPageRequest request = GitLabKeysetRequest.of("id", "asc");

        final Throwable thrown = catchThrowable(
                () -> api.listWorkItemsResourceLabelEvents("group/sub/project", 3_000_000_000L, request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a KEYSET page request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listWorkItemsResourceLabelEvents_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectWorkItemsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listWorkItemsResourceLabelEvents(value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getWorkItemsResourceLabelEvent_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitLabResourceLabelEvent.class, "resource-label-event.json")));

        final Optional<GitLabResourceLabelEvent> result =
                api().getWorkItemsResourceLabelEvent("group/sub/project", 3_000_000_000L, 3_000_000_000L);
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(CommonCatalogFixtures.resourceLabelEvent());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "GET /api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/resource_label_events/3000000000");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getWorkItemsResourceLabelEvent_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitLabResourceLabelEvent> result =
                api().getWorkItemsResourceLabelEvent("group/sub/project", 3_000_000_000L, 3_000_000_000L);

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getWorkItemsResourceLabelEvent_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectWorkItemsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.getWorkItemsResourceLabelEvent(value, 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listWorkItemsAwardEmoji_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, "[" + FileUtils.readString(GitLabAwardEmoji.class, "award-emoji.json") + "]"));

        final GitLabPage<GitLabAwardEmoji> page = api().listWorkItemsAwardEmoji("group/sub/project", 3_000_000_000L);
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.awardEmoji());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/award_emoji");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listWorkItemsAwardEmoji_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, "[" + FileUtils.readString(GitLabAwardEmoji.class, "award-emoji.json") + "]"));

        final GitLabPage<GitLabAwardEmoji> page = api().listWorkItemsAwardEmoji(
                        "group/sub/project",
                        3_000_000_000L,
                        WorkItemsCatalogFixtures.projectWorkItemsListWorkItemsAwardEmojiFilter());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.awardEmoji());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/award_emoji");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("cursor", "cursor");
        });
    }

    @Test
    void listWorkItemsAwardEmoji_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, "[" + FileUtils.readString(GitLabAwardEmoji.class, "award-emoji.json") + "]"));

        final GitLabPage<GitLabAwardEmoji> page =
                api().listWorkItemsAwardEmoji("group/sub/project", 3_000_000_000L, GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.awardEmoji());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/award_emoji");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listWorkItemsAwardEmoji_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, "[" + FileUtils.readString(GitLabAwardEmoji.class, "award-emoji.json") + "]"));

        final GitLabPage<GitLabAwardEmoji> page = api().listWorkItemsAwardEmoji(
                        "group/sub/project",
                        3_000_000_000L,
                        WorkItemsCatalogFixtures.projectWorkItemsListWorkItemsAwardEmojiFilter(),
                        GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.awardEmoji());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/award_emoji");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("cursor", "cursor");
        });
    }

    @Test
    void listWorkItemsAwardEmoji_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitLabProjectWorkItemsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listWorkItemsAwardEmoji(
                "group/sub/project", 3_000_000_000L, (GitLabProjectWorkItemsListWorkItemsAwardEmojiFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listWorkItemsAwardEmoji_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitLabProjectWorkItemsApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.listWorkItemsAwardEmoji("group/sub/project", 3_000_000_000L, (GitLabPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listWorkItemsAwardEmoji_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitLabProjectWorkItemsApi api = api();
        final GitLabPageRequest request = GitLabKeysetRequest.of("id", "asc");

        final Throwable thrown =
                catchThrowable(() -> api.listWorkItemsAwardEmoji("group/sub/project", 3_000_000_000L, request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a KEYSET page request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listWorkItemsAwardEmoji_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectWorkItemsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listWorkItemsAwardEmoji(value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listWorkItemsLinkedResources_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitLabWorkItemsLinkedResource.class, "work-items-linked-resource.json")
                                + "]"));

        final GitLabPage<GitLabWorkItemsLinkedResource> page =
                api().listWorkItemsLinkedResources("group/sub/project", 3_000_000_000L);
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(WorkItemsCatalogFixtures.workItemsLinkedResource());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/linked_resources");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listWorkItemsLinkedResources_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitLabWorkItemsLinkedResource.class, "work-items-linked-resource.json")
                                + "]"));

        final GitLabPage<GitLabWorkItemsLinkedResource> page = api().listWorkItemsLinkedResources(
                        "group/sub/project",
                        3_000_000_000L,
                        WorkItemsCatalogFixtures.projectWorkItemsListWorkItemsLinkedResourcesFilter());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(WorkItemsCatalogFixtures.workItemsLinkedResource());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/linked_resources");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("cursor", "cursor");
        });
    }

    @Test
    void listWorkItemsLinkedResources_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitLabWorkItemsLinkedResource.class, "work-items-linked-resource.json")
                                + "]"));

        final GitLabPage<GitLabWorkItemsLinkedResource> page =
                api().listWorkItemsLinkedResources("group/sub/project", 3_000_000_000L, GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(WorkItemsCatalogFixtures.workItemsLinkedResource());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/linked_resources");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listWorkItemsLinkedResources_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitLabWorkItemsLinkedResource.class, "work-items-linked-resource.json")
                                + "]"));

        final GitLabPage<GitLabWorkItemsLinkedResource> page = api().listWorkItemsLinkedResources(
                        "group/sub/project",
                        3_000_000_000L,
                        WorkItemsCatalogFixtures.projectWorkItemsListWorkItemsLinkedResourcesFilter(),
                        GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(WorkItemsCatalogFixtures.workItemsLinkedResource());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/linked_resources");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("cursor", "cursor");
        });
    }

    @Test
    void listWorkItemsLinkedResources_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitLabProjectWorkItemsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listWorkItemsLinkedResources(
                "group/sub/project", 3_000_000_000L, (GitLabProjectWorkItemsListWorkItemsLinkedResourcesFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listWorkItemsLinkedResources_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitLabProjectWorkItemsApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.listWorkItemsLinkedResources("group/sub/project", 3_000_000_000L, (GitLabPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listWorkItemsLinkedResources_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitLabProjectWorkItemsApi api = api();
        final GitLabPageRequest request = GitLabKeysetRequest.of("id", "asc");

        final Throwable thrown =
                catchThrowable(() -> api.listWorkItemsLinkedResources("group/sub/project", 3_000_000_000L, request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a KEYSET page request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listWorkItemsLinkedResources_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectWorkItemsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listWorkItemsLinkedResources(value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listWorkItemsLinkedItems_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitLabWorkItemsLinkedWorkItem.class, "work-items-linked-work-item.json")
                                + "]"));

        final GitLabPage<GitLabWorkItemsLinkedWorkItem> page =
                api().listWorkItemsLinkedItems("group/sub/project", 3_000_000_000L);
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(WorkItemsCatalogFixtures.workItemsLinkedWorkItem());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/linked_items");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listWorkItemsLinkedItems_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitLabWorkItemsLinkedWorkItem.class, "work-items-linked-work-item.json")
                                + "]"));

        final GitLabPage<GitLabWorkItemsLinkedWorkItem> page = api().listWorkItemsLinkedItems(
                        "group/sub/project",
                        3_000_000_000L,
                        WorkItemsCatalogFixtures.projectWorkItemsListWorkItemsLinkedItemsFilter());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(WorkItemsCatalogFixtures.workItemsLinkedWorkItem());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/linked_items");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("fields", "fields");
        });
    }

    @Test
    void listWorkItemsLinkedItems_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitLabWorkItemsLinkedWorkItem.class, "work-items-linked-work-item.json")
                                + "]"));

        final GitLabPage<GitLabWorkItemsLinkedWorkItem> page =
                api().listWorkItemsLinkedItems("group/sub/project", 3_000_000_000L, GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(WorkItemsCatalogFixtures.workItemsLinkedWorkItem());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/linked_items");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listWorkItemsLinkedItems_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitLabWorkItemsLinkedWorkItem.class, "work-items-linked-work-item.json")
                                + "]"));

        final GitLabPage<GitLabWorkItemsLinkedWorkItem> page = api().listWorkItemsLinkedItems(
                        "group/sub/project",
                        3_000_000_000L,
                        WorkItemsCatalogFixtures.projectWorkItemsListWorkItemsLinkedItemsFilter(),
                        GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(WorkItemsCatalogFixtures.workItemsLinkedWorkItem());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/linked_items");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("fields", "fields");
        });
    }

    @Test
    void listWorkItemsLinkedItems_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitLabProjectWorkItemsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listWorkItemsLinkedItems(
                "group/sub/project", 3_000_000_000L, (GitLabProjectWorkItemsListWorkItemsLinkedItemsFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listWorkItemsLinkedItems_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitLabProjectWorkItemsApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.listWorkItemsLinkedItems("group/sub/project", 3_000_000_000L, (GitLabPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listWorkItemsLinkedItems_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitLabProjectWorkItemsApi api = api();
        final GitLabPageRequest request = GitLabKeysetRequest.of("id", "asc");

        final Throwable thrown =
                catchThrowable(() -> api.listWorkItemsLinkedItems("group/sub/project", 3_000_000_000L, request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a KEYSET page request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listWorkItemsLinkedItems_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectWorkItemsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listWorkItemsLinkedItems(value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listWorkItemsChildren_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, "[" + FileUtils.readString(GitLabWorkItemBasic.class, "work-item-basic.json") + "]"));

        final GitLabPage<GitLabWorkItemBasic> page = api().listWorkItemsChildren("group/sub/project", 3_000_000_000L);
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(WorkItemsCatalogFixtures.workItemBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/children");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listWorkItemsChildren_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, "[" + FileUtils.readString(GitLabWorkItemBasic.class, "work-item-basic.json") + "]"));

        final GitLabPage<GitLabWorkItemBasic> page = api().listWorkItemsChildren(
                        "group/sub/project",
                        3_000_000_000L,
                        WorkItemsCatalogFixtures.projectWorkItemsListWorkItemsChildrenFilter());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(WorkItemsCatalogFixtures.workItemBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/children");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("fields", "fields");
        });
    }

    @Test
    void listWorkItemsChildren_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, "[" + FileUtils.readString(GitLabWorkItemBasic.class, "work-item-basic.json") + "]"));

        final GitLabPage<GitLabWorkItemBasic> page =
                api().listWorkItemsChildren("group/sub/project", 3_000_000_000L, GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(WorkItemsCatalogFixtures.workItemBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/children");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listWorkItemsChildren_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, "[" + FileUtils.readString(GitLabWorkItemBasic.class, "work-item-basic.json") + "]"));

        final GitLabPage<GitLabWorkItemBasic> page = api().listWorkItemsChildren(
                        "group/sub/project",
                        3_000_000_000L,
                        WorkItemsCatalogFixtures.projectWorkItemsListWorkItemsChildrenFilter(),
                        GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(WorkItemsCatalogFixtures.workItemBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/children");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("fields", "fields");
        });
    }

    @Test
    void listWorkItemsChildren_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitLabProjectWorkItemsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listWorkItemsChildren(
                "group/sub/project", 3_000_000_000L, (GitLabProjectWorkItemsListWorkItemsChildrenFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listWorkItemsChildren_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitLabProjectWorkItemsApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.listWorkItemsChildren("group/sub/project", 3_000_000_000L, (GitLabPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listWorkItemsChildren_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitLabProjectWorkItemsApi api = api();
        final GitLabPageRequest request = GitLabKeysetRequest.of("id", "asc");

        final Throwable thrown =
                catchThrowable(() -> api.listWorkItemsChildren("group/sub/project", 3_000_000_000L, request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a KEYSET page request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listWorkItemsChildren_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectWorkItemsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listWorkItemsChildren(value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createWorkItemsChildren_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitLabWorkItemBasic.class, "work-item-basic.json")));

        final GitLabWorkItemBasic result =
                api().createWorkItemsChildren("group/sub/project", 3_000_000_000L, 3_000_000_000L);
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(WorkItemsCatalogFixtures.workItemBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "POST /api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/children/3000000000");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void createWorkItemsChildren_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().createWorkItemsChildren("group/sub/project", 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createWorkItemsChildren_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectWorkItemsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.createWorkItemsChildren(value, 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateWorkItemsChildren_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitLabWorkItemBasic.class, "work-item-basic.json")));

        final GitLabWorkItemBasic result = api().updateWorkItemsChildren(
                        "group/sub/project",
                        3_000_000_000L,
                        3_000_000_000L,
                        WorkItemsCatalogFixtures.projectWorkItemsUpdateWorkItemsChildrenPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(WorkItemsCatalogFixtures.workItemBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "PUT /api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/children/3000000000");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"move_before_id\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updateWorkItemsChildren_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updateWorkItemsChildren(
                        "group/sub/project",
                        3_000_000_000L,
                        3_000_000_000L,
                        WorkItemsCatalogFixtures.projectWorkItemsUpdateWorkItemsChildrenPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void updateWorkItemsChildren_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectWorkItemsApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.updateWorkItemsChildren("group/sub/project", 3_000_000_000L, 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateWorkItemsChildren_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectWorkItemsApi api = api();
        final GitLabProjectWorkItemsUpdateWorkItemsChildrenPayload payload =
                WorkItemsCatalogFixtures.projectWorkItemsUpdateWorkItemsChildrenPayload();

        final Throwable thrown =
                catchThrowable(() -> api.updateWorkItemsChildren(value, 3_000_000_000L, 3_000_000_000L, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateWorkItemsChildrenWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitLabWorkItemBasic.class, "work-item-basic.json")));

        final GitLabWorkItemBasic result =
                api().updateWorkItemsChildren("group/sub/project", 3_000_000_000L, 3_000_000_000L);
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(WorkItemsCatalogFixtures.workItemBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "PUT /api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/children/3000000000");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void updateWorkItemsChildrenWithoutBody_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().updateWorkItemsChildren("group/sub/project", 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateWorkItemsChildrenWithoutBody_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectWorkItemsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.updateWorkItemsChildren(value, 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteWorkItemsChildren_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteWorkItemsChildren("group/sub/project", 3_000_000_000L, 3_000_000_000L);

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "DELETE /api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000/children/3000000000");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteWorkItemsChildren_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().deleteWorkItemsChildren("group/sub/project", 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deleteWorkItemsChildren_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectWorkItemsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.deleteWorkItemsChildren(value, 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getWorkItem_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitLabWorkItemBasic.class, "work-item-basic.json")));

        final Optional<GitLabWorkItemBasic> result = api().getWorkItem("group/sub/project", 3_000_000_000L);
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(WorkItemsCatalogFixtures.workItemBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getWorkItem_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitLabWorkItemBasic> result = api().getWorkItem("group/sub/project", 3_000_000_000L);

        assertThat(result).isEmpty();
    }

    @Test
    void getWorkItem_shouldSendTheFilter_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitLabWorkItemBasic.class, "work-item-basic.json")));

        api().getWorkItem(
                        "group/sub/project",
                        3_000_000_000L,
                        WorkItemsCatalogFixtures.projectWorkItemsGetWorkItemFilter());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertThat(request.uri()).hasParameter("fields", "fields");
    }

    @Test
    void getWorkItem_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitLabProjectWorkItemsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getWorkItem("group/sub/project", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getWorkItem_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectWorkItemsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getWorkItem(value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateWorkItem_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitLabWorkItemBasic.class, "work-item-basic.json")));

        final GitLabWorkItemBasic result = api().updateWorkItem(
                        "group/sub/project",
                        3_000_000_000L,
                        WorkItemsCatalogFixtures.projectWorkItemsUpdateWorkItemPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(WorkItemsCatalogFixtures.workItemBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PATCH /api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"title\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updateWorkItem_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updateWorkItem(
                        "group/sub/project",
                        3_000_000_000L,
                        WorkItemsCatalogFixtures.projectWorkItemsUpdateWorkItemPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void updateWorkItem_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectWorkItemsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.updateWorkItem("group/sub/project", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateWorkItem_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectWorkItemsApi api = api();
        final GitLabProjectWorkItemsUpdateWorkItemPayload payload =
                WorkItemsCatalogFixtures.projectWorkItemsUpdateWorkItemPayload();

        final Throwable thrown = catchThrowable(() -> api.updateWorkItem(value, 3_000_000_000L, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateWorkItemWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitLabWorkItemBasic.class, "work-item-basic.json")));

        final GitLabWorkItemBasic result = api().updateWorkItem("group/sub/project", 3_000_000_000L);
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(WorkItemsCatalogFixtures.workItemBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PATCH /api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void updateWorkItemWithoutBody_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updateWorkItem("group/sub/project", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateWorkItemWithoutBody_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectWorkItemsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.updateWorkItem(value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteWorkItem_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteWorkItem("group/sub/project", 3_000_000_000L);

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("DELETE /api/v4/projects/group%2Fsub%2Fproject/-/work_items/3000000000");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteWorkItem_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().deleteWorkItem("group/sub/project", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deleteWorkItem_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectWorkItemsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.deleteWorkItem(value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listWorkItems_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, "[" + FileUtils.readString(GitLabWorkItemBasic.class, "work-item-basic.json") + "]"));

        final GitLabPage<GitLabWorkItemBasic> page = api().listWorkItems("group/sub/project");
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(WorkItemsCatalogFixtures.workItemBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/-/work_items");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listWorkItems_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, "[" + FileUtils.readString(GitLabWorkItemBasic.class, "work-item-basic.json") + "]"));

        final GitLabPage<GitLabWorkItemBasic> page = api().listWorkItems(
                        "group/sub/project", WorkItemsCatalogFixtures.projectWorkItemsListWorkItemsFilter());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(WorkItemsCatalogFixtures.workItemBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/-/work_items");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("cursor", "cursor");
        });
    }

    @Test
    void listWorkItems_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, "[" + FileUtils.readString(GitLabWorkItemBasic.class, "work-item-basic.json") + "]"));

        final GitLabPage<GitLabWorkItemBasic> page =
                api().listWorkItems("group/sub/project", GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(WorkItemsCatalogFixtures.workItemBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/-/work_items");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listWorkItems_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, "[" + FileUtils.readString(GitLabWorkItemBasic.class, "work-item-basic.json") + "]"));

        final GitLabPage<GitLabWorkItemBasic> page = api().listWorkItems(
                        "group/sub/project",
                        WorkItemsCatalogFixtures.projectWorkItemsListWorkItemsFilter(),
                        GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(WorkItemsCatalogFixtures.workItemBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/-/work_items");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("cursor", "cursor");
        });
    }

    @Test
    void listWorkItems_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitLabProjectWorkItemsApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.listWorkItems("group/sub/project", (GitLabProjectWorkItemsListWorkItemsFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listWorkItems_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitLabProjectWorkItemsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listWorkItems("group/sub/project", (GitLabPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listWorkItems_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitLabProjectWorkItemsApi api = api();
        final GitLabPageRequest request = GitLabKeysetRequest.of("id", "asc");

        final Throwable thrown = catchThrowable(() -> api.listWorkItems("group/sub/project", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a KEYSET page request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listWorkItems_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectWorkItemsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listWorkItems(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createWorkItem_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitLabWorkItemBasic.class, "work-item-basic.json")));

        final GitLabWorkItemBasic result = api().createWorkItem(
                        "group/sub/project", WorkItemsCatalogFixtures.projectWorkItemsCreateWorkItemPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(WorkItemsCatalogFixtures.workItemBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("POST /api/v4/projects/group%2Fsub%2Fproject/-/work_items");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"title\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createWorkItem_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createWorkItem(
                        "group/sub/project", WorkItemsCatalogFixtures.projectWorkItemsCreateWorkItemPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void createWorkItem_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectWorkItemsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createWorkItem("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createWorkItem_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectWorkItemsApi api = api();
        final GitLabProjectWorkItemsCreateWorkItemPayload payload =
                WorkItemsCatalogFixtures.projectWorkItemsCreateWorkItemPayload();

        final Throwable thrown = catchThrowable(() -> api.createWorkItem(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }
}
