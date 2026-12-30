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
class GitLabInstanceWorkItemsApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitLabInstanceWorkItemsApi api() {
        return new GitLabInstanceWorkItemsApi(GitLabApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitLabInstanceWorkItemsApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void listNamespacesWorkItemsFeatureFlags_shouldRefuse_whenTheTierIsTooLow() {
        final GitLabInstanceWorkItemsApi lowTier =
                new GitLabInstanceWorkItemsApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown =
                catchThrowable(() -> lowTier.listNamespacesWorkItemsFeatureFlags("group/sub/project", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitLabTierException.class);
    }

    @Test
    void listNamespacesWorkItemsFeatureFlags_shouldSendNoRequest_whenTheTierIsTooLow() throws Exception {
        final GitLabInstanceWorkItemsApi lowTier =
                new GitLabInstanceWorkItemsApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown =
                catchThrowable(() -> lowTier.listNamespacesWorkItemsFeatureFlags("group/sub/project", 3_000_000_000L));

        GitLabApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void listNamespacesWorkItemsFeatureFlags_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitLabWorkItemsFeaturesFeatureFlag.class,
                                        "work-items-features-feature-flag.json")
                                + "]"));

        final GitLabPage<GitLabWorkItemsFeaturesFeatureFlag> page =
                api().listNamespacesWorkItemsFeatureFlags("group/sub/project", 3_000_000_000L);
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(WorkItemsCatalogFixtures.workItemsFeaturesFeatureFlag());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/feature_flags");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listNamespacesWorkItemsFeatureFlags_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitLabWorkItemsFeaturesFeatureFlag.class,
                                        "work-items-features-feature-flag.json")
                                + "]"));

        final GitLabPage<GitLabWorkItemsFeaturesFeatureFlag> page = api().listNamespacesWorkItemsFeatureFlags(
                        "group/sub/project",
                        3_000_000_000L,
                        WorkItemsCatalogFixtures.instanceWorkItemsListNamespacesWorkItemsFeatureFlagsFilter());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(WorkItemsCatalogFixtures.workItemsFeaturesFeatureFlag());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/feature_flags");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("cursor", "cursor");
        });
    }

    @Test
    void listNamespacesWorkItemsFeatureFlags_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitLabWorkItemsFeaturesFeatureFlag.class,
                                        "work-items-features-feature-flag.json")
                                + "]"));

        final GitLabPage<GitLabWorkItemsFeaturesFeatureFlag> page = api().listNamespacesWorkItemsFeatureFlags(
                        "group/sub/project", 3_000_000_000L, GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(WorkItemsCatalogFixtures.workItemsFeaturesFeatureFlag());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/feature_flags");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listNamespacesWorkItemsFeatureFlags_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven()
            throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitLabWorkItemsFeaturesFeatureFlag.class,
                                        "work-items-features-feature-flag.json")
                                + "]"));

        final GitLabPage<GitLabWorkItemsFeaturesFeatureFlag> page = api().listNamespacesWorkItemsFeatureFlags(
                        "group/sub/project",
                        3_000_000_000L,
                        WorkItemsCatalogFixtures.instanceWorkItemsListNamespacesWorkItemsFeatureFlagsFilter(),
                        GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(WorkItemsCatalogFixtures.workItemsFeaturesFeatureFlag());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/feature_flags");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("cursor", "cursor");
        });
    }

    @Test
    void listNamespacesWorkItemsFeatureFlags_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitLabInstanceWorkItemsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listNamespacesWorkItemsFeatureFlags(
                "group/sub/project", 3_000_000_000L, (GitLabInstanceWorkItemsListNamespacesWorkItemsFeatureFlagsFilter)
                        null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listNamespacesWorkItemsFeatureFlags_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitLabInstanceWorkItemsApi api = api();

        final Throwable thrown = catchThrowable(() ->
                api.listNamespacesWorkItemsFeatureFlags("group/sub/project", 3_000_000_000L, (GitLabPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listNamespacesWorkItemsFeatureFlags_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitLabInstanceWorkItemsApi api = api();
        final GitLabPageRequest request = GitLabKeysetRequest.of("id", "asc");

        final Throwable thrown = catchThrowable(
                () -> api.listNamespacesWorkItemsFeatureFlags("group/sub/project", 3_000_000_000L, request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a KEYSET page request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listNamespacesWorkItemsFeatureFlags_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitLabInstanceWorkItemsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listNamespacesWorkItemsFeatureFlags(value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listNamespacesWorkItemsEmailParticipants_shouldReturnTheFirstPage_whenCalledWithTheDefaults()
            throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitLabWorkItemsEmailParticipant.class, "work-items-email-participant.json")
                                + "]"));

        final GitLabPage<GitLabWorkItemsEmailParticipant> page =
                api().listNamespacesWorkItemsEmailParticipants("group/sub/project", 3_000_000_000L);
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(WorkItemsCatalogFixtures.workItemsEmailParticipant());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "GET /api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/email_participants");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listNamespacesWorkItemsEmailParticipants_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitLabWorkItemsEmailParticipant.class, "work-items-email-participant.json")
                                + "]"));

        final GitLabPage<GitLabWorkItemsEmailParticipant> page = api().listNamespacesWorkItemsEmailParticipants(
                        "group/sub/project",
                        3_000_000_000L,
                        WorkItemsCatalogFixtures.instanceWorkItemsListNamespacesWorkItemsEmailParticipantsFilter());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(WorkItemsCatalogFixtures.workItemsEmailParticipant());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "GET /api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/email_participants");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("fields", "fields");
        });
    }

    @Test
    void listNamespacesWorkItemsEmailParticipants_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitLabWorkItemsEmailParticipant.class, "work-items-email-participant.json")
                                + "]"));

        final GitLabPage<GitLabWorkItemsEmailParticipant> page = api().listNamespacesWorkItemsEmailParticipants(
                        "group/sub/project", 3_000_000_000L, GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(WorkItemsCatalogFixtures.workItemsEmailParticipant());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "GET /api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/email_participants");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listNamespacesWorkItemsEmailParticipants_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven()
            throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitLabWorkItemsEmailParticipant.class, "work-items-email-participant.json")
                                + "]"));

        final GitLabPage<GitLabWorkItemsEmailParticipant> page = api().listNamespacesWorkItemsEmailParticipants(
                        "group/sub/project",
                        3_000_000_000L,
                        WorkItemsCatalogFixtures.instanceWorkItemsListNamespacesWorkItemsEmailParticipantsFilter(),
                        GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(WorkItemsCatalogFixtures.workItemsEmailParticipant());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "GET /api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/email_participants");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("fields", "fields");
        });
    }

    @Test
    void listNamespacesWorkItemsEmailParticipants_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitLabInstanceWorkItemsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listNamespacesWorkItemsEmailParticipants(
                "group/sub/project",
                3_000_000_000L,
                (GitLabInstanceWorkItemsListNamespacesWorkItemsEmailParticipantsFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listNamespacesWorkItemsEmailParticipants_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitLabInstanceWorkItemsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listNamespacesWorkItemsEmailParticipants(
                "group/sub/project", 3_000_000_000L, (GitLabPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listNamespacesWorkItemsEmailParticipants_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitLabInstanceWorkItemsApi api = api();
        final GitLabPageRequest request = GitLabKeysetRequest.of("id", "asc");

        final Throwable thrown = catchThrowable(
                () -> api.listNamespacesWorkItemsEmailParticipants("group/sub/project", 3_000_000_000L, request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a KEYSET page request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listNamespacesWorkItemsEmailParticipants_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitLabInstanceWorkItemsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listNamespacesWorkItemsEmailParticipants(value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listNamespacesWorkItemsDiscussionsNotes_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitLabNote.class, "note.json") + "]"));

        final GitLabPage<GitLabNote> page =
                api().listNamespacesWorkItemsDiscussionsNotes("group/sub/project", 3_000_000_000L, "discussion_id");
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.note());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "GET /api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/discussions/discussion_id/notes");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listNamespacesWorkItemsDiscussionsNotes_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitLabNote.class, "note.json") + "]"));

        final GitLabPage<GitLabNote> page = api().listNamespacesWorkItemsDiscussionsNotes(
                        "group/sub/project",
                        3_000_000_000L,
                        "discussion_id",
                        WorkItemsCatalogFixtures.instanceWorkItemsListNamespacesWorkItemsDiscussionsNotesFilter());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.note());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "GET /api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/discussions/discussion_id/notes");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("cursor", "cursor");
        });
    }

    @Test
    void listNamespacesWorkItemsDiscussionsNotes_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitLabNote.class, "note.json") + "]"));

        final GitLabPage<GitLabNote> page = api().listNamespacesWorkItemsDiscussionsNotes(
                        "group/sub/project", 3_000_000_000L, "discussion_id", GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.note());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "GET /api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/discussions/discussion_id/notes");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listNamespacesWorkItemsDiscussionsNotes_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven()
            throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitLabNote.class, "note.json") + "]"));

        final GitLabPage<GitLabNote> page = api().listNamespacesWorkItemsDiscussionsNotes(
                        "group/sub/project",
                        3_000_000_000L,
                        "discussion_id",
                        WorkItemsCatalogFixtures.instanceWorkItemsListNamespacesWorkItemsDiscussionsNotesFilter(),
                        GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.note());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "GET /api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/discussions/discussion_id/notes");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("cursor", "cursor");
        });
    }

    @Test
    void listNamespacesWorkItemsDiscussionsNotes_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitLabInstanceWorkItemsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listNamespacesWorkItemsDiscussionsNotes(
                "group/sub/project",
                3_000_000_000L,
                "discussion_id",
                (GitLabInstanceWorkItemsListNamespacesWorkItemsDiscussionsNotesFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listNamespacesWorkItemsDiscussionsNotes_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitLabInstanceWorkItemsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listNamespacesWorkItemsDiscussionsNotes(
                "group/sub/project", 3_000_000_000L, "discussion_id", (GitLabPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listNamespacesWorkItemsDiscussionsNotes_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitLabInstanceWorkItemsApi api = api();
        final GitLabPageRequest request = GitLabKeysetRequest.of("id", "asc");

        final Throwable thrown = catchThrowable(() -> api.listNamespacesWorkItemsDiscussionsNotes(
                "group/sub/project", 3_000_000_000L, "discussion_id", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a KEYSET page request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listNamespacesWorkItemsDiscussionsNotes_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitLabInstanceWorkItemsApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.listNamespacesWorkItemsDiscussionsNotes(value, 3_000_000_000L, "discussion_id"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createNamespacesWorkItemsDiscussionsNote_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any())).thenReturn(response(200, FileUtils.readString(GitLabNote.class, "note.json")));

        final GitLabNote result = api().createNamespacesWorkItemsDiscussionsNote(
                        "group/sub/project",
                        3_000_000_000L,
                        "discussion_id",
                        WorkItemsCatalogFixtures.instanceWorkItemsCreateNamespacesWorkItemsDiscussionsNotePayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.note());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "POST /api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/discussions/discussion_id/notes");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"body\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createNamespacesWorkItemsDiscussionsNote_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createNamespacesWorkItemsDiscussionsNote(
                        "group/sub/project",
                        3_000_000_000L,
                        "discussion_id",
                        WorkItemsCatalogFixtures.instanceWorkItemsCreateNamespacesWorkItemsDiscussionsNotePayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void createNamespacesWorkItemsDiscussionsNote_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabInstanceWorkItemsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createNamespacesWorkItemsDiscussionsNote(
                "group/sub/project", 3_000_000_000L, "discussion_id", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createNamespacesWorkItemsDiscussionsNote_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitLabInstanceWorkItemsApi api = api();
        final GitLabInstanceWorkItemsCreateNamespacesWorkItemsDiscussionsNotePayload payload =
                WorkItemsCatalogFixtures.instanceWorkItemsCreateNamespacesWorkItemsDiscussionsNotePayload();

        final Throwable thrown = catchThrowable(
                () -> api.createNamespacesWorkItemsDiscussionsNote(value, 3_000_000_000L, "discussion_id", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getNamespacesWorkItemsDiscussionsNote_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any())).thenReturn(response(200, FileUtils.readString(GitLabNote.class, "note.json")));

        final Optional<GitLabNote> result = api().getNamespacesWorkItemsDiscussionsNote(
                        "group/sub/project", 3_000_000_000L, "discussion_id", 3_000_000_000L);
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(CommonCatalogFixtures.note());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "GET /api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/discussions/discussion_id/notes/3000000000");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getNamespacesWorkItemsDiscussionsNote_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitLabNote> result = api().getNamespacesWorkItemsDiscussionsNote(
                        "group/sub/project", 3_000_000_000L, "discussion_id", 3_000_000_000L);

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getNamespacesWorkItemsDiscussionsNote_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitLabInstanceWorkItemsApi api = api();

        final Throwable thrown = catchThrowable(() ->
                api.getNamespacesWorkItemsDiscussionsNote(value, 3_000_000_000L, "discussion_id", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateNamespacesWorkItemsDiscussionsNote_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any())).thenReturn(response(200, FileUtils.readString(GitLabNote.class, "note.json")));

        final GitLabNote result = api().updateNamespacesWorkItemsDiscussionsNote(
                        "group/sub/project",
                        3_000_000_000L,
                        "discussion_id",
                        3_000_000_000L,
                        WorkItemsCatalogFixtures.instanceWorkItemsUpdateNamespacesWorkItemsDiscussionsNotePayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.note());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "PUT /api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/discussions/discussion_id/notes/3000000000");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"body\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updateNamespacesWorkItemsDiscussionsNote_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updateNamespacesWorkItemsDiscussionsNote(
                        "group/sub/project",
                        3_000_000_000L,
                        "discussion_id",
                        3_000_000_000L,
                        WorkItemsCatalogFixtures.instanceWorkItemsUpdateNamespacesWorkItemsDiscussionsNotePayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void updateNamespacesWorkItemsDiscussionsNote_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabInstanceWorkItemsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.updateNamespacesWorkItemsDiscussionsNote(
                "group/sub/project", 3_000_000_000L, "discussion_id", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateNamespacesWorkItemsDiscussionsNote_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitLabInstanceWorkItemsApi api = api();
        final GitLabInstanceWorkItemsUpdateNamespacesWorkItemsDiscussionsNotePayload payload =
                WorkItemsCatalogFixtures.instanceWorkItemsUpdateNamespacesWorkItemsDiscussionsNotePayload();

        final Throwable thrown = catchThrowable(() -> api.updateNamespacesWorkItemsDiscussionsNote(
                value, 3_000_000_000L, "discussion_id", 3_000_000_000L, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateNamespacesWorkItemsDiscussionsNoteWithoutBody_shouldReturnTheResource_whenResponseIsOk()
            throws Exception {
        when(transport.execute(any())).thenReturn(response(200, FileUtils.readString(GitLabNote.class, "note.json")));

        final GitLabNote result = api().updateNamespacesWorkItemsDiscussionsNote(
                        "group/sub/project", 3_000_000_000L, "discussion_id", 3_000_000_000L);
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.note());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "PUT /api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/discussions/discussion_id/notes/3000000000");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void updateNamespacesWorkItemsDiscussionsNoteWithoutBody_shouldThrowNotFound_whenResponseIsNotFound()
            throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updateNamespacesWorkItemsDiscussionsNote(
                        "group/sub/project", 3_000_000_000L, "discussion_id", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateNamespacesWorkItemsDiscussionsNoteWithoutBody_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitLabInstanceWorkItemsApi api = api();

        final Throwable thrown = catchThrowable(() ->
                api.updateNamespacesWorkItemsDiscussionsNote(value, 3_000_000_000L, "discussion_id", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteNamespacesWorkItemsDiscussionsNote_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteNamespacesWorkItemsDiscussionsNote(
                        "group/sub/project", 3_000_000_000L, "discussion_id", 3_000_000_000L);

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "DELETE /api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/discussions/discussion_id/notes/3000000000");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteNamespacesWorkItemsDiscussionsNote_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().deleteNamespacesWorkItemsDiscussionsNote(
                        "group/sub/project", 3_000_000_000L, "discussion_id", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deleteNamespacesWorkItemsDiscussionsNote_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitLabInstanceWorkItemsApi api = api();

        final Throwable thrown = catchThrowable(() ->
                api.deleteNamespacesWorkItemsDiscussionsNote(value, 3_000_000_000L, "discussion_id", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listNamespacesWorkItemsDiscussions_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitLabDiscussion.class, "discussion.json") + "]"));

        final GitLabPage<GitLabDiscussion> page =
                api().listNamespacesWorkItemsDiscussions("group/sub/project", 3_000_000_000L);
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.discussion());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/discussions");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listNamespacesWorkItemsDiscussions_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitLabDiscussion.class, "discussion.json") + "]"));

        final GitLabPage<GitLabDiscussion> page = api().listNamespacesWorkItemsDiscussions(
                        "group/sub/project",
                        3_000_000_000L,
                        WorkItemsCatalogFixtures.instanceWorkItemsListNamespacesWorkItemsDiscussionsFilter());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.discussion());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/discussions");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("sort", "asc");
        });
    }

    @Test
    void listNamespacesWorkItemsDiscussions_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitLabDiscussion.class, "discussion.json") + "]"));

        final GitLabPage<GitLabDiscussion> page = api().listNamespacesWorkItemsDiscussions(
                        "group/sub/project", 3_000_000_000L, GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.discussion());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/discussions");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listNamespacesWorkItemsDiscussions_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven()
            throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitLabDiscussion.class, "discussion.json") + "]"));

        final GitLabPage<GitLabDiscussion> page = api().listNamespacesWorkItemsDiscussions(
                        "group/sub/project",
                        3_000_000_000L,
                        WorkItemsCatalogFixtures.instanceWorkItemsListNamespacesWorkItemsDiscussionsFilter(),
                        GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.discussion());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/discussions");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("sort", "asc");
        });
    }

    @Test
    void listNamespacesWorkItemsDiscussions_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitLabInstanceWorkItemsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listNamespacesWorkItemsDiscussions(
                "group/sub/project", 3_000_000_000L, (GitLabInstanceWorkItemsListNamespacesWorkItemsDiscussionsFilter)
                        null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listNamespacesWorkItemsDiscussions_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitLabInstanceWorkItemsApi api = api();

        final Throwable thrown = catchThrowable(() ->
                api.listNamespacesWorkItemsDiscussions("group/sub/project", 3_000_000_000L, (GitLabPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listNamespacesWorkItemsDiscussions_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitLabInstanceWorkItemsApi api = api();
        final GitLabPageRequest request = GitLabKeysetRequest.of("id", "asc");

        final Throwable thrown = catchThrowable(
                () -> api.listNamespacesWorkItemsDiscussions("group/sub/project", 3_000_000_000L, request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a KEYSET page request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listNamespacesWorkItemsDiscussions_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabInstanceWorkItemsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listNamespacesWorkItemsDiscussions(value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createNamespacesWorkItemsDiscussion_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitLabDiscussion.class, "discussion.json")));

        final GitLabDiscussion result = api().createNamespacesWorkItemsDiscussion(
                        "group/sub/project",
                        3_000_000_000L,
                        WorkItemsCatalogFixtures.instanceWorkItemsCreateNamespacesWorkItemsDiscussionPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.discussion());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("POST /api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/discussions");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"body\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createNamespacesWorkItemsDiscussion_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createNamespacesWorkItemsDiscussion(
                        "group/sub/project",
                        3_000_000_000L,
                        WorkItemsCatalogFixtures.instanceWorkItemsCreateNamespacesWorkItemsDiscussionPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void createNamespacesWorkItemsDiscussion_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabInstanceWorkItemsApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.createNamespacesWorkItemsDiscussion("group/sub/project", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createNamespacesWorkItemsDiscussion_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitLabInstanceWorkItemsApi api = api();
        final GitLabInstanceWorkItemsCreateNamespacesWorkItemsDiscussionPayload payload =
                WorkItemsCatalogFixtures.instanceWorkItemsCreateNamespacesWorkItemsDiscussionPayload();

        final Throwable thrown =
                catchThrowable(() -> api.createNamespacesWorkItemsDiscussion(value, 3_000_000_000L, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getNamespacesWorkItemsDiscussion_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitLabDiscussion.class, "discussion.json")));

        final Optional<GitLabDiscussion> result =
                api().getNamespacesWorkItemsDiscussion("group/sub/project", 3_000_000_000L, "discussion_id");
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(CommonCatalogFixtures.discussion());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "GET /api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/discussions/discussion_id");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getNamespacesWorkItemsDiscussion_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitLabDiscussion> result =
                api().getNamespacesWorkItemsDiscussion("group/sub/project", 3_000_000_000L, "discussion_id");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getNamespacesWorkItemsDiscussion_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabInstanceWorkItemsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.getNamespacesWorkItemsDiscussion(value, 3_000_000_000L, "discussion_id"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateNamespacesWorkItemsDiscussion_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitLabDiscussion.class, "discussion.json")));

        final GitLabDiscussion result = api().updateNamespacesWorkItemsDiscussion(
                        "group/sub/project",
                        3_000_000_000L,
                        "discussion_id",
                        WorkItemsCatalogFixtures.instanceWorkItemsUpdateNamespacesWorkItemsDiscussionPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.discussion());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "PUT /api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/discussions/discussion_id");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"resolved\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updateNamespacesWorkItemsDiscussion_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updateNamespacesWorkItemsDiscussion(
                        "group/sub/project",
                        3_000_000_000L,
                        "discussion_id",
                        WorkItemsCatalogFixtures.instanceWorkItemsUpdateNamespacesWorkItemsDiscussionPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void updateNamespacesWorkItemsDiscussion_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabInstanceWorkItemsApi api = api();

        final Throwable thrown = catchThrowable(() ->
                api.updateNamespacesWorkItemsDiscussion("group/sub/project", 3_000_000_000L, "discussion_id", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateNamespacesWorkItemsDiscussion_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitLabInstanceWorkItemsApi api = api();
        final GitLabInstanceWorkItemsUpdateNamespacesWorkItemsDiscussionPayload payload =
                WorkItemsCatalogFixtures.instanceWorkItemsUpdateNamespacesWorkItemsDiscussionPayload();

        final Throwable thrown = catchThrowable(
                () -> api.updateNamespacesWorkItemsDiscussion(value, 3_000_000_000L, "discussion_id", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listNamespacesWorkItemsNotes_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitLabNote.class, "note.json") + "]"));

        final GitLabPage<GitLabNote> page = api().listNamespacesWorkItemsNotes("group/sub/project", 3_000_000_000L);
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.note());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/notes");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listNamespacesWorkItemsNotes_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitLabNote.class, "note.json") + "]"));

        final GitLabPage<GitLabNote> page = api().listNamespacesWorkItemsNotes(
                        "group/sub/project",
                        3_000_000_000L,
                        WorkItemsCatalogFixtures.instanceWorkItemsListNamespacesWorkItemsNotesFilter());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.note());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/notes");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("order_by", "created_at");
        });
    }

    @Test
    void listNamespacesWorkItemsNotes_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitLabNote.class, "note.json") + "]"));

        final GitLabPage<GitLabNote> page =
                api().listNamespacesWorkItemsNotes("group/sub/project", 3_000_000_000L, GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.note());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/notes");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listNamespacesWorkItemsNotes_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitLabNote.class, "note.json") + "]"));

        final GitLabPage<GitLabNote> page = api().listNamespacesWorkItemsNotes(
                        "group/sub/project",
                        3_000_000_000L,
                        WorkItemsCatalogFixtures.instanceWorkItemsListNamespacesWorkItemsNotesFilter(),
                        GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.note());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/notes");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("order_by", "created_at");
        });
    }

    @Test
    void listNamespacesWorkItemsNotes_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitLabInstanceWorkItemsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listNamespacesWorkItemsNotes(
                "group/sub/project", 3_000_000_000L, (GitLabInstanceWorkItemsListNamespacesWorkItemsNotesFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listNamespacesWorkItemsNotes_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitLabInstanceWorkItemsApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.listNamespacesWorkItemsNotes("group/sub/project", 3_000_000_000L, (GitLabPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listNamespacesWorkItemsNotes_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitLabInstanceWorkItemsApi api = api();
        final GitLabPageRequest request = GitLabKeysetRequest.of("id", "asc");

        final Throwable thrown =
                catchThrowable(() -> api.listNamespacesWorkItemsNotes("group/sub/project", 3_000_000_000L, request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a KEYSET page request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listNamespacesWorkItemsNotes_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabInstanceWorkItemsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listNamespacesWorkItemsNotes(value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createNamespacesWorkItemsNote_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any())).thenReturn(response(200, FileUtils.readString(GitLabNote.class, "note.json")));

        final GitLabNote result = api().createNamespacesWorkItemsNote(
                        "group/sub/project",
                        3_000_000_000L,
                        WorkItemsCatalogFixtures.instanceWorkItemsCreateNamespacesWorkItemsNotePayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.note());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("POST /api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/notes");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"body\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createNamespacesWorkItemsNote_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createNamespacesWorkItemsNote(
                        "group/sub/project",
                        3_000_000_000L,
                        WorkItemsCatalogFixtures.instanceWorkItemsCreateNamespacesWorkItemsNotePayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void createNamespacesWorkItemsNote_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabInstanceWorkItemsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.createNamespacesWorkItemsNote("group/sub/project", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createNamespacesWorkItemsNote_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabInstanceWorkItemsApi api = api();
        final GitLabInstanceWorkItemsCreateNamespacesWorkItemsNotePayload payload =
                WorkItemsCatalogFixtures.instanceWorkItemsCreateNamespacesWorkItemsNotePayload();

        final Throwable thrown =
                catchThrowable(() -> api.createNamespacesWorkItemsNote(value, 3_000_000_000L, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getNamespacesWorkItemsNote_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any())).thenReturn(response(200, FileUtils.readString(GitLabNote.class, "note.json")));

        final Optional<GitLabNote> result =
                api().getNamespacesWorkItemsNote("group/sub/project", 3_000_000_000L, 3_000_000_000L);
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(CommonCatalogFixtures.note());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/notes/3000000000");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getNamespacesWorkItemsNote_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitLabNote> result =
                api().getNamespacesWorkItemsNote("group/sub/project", 3_000_000_000L, 3_000_000_000L);

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getNamespacesWorkItemsNote_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabInstanceWorkItemsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.getNamespacesWorkItemsNote(value, 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateNamespacesWorkItemsNote_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any())).thenReturn(response(200, FileUtils.readString(GitLabNote.class, "note.json")));

        final GitLabNote result = api().updateNamespacesWorkItemsNote(
                        "group/sub/project",
                        3_000_000_000L,
                        3_000_000_000L,
                        WorkItemsCatalogFixtures.instanceWorkItemsUpdateNamespacesWorkItemsNotePayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.note());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/notes/3000000000");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"body\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updateNamespacesWorkItemsNote_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updateNamespacesWorkItemsNote(
                        "group/sub/project",
                        3_000_000_000L,
                        3_000_000_000L,
                        WorkItemsCatalogFixtures.instanceWorkItemsUpdateNamespacesWorkItemsNotePayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void updateNamespacesWorkItemsNote_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabInstanceWorkItemsApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.updateNamespacesWorkItemsNote("group/sub/project", 3_000_000_000L, 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateNamespacesWorkItemsNote_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabInstanceWorkItemsApi api = api();
        final GitLabInstanceWorkItemsUpdateNamespacesWorkItemsNotePayload payload =
                WorkItemsCatalogFixtures.instanceWorkItemsUpdateNamespacesWorkItemsNotePayload();

        final Throwable thrown =
                catchThrowable(() -> api.updateNamespacesWorkItemsNote(value, 3_000_000_000L, 3_000_000_000L, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteNamespacesWorkItemsNote_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteNamespacesWorkItemsNote("group/sub/project", 3_000_000_000L, 3_000_000_000L);

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "DELETE /api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/notes/3000000000");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteNamespacesWorkItemsNote_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().deleteNamespacesWorkItemsNote("group/sub/project", 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deleteNamespacesWorkItemsNote_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabInstanceWorkItemsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.deleteNamespacesWorkItemsNote(value, 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listNamespacesWorkItemsCurrentUserTodos_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitLabTodo.class, "todo.json") + "]"));

        final GitLabPage<GitLabTodo> page =
                api().listNamespacesWorkItemsCurrentUserTodos("group/sub/project", 3_000_000_000L);
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.todo());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "GET /api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/current_user_todos");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listNamespacesWorkItemsCurrentUserTodos_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitLabTodo.class, "todo.json") + "]"));

        final GitLabPage<GitLabTodo> page = api().listNamespacesWorkItemsCurrentUserTodos(
                        "group/sub/project",
                        3_000_000_000L,
                        WorkItemsCatalogFixtures.instanceWorkItemsListNamespacesWorkItemsCurrentUserTodosFilter());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.todo());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "GET /api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/current_user_todos");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("state", "pending");
        });
    }

    @Test
    void listNamespacesWorkItemsCurrentUserTodos_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitLabTodo.class, "todo.json") + "]"));

        final GitLabPage<GitLabTodo> page = api().listNamespacesWorkItemsCurrentUserTodos(
                        "group/sub/project", 3_000_000_000L, GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.todo());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "GET /api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/current_user_todos");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listNamespacesWorkItemsCurrentUserTodos_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven()
            throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitLabTodo.class, "todo.json") + "]"));

        final GitLabPage<GitLabTodo> page = api().listNamespacesWorkItemsCurrentUserTodos(
                        "group/sub/project",
                        3_000_000_000L,
                        WorkItemsCatalogFixtures.instanceWorkItemsListNamespacesWorkItemsCurrentUserTodosFilter(),
                        GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.todo());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "GET /api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/current_user_todos");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("state", "pending");
        });
    }

    @Test
    void listNamespacesWorkItemsCurrentUserTodos_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitLabInstanceWorkItemsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listNamespacesWorkItemsCurrentUserTodos(
                "group/sub/project",
                3_000_000_000L,
                (GitLabInstanceWorkItemsListNamespacesWorkItemsCurrentUserTodosFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listNamespacesWorkItemsCurrentUserTodos_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitLabInstanceWorkItemsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listNamespacesWorkItemsCurrentUserTodos(
                "group/sub/project", 3_000_000_000L, (GitLabPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listNamespacesWorkItemsCurrentUserTodos_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitLabInstanceWorkItemsApi api = api();
        final GitLabPageRequest request = GitLabKeysetRequest.of("id", "asc");

        final Throwable thrown = catchThrowable(
                () -> api.listNamespacesWorkItemsCurrentUserTodos("group/sub/project", 3_000_000_000L, request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a KEYSET page request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listNamespacesWorkItemsCurrentUserTodos_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitLabInstanceWorkItemsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listNamespacesWorkItemsCurrentUserTodos(value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listNamespacesWorkItemsRelatedMergeRequests_shouldReturnTheFirstPage_whenCalledWithTheDefaults()
            throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitLabMergeRequestBasic.class, "merge-request-basic.json") + "]"));

        final GitLabPage<GitLabMergeRequestBasic> page =
                api().listNamespacesWorkItemsRelatedMergeRequests("group/sub/project", 3_000_000_000L);
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.mergeRequestBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "GET /api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/related_merge_requests");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listNamespacesWorkItemsRelatedMergeRequests_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitLabMergeRequestBasic.class, "merge-request-basic.json") + "]"));

        final GitLabPage<GitLabMergeRequestBasic> page = api().listNamespacesWorkItemsRelatedMergeRequests(
                        "group/sub/project",
                        3_000_000_000L,
                        WorkItemsCatalogFixtures.instanceWorkItemsListNamespacesWorkItemsRelatedMergeRequestsFilter());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.mergeRequestBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "GET /api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/related_merge_requests");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("cursor", "cursor");
        });
    }

    @Test
    void listNamespacesWorkItemsRelatedMergeRequests_shouldReturnTheFirstPage_whenAPageRequestIsGiven()
            throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitLabMergeRequestBasic.class, "merge-request-basic.json") + "]"));

        final GitLabPage<GitLabMergeRequestBasic> page = api().listNamespacesWorkItemsRelatedMergeRequests(
                        "group/sub/project", 3_000_000_000L, GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.mergeRequestBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "GET /api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/related_merge_requests");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listNamespacesWorkItemsRelatedMergeRequests_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven()
            throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitLabMergeRequestBasic.class, "merge-request-basic.json") + "]"));

        final GitLabPage<GitLabMergeRequestBasic> page = api().listNamespacesWorkItemsRelatedMergeRequests(
                        "group/sub/project",
                        3_000_000_000L,
                        WorkItemsCatalogFixtures.instanceWorkItemsListNamespacesWorkItemsRelatedMergeRequestsFilter(),
                        GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.mergeRequestBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "GET /api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/related_merge_requests");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("cursor", "cursor");
        });
    }

    @Test
    void listNamespacesWorkItemsRelatedMergeRequests_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitLabInstanceWorkItemsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listNamespacesWorkItemsRelatedMergeRequests(
                "group/sub/project",
                3_000_000_000L,
                (GitLabInstanceWorkItemsListNamespacesWorkItemsRelatedMergeRequestsFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listNamespacesWorkItemsRelatedMergeRequests_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitLabInstanceWorkItemsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listNamespacesWorkItemsRelatedMergeRequests(
                "group/sub/project", 3_000_000_000L, (GitLabPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listNamespacesWorkItemsRelatedMergeRequests_shouldRefuse_whenThePageRequestKindIsUnsupported()
            throws Exception {
        final GitLabInstanceWorkItemsApi api = api();
        final GitLabPageRequest request = GitLabKeysetRequest.of("id", "asc");

        final Throwable thrown = catchThrowable(
                () -> api.listNamespacesWorkItemsRelatedMergeRequests("group/sub/project", 3_000_000_000L, request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a KEYSET page request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listNamespacesWorkItemsRelatedMergeRequests_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitLabInstanceWorkItemsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listNamespacesWorkItemsRelatedMergeRequests(value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listNamespacesWorkItemsRelatedBranches_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitLabWorkItemsFeaturesRelatedBranch.class,
                                        "work-items-features-related-branch.json")
                                + "]"));

        final GitLabPage<GitLabWorkItemsFeaturesRelatedBranch> page =
                api().listNamespacesWorkItemsRelatedBranches("group/sub/project", 3_000_000_000L);
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(WorkItemsCatalogFixtures.workItemsFeaturesRelatedBranch());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/related_branches");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listNamespacesWorkItemsRelatedBranches_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitLabWorkItemsFeaturesRelatedBranch.class,
                                        "work-items-features-related-branch.json")
                                + "]"));

        final GitLabPage<GitLabWorkItemsFeaturesRelatedBranch> page = api().listNamespacesWorkItemsRelatedBranches(
                        "group/sub/project",
                        3_000_000_000L,
                        WorkItemsCatalogFixtures.instanceWorkItemsListNamespacesWorkItemsRelatedBranchesFilter());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(WorkItemsCatalogFixtures.workItemsFeaturesRelatedBranch());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/related_branches");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("cursor", "cursor");
        });
    }

    @Test
    void listNamespacesWorkItemsRelatedBranches_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitLabWorkItemsFeaturesRelatedBranch.class,
                                        "work-items-features-related-branch.json")
                                + "]"));

        final GitLabPage<GitLabWorkItemsFeaturesRelatedBranch> page = api().listNamespacesWorkItemsRelatedBranches(
                        "group/sub/project", 3_000_000_000L, GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(WorkItemsCatalogFixtures.workItemsFeaturesRelatedBranch());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/related_branches");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listNamespacesWorkItemsRelatedBranches_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven()
            throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitLabWorkItemsFeaturesRelatedBranch.class,
                                        "work-items-features-related-branch.json")
                                + "]"));

        final GitLabPage<GitLabWorkItemsFeaturesRelatedBranch> page = api().listNamespacesWorkItemsRelatedBranches(
                        "group/sub/project",
                        3_000_000_000L,
                        WorkItemsCatalogFixtures.instanceWorkItemsListNamespacesWorkItemsRelatedBranchesFilter(),
                        GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(WorkItemsCatalogFixtures.workItemsFeaturesRelatedBranch());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/related_branches");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("cursor", "cursor");
        });
    }

    @Test
    void listNamespacesWorkItemsRelatedBranches_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitLabInstanceWorkItemsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listNamespacesWorkItemsRelatedBranches(
                "group/sub/project",
                3_000_000_000L,
                (GitLabInstanceWorkItemsListNamespacesWorkItemsRelatedBranchesFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listNamespacesWorkItemsRelatedBranches_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitLabInstanceWorkItemsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listNamespacesWorkItemsRelatedBranches(
                "group/sub/project", 3_000_000_000L, (GitLabPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listNamespacesWorkItemsRelatedBranches_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitLabInstanceWorkItemsApi api = api();
        final GitLabPageRequest request = GitLabKeysetRequest.of("id", "asc");

        final Throwable thrown = catchThrowable(
                () -> api.listNamespacesWorkItemsRelatedBranches("group/sub/project", 3_000_000_000L, request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a KEYSET page request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listNamespacesWorkItemsRelatedBranches_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitLabInstanceWorkItemsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listNamespacesWorkItemsRelatedBranches(value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listNamespacesWorkItemsClosingMergeRequests_shouldReturnTheFirstPage_whenCalledWithTheDefaults()
            throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitLabWorkItemsFeaturesClosingMergeRequest.class,
                                        "work-items-features-closing-merge-request.json")
                                + "]"));

        final GitLabPage<GitLabWorkItemsFeaturesClosingMergeRequest> page =
                api().listNamespacesWorkItemsClosingMergeRequests("group/sub/project", 3_000_000_000L);
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactly(WorkItemsCatalogFixtures.workItemsFeaturesClosingMergeRequest());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "GET /api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/closing_merge_requests");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listNamespacesWorkItemsClosingMergeRequests_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitLabWorkItemsFeaturesClosingMergeRequest.class,
                                        "work-items-features-closing-merge-request.json")
                                + "]"));

        final GitLabPage<GitLabWorkItemsFeaturesClosingMergeRequest> page =
                api().listNamespacesWorkItemsClosingMergeRequests(
                                "group/sub/project",
                                3_000_000_000L,
                                WorkItemsCatalogFixtures
                                        .instanceWorkItemsListNamespacesWorkItemsClosingMergeRequestsFilter());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactly(WorkItemsCatalogFixtures.workItemsFeaturesClosingMergeRequest());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "GET /api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/closing_merge_requests");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("cursor", "cursor");
        });
    }

    @Test
    void listNamespacesWorkItemsClosingMergeRequests_shouldReturnTheFirstPage_whenAPageRequestIsGiven()
            throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitLabWorkItemsFeaturesClosingMergeRequest.class,
                                        "work-items-features-closing-merge-request.json")
                                + "]"));

        final GitLabPage<GitLabWorkItemsFeaturesClosingMergeRequest> page =
                api().listNamespacesWorkItemsClosingMergeRequests(
                                "group/sub/project", 3_000_000_000L, GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactly(WorkItemsCatalogFixtures.workItemsFeaturesClosingMergeRequest());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "GET /api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/closing_merge_requests");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listNamespacesWorkItemsClosingMergeRequests_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven()
            throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitLabWorkItemsFeaturesClosingMergeRequest.class,
                                        "work-items-features-closing-merge-request.json")
                                + "]"));

        final GitLabPage<GitLabWorkItemsFeaturesClosingMergeRequest> page =
                api().listNamespacesWorkItemsClosingMergeRequests(
                                "group/sub/project",
                                3_000_000_000L,
                                WorkItemsCatalogFixtures
                                        .instanceWorkItemsListNamespacesWorkItemsClosingMergeRequestsFilter(),
                                GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactly(WorkItemsCatalogFixtures.workItemsFeaturesClosingMergeRequest());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "GET /api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/closing_merge_requests");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("cursor", "cursor");
        });
    }

    @Test
    void listNamespacesWorkItemsClosingMergeRequests_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitLabInstanceWorkItemsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listNamespacesWorkItemsClosingMergeRequests(
                "group/sub/project",
                3_000_000_000L,
                (GitLabInstanceWorkItemsListNamespacesWorkItemsClosingMergeRequestsFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listNamespacesWorkItemsClosingMergeRequests_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitLabInstanceWorkItemsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listNamespacesWorkItemsClosingMergeRequests(
                "group/sub/project", 3_000_000_000L, (GitLabPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listNamespacesWorkItemsClosingMergeRequests_shouldRefuse_whenThePageRequestKindIsUnsupported()
            throws Exception {
        final GitLabInstanceWorkItemsApi api = api();
        final GitLabPageRequest request = GitLabKeysetRequest.of("id", "asc");

        final Throwable thrown = catchThrowable(
                () -> api.listNamespacesWorkItemsClosingMergeRequests("group/sub/project", 3_000_000_000L, request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a KEYSET page request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listNamespacesWorkItemsClosingMergeRequests_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitLabInstanceWorkItemsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listNamespacesWorkItemsClosingMergeRequests(value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listNamespacesWorkItemsResourceLabelEvents_shouldReturnTheFirstPage_whenCalledWithTheDefaults()
            throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitLabResourceLabelEvent.class, "resource-label-event.json") + "]"));

        final GitLabPage<GitLabResourceLabelEvent> page =
                api().listNamespacesWorkItemsResourceLabelEvents("group/sub/project", 3_000_000_000L);
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.resourceLabelEvent());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "GET /api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/resource_label_events");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listNamespacesWorkItemsResourceLabelEvents_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitLabResourceLabelEvent.class, "resource-label-event.json") + "]"));

        final GitLabPage<GitLabResourceLabelEvent> page = api().listNamespacesWorkItemsResourceLabelEvents(
                        "group/sub/project",
                        3_000_000_000L,
                        WorkItemsCatalogFixtures.instanceWorkItemsListNamespacesWorkItemsResourceLabelEventsFilter());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.resourceLabelEvent());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "GET /api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/resource_label_events");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("cursor", "cursor");
        });
    }

    @Test
    void listNamespacesWorkItemsResourceLabelEvents_shouldReturnTheFirstPage_whenAPageRequestIsGiven()
            throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitLabResourceLabelEvent.class, "resource-label-event.json") + "]"));

        final GitLabPage<GitLabResourceLabelEvent> page = api().listNamespacesWorkItemsResourceLabelEvents(
                        "group/sub/project", 3_000_000_000L, GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.resourceLabelEvent());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "GET /api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/resource_label_events");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listNamespacesWorkItemsResourceLabelEvents_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven()
            throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitLabResourceLabelEvent.class, "resource-label-event.json") + "]"));

        final GitLabPage<GitLabResourceLabelEvent> page = api().listNamespacesWorkItemsResourceLabelEvents(
                        "group/sub/project",
                        3_000_000_000L,
                        WorkItemsCatalogFixtures.instanceWorkItemsListNamespacesWorkItemsResourceLabelEventsFilter(),
                        GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.resourceLabelEvent());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "GET /api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/resource_label_events");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("cursor", "cursor");
        });
    }

    @Test
    void listNamespacesWorkItemsResourceLabelEvents_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitLabInstanceWorkItemsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listNamespacesWorkItemsResourceLabelEvents(
                "group/sub/project",
                3_000_000_000L,
                (GitLabInstanceWorkItemsListNamespacesWorkItemsResourceLabelEventsFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listNamespacesWorkItemsResourceLabelEvents_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitLabInstanceWorkItemsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listNamespacesWorkItemsResourceLabelEvents(
                "group/sub/project", 3_000_000_000L, (GitLabPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listNamespacesWorkItemsResourceLabelEvents_shouldRefuse_whenThePageRequestKindIsUnsupported()
            throws Exception {
        final GitLabInstanceWorkItemsApi api = api();
        final GitLabPageRequest request = GitLabKeysetRequest.of("id", "asc");

        final Throwable thrown = catchThrowable(
                () -> api.listNamespacesWorkItemsResourceLabelEvents("group/sub/project", 3_000_000_000L, request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a KEYSET page request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listNamespacesWorkItemsResourceLabelEvents_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitLabInstanceWorkItemsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listNamespacesWorkItemsResourceLabelEvents(value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getNamespacesWorkItemsResourceLabelEvent_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitLabResourceLabelEvent.class, "resource-label-event.json")));

        final Optional<GitLabResourceLabelEvent> result =
                api().getNamespacesWorkItemsResourceLabelEvent("group/sub/project", 3_000_000_000L, 3_000_000_000L);
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(CommonCatalogFixtures.resourceLabelEvent());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "GET /api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/resource_label_events/3000000000");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getNamespacesWorkItemsResourceLabelEvent_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitLabResourceLabelEvent> result =
                api().getNamespacesWorkItemsResourceLabelEvent("group/sub/project", 3_000_000_000L, 3_000_000_000L);

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getNamespacesWorkItemsResourceLabelEvent_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitLabInstanceWorkItemsApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.getNamespacesWorkItemsResourceLabelEvent(value, 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listNamespacesWorkItemsAwardEmoji_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, "[" + FileUtils.readString(GitLabAwardEmoji.class, "award-emoji.json") + "]"));

        final GitLabPage<GitLabAwardEmoji> page =
                api().listNamespacesWorkItemsAwardEmoji("group/sub/project", 3_000_000_000L);
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.awardEmoji());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/award_emoji");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listNamespacesWorkItemsAwardEmoji_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, "[" + FileUtils.readString(GitLabAwardEmoji.class, "award-emoji.json") + "]"));

        final GitLabPage<GitLabAwardEmoji> page = api().listNamespacesWorkItemsAwardEmoji(
                        "group/sub/project",
                        3_000_000_000L,
                        WorkItemsCatalogFixtures.instanceWorkItemsListNamespacesWorkItemsAwardEmojiFilter());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.awardEmoji());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/award_emoji");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("cursor", "cursor");
        });
    }

    @Test
    void listNamespacesWorkItemsAwardEmoji_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, "[" + FileUtils.readString(GitLabAwardEmoji.class, "award-emoji.json") + "]"));

        final GitLabPage<GitLabAwardEmoji> page = api().listNamespacesWorkItemsAwardEmoji(
                        "group/sub/project", 3_000_000_000L, GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.awardEmoji());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/award_emoji");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listNamespacesWorkItemsAwardEmoji_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven()
            throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, "[" + FileUtils.readString(GitLabAwardEmoji.class, "award-emoji.json") + "]"));

        final GitLabPage<GitLabAwardEmoji> page = api().listNamespacesWorkItemsAwardEmoji(
                        "group/sub/project",
                        3_000_000_000L,
                        WorkItemsCatalogFixtures.instanceWorkItemsListNamespacesWorkItemsAwardEmojiFilter(),
                        GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.awardEmoji());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/award_emoji");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("cursor", "cursor");
        });
    }

    @Test
    void listNamespacesWorkItemsAwardEmoji_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitLabInstanceWorkItemsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listNamespacesWorkItemsAwardEmoji(
                "group/sub/project", 3_000_000_000L, (GitLabInstanceWorkItemsListNamespacesWorkItemsAwardEmojiFilter)
                        null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listNamespacesWorkItemsAwardEmoji_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitLabInstanceWorkItemsApi api = api();

        final Throwable thrown = catchThrowable(() ->
                api.listNamespacesWorkItemsAwardEmoji("group/sub/project", 3_000_000_000L, (GitLabPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listNamespacesWorkItemsAwardEmoji_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitLabInstanceWorkItemsApi api = api();
        final GitLabPageRequest request = GitLabKeysetRequest.of("id", "asc");

        final Throwable thrown = catchThrowable(
                () -> api.listNamespacesWorkItemsAwardEmoji("group/sub/project", 3_000_000_000L, request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a KEYSET page request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listNamespacesWorkItemsAwardEmoji_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabInstanceWorkItemsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listNamespacesWorkItemsAwardEmoji(value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listNamespacesWorkItemsLinkedResources_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitLabWorkItemsLinkedResource.class, "work-items-linked-resource.json")
                                + "]"));

        final GitLabPage<GitLabWorkItemsLinkedResource> page =
                api().listNamespacesWorkItemsLinkedResources("group/sub/project", 3_000_000_000L);
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(WorkItemsCatalogFixtures.workItemsLinkedResource());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/linked_resources");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listNamespacesWorkItemsLinkedResources_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitLabWorkItemsLinkedResource.class, "work-items-linked-resource.json")
                                + "]"));

        final GitLabPage<GitLabWorkItemsLinkedResource> page = api().listNamespacesWorkItemsLinkedResources(
                        "group/sub/project",
                        3_000_000_000L,
                        WorkItemsCatalogFixtures.instanceWorkItemsListNamespacesWorkItemsLinkedResourcesFilter());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(WorkItemsCatalogFixtures.workItemsLinkedResource());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/linked_resources");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("cursor", "cursor");
        });
    }

    @Test
    void listNamespacesWorkItemsLinkedResources_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitLabWorkItemsLinkedResource.class, "work-items-linked-resource.json")
                                + "]"));

        final GitLabPage<GitLabWorkItemsLinkedResource> page = api().listNamespacesWorkItemsLinkedResources(
                        "group/sub/project", 3_000_000_000L, GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(WorkItemsCatalogFixtures.workItemsLinkedResource());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/linked_resources");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listNamespacesWorkItemsLinkedResources_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven()
            throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitLabWorkItemsLinkedResource.class, "work-items-linked-resource.json")
                                + "]"));

        final GitLabPage<GitLabWorkItemsLinkedResource> page = api().listNamespacesWorkItemsLinkedResources(
                        "group/sub/project",
                        3_000_000_000L,
                        WorkItemsCatalogFixtures.instanceWorkItemsListNamespacesWorkItemsLinkedResourcesFilter(),
                        GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(WorkItemsCatalogFixtures.workItemsLinkedResource());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/linked_resources");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("cursor", "cursor");
        });
    }

    @Test
    void listNamespacesWorkItemsLinkedResources_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitLabInstanceWorkItemsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listNamespacesWorkItemsLinkedResources(
                "group/sub/project",
                3_000_000_000L,
                (GitLabInstanceWorkItemsListNamespacesWorkItemsLinkedResourcesFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listNamespacesWorkItemsLinkedResources_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitLabInstanceWorkItemsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listNamespacesWorkItemsLinkedResources(
                "group/sub/project", 3_000_000_000L, (GitLabPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listNamespacesWorkItemsLinkedResources_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitLabInstanceWorkItemsApi api = api();
        final GitLabPageRequest request = GitLabKeysetRequest.of("id", "asc");

        final Throwable thrown = catchThrowable(
                () -> api.listNamespacesWorkItemsLinkedResources("group/sub/project", 3_000_000_000L, request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a KEYSET page request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listNamespacesWorkItemsLinkedResources_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitLabInstanceWorkItemsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listNamespacesWorkItemsLinkedResources(value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listNamespacesWorkItemsLinkedItems_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitLabWorkItemsLinkedWorkItem.class, "work-items-linked-work-item.json")
                                + "]"));

        final GitLabPage<GitLabWorkItemsLinkedWorkItem> page =
                api().listNamespacesWorkItemsLinkedItems("group/sub/project", 3_000_000_000L);
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(WorkItemsCatalogFixtures.workItemsLinkedWorkItem());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/linked_items");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listNamespacesWorkItemsLinkedItems_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitLabWorkItemsLinkedWorkItem.class, "work-items-linked-work-item.json")
                                + "]"));

        final GitLabPage<GitLabWorkItemsLinkedWorkItem> page = api().listNamespacesWorkItemsLinkedItems(
                        "group/sub/project",
                        3_000_000_000L,
                        WorkItemsCatalogFixtures.instanceWorkItemsListNamespacesWorkItemsLinkedItemsFilter());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(WorkItemsCatalogFixtures.workItemsLinkedWorkItem());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/linked_items");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("fields", "fields");
        });
    }

    @Test
    void listNamespacesWorkItemsLinkedItems_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitLabWorkItemsLinkedWorkItem.class, "work-items-linked-work-item.json")
                                + "]"));

        final GitLabPage<GitLabWorkItemsLinkedWorkItem> page = api().listNamespacesWorkItemsLinkedItems(
                        "group/sub/project", 3_000_000_000L, GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(WorkItemsCatalogFixtures.workItemsLinkedWorkItem());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/linked_items");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listNamespacesWorkItemsLinkedItems_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven()
            throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitLabWorkItemsLinkedWorkItem.class, "work-items-linked-work-item.json")
                                + "]"));

        final GitLabPage<GitLabWorkItemsLinkedWorkItem> page = api().listNamespacesWorkItemsLinkedItems(
                        "group/sub/project",
                        3_000_000_000L,
                        WorkItemsCatalogFixtures.instanceWorkItemsListNamespacesWorkItemsLinkedItemsFilter(),
                        GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(WorkItemsCatalogFixtures.workItemsLinkedWorkItem());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/linked_items");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("fields", "fields");
        });
    }

    @Test
    void listNamespacesWorkItemsLinkedItems_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitLabInstanceWorkItemsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listNamespacesWorkItemsLinkedItems(
                "group/sub/project", 3_000_000_000L, (GitLabInstanceWorkItemsListNamespacesWorkItemsLinkedItemsFilter)
                        null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listNamespacesWorkItemsLinkedItems_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitLabInstanceWorkItemsApi api = api();

        final Throwable thrown = catchThrowable(() ->
                api.listNamespacesWorkItemsLinkedItems("group/sub/project", 3_000_000_000L, (GitLabPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listNamespacesWorkItemsLinkedItems_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitLabInstanceWorkItemsApi api = api();
        final GitLabPageRequest request = GitLabKeysetRequest.of("id", "asc");

        final Throwable thrown = catchThrowable(
                () -> api.listNamespacesWorkItemsLinkedItems("group/sub/project", 3_000_000_000L, request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a KEYSET page request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listNamespacesWorkItemsLinkedItems_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabInstanceWorkItemsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listNamespacesWorkItemsLinkedItems(value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listNamespacesWorkItemsChildren_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, "[" + FileUtils.readString(GitLabWorkItemBasic.class, "work-item-basic.json") + "]"));

        final GitLabPage<GitLabWorkItemBasic> page =
                api().listNamespacesWorkItemsChildren("group/sub/project", 3_000_000_000L);
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(WorkItemsCatalogFixtures.workItemBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/children");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listNamespacesWorkItemsChildren_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, "[" + FileUtils.readString(GitLabWorkItemBasic.class, "work-item-basic.json") + "]"));

        final GitLabPage<GitLabWorkItemBasic> page = api().listNamespacesWorkItemsChildren(
                        "group/sub/project",
                        3_000_000_000L,
                        WorkItemsCatalogFixtures.instanceWorkItemsListNamespacesWorkItemsChildrenFilter());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(WorkItemsCatalogFixtures.workItemBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/children");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("fields", "fields");
        });
    }

    @Test
    void listNamespacesWorkItemsChildren_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, "[" + FileUtils.readString(GitLabWorkItemBasic.class, "work-item-basic.json") + "]"));

        final GitLabPage<GitLabWorkItemBasic> page = api().listNamespacesWorkItemsChildren(
                        "group/sub/project", 3_000_000_000L, GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(WorkItemsCatalogFixtures.workItemBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/children");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listNamespacesWorkItemsChildren_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven()
            throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, "[" + FileUtils.readString(GitLabWorkItemBasic.class, "work-item-basic.json") + "]"));

        final GitLabPage<GitLabWorkItemBasic> page = api().listNamespacesWorkItemsChildren(
                        "group/sub/project",
                        3_000_000_000L,
                        WorkItemsCatalogFixtures.instanceWorkItemsListNamespacesWorkItemsChildrenFilter(),
                        GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(WorkItemsCatalogFixtures.workItemBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/children");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("fields", "fields");
        });
    }

    @Test
    void listNamespacesWorkItemsChildren_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitLabInstanceWorkItemsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listNamespacesWorkItemsChildren(
                "group/sub/project", 3_000_000_000L, (GitLabInstanceWorkItemsListNamespacesWorkItemsChildrenFilter)
                        null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listNamespacesWorkItemsChildren_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitLabInstanceWorkItemsApi api = api();

        final Throwable thrown = catchThrowable(() ->
                api.listNamespacesWorkItemsChildren("group/sub/project", 3_000_000_000L, (GitLabPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listNamespacesWorkItemsChildren_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitLabInstanceWorkItemsApi api = api();
        final GitLabPageRequest request = GitLabKeysetRequest.of("id", "asc");

        final Throwable thrown =
                catchThrowable(() -> api.listNamespacesWorkItemsChildren("group/sub/project", 3_000_000_000L, request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a KEYSET page request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listNamespacesWorkItemsChildren_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabInstanceWorkItemsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listNamespacesWorkItemsChildren(value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createNamespacesWorkItemsChildren_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitLabWorkItemBasic.class, "work-item-basic.json")));

        final GitLabWorkItemBasic result =
                api().createNamespacesWorkItemsChildren("group/sub/project", 3_000_000_000L, 3_000_000_000L);
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(WorkItemsCatalogFixtures.workItemBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "POST /api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/children/3000000000");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void createNamespacesWorkItemsChildren_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().createNamespacesWorkItemsChildren("group/sub/project", 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createNamespacesWorkItemsChildren_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabInstanceWorkItemsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.createNamespacesWorkItemsChildren(value, 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateNamespacesWorkItemsChildren_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitLabWorkItemBasic.class, "work-item-basic.json")));

        final GitLabWorkItemBasic result = api().updateNamespacesWorkItemsChildren(
                        "group/sub/project",
                        3_000_000_000L,
                        3_000_000_000L,
                        WorkItemsCatalogFixtures.instanceWorkItemsUpdateNamespacesWorkItemsChildrenPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(WorkItemsCatalogFixtures.workItemBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "PUT /api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/children/3000000000");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"move_before_id\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updateNamespacesWorkItemsChildren_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updateNamespacesWorkItemsChildren(
                        "group/sub/project",
                        3_000_000_000L,
                        3_000_000_000L,
                        WorkItemsCatalogFixtures.instanceWorkItemsUpdateNamespacesWorkItemsChildrenPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void updateNamespacesWorkItemsChildren_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabInstanceWorkItemsApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.updateNamespacesWorkItemsChildren("group/sub/project", 3_000_000_000L, 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateNamespacesWorkItemsChildren_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabInstanceWorkItemsApi api = api();
        final GitLabInstanceWorkItemsUpdateNamespacesWorkItemsChildrenPayload payload =
                WorkItemsCatalogFixtures.instanceWorkItemsUpdateNamespacesWorkItemsChildrenPayload();

        final Throwable thrown = catchThrowable(
                () -> api.updateNamespacesWorkItemsChildren(value, 3_000_000_000L, 3_000_000_000L, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateNamespacesWorkItemsChildrenWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitLabWorkItemBasic.class, "work-item-basic.json")));

        final GitLabWorkItemBasic result =
                api().updateNamespacesWorkItemsChildren("group/sub/project", 3_000_000_000L, 3_000_000_000L);
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(WorkItemsCatalogFixtures.workItemBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "PUT /api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/children/3000000000");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void updateNamespacesWorkItemsChildrenWithoutBody_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().updateNamespacesWorkItemsChildren("group/sub/project", 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateNamespacesWorkItemsChildrenWithoutBody_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitLabInstanceWorkItemsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.updateNamespacesWorkItemsChildren(value, 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteNamespacesWorkItemsChildren_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteNamespacesWorkItemsChildren("group/sub/project", 3_000_000_000L, 3_000_000_000L);

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "DELETE /api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000/children/3000000000");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteNamespacesWorkItemsChildren_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().deleteNamespacesWorkItemsChildren("group/sub/project", 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deleteNamespacesWorkItemsChildren_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabInstanceWorkItemsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.deleteNamespacesWorkItemsChildren(value, 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getNamespacesWorkItem_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitLabWorkItemBasic.class, "work-item-basic.json")));

        final Optional<GitLabWorkItemBasic> result = api().getNamespacesWorkItem("group/sub/project", 3_000_000_000L);
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(WorkItemsCatalogFixtures.workItemBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getNamespacesWorkItem_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitLabWorkItemBasic> result = api().getNamespacesWorkItem("group/sub/project", 3_000_000_000L);

        assertThat(result).isEmpty();
    }

    @Test
    void getNamespacesWorkItem_shouldSendTheFilter_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitLabWorkItemBasic.class, "work-item-basic.json")));

        api().getNamespacesWorkItem(
                        "group/sub/project",
                        3_000_000_000L,
                        WorkItemsCatalogFixtures.instanceWorkItemsGetNamespacesWorkItemFilter());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertThat(request.uri()).hasParameter("fields", "fields");
    }

    @Test
    void getNamespacesWorkItem_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitLabInstanceWorkItemsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.getNamespacesWorkItem("group/sub/project", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getNamespacesWorkItem_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabInstanceWorkItemsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getNamespacesWorkItem(value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateNamespacesWorkItem_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitLabWorkItemBasic.class, "work-item-basic.json")));

        final GitLabWorkItemBasic result = api().updateNamespacesWorkItem(
                        "group/sub/project",
                        3_000_000_000L,
                        WorkItemsCatalogFixtures.instanceWorkItemsUpdateNamespacesWorkItemPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(WorkItemsCatalogFixtures.workItemBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PATCH /api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"title\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updateNamespacesWorkItem_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updateNamespacesWorkItem(
                        "group/sub/project",
                        3_000_000_000L,
                        WorkItemsCatalogFixtures.instanceWorkItemsUpdateNamespacesWorkItemPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void updateNamespacesWorkItem_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabInstanceWorkItemsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.updateNamespacesWorkItem("group/sub/project", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateNamespacesWorkItem_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabInstanceWorkItemsApi api = api();
        final GitLabInstanceWorkItemsUpdateNamespacesWorkItemPayload payload =
                WorkItemsCatalogFixtures.instanceWorkItemsUpdateNamespacesWorkItemPayload();

        final Throwable thrown = catchThrowable(() -> api.updateNamespacesWorkItem(value, 3_000_000_000L, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateNamespacesWorkItemWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitLabWorkItemBasic.class, "work-item-basic.json")));

        final GitLabWorkItemBasic result = api().updateNamespacesWorkItem("group/sub/project", 3_000_000_000L);
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(WorkItemsCatalogFixtures.workItemBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PATCH /api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void updateNamespacesWorkItemWithoutBody_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().updateNamespacesWorkItem("group/sub/project", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateNamespacesWorkItemWithoutBody_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitLabInstanceWorkItemsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.updateNamespacesWorkItem(value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteNamespacesWorkItem_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteNamespacesWorkItem("group/sub/project", 3_000_000_000L);

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("DELETE /api/v4/namespaces/group%2Fsub%2Fproject/-/work_items/3000000000");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteNamespacesWorkItem_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().deleteNamespacesWorkItem("group/sub/project", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deleteNamespacesWorkItem_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabInstanceWorkItemsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.deleteNamespacesWorkItem(value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listNamespacesWorkItems_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, "[" + FileUtils.readString(GitLabWorkItemBasic.class, "work-item-basic.json") + "]"));

        final GitLabPage<GitLabWorkItemBasic> page = api().listNamespacesWorkItems("group/sub/project");
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(WorkItemsCatalogFixtures.workItemBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/namespaces/group%2Fsub%2Fproject/-/work_items");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listNamespacesWorkItems_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, "[" + FileUtils.readString(GitLabWorkItemBasic.class, "work-item-basic.json") + "]"));

        final GitLabPage<GitLabWorkItemBasic> page = api().listNamespacesWorkItems(
                        "group/sub/project", WorkItemsCatalogFixtures.instanceWorkItemsListNamespacesWorkItemsFilter());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(WorkItemsCatalogFixtures.workItemBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/namespaces/group%2Fsub%2Fproject/-/work_items");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("cursor", "cursor");
        });
    }

    @Test
    void listNamespacesWorkItems_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, "[" + FileUtils.readString(GitLabWorkItemBasic.class, "work-item-basic.json") + "]"));

        final GitLabPage<GitLabWorkItemBasic> page =
                api().listNamespacesWorkItems("group/sub/project", GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(WorkItemsCatalogFixtures.workItemBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/namespaces/group%2Fsub%2Fproject/-/work_items");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listNamespacesWorkItems_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, "[" + FileUtils.readString(GitLabWorkItemBasic.class, "work-item-basic.json") + "]"));

        final GitLabPage<GitLabWorkItemBasic> page = api().listNamespacesWorkItems(
                        "group/sub/project",
                        WorkItemsCatalogFixtures.instanceWorkItemsListNamespacesWorkItemsFilter(),
                        GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(WorkItemsCatalogFixtures.workItemBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/namespaces/group%2Fsub%2Fproject/-/work_items");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("cursor", "cursor");
        });
    }

    @Test
    void listNamespacesWorkItems_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitLabInstanceWorkItemsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listNamespacesWorkItems(
                "group/sub/project", (GitLabInstanceWorkItemsListNamespacesWorkItemsFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listNamespacesWorkItems_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitLabInstanceWorkItemsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listNamespacesWorkItems("group/sub/project", (GitLabPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listNamespacesWorkItems_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitLabInstanceWorkItemsApi api = api();
        final GitLabPageRequest request = GitLabKeysetRequest.of("id", "asc");

        final Throwable thrown = catchThrowable(() -> api.listNamespacesWorkItems("group/sub/project", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a KEYSET page request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listNamespacesWorkItems_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabInstanceWorkItemsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listNamespacesWorkItems(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createNamespacesWorkItem_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitLabWorkItemBasic.class, "work-item-basic.json")));

        final GitLabWorkItemBasic result = api().createNamespacesWorkItem(
                        "group/sub/project",
                        WorkItemsCatalogFixtures.instanceWorkItemsCreateNamespacesWorkItemPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(WorkItemsCatalogFixtures.workItemBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("POST /api/v4/namespaces/group%2Fsub%2Fproject/-/work_items");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"title\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createNamespacesWorkItem_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createNamespacesWorkItem(
                        "group/sub/project",
                        WorkItemsCatalogFixtures.instanceWorkItemsCreateNamespacesWorkItemPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void createNamespacesWorkItem_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabInstanceWorkItemsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createNamespacesWorkItem("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createNamespacesWorkItem_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabInstanceWorkItemsApi api = api();
        final GitLabInstanceWorkItemsCreateNamespacesWorkItemPayload payload =
                WorkItemsCatalogFixtures.instanceWorkItemsCreateNamespacesWorkItemPayload();

        final Throwable thrown = catchThrowable(() -> api.createNamespacesWorkItem(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }
}
