package io.github.piotr_janczukowicz.gitlab.api.search;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.gitlab.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabProjectSearchListItem;
import io.github.piotr_janczukowicz.gitlab.pagination.GitLabKeysetRequest;
import io.github.piotr_janczukowicz.gitlab.pagination.GitLabPage;
import io.github.piotr_janczukowicz.gitlab.pagination.GitLabPageNumberRequest;
import io.github.piotr_janczukowicz.gitlab.pagination.GitLabPageRequest;
import io.github.piotr_janczukowicz.gitlab.test.GitLabApiTestClients;
import io.github.piotr_janczukowicz.http.HttpRequest;
import io.github.piotr_janczukowicz.http.client.HttpAcceptedPolling;
import io.github.piotr_janczukowicz.http.client.HttpComputed;
import io.github.piotr_janczukowicz.http.transport.HttpTransport;
import io.github.piotr_janczukowicz.test.http.HttpTransportMocks;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.time.Duration;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

@UnitTest
class GitLabProjectSearchApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitLabProjectSearchApi api() {
        return new GitLabProjectSearchApi(GitLabApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitLabProjectSearchApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void getSemantic_shouldReturnTheResult_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(GitLabAiSemanticCodeResponse.class, "ai-semantic-code-response.json")));

        final Optional<GitLabAiSemanticCodeResponse> result =
                api().getSemantic("group/sub/project", GitLabProjectSearchGetSemanticFilter.of("q"));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(SearchCatalogFixtures.aiSemanticCodeResponse());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/search/semantic");
        });
    }

    @Test
    void getSemantic_shouldReturnNothing_whenResponseIsAccepted() throws Exception {
        when(transport.execute(any())).thenReturn(response(202, null));

        final Optional<GitLabAiSemanticCodeResponse> result =
                api().getSemantic("group/sub/project", GitLabProjectSearchGetSemanticFilter.of("q"));

        assertThat(result).isEmpty();
    }

    @Test
    void getSemantic_shouldReturnReady_whenResponseIsOkAndPollingIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(GitLabAiSemanticCodeResponse.class, "ai-semantic-code-response.json")));

        final HttpComputed<GitLabAiSemanticCodeResponse> result = api().getSemantic(
                        "group/sub/project",
                        GitLabProjectSearchGetSemanticFilter.of("q"),
                        new HttpAcceptedPolling(1, Duration.ZERO));

        assertThat(result).isEqualTo(new HttpComputed.Ready<>(SearchCatalogFixtures.aiSemanticCodeResponse()));
    }

    @Test
    void getSemantic_shouldReturnNotReady_whenResponseStaysAccepted() throws Exception {
        when(transport.execute(any())).thenReturn(response(202, null));

        final HttpComputed<GitLabAiSemanticCodeResponse> result = api().getSemantic(
                        "group/sub/project",
                        GitLabProjectSearchGetSemanticFilter.of("q"),
                        new HttpAcceptedPolling(1, Duration.ZERO));

        assertThat(result).isInstanceOf(HttpComputed.NotReady.class);
    }

    @Test
    void getSemantic_shouldRefuseNull_whenPollingIsNull() throws Exception {
        final GitLabProjectSearchApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.getSemantic("group/sub/project", GitLabProjectSearchGetSemanticFilter.of("q"), null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("polling");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getSemantic_shouldSendTheFilter_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(GitLabAiSemanticCodeResponse.class, "ai-semantic-code-response.json")));

        api().getSemantic("group/sub/project", SearchCatalogFixtures.projectSearchGetSemanticFilter());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertThat(request.uri()).hasParameter("directory_path", "directory_path");
    }

    @Test
    void getSemantic_shouldSendTheFilter_whenAFilterAndPollingAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(GitLabAiSemanticCodeResponse.class, "ai-semantic-code-response.json")));

        api().getSemantic(
                        "group/sub/project",
                        SearchCatalogFixtures.projectSearchGetSemanticFilter(),
                        new HttpAcceptedPolling(1, Duration.ZERO));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertThat(request.uri()).hasParameter("directory_path", "directory_path");
    }

    @Test
    void getSemantic_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitLabProjectSearchApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getSemantic("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getSemantic_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectSearchApi api = api();
        final GitLabProjectSearchGetSemanticFilter filter = GitLabProjectSearchGetSemanticFilter.of("q");

        final Throwable thrown = catchThrowable(() -> api.getSemantic(value, filter));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void list_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, "[" + FileUtils.readString(GitLabProjectSearchListItem.class, "issue-basic.json") + "]"));

        final GitLabPage<GitLabProjectSearchListItem> page = api().list(
                        "group/sub/project",
                        GitLabProjectSearchListFilter.of("search", GitLabProjectSearchListScope.ISSUES));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.issueBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/search");
            softly.assertThat(request.uri()).hasParameter("search", "search");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void list_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, "[" + FileUtils.readString(GitLabProjectSearchListItem.class, "issue-basic.json") + "]"));

        final GitLabPage<GitLabProjectSearchListItem> page =
                api().list("group/sub/project", SearchCatalogFixtures.projectSearchListFilter());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.issueBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/search");
            softly.assertThat(request.uri()).hasParameter("search", "search");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("ref", "ref");
        });
    }

    @Test
    void list_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, "[" + FileUtils.readString(GitLabProjectSearchListItem.class, "issue-basic.json") + "]"));

        final GitLabPage<GitLabProjectSearchListItem> page = api().list(
                        "group/sub/project",
                        GitLabProjectSearchListFilter.of("search", GitLabProjectSearchListScope.ISSUES),
                        GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.issueBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/search");
            softly.assertThat(request.uri()).hasParameter("search", "search");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void list_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, "[" + FileUtils.readString(GitLabProjectSearchListItem.class, "issue-basic.json") + "]"));

        final GitLabPage<GitLabProjectSearchListItem> page = api().list(
                        "group/sub/project",
                        SearchCatalogFixtures.projectSearchListFilter(),
                        GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.issueBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/search");
            softly.assertThat(request.uri()).hasParameter("search", "search");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("ref", "ref");
        });
    }

    @Test
    void list_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitLabProjectSearchApi api = api();

        final Throwable thrown = catchThrowable(() -> api.list("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void list_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitLabProjectSearchApi api = api();
        final GitLabProjectSearchListFilter filter =
                GitLabProjectSearchListFilter.of("search", GitLabProjectSearchListScope.ISSUES);

        final Throwable thrown = catchThrowable(() -> api.list("group/sub/project", filter, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void list_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitLabProjectSearchApi api = api();
        final GitLabProjectSearchListFilter filter =
                GitLabProjectSearchListFilter.of("search", GitLabProjectSearchListScope.ISSUES);
        final GitLabPageRequest request = GitLabKeysetRequest.of("id", "asc");

        final Throwable thrown = catchThrowable(() -> api.list("group/sub/project", filter, request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a KEYSET page request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void list_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectSearchApi api = api();
        final GitLabProjectSearchListFilter filter =
                GitLabProjectSearchListFilter.of("search", GitLabProjectSearchListScope.ISSUES);

        final Throwable thrown = catchThrowable(() -> api.list(value, filter));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }
}
