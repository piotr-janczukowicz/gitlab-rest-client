package io.github.piotr_janczukowicz.gitlab.api.codesearch;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.PATCH;
import static io.github.piotr_janczukowicz.http.HttpMethod.PUT;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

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
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitLabCodeSearchApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabCodeSearchApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabCodeSearchApi(GitLabCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitLabCodeSearchApi> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            request.accept(new GitLabCodeSearchApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void indexProject_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/admin/zoekt/projects/3000000000/index",
                GitLabApiStubSupport.okJson(FileUtils.readString(
                        GitLabSearchZoektProjectIndexSuccess.class, "search-zoekt-project-index-success.json")));

        final GitLabSearchZoektProjectIndexSuccess result = call(api -> api.indexProject(3_000_000_000L));

        assertThat(result).isEqualTo(CodeSearchCatalogFixtures.searchZoektProjectIndexSuccess());
        HTTP.verifyRequested(PUT, "/api/v4/admin/zoekt/projects/3000000000/index");
        HTTP.verifyAbsentBody(PUT, "/api/v4/admin/zoekt/projects/3000000000/index");
    }

    @Test
    void indexProject_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/admin/zoekt/projects/3000000000/index", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabCodeSearchApi, Object> request = api -> api.indexProject(3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/admin/zoekt/projects/3000000000/index");
    }

    @Test
    void updateNamespace_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/api/v4/admin/zoekt/namespaces/group%2Fsub%2Fproject",
                GitLabApiStubSupport.okJson(FileUtils.readString(
                        GitLabSearchZoektIndexedNamespace.class, "search-zoekt-indexed-namespace.json")));

        final GitLabSearchZoektIndexedNamespace result = call(api ->
                api.updateNamespace("group/sub/project", CodeSearchCatalogFixtures.codeSearchUpdateNamespacePayload()));

        assertThat(result).isEqualTo(CodeSearchCatalogFixtures.searchZoektIndexedNamespace());
        HTTP.verifyRequested(PATCH, "/api/v4/admin/zoekt/namespaces/group%2Fsub%2Fproject");
        HTTP.verifyBody(
                PATCH,
                "/api/v4/admin/zoekt/namespaces/group%2Fsub%2Fproject",
                GitLabApiStubSupport.json(CodeSearchCatalogFixtures.codeSearchUpdateNamespacePayload()));
        HTTP.verifyHeader(
                PATCH, "/api/v4/admin/zoekt/namespaces/group%2Fsub%2Fproject", "Content-Type", "application/json");
    }

    @Test
    void updateNamespace_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PATCH, "/api/v4/admin/zoekt/namespaces/group%2Fsub%2Fproject", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabCodeSearchApi, Object> request = api ->
                api.updateNamespace("group/sub/project", CodeSearchCatalogFixtures.codeSearchUpdateNamespacePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/api/v4/admin/zoekt/namespaces/group%2Fsub%2Fproject");
    }

    @Test
    void updateNamespaceWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/api/v4/admin/zoekt/namespaces/group%2Fsub%2Fproject",
                GitLabApiStubSupport.okJson(FileUtils.readString(
                        GitLabSearchZoektIndexedNamespace.class, "search-zoekt-indexed-namespace.json")));

        final GitLabSearchZoektIndexedNamespace result = call(api -> api.updateNamespace("group/sub/project"));

        assertThat(result).isEqualTo(CodeSearchCatalogFixtures.searchZoektIndexedNamespace());
        HTTP.verifyRequested(PATCH, "/api/v4/admin/zoekt/namespaces/group%2Fsub%2Fproject");
        HTTP.verifyAbsentBody(PATCH, "/api/v4/admin/zoekt/namespaces/group%2Fsub%2Fproject");
    }

    @Test
    void updateNamespaceWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PATCH, "/api/v4/admin/zoekt/namespaces/group%2Fsub%2Fproject", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabCodeSearchApi, Object> request = api -> api.updateNamespace("group/sub/project");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/api/v4/admin/zoekt/namespaces/group%2Fsub%2Fproject");
    }

    @Test
    void listShards_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/admin/zoekt/shards",
                GitLabApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitLabSearchZoektNode.class, "search-zoekt-node.json") + "]"));

        final List<GitLabSearchZoektNode> result = call(GitLabCodeSearchApi::listShards);

        assertThat(result).containsExactly(CodeSearchCatalogFixtures.searchZoektNode());
        HTTP.verifyRequested(GET, "/api/v4/admin/zoekt/shards");
        HTTP.verifyAbsentBody(GET, "/api/v4/admin/zoekt/shards");
    }

    @Test
    void listShardsIndexedNamespaces_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/admin/zoekt/shards/3000000000/indexed_namespaces",
                GitLabApiStubSupport.okJson("["
                        + FileUtils.readString(
                                GitLabSearchZoektIndexedNamespace.class, "search-zoekt-indexed-namespace.json")
                        + "]"));

        final List<GitLabSearchZoektIndexedNamespace> result =
                call(api -> api.listShardsIndexedNamespaces(3_000_000_000L));

        assertThat(result).containsExactly(CodeSearchCatalogFixtures.searchZoektIndexedNamespace());
        HTTP.verifyRequested(GET, "/api/v4/admin/zoekt/shards/3000000000/indexed_namespaces");
        HTTP.verifyAbsentBody(GET, "/api/v4/admin/zoekt/shards/3000000000/indexed_namespaces");
    }

    @Test
    void updateShardsIndexedNamespace_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/admin/zoekt/shards/3000000000/indexed_namespaces/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(
                        GitLabSearchZoektIndexedNamespace.class, "search-zoekt-indexed-namespace.json")));

        final GitLabSearchZoektIndexedNamespace result = call(api -> api.updateShardsIndexedNamespace(
                3_000_000_000L,
                3_000_000_000L,
                CodeSearchCatalogFixtures.codeSearchUpdateShardsIndexedNamespacePayload()));

        assertThat(result).isEqualTo(CodeSearchCatalogFixtures.searchZoektIndexedNamespace());
        HTTP.verifyRequested(PUT, "/api/v4/admin/zoekt/shards/3000000000/indexed_namespaces/3000000000");
        HTTP.verifyBody(
                PUT,
                "/api/v4/admin/zoekt/shards/3000000000/indexed_namespaces/3000000000",
                GitLabApiStubSupport.json(CodeSearchCatalogFixtures.codeSearchUpdateShardsIndexedNamespacePayload()));
        HTTP.verifyHeader(
                PUT,
                "/api/v4/admin/zoekt/shards/3000000000/indexed_namespaces/3000000000",
                "Content-Type",
                "application/json");
    }

    @Test
    void updateShardsIndexedNamespace_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/admin/zoekt/shards/3000000000/indexed_namespaces/3000000000",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabCodeSearchApi, Object> request = api -> api.updateShardsIndexedNamespace(
                3_000_000_000L,
                3_000_000_000L,
                CodeSearchCatalogFixtures.codeSearchUpdateShardsIndexedNamespacePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/admin/zoekt/shards/3000000000/indexed_namespaces/3000000000");
    }

    @Test
    void updateShardsIndexedNamespaceWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/admin/zoekt/shards/3000000000/indexed_namespaces/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(
                        GitLabSearchZoektIndexedNamespace.class, "search-zoekt-indexed-namespace.json")));

        final GitLabSearchZoektIndexedNamespace result =
                call(api -> api.updateShardsIndexedNamespace(3_000_000_000L, 3_000_000_000L));

        assertThat(result).isEqualTo(CodeSearchCatalogFixtures.searchZoektIndexedNamespace());
        HTTP.verifyRequested(PUT, "/api/v4/admin/zoekt/shards/3000000000/indexed_namespaces/3000000000");
        HTTP.verifyAbsentBody(PUT, "/api/v4/admin/zoekt/shards/3000000000/indexed_namespaces/3000000000");
    }

    @Test
    void updateShardsIndexedNamespaceWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/admin/zoekt/shards/3000000000/indexed_namespaces/3000000000",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabCodeSearchApi, Object> request =
                api -> api.updateShardsIndexedNamespace(3_000_000_000L, 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/admin/zoekt/shards/3000000000/indexed_namespaces/3000000000");
    }

    @Test
    void deleteShardsIndexedNamespace_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/api/v4/admin/zoekt/shards/3000000000/indexed_namespaces/3000000000",
                GitLabApiStubSupport.noContent());

        run(api -> api.deleteShardsIndexedNamespace(3_000_000_000L, 3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/api/v4/admin/zoekt/shards/3000000000/indexed_namespaces/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/api/v4/admin/zoekt/shards/3000000000/indexed_namespaces/3000000000");
    }

    @Test
    void deleteShardsIndexedNamespace_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/api/v4/admin/zoekt/shards/3000000000/indexed_namespaces/3000000000",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabCodeSearchApi> request =
                api -> api.deleteShardsIndexedNamespace(3_000_000_000L, 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/api/v4/admin/zoekt/shards/3000000000/indexed_namespaces/3000000000");
    }
}
