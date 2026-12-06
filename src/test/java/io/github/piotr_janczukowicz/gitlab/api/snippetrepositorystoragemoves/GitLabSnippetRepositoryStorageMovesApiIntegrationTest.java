package io.github.piotr_janczukowicz.gitlab.api.snippetrepositorystoragemoves;

import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.gitlab.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabSnippetRepositoryStorageMove;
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
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitLabSnippetRepositoryStorageMovesApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabSnippetRepositoryStorageMovesApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabSnippetRepositoryStorageMovesApi(GitLabCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitLabSnippetRepositoryStorageMovesApi> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            request.accept(new GitLabSnippetRepositoryStorageMovesApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void list_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/snippet_repository_storage_moves",
                GitLabApiStubSupport.okJson("["
                                + FileUtils.readString(
                                        GitLabSnippetRepositoryStorageMove.class,
                                        "snippet-repository-storage-move.json")
                                + "]")
                        .header("Link", "<" + base + "/api/v4/snippet_repository_storage_moves?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson("["
                        + FileUtils.readString(
                                GitLabSnippetRepositoryStorageMove.class, "snippet-repository-storage-move.json")
                        + "]"));

        final List<GitLabSnippetRepositoryStorageMove> items =
                call(api -> api.list().all());

        assertThat(items)
                .containsExactly(
                        CommonCatalogFixtures.snippetRepositoryStorageMove(),
                        CommonCatalogFixtures.snippetRepositoryStorageMove());
        HTTP.verifyRequested(GET, "/api/v4/snippet_repository_storage_moves", 2);
    }

    @Test
    void create_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(POST, "/api/v4/snippet_repository_storage_moves", GitLabApiStubSupport.noContent());

        run(api ->
                api.create(SnippetRepositoryStorageMovesCatalogFixtures.snippetRepositoryStorageMovesCreatePayload()));

        HTTP.verifyRequested(POST, "/api/v4/snippet_repository_storage_moves");
        HTTP.verifyBody(
                POST,
                "/api/v4/snippet_repository_storage_moves",
                GitLabApiStubSupport.json(
                        SnippetRepositoryStorageMovesCatalogFixtures.snippetRepositoryStorageMovesCreatePayload()));
        HTTP.verifyHeader(POST, "/api/v4/snippet_repository_storage_moves", "Content-Type", "application/json");
    }

    @Test
    void create_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/snippet_repository_storage_moves", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabSnippetRepositoryStorageMovesApi> request = api ->
                api.create(SnippetRepositoryStorageMovesCatalogFixtures.snippetRepositoryStorageMovesCreatePayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/snippet_repository_storage_moves");
    }

    @Test
    void get_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/snippet_repository_storage_moves/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(
                        GitLabSnippetRepositoryStorageMove.class, "snippet-repository-storage-move.json")));

        final Optional<GitLabSnippetRepositoryStorageMove> result = call(api -> api.get(3_000_000_000L));

        assertThat(result).contains(CommonCatalogFixtures.snippetRepositoryStorageMove());
        HTTP.verifyRequested(GET, "/api/v4/snippet_repository_storage_moves/3000000000");
        HTTP.verifyAbsentBody(GET, "/api/v4/snippet_repository_storage_moves/3000000000");
    }

    @Test
    void get_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/api/v4/snippet_repository_storage_moves/3000000000", GitLabApiStubSupport.notFound());

        final Optional<GitLabSnippetRepositoryStorageMove> result = call(api -> api.get(3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/api/v4/snippet_repository_storage_moves/3000000000");
    }
}
