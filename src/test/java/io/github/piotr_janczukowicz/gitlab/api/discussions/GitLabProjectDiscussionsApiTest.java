package io.github.piotr_janczukowicz.gitlab.api.discussions;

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
class GitLabProjectDiscussionsApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitLabProjectDiscussionsApi api() {
        return new GitLabProjectDiscussionsApi(GitLabApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitLabProjectDiscussionsApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void listIssuesDiscussions_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitLabDiscussion.class, "discussion.json") + "]"));

        final GitLabPage<GitLabDiscussion> page = api().listIssuesDiscussions("group/sub/project", 3_000_000_000L);
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(DiscussionsCatalogFixtures.discussion());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/discussions");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listIssuesDiscussions_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitLabDiscussion.class, "discussion.json") + "]"));

        final GitLabPage<GitLabDiscussion> page =
                api().listIssuesDiscussions("group/sub/project", 3_000_000_000L, GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(DiscussionsCatalogFixtures.discussion());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/discussions");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listIssuesDiscussions_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitLabProjectDiscussionsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listIssuesDiscussions("group/sub/project", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listIssuesDiscussions_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitLabProjectDiscussionsApi api = api();
        final GitLabPageRequest request = GitLabKeysetRequest.of("id", "asc");

        final Throwable thrown =
                catchThrowable(() -> api.listIssuesDiscussions("group/sub/project", 3_000_000_000L, request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a KEYSET page request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listIssuesDiscussions_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectDiscussionsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listIssuesDiscussions(value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createIssuesDiscussions_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitLabDiscussion.class, "discussion.json")));

        final GitLabDiscussion result = api().createIssuesDiscussions(
                        "group/sub/project",
                        3_000_000_000L,
                        DiscussionsCatalogFixtures.projectDiscussionsCreateIssuesDiscussionsPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(DiscussionsCatalogFixtures.discussion());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("POST /api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/discussions");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"body\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createIssuesDiscussions_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createIssuesDiscussions(
                        "group/sub/project",
                        3_000_000_000L,
                        DiscussionsCatalogFixtures.projectDiscussionsCreateIssuesDiscussionsPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void createIssuesDiscussions_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectDiscussionsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.createIssuesDiscussions("group/sub/project", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createIssuesDiscussions_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectDiscussionsApi api = api();
        final GitLabProjectDiscussionsCreateIssuesDiscussionsPayload payload =
                DiscussionsCatalogFixtures.projectDiscussionsCreateIssuesDiscussionsPayload();

        final Throwable thrown = catchThrowable(() -> api.createIssuesDiscussions(value, 3_000_000_000L, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getIssuesDiscussions_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitLabDiscussion.class, "discussion.json")));

        final Optional<GitLabDiscussion> result =
                api().getIssuesDiscussions("group/sub/project", 3_000_000_000L, "discussion_id");
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(DiscussionsCatalogFixtures.discussion());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "GET /api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/discussions/discussion_id");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getIssuesDiscussions_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitLabDiscussion> result =
                api().getIssuesDiscussions("group/sub/project", 3_000_000_000L, "discussion_id");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getIssuesDiscussions_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectDiscussionsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getIssuesDiscussions(value, 3_000_000_000L, "discussion_id"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateIssuesDiscussions_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitLabDiscussion.class, "discussion.json")));

        final GitLabDiscussion result = api().updateIssuesDiscussions(
                        "group/sub/project",
                        3_000_000_000L,
                        "discussion_id",
                        DiscussionsCatalogFixtures.projectDiscussionsUpdateIssuesDiscussionsPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(DiscussionsCatalogFixtures.discussion());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "PUT /api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/discussions/discussion_id");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"resolved\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updateIssuesDiscussions_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updateIssuesDiscussions(
                        "group/sub/project",
                        3_000_000_000L,
                        "discussion_id",
                        DiscussionsCatalogFixtures.projectDiscussionsUpdateIssuesDiscussionsPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void updateIssuesDiscussions_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectDiscussionsApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.updateIssuesDiscussions("group/sub/project", 3_000_000_000L, "discussion_id", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateIssuesDiscussions_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectDiscussionsApi api = api();
        final GitLabProjectDiscussionsUpdateIssuesDiscussionsPayload payload =
                DiscussionsCatalogFixtures.projectDiscussionsUpdateIssuesDiscussionsPayload();

        final Throwable thrown =
                catchThrowable(() -> api.updateIssuesDiscussions(value, 3_000_000_000L, "discussion_id", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listSnippetsDiscussions_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitLabDiscussion.class, "discussion.json") + "]"));

        final GitLabPage<GitLabDiscussion> page = api().listSnippetsDiscussions("group/sub/project", 3_000_000_000L);
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(DiscussionsCatalogFixtures.discussion());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000/discussions");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listSnippetsDiscussions_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitLabDiscussion.class, "discussion.json") + "]"));

        final GitLabPage<GitLabDiscussion> page =
                api().listSnippetsDiscussions("group/sub/project", 3_000_000_000L, GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(DiscussionsCatalogFixtures.discussion());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000/discussions");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listSnippetsDiscussions_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitLabProjectDiscussionsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listSnippetsDiscussions("group/sub/project", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listSnippetsDiscussions_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitLabProjectDiscussionsApi api = api();
        final GitLabPageRequest request = GitLabKeysetRequest.of("id", "asc");

        final Throwable thrown =
                catchThrowable(() -> api.listSnippetsDiscussions("group/sub/project", 3_000_000_000L, request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a KEYSET page request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listSnippetsDiscussions_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectDiscussionsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listSnippetsDiscussions(value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createSnippetsDiscussions_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitLabDiscussion.class, "discussion.json")));

        final GitLabDiscussion result = api().createSnippetsDiscussions(
                        "group/sub/project",
                        3_000_000_000L,
                        DiscussionsCatalogFixtures.projectDiscussionsCreateSnippetsDiscussionsPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(DiscussionsCatalogFixtures.discussion());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("POST /api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000/discussions");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"body\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createSnippetsDiscussions_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createSnippetsDiscussions(
                        "group/sub/project",
                        3_000_000_000L,
                        DiscussionsCatalogFixtures.projectDiscussionsCreateSnippetsDiscussionsPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void createSnippetsDiscussions_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectDiscussionsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.createSnippetsDiscussions("group/sub/project", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createSnippetsDiscussions_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectDiscussionsApi api = api();
        final GitLabProjectDiscussionsCreateSnippetsDiscussionsPayload payload =
                DiscussionsCatalogFixtures.projectDiscussionsCreateSnippetsDiscussionsPayload();

        final Throwable thrown = catchThrowable(() -> api.createSnippetsDiscussions(value, 3_000_000_000L, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getSnippetsDiscussions_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitLabDiscussion.class, "discussion.json")));

        final Optional<GitLabDiscussion> result =
                api().getSnippetsDiscussions("group/sub/project", 3_000_000_000L, "discussion_id");
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(DiscussionsCatalogFixtures.discussion());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "GET /api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000/discussions/discussion_id");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getSnippetsDiscussions_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitLabDiscussion> result =
                api().getSnippetsDiscussions("group/sub/project", 3_000_000_000L, "discussion_id");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getSnippetsDiscussions_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectDiscussionsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.getSnippetsDiscussions(value, 3_000_000_000L, "discussion_id"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listRequestsDiscussions_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitLabDiscussion.class, "discussion.json") + "]"));

        final GitLabPage<GitLabDiscussion> page = api().listRequestsDiscussions("group/sub/project", 3_000_000_000L);
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(DiscussionsCatalogFixtures.discussion());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/discussions");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listRequestsDiscussions_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitLabDiscussion.class, "discussion.json") + "]"));

        final GitLabPage<GitLabDiscussion> page =
                api().listRequestsDiscussions("group/sub/project", 3_000_000_000L, GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(DiscussionsCatalogFixtures.discussion());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/discussions");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listRequestsDiscussions_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitLabProjectDiscussionsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listRequestsDiscussions("group/sub/project", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listRequestsDiscussions_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitLabProjectDiscussionsApi api = api();
        final GitLabPageRequest request = GitLabKeysetRequest.of("id", "asc");

        final Throwable thrown =
                catchThrowable(() -> api.listRequestsDiscussions("group/sub/project", 3_000_000_000L, request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a KEYSET page request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listRequestsDiscussions_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectDiscussionsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listRequestsDiscussions(value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createRequestsDiscussions_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitLabDiscussion.class, "discussion.json")));

        final GitLabDiscussion result = api().createRequestsDiscussions(
                        "group/sub/project",
                        3_000_000_000L,
                        DiscussionsCatalogFixtures.projectDiscussionsCreateRequestsDiscussionsPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(DiscussionsCatalogFixtures.discussion());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("POST /api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/discussions");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"body\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createRequestsDiscussions_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createRequestsDiscussions(
                        "group/sub/project",
                        3_000_000_000L,
                        DiscussionsCatalogFixtures.projectDiscussionsCreateRequestsDiscussionsPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void createRequestsDiscussions_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectDiscussionsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.createRequestsDiscussions("group/sub/project", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createRequestsDiscussions_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectDiscussionsApi api = api();
        final GitLabProjectDiscussionsCreateRequestsDiscussionsPayload payload =
                DiscussionsCatalogFixtures.projectDiscussionsCreateRequestsDiscussionsPayload();

        final Throwable thrown = catchThrowable(() -> api.createRequestsDiscussions(value, 3_000_000_000L, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getRequestsDiscussions_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitLabDiscussion.class, "discussion.json")));

        final Optional<GitLabDiscussion> result =
                api().getRequestsDiscussions("group/sub/project", 3_000_000_000L, "discussion_id");
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(DiscussionsCatalogFixtures.discussion());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "GET /api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/discussions/discussion_id");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getRequestsDiscussions_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitLabDiscussion> result =
                api().getRequestsDiscussions("group/sub/project", 3_000_000_000L, "discussion_id");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getRequestsDiscussions_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectDiscussionsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.getRequestsDiscussions(value, 3_000_000_000L, "discussion_id"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateRequestsDiscussions_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitLabDiscussion.class, "discussion.json")));

        final GitLabDiscussion result = api().updateRequestsDiscussions(
                        "group/sub/project",
                        3_000_000_000L,
                        "discussion_id",
                        DiscussionsCatalogFixtures.projectDiscussionsUpdateRequestsDiscussionsPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(DiscussionsCatalogFixtures.discussion());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "PUT /api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/discussions/discussion_id");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"resolved\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updateRequestsDiscussions_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updateRequestsDiscussions(
                        "group/sub/project",
                        3_000_000_000L,
                        "discussion_id",
                        DiscussionsCatalogFixtures.projectDiscussionsUpdateRequestsDiscussionsPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void updateRequestsDiscussions_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectDiscussionsApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.updateRequestsDiscussions("group/sub/project", 3_000_000_000L, "discussion_id", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateRequestsDiscussions_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectDiscussionsApi api = api();
        final GitLabProjectDiscussionsUpdateRequestsDiscussionsPayload payload =
                DiscussionsCatalogFixtures.projectDiscussionsUpdateRequestsDiscussionsPayload();

        final Throwable thrown =
                catchThrowable(() -> api.updateRequestsDiscussions(value, 3_000_000_000L, "discussion_id", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listRepositoryCommitsDiscussions_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitLabDiscussion.class, "discussion.json") + "]"));

        final GitLabPage<GitLabDiscussion> page =
                api().listRepositoryCommitsDiscussions("group/sub/project", "noteable_id");
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(DiscussionsCatalogFixtures.discussion());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/repository/commits/noteable_id/discussions");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listRepositoryCommitsDiscussions_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitLabDiscussion.class, "discussion.json") + "]"));

        final GitLabPage<GitLabDiscussion> page = api().listRepositoryCommitsDiscussions(
                        "group/sub/project", "noteable_id", GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(DiscussionsCatalogFixtures.discussion());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/repository/commits/noteable_id/discussions");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listRepositoryCommitsDiscussions_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitLabProjectDiscussionsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listRepositoryCommitsDiscussions("group/sub/project", "noteable_id", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listRepositoryCommitsDiscussions_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitLabProjectDiscussionsApi api = api();
        final GitLabPageRequest request = GitLabKeysetRequest.of("id", "asc");

        final Throwable thrown =
                catchThrowable(() -> api.listRepositoryCommitsDiscussions("group/sub/project", "noteable_id", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a KEYSET page request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listRepositoryCommitsDiscussions_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectDiscussionsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listRepositoryCommitsDiscussions(value, "noteable_id"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createRepositoryCommitsDiscussion_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitLabDiscussion.class, "discussion.json")));

        final GitLabDiscussion result = api().createRepositoryCommitsDiscussion(
                        "group/sub/project",
                        "noteable_id",
                        DiscussionsCatalogFixtures.projectCommitDiscussionCreatePayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(DiscussionsCatalogFixtures.discussion());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "POST /api/v4/projects/group%2Fsub%2Fproject/repository/commits/noteable_id/discussions");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"body\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createRepositoryCommitsDiscussion_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createRepositoryCommitsDiscussion(
                        "group/sub/project",
                        "noteable_id",
                        DiscussionsCatalogFixtures.projectCommitDiscussionCreatePayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void createRepositoryCommitsDiscussion_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectDiscussionsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.createRepositoryCommitsDiscussion("group/sub/project", "noteable_id", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createRepositoryCommitsDiscussion_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectDiscussionsApi api = api();
        final GitLabProjectCommitDiscussionCreatePayload payload =
                DiscussionsCatalogFixtures.projectCommitDiscussionCreatePayload();

        final Throwable thrown =
                catchThrowable(() -> api.createRepositoryCommitsDiscussion(value, "noteable_id", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getRepositoryCommitsDiscussion_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitLabDiscussion.class, "discussion.json")));

        final Optional<GitLabDiscussion> result =
                api().getRepositoryCommitsDiscussion("group/sub/project", "noteable_id", "discussion_id");
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(DiscussionsCatalogFixtures.discussion());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "GET /api/v4/projects/group%2Fsub%2Fproject/repository/commits/noteable_id/discussions/discussion_id");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getRepositoryCommitsDiscussion_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitLabDiscussion> result =
                api().getRepositoryCommitsDiscussion("group/sub/project", "noteable_id", "discussion_id");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getRepositoryCommitsDiscussion_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectDiscussionsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.getRepositoryCommitsDiscussion(value, "noteable_id", "discussion_id"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listRepositoryCommitsDiscussionsNotes_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitLabNote.class, "note.json") + "]"));

        final List<GitLabNote> result =
                api().listRepositoryCommitsDiscussionsNotes("group/sub/project", "noteable_id", "discussion_id");
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).containsExactly(CommonCatalogFixtures.note());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "GET /api/v4/projects/group%2Fsub%2Fproject/repository/commits/noteable_id/discussions/discussion_id/notes");
        });
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listRepositoryCommitsDiscussionsNotes_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitLabProjectDiscussionsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listRepositoryCommitsDiscussionsNotes(value, "noteable_id", "discussion_id"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createRepositoryCommitsDiscussionsNote_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any())).thenReturn(response(200, FileUtils.readString(GitLabNote.class, "note.json")));

        final GitLabNote result = api().createRepositoryCommitsDiscussionsNote(
                        "group/sub/project",
                        "noteable_id",
                        "discussion_id",
                        DiscussionsCatalogFixtures.projectDiscussionsCreateRepositoryCommitsDiscussionsNotePayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.note());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "POST /api/v4/projects/group%2Fsub%2Fproject/repository/commits/noteable_id/discussions/discussion_id/notes");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"body\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createRepositoryCommitsDiscussionsNote_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createRepositoryCommitsDiscussionsNote(
                        "group/sub/project",
                        "noteable_id",
                        "discussion_id",
                        DiscussionsCatalogFixtures.projectDiscussionsCreateRepositoryCommitsDiscussionsNotePayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void createRepositoryCommitsDiscussionsNote_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectDiscussionsApi api = api();

        final Throwable thrown = catchThrowable(() ->
                api.createRepositoryCommitsDiscussionsNote("group/sub/project", "noteable_id", "discussion_id", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createRepositoryCommitsDiscussionsNote_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitLabProjectDiscussionsApi api = api();
        final GitLabProjectDiscussionsCreateRepositoryCommitsDiscussionsNotePayload payload =
                DiscussionsCatalogFixtures.projectDiscussionsCreateRepositoryCommitsDiscussionsNotePayload();

        final Throwable thrown = catchThrowable(
                () -> api.createRepositoryCommitsDiscussionsNote(value, "noteable_id", "discussion_id", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getRepositoryCommitsDiscussionsNote_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any())).thenReturn(response(200, FileUtils.readString(GitLabNote.class, "note.json")));

        final Optional<GitLabNote> result = api().getRepositoryCommitsDiscussionsNote(
                        "group/sub/project", "noteable_id", "discussion_id", 3_000_000_000L);
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(CommonCatalogFixtures.note());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "GET /api/v4/projects/group%2Fsub%2Fproject/repository/commits/noteable_id/discussions/discussion_id/notes/3000000000");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getRepositoryCommitsDiscussionsNote_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitLabNote> result = api().getRepositoryCommitsDiscussionsNote(
                        "group/sub/project", "noteable_id", "discussion_id", 3_000_000_000L);

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getRepositoryCommitsDiscussionsNote_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitLabProjectDiscussionsApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.getRepositoryCommitsDiscussionsNote(value, "noteable_id", "discussion_id", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateRepositoryCommitsDiscussionsNote_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any())).thenReturn(response(200, FileUtils.readString(GitLabNote.class, "note.json")));

        final GitLabNote result = api().updateRepositoryCommitsDiscussionsNote(
                        "group/sub/project",
                        "noteable_id",
                        "discussion_id",
                        3_000_000_000L,
                        DiscussionsCatalogFixtures.projectDiscussionsUpdateRepositoryCommitsDiscussionsNotePayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.note());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "PUT /api/v4/projects/group%2Fsub%2Fproject/repository/commits/noteable_id/discussions/discussion_id/notes/3000000000");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"body\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updateRepositoryCommitsDiscussionsNote_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updateRepositoryCommitsDiscussionsNote(
                        "group/sub/project",
                        "noteable_id",
                        "discussion_id",
                        3_000_000_000L,
                        DiscussionsCatalogFixtures.projectDiscussionsUpdateRepositoryCommitsDiscussionsNotePayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void updateRepositoryCommitsDiscussionsNote_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectDiscussionsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.updateRepositoryCommitsDiscussionsNote(
                "group/sub/project", "noteable_id", "discussion_id", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateRepositoryCommitsDiscussionsNote_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitLabProjectDiscussionsApi api = api();
        final GitLabProjectDiscussionsUpdateRepositoryCommitsDiscussionsNotePayload payload =
                DiscussionsCatalogFixtures.projectDiscussionsUpdateRepositoryCommitsDiscussionsNotePayload();

        final Throwable thrown = catchThrowable(() -> api.updateRepositoryCommitsDiscussionsNote(
                value, "noteable_id", "discussion_id", 3_000_000_000L, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateRepositoryCommitsDiscussionsNoteWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any())).thenReturn(response(200, FileUtils.readString(GitLabNote.class, "note.json")));

        final GitLabNote result = api().updateRepositoryCommitsDiscussionsNote(
                        "group/sub/project", "noteable_id", "discussion_id", 3_000_000_000L);
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.note());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "PUT /api/v4/projects/group%2Fsub%2Fproject/repository/commits/noteable_id/discussions/discussion_id/notes/3000000000");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void updateRepositoryCommitsDiscussionsNoteWithoutBody_shouldThrowNotFound_whenResponseIsNotFound()
            throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updateRepositoryCommitsDiscussionsNote(
                        "group/sub/project", "noteable_id", "discussion_id", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateRepositoryCommitsDiscussionsNoteWithoutBody_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitLabProjectDiscussionsApi api = api();

        final Throwable thrown = catchThrowable(() ->
                api.updateRepositoryCommitsDiscussionsNote(value, "noteable_id", "discussion_id", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteRepositoryCommitsDiscussionsNote_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any())).thenReturn(response(200, FileUtils.readString(GitLabNote.class, "note.json")));

        final Optional<GitLabNote> result = api().deleteRepositoryCommitsDiscussionsNote(
                        "group/sub/project", "noteable_id", "discussion_id", 3_000_000_000L);
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(CommonCatalogFixtures.note());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "DELETE /api/v4/projects/group%2Fsub%2Fproject/repository/commits/noteable_id/discussions/discussion_id/notes/3000000000");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteRepositoryCommitsDiscussionsNote_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().deleteRepositoryCommitsDiscussionsNote(
                        "group/sub/project", "noteable_id", "discussion_id", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void deleteRepositoryCommitsDiscussionsNote_shouldReturnEmpty_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        final Optional<GitLabNote> result = api().deleteRepositoryCommitsDiscussionsNote(
                        "group/sub/project", "noteable_id", "discussion_id", 3_000_000_000L);

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deleteRepositoryCommitsDiscussionsNote_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitLabProjectDiscussionsApi api = api();

        final Throwable thrown = catchThrowable(() ->
                api.deleteRepositoryCommitsDiscussionsNote(value, "noteable_id", "discussion_id", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }
}
