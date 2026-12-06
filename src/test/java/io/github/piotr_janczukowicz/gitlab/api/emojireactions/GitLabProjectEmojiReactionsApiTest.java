package io.github.piotr_janczukowicz.gitlab.api.emojireactions;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.gitlab.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabAwardEmoji;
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
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

@UnitTest
class GitLabProjectEmojiReactionsApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitLabProjectEmojiReactionsApi api() {
        return new GitLabProjectEmojiReactionsApi(GitLabApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitLabProjectEmojiReactionsApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void listIssuesAwardEmoji_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, "[" + FileUtils.readString(GitLabAwardEmoji.class, "award-emoji.json") + "]"));

        final GitLabPage<GitLabAwardEmoji> page = api().listIssuesAwardEmoji("group/sub/project", 3_000_000_000L);
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.awardEmoji());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/award_emoji");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listIssuesAwardEmoji_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, "[" + FileUtils.readString(GitLabAwardEmoji.class, "award-emoji.json") + "]"));

        final GitLabPage<GitLabAwardEmoji> page =
                api().listIssuesAwardEmoji("group/sub/project", 3_000_000_000L, GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.awardEmoji());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/award_emoji");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listIssuesAwardEmoji_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitLabProjectEmojiReactionsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listIssuesAwardEmoji("group/sub/project", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listIssuesAwardEmoji_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitLabProjectEmojiReactionsApi api = api();
        final GitLabPageRequest request = GitLabKeysetRequest.of("id", "asc");

        final Throwable thrown =
                catchThrowable(() -> api.listIssuesAwardEmoji("group/sub/project", 3_000_000_000L, request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a KEYSET page request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listIssuesAwardEmoji_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectEmojiReactionsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listIssuesAwardEmoji(value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createIssuesAwardEmoji_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitLabAwardEmoji.class, "award-emoji.json")));

        final GitLabAwardEmoji result = api().createIssuesAwardEmoji(
                        "group/sub/project",
                        3_000_000_000L,
                        EmojiReactionsCatalogFixtures.projectEmojiReactionsCreateIssuesAwardEmojiPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.awardEmoji());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("POST /api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/award_emoji");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"name\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createIssuesAwardEmoji_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createIssuesAwardEmoji(
                        "group/sub/project",
                        3_000_000_000L,
                        EmojiReactionsCatalogFixtures.projectEmojiReactionsCreateIssuesAwardEmojiPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void createIssuesAwardEmoji_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectEmojiReactionsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.createIssuesAwardEmoji("group/sub/project", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createIssuesAwardEmoji_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectEmojiReactionsApi api = api();
        final GitLabProjectEmojiReactionsCreateIssuesAwardEmojiPayload payload =
                EmojiReactionsCatalogFixtures.projectEmojiReactionsCreateIssuesAwardEmojiPayload();

        final Throwable thrown = catchThrowable(() -> api.createIssuesAwardEmoji(value, 3_000_000_000L, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getIssuesAwardEmoji_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitLabAwardEmoji.class, "award-emoji.json")));

        final Optional<GitLabAwardEmoji> result =
                api().getIssuesAwardEmoji("group/sub/project", 3_000_000_000L, 3_000_000_000L);
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(CommonCatalogFixtures.awardEmoji());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/award_emoji/3000000000");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getIssuesAwardEmoji_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitLabAwardEmoji> result =
                api().getIssuesAwardEmoji("group/sub/project", 3_000_000_000L, 3_000_000_000L);

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getIssuesAwardEmoji_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectEmojiReactionsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getIssuesAwardEmoji(value, 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteIssuesAwardEmoji_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteIssuesAwardEmoji("group/sub/project", 3_000_000_000L, 3_000_000_000L);

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "DELETE /api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/award_emoji/3000000000");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteIssuesAwardEmoji_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().deleteIssuesAwardEmoji("group/sub/project", 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deleteIssuesAwardEmoji_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectEmojiReactionsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.deleteIssuesAwardEmoji(value, 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listIssuesNotesAwardEmoji_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, "[" + FileUtils.readString(GitLabAwardEmoji.class, "award-emoji.json") + "]"));

        final GitLabPage<GitLabAwardEmoji> page =
                api().listIssuesNotesAwardEmoji("group/sub/project", 3_000_000_000L, 3_000_000_000L);
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.awardEmoji());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "GET /api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/notes/3000000000/award_emoji");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listIssuesNotesAwardEmoji_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, "[" + FileUtils.readString(GitLabAwardEmoji.class, "award-emoji.json") + "]"));

        final GitLabPage<GitLabAwardEmoji> page = api().listIssuesNotesAwardEmoji(
                        "group/sub/project", 3_000_000_000L, 3_000_000_000L, GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.awardEmoji());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "GET /api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/notes/3000000000/award_emoji");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listIssuesNotesAwardEmoji_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitLabProjectEmojiReactionsApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.listIssuesNotesAwardEmoji("group/sub/project", 3_000_000_000L, 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listIssuesNotesAwardEmoji_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitLabProjectEmojiReactionsApi api = api();
        final GitLabPageRequest request = GitLabKeysetRequest.of("id", "asc");

        final Throwable thrown = catchThrowable(
                () -> api.listIssuesNotesAwardEmoji("group/sub/project", 3_000_000_000L, 3_000_000_000L, request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a KEYSET page request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listIssuesNotesAwardEmoji_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectEmojiReactionsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listIssuesNotesAwardEmoji(value, 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createIssuesNotesAwardEmoji_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitLabAwardEmoji.class, "award-emoji.json")));

        final GitLabAwardEmoji result = api().createIssuesNotesAwardEmoji(
                        "group/sub/project",
                        3_000_000_000L,
                        3_000_000_000L,
                        EmojiReactionsCatalogFixtures.projectEmojiReactionsCreateIssuesNotesAwardEmojiPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.awardEmoji());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "POST /api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/notes/3000000000/award_emoji");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"name\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createIssuesNotesAwardEmoji_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createIssuesNotesAwardEmoji(
                        "group/sub/project",
                        3_000_000_000L,
                        3_000_000_000L,
                        EmojiReactionsCatalogFixtures.projectEmojiReactionsCreateIssuesNotesAwardEmojiPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void createIssuesNotesAwardEmoji_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectEmojiReactionsApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.createIssuesNotesAwardEmoji("group/sub/project", 3_000_000_000L, 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createIssuesNotesAwardEmoji_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectEmojiReactionsApi api = api();
        final GitLabProjectEmojiReactionsCreateIssuesNotesAwardEmojiPayload payload =
                EmojiReactionsCatalogFixtures.projectEmojiReactionsCreateIssuesNotesAwardEmojiPayload();

        final Throwable thrown =
                catchThrowable(() -> api.createIssuesNotesAwardEmoji(value, 3_000_000_000L, 3_000_000_000L, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getIssuesNotesAwardEmoji_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitLabAwardEmoji.class, "award-emoji.json")));

        final Optional<GitLabAwardEmoji> result =
                api().getIssuesNotesAwardEmoji("group/sub/project", 3_000_000_000L, 3_000_000_000L, 3_000_000_000L);
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(CommonCatalogFixtures.awardEmoji());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "GET /api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/notes/3000000000/award_emoji/3000000000");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getIssuesNotesAwardEmoji_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitLabAwardEmoji> result =
                api().getIssuesNotesAwardEmoji("group/sub/project", 3_000_000_000L, 3_000_000_000L, 3_000_000_000L);

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getIssuesNotesAwardEmoji_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectEmojiReactionsApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.getIssuesNotesAwardEmoji(value, 3_000_000_000L, 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteIssuesNotesAwardEmoji_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteIssuesNotesAwardEmoji("group/sub/project", 3_000_000_000L, 3_000_000_000L, 3_000_000_000L);

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "DELETE /api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/notes/3000000000/award_emoji/3000000000");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteIssuesNotesAwardEmoji_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() ->
                api().deleteIssuesNotesAwardEmoji("group/sub/project", 3_000_000_000L, 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deleteIssuesNotesAwardEmoji_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectEmojiReactionsApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.deleteIssuesNotesAwardEmoji(value, 3_000_000_000L, 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listRequestsAwardEmoji_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, "[" + FileUtils.readString(GitLabAwardEmoji.class, "award-emoji.json") + "]"));

        final GitLabPage<GitLabAwardEmoji> page = api().listRequestsAwardEmoji("group/sub/project", 3_000_000_000L);
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.awardEmoji());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/award_emoji");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listRequestsAwardEmoji_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, "[" + FileUtils.readString(GitLabAwardEmoji.class, "award-emoji.json") + "]"));

        final GitLabPage<GitLabAwardEmoji> page =
                api().listRequestsAwardEmoji("group/sub/project", 3_000_000_000L, GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.awardEmoji());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/award_emoji");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listRequestsAwardEmoji_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitLabProjectEmojiReactionsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listRequestsAwardEmoji("group/sub/project", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listRequestsAwardEmoji_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitLabProjectEmojiReactionsApi api = api();
        final GitLabPageRequest request = GitLabKeysetRequest.of("id", "asc");

        final Throwable thrown =
                catchThrowable(() -> api.listRequestsAwardEmoji("group/sub/project", 3_000_000_000L, request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a KEYSET page request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listRequestsAwardEmoji_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectEmojiReactionsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listRequestsAwardEmoji(value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createRequestsAwardEmoji_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitLabAwardEmoji.class, "award-emoji.json")));

        final GitLabAwardEmoji result = api().createRequestsAwardEmoji(
                        "group/sub/project",
                        3_000_000_000L,
                        EmojiReactionsCatalogFixtures.projectEmojiReactionsCreateRequestsAwardEmojiPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.awardEmoji());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("POST /api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/award_emoji");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"name\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createRequestsAwardEmoji_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createRequestsAwardEmoji(
                        "group/sub/project",
                        3_000_000_000L,
                        EmojiReactionsCatalogFixtures.projectEmojiReactionsCreateRequestsAwardEmojiPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void createRequestsAwardEmoji_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectEmojiReactionsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.createRequestsAwardEmoji("group/sub/project", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createRequestsAwardEmoji_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectEmojiReactionsApi api = api();
        final GitLabProjectEmojiReactionsCreateRequestsAwardEmojiPayload payload =
                EmojiReactionsCatalogFixtures.projectEmojiReactionsCreateRequestsAwardEmojiPayload();

        final Throwable thrown = catchThrowable(() -> api.createRequestsAwardEmoji(value, 3_000_000_000L, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getRequestsAwardEmoji_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitLabAwardEmoji.class, "award-emoji.json")));

        final Optional<GitLabAwardEmoji> result =
                api().getRequestsAwardEmoji("group/sub/project", 3_000_000_000L, 3_000_000_000L);
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(CommonCatalogFixtures.awardEmoji());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "GET /api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/award_emoji/3000000000");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getRequestsAwardEmoji_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitLabAwardEmoji> result =
                api().getRequestsAwardEmoji("group/sub/project", 3_000_000_000L, 3_000_000_000L);

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getRequestsAwardEmoji_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectEmojiReactionsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getRequestsAwardEmoji(value, 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteRequestsAwardEmoji_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteRequestsAwardEmoji("group/sub/project", 3_000_000_000L, 3_000_000_000L);

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "DELETE /api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/award_emoji/3000000000");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteRequestsAwardEmoji_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().deleteRequestsAwardEmoji("group/sub/project", 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deleteRequestsAwardEmoji_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectEmojiReactionsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.deleteRequestsAwardEmoji(value, 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listRequestsNotesAwardEmoji_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, "[" + FileUtils.readString(GitLabAwardEmoji.class, "award-emoji.json") + "]"));

        final GitLabPage<GitLabAwardEmoji> page =
                api().listRequestsNotesAwardEmoji("group/sub/project", 3_000_000_000L, 3_000_000_000L);
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.awardEmoji());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "GET /api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/notes/3000000000/award_emoji");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listRequestsNotesAwardEmoji_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, "[" + FileUtils.readString(GitLabAwardEmoji.class, "award-emoji.json") + "]"));

        final GitLabPage<GitLabAwardEmoji> page = api().listRequestsNotesAwardEmoji(
                        "group/sub/project", 3_000_000_000L, 3_000_000_000L, GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.awardEmoji());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "GET /api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/notes/3000000000/award_emoji");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listRequestsNotesAwardEmoji_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitLabProjectEmojiReactionsApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.listRequestsNotesAwardEmoji("group/sub/project", 3_000_000_000L, 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listRequestsNotesAwardEmoji_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitLabProjectEmojiReactionsApi api = api();
        final GitLabPageRequest request = GitLabKeysetRequest.of("id", "asc");

        final Throwable thrown = catchThrowable(
                () -> api.listRequestsNotesAwardEmoji("group/sub/project", 3_000_000_000L, 3_000_000_000L, request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a KEYSET page request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listRequestsNotesAwardEmoji_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectEmojiReactionsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listRequestsNotesAwardEmoji(value, 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createRequestsNotesAwardEmoji_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitLabAwardEmoji.class, "award-emoji.json")));

        final GitLabAwardEmoji result = api().createRequestsNotesAwardEmoji(
                        "group/sub/project",
                        3_000_000_000L,
                        3_000_000_000L,
                        EmojiReactionsCatalogFixtures.projectEmojiReactionsCreateRequestsNotesAwardEmojiPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.awardEmoji());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "POST /api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/notes/3000000000/award_emoji");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"name\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createRequestsNotesAwardEmoji_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createRequestsNotesAwardEmoji(
                        "group/sub/project",
                        3_000_000_000L,
                        3_000_000_000L,
                        EmojiReactionsCatalogFixtures.projectEmojiReactionsCreateRequestsNotesAwardEmojiPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void createRequestsNotesAwardEmoji_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectEmojiReactionsApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.createRequestsNotesAwardEmoji("group/sub/project", 3_000_000_000L, 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createRequestsNotesAwardEmoji_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectEmojiReactionsApi api = api();
        final GitLabProjectEmojiReactionsCreateRequestsNotesAwardEmojiPayload payload =
                EmojiReactionsCatalogFixtures.projectEmojiReactionsCreateRequestsNotesAwardEmojiPayload();

        final Throwable thrown =
                catchThrowable(() -> api.createRequestsNotesAwardEmoji(value, 3_000_000_000L, 3_000_000_000L, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getRequestsNotesAwardEmoji_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitLabAwardEmoji.class, "award-emoji.json")));

        final Optional<GitLabAwardEmoji> result =
                api().getRequestsNotesAwardEmoji("group/sub/project", 3_000_000_000L, 3_000_000_000L, 3_000_000_000L);
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(CommonCatalogFixtures.awardEmoji());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "GET /api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/notes/3000000000/award_emoji/3000000000");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getRequestsNotesAwardEmoji_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitLabAwardEmoji> result =
                api().getRequestsNotesAwardEmoji("group/sub/project", 3_000_000_000L, 3_000_000_000L, 3_000_000_000L);

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getRequestsNotesAwardEmoji_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectEmojiReactionsApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.getRequestsNotesAwardEmoji(value, 3_000_000_000L, 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteRequestsNotesAwardEmoji_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteRequestsNotesAwardEmoji("group/sub/project", 3_000_000_000L, 3_000_000_000L, 3_000_000_000L);

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "DELETE /api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/notes/3000000000/award_emoji/3000000000");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteRequestsNotesAwardEmoji_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().deleteRequestsNotesAwardEmoji(
                        "group/sub/project", 3_000_000_000L, 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deleteRequestsNotesAwardEmoji_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectEmojiReactionsApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.deleteRequestsNotesAwardEmoji(value, 3_000_000_000L, 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listSnippetsAwardEmoji_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, "[" + FileUtils.readString(GitLabAwardEmoji.class, "award-emoji.json") + "]"));

        final GitLabPage<GitLabAwardEmoji> page = api().listSnippetsAwardEmoji("group/sub/project", 3_000_000_000L);
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.awardEmoji());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000/award_emoji");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listSnippetsAwardEmoji_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, "[" + FileUtils.readString(GitLabAwardEmoji.class, "award-emoji.json") + "]"));

        final GitLabPage<GitLabAwardEmoji> page =
                api().listSnippetsAwardEmoji("group/sub/project", 3_000_000_000L, GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.awardEmoji());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000/award_emoji");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listSnippetsAwardEmoji_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitLabProjectEmojiReactionsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listSnippetsAwardEmoji("group/sub/project", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listSnippetsAwardEmoji_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitLabProjectEmojiReactionsApi api = api();
        final GitLabPageRequest request = GitLabKeysetRequest.of("id", "asc");

        final Throwable thrown =
                catchThrowable(() -> api.listSnippetsAwardEmoji("group/sub/project", 3_000_000_000L, request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a KEYSET page request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listSnippetsAwardEmoji_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectEmojiReactionsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listSnippetsAwardEmoji(value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createSnippetsAwardEmoji_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitLabAwardEmoji.class, "award-emoji.json")));

        final GitLabAwardEmoji result = api().createSnippetsAwardEmoji(
                        "group/sub/project",
                        3_000_000_000L,
                        EmojiReactionsCatalogFixtures.projectEmojiReactionsCreateSnippetsAwardEmojiPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.awardEmoji());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("POST /api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000/award_emoji");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"name\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createSnippetsAwardEmoji_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createSnippetsAwardEmoji(
                        "group/sub/project",
                        3_000_000_000L,
                        EmojiReactionsCatalogFixtures.projectEmojiReactionsCreateSnippetsAwardEmojiPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void createSnippetsAwardEmoji_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectEmojiReactionsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.createSnippetsAwardEmoji("group/sub/project", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createSnippetsAwardEmoji_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectEmojiReactionsApi api = api();
        final GitLabProjectEmojiReactionsCreateSnippetsAwardEmojiPayload payload =
                EmojiReactionsCatalogFixtures.projectEmojiReactionsCreateSnippetsAwardEmojiPayload();

        final Throwable thrown = catchThrowable(() -> api.createSnippetsAwardEmoji(value, 3_000_000_000L, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getSnippetsAwardEmoji_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitLabAwardEmoji.class, "award-emoji.json")));

        final Optional<GitLabAwardEmoji> result =
                api().getSnippetsAwardEmoji("group/sub/project", 3_000_000_000L, 3_000_000_000L);
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(CommonCatalogFixtures.awardEmoji());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000/award_emoji/3000000000");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getSnippetsAwardEmoji_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitLabAwardEmoji> result =
                api().getSnippetsAwardEmoji("group/sub/project", 3_000_000_000L, 3_000_000_000L);

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getSnippetsAwardEmoji_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectEmojiReactionsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getSnippetsAwardEmoji(value, 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteSnippetsAwardEmoji_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteSnippetsAwardEmoji("group/sub/project", 3_000_000_000L, 3_000_000_000L);

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "DELETE /api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000/award_emoji/3000000000");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteSnippetsAwardEmoji_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().deleteSnippetsAwardEmoji("group/sub/project", 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deleteSnippetsAwardEmoji_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectEmojiReactionsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.deleteSnippetsAwardEmoji(value, 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listSnippetsNotesAwardEmoji_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, "[" + FileUtils.readString(GitLabAwardEmoji.class, "award-emoji.json") + "]"));

        final GitLabPage<GitLabAwardEmoji> page =
                api().listSnippetsNotesAwardEmoji("group/sub/project", 3_000_000_000L, 3_000_000_000L);
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.awardEmoji());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "GET /api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000/notes/3000000000/award_emoji");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listSnippetsNotesAwardEmoji_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, "[" + FileUtils.readString(GitLabAwardEmoji.class, "award-emoji.json") + "]"));

        final GitLabPage<GitLabAwardEmoji> page = api().listSnippetsNotesAwardEmoji(
                        "group/sub/project", 3_000_000_000L, 3_000_000_000L, GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.awardEmoji());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "GET /api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000/notes/3000000000/award_emoji");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listSnippetsNotesAwardEmoji_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitLabProjectEmojiReactionsApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.listSnippetsNotesAwardEmoji("group/sub/project", 3_000_000_000L, 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listSnippetsNotesAwardEmoji_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitLabProjectEmojiReactionsApi api = api();
        final GitLabPageRequest request = GitLabKeysetRequest.of("id", "asc");

        final Throwable thrown = catchThrowable(
                () -> api.listSnippetsNotesAwardEmoji("group/sub/project", 3_000_000_000L, 3_000_000_000L, request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a KEYSET page request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listSnippetsNotesAwardEmoji_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectEmojiReactionsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listSnippetsNotesAwardEmoji(value, 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createSnippetsNotesAwardEmoji_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitLabAwardEmoji.class, "award-emoji.json")));

        final GitLabAwardEmoji result = api().createSnippetsNotesAwardEmoji(
                        "group/sub/project",
                        3_000_000_000L,
                        3_000_000_000L,
                        EmojiReactionsCatalogFixtures.projectEmojiReactionsCreateSnippetsNotesAwardEmojiPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.awardEmoji());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "POST /api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000/notes/3000000000/award_emoji");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"name\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createSnippetsNotesAwardEmoji_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createSnippetsNotesAwardEmoji(
                        "group/sub/project",
                        3_000_000_000L,
                        3_000_000_000L,
                        EmojiReactionsCatalogFixtures.projectEmojiReactionsCreateSnippetsNotesAwardEmojiPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void createSnippetsNotesAwardEmoji_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectEmojiReactionsApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.createSnippetsNotesAwardEmoji("group/sub/project", 3_000_000_000L, 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createSnippetsNotesAwardEmoji_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectEmojiReactionsApi api = api();
        final GitLabProjectEmojiReactionsCreateSnippetsNotesAwardEmojiPayload payload =
                EmojiReactionsCatalogFixtures.projectEmojiReactionsCreateSnippetsNotesAwardEmojiPayload();

        final Throwable thrown =
                catchThrowable(() -> api.createSnippetsNotesAwardEmoji(value, 3_000_000_000L, 3_000_000_000L, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getSnippetsNotesAwardEmoji_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitLabAwardEmoji.class, "award-emoji.json")));

        final Optional<GitLabAwardEmoji> result =
                api().getSnippetsNotesAwardEmoji("group/sub/project", 3_000_000_000L, 3_000_000_000L, 3_000_000_000L);
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(CommonCatalogFixtures.awardEmoji());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "GET /api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000/notes/3000000000/award_emoji/3000000000");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getSnippetsNotesAwardEmoji_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitLabAwardEmoji> result =
                api().getSnippetsNotesAwardEmoji("group/sub/project", 3_000_000_000L, 3_000_000_000L, 3_000_000_000L);

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getSnippetsNotesAwardEmoji_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectEmojiReactionsApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.getSnippetsNotesAwardEmoji(value, 3_000_000_000L, 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteSnippetsNotesAwardEmoji_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteSnippetsNotesAwardEmoji("group/sub/project", 3_000_000_000L, 3_000_000_000L, 3_000_000_000L);

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "DELETE /api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000/notes/3000000000/award_emoji/3000000000");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteSnippetsNotesAwardEmoji_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().deleteSnippetsNotesAwardEmoji(
                        "group/sub/project", 3_000_000_000L, 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deleteSnippetsNotesAwardEmoji_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectEmojiReactionsApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.deleteSnippetsNotesAwardEmoji(value, 3_000_000_000L, 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }
}
