package io.github.piotr_janczukowicz.gitlab.api.codesearch;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.gitlab.client.exception.GitLabNotFoundException;
import io.github.piotr_janczukowicz.gitlab.test.GitLabApiTestClients;
import io.github.piotr_janczukowicz.http.HttpRequest;
import io.github.piotr_janczukowicz.http.transport.HttpTransport;
import io.github.piotr_janczukowicz.test.http.HttpTransportMocks;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

@UnitTest
class GitLabCodeSearchApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitLabCodeSearchApi api() {
        return new GitLabCodeSearchApi(GitLabApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitLabCodeSearchApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void indexProject_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitLabSearchZoektProjectIndexSuccess.class,
                                "search-zoekt-project-index-success.json")));

        final GitLabSearchZoektProjectIndexSuccess result = api().indexProject(3_000_000_000L);
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CodeSearchCatalogFixtures.searchZoektProjectIndexSuccess());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/admin/zoekt/projects/3000000000/index");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void indexProject_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().indexProject(3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void updateNamespace_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitLabSearchZoektIndexedNamespace.class, "search-zoekt-indexed-namespace.json")));

        final GitLabSearchZoektIndexedNamespace result = api().updateNamespace(
                        "group/sub/project", CodeSearchCatalogFixtures.codeSearchUpdateNamespacePayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CodeSearchCatalogFixtures.searchZoektIndexedNamespace());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PATCH /api/v4/admin/zoekt/namespaces/group%2Fsub%2Fproject");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"number_of_replicas_override\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updateNamespace_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updateNamespace(
                        "group/sub/project", CodeSearchCatalogFixtures.codeSearchUpdateNamespacePayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void updateNamespace_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabCodeSearchApi api = api();

        final Throwable thrown = catchThrowable(() -> api.updateNamespace("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateNamespace_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabCodeSearchApi api = api();
        final GitLabCodeSearchUpdateNamespacePayload payload =
                CodeSearchCatalogFixtures.codeSearchUpdateNamespacePayload();

        final Throwable thrown = catchThrowable(() -> api.updateNamespace(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateNamespaceWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitLabSearchZoektIndexedNamespace.class, "search-zoekt-indexed-namespace.json")));

        final GitLabSearchZoektIndexedNamespace result = api().updateNamespace("group/sub/project");
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CodeSearchCatalogFixtures.searchZoektIndexedNamespace());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PATCH /api/v4/admin/zoekt/namespaces/group%2Fsub%2Fproject");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void updateNamespaceWithoutBody_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updateNamespace("group/sub/project"));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateNamespaceWithoutBody_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabCodeSearchApi api = api();

        final Throwable thrown = catchThrowable(() -> api.updateNamespace(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listShards_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, "[" + FileUtils.readString(GitLabSearchZoektNode.class, "search-zoekt-node.json") + "]"));

        final List<GitLabSearchZoektNode> result = api().listShards();
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).containsExactly(CodeSearchCatalogFixtures.searchZoektNode());
            softly.assertThat(GitLabApiTestClients.line(request)).isEqualTo("GET /api/v4/admin/zoekt/shards");
        });
    }

    @Test
    void listShardsIndexedNamespaces_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitLabSearchZoektIndexedNamespace.class, "search-zoekt-indexed-namespace.json")
                                + "]"));

        final List<GitLabSearchZoektIndexedNamespace> result = api().listShardsIndexedNamespaces(3_000_000_000L);
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).containsExactly(CodeSearchCatalogFixtures.searchZoektIndexedNamespace());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/admin/zoekt/shards/3000000000/indexed_namespaces");
        });
    }

    @Test
    void updateShardsIndexedNamespace_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitLabSearchZoektIndexedNamespace.class, "search-zoekt-indexed-namespace.json")));

        final GitLabSearchZoektIndexedNamespace result = api().updateShardsIndexedNamespace(
                        3_000_000_000L,
                        3_000_000_000L,
                        CodeSearchCatalogFixtures.codeSearchUpdateShardsIndexedNamespacePayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CodeSearchCatalogFixtures.searchZoektIndexedNamespace());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/admin/zoekt/shards/3000000000/indexed_namespaces/3000000000");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"search\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updateShardsIndexedNamespace_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updateShardsIndexedNamespace(
                        3_000_000_000L,
                        3_000_000_000L,
                        CodeSearchCatalogFixtures.codeSearchUpdateShardsIndexedNamespacePayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void updateShardsIndexedNamespace_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabCodeSearchApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.updateShardsIndexedNamespace(3_000_000_000L, 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateShardsIndexedNamespaceWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitLabSearchZoektIndexedNamespace.class, "search-zoekt-indexed-namespace.json")));

        final GitLabSearchZoektIndexedNamespace result =
                api().updateShardsIndexedNamespace(3_000_000_000L, 3_000_000_000L);
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CodeSearchCatalogFixtures.searchZoektIndexedNamespace());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/admin/zoekt/shards/3000000000/indexed_namespaces/3000000000");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void updateShardsIndexedNamespaceWithoutBody_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().updateShardsIndexedNamespace(3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void deleteShardsIndexedNamespace_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteShardsIndexedNamespace(3_000_000_000L, 3_000_000_000L);

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("DELETE /api/v4/admin/zoekt/shards/3000000000/indexed_namespaces/3000000000");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteShardsIndexedNamespace_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().deleteShardsIndexedNamespace(3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }
}
