package io.github.piotr_janczukowicz.gitlab.api.groupepicboards;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.gitlab.client.GitLabTier;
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
class GitLabGroupEpicBoardsApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitLabGroupEpicBoardsApi api() {
        return new GitLabGroupEpicBoardsApi(GitLabApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitLabGroupEpicBoardsApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void list_shouldRefuse_whenTheTierIsTooLow() {
        final GitLabGroupEpicBoardsApi lowTier =
                new GitLabGroupEpicBoardsApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.list("group/sub/project"));

        assertThat(thrown).isInstanceOf(GitLabTierException.class);
    }

    @Test
    void list_shouldSendNoRequest_whenTheTierIsTooLow() throws Exception {
        final GitLabGroupEpicBoardsApi lowTier =
                new GitLabGroupEpicBoardsApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.list("group/sub/project"));

        GitLabApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void list_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitLabEpicBoard.class, "epic-board.json") + "]"));

        final GitLabPage<GitLabEpicBoard> page = api().list("group/sub/project");
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(GroupEpicBoardsCatalogFixtures.epicBoard());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/groups/group%2Fsub%2Fproject/epic_boards");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void list_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitLabEpicBoard.class, "epic-board.json") + "]"));

        final GitLabPage<GitLabEpicBoard> page = api().list("group/sub/project", GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(GroupEpicBoardsCatalogFixtures.epicBoard());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/groups/group%2Fsub%2Fproject/epic_boards");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void list_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitLabGroupEpicBoardsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.list("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void list_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitLabGroupEpicBoardsApi api = api();
        final GitLabPageRequest request = GitLabKeysetRequest.of("id", "asc");

        final Throwable thrown = catchThrowable(() -> api.list("group/sub/project", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a KEYSET page request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void list_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabGroupEpicBoardsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.list(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void get_shouldRefuse_whenTheTierIsTooLow() {
        final GitLabGroupEpicBoardsApi lowTier =
                new GitLabGroupEpicBoardsApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.get("group/sub/project", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitLabTierException.class);
    }

    @Test
    void get_shouldSendNoRequest_whenTheTierIsTooLow() throws Exception {
        final GitLabGroupEpicBoardsApi lowTier =
                new GitLabGroupEpicBoardsApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.get("group/sub/project", 3_000_000_000L));

        GitLabApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void get_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitLabEpicBoard.class, "epic-board.json")));

        final Optional<GitLabEpicBoard> result = api().get("group/sub/project", 3_000_000_000L);
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(GroupEpicBoardsCatalogFixtures.epicBoard());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/groups/group%2Fsub%2Fproject/epic_boards/3000000000");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void get_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitLabEpicBoard> result = api().get("group/sub/project", 3_000_000_000L);

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void get_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabGroupEpicBoardsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.get(value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listLists_shouldRefuse_whenTheTierIsTooLow() {
        final GitLabGroupEpicBoardsApi lowTier =
                new GitLabGroupEpicBoardsApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.listLists("group/sub/project", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitLabTierException.class);
    }

    @Test
    void listLists_shouldSendNoRequest_whenTheTierIsTooLow() throws Exception {
        final GitLabGroupEpicBoardsApi lowTier =
                new GitLabGroupEpicBoardsApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.listLists("group/sub/project", 3_000_000_000L));

        GitLabApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void listLists_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitLabEpicBoardsListDetails.class, "epic-boards-list-details.json")
                                + "]"));

        final GitLabPage<GitLabEpicBoardsListDetails> page = api().listLists("group/sub/project", 3_000_000_000L);
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(GroupEpicBoardsCatalogFixtures.epicBoardsListDetails());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/groups/group%2Fsub%2Fproject/epic_boards/3000000000/lists");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listLists_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitLabEpicBoardsListDetails.class, "epic-boards-list-details.json")
                                + "]"));

        final GitLabPage<GitLabEpicBoardsListDetails> page =
                api().listLists("group/sub/project", 3_000_000_000L, GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(GroupEpicBoardsCatalogFixtures.epicBoardsListDetails());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/groups/group%2Fsub%2Fproject/epic_boards/3000000000/lists");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listLists_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitLabGroupEpicBoardsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listLists("group/sub/project", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listLists_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitLabGroupEpicBoardsApi api = api();
        final GitLabPageRequest request = GitLabKeysetRequest.of("id", "asc");

        final Throwable thrown = catchThrowable(() -> api.listLists("group/sub/project", 3_000_000_000L, request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a KEYSET page request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listLists_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabGroupEpicBoardsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listLists(value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getList_shouldRefuse_whenTheTierIsTooLow() {
        final GitLabGroupEpicBoardsApi lowTier =
                new GitLabGroupEpicBoardsApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown =
                catchThrowable(() -> lowTier.getList("group/sub/project", 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitLabTierException.class);
    }

    @Test
    void getList_shouldSendNoRequest_whenTheTierIsTooLow() throws Exception {
        final GitLabGroupEpicBoardsApi lowTier =
                new GitLabGroupEpicBoardsApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown =
                catchThrowable(() -> lowTier.getList("group/sub/project", 3_000_000_000L, 3_000_000_000L));

        GitLabApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getList_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitLabEpicBoardsListDetails.class, "epic-boards-list-details.json")));

        final Optional<GitLabEpicBoardsListDetails> result =
                api().getList("group/sub/project", 3_000_000_000L, 3_000_000_000L);
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(GroupEpicBoardsCatalogFixtures.epicBoardsListDetails());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/groups/group%2Fsub%2Fproject/epic_boards/3000000000/lists/3000000000");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getList_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitLabEpicBoardsListDetails> result =
                api().getList("group/sub/project", 3_000_000_000L, 3_000_000_000L);

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getList_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabGroupEpicBoardsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getList(value, 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }
}
