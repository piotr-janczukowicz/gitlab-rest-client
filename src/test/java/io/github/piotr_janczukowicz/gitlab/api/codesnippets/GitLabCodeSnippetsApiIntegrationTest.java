package io.github.piotr_janczukowicz.gitlab.api.codesnippets;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static io.github.piotr_janczukowicz.http.HttpMethod.PUT;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.gitlab.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabSnippet;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabSnippetRepositoryStorageMove;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabUserAgentDetail;
import io.github.piotr_janczukowicz.gitlab.client.GitLabCaller;
import io.github.piotr_janczukowicz.gitlab.client.GitLabClient;
import io.github.piotr_janczukowicz.gitlab.client.exception.GitLabNotFoundException;
import io.github.piotr_janczukowicz.gitlab.test.GitLabApiStubSupport;
import io.github.piotr_janczukowicz.test.http.StubHttpServer;
import io.github.piotr_janczukowicz.testsupport.IntegrationTest;
import io.github.piotr_janczukowicz.testsupport.IoFunction;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.io.IOException;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitLabCodeSnippetsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabCodeSnippetsApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabCodeSnippetsApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void listRepositoryStorageMoves_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/snippets/group%2Fsub%2Fproject/repository_storage_moves",
                GitLabApiStubSupport.okJson("["
                                + FileUtils.readString(
                                        GitLabSnippetRepositoryStorageMove.class,
                                        "snippet-repository-storage-move.json")
                                + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/api/v4/snippets/group%2Fsub%2Fproject/repository_storage_moves?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson("["
                        + FileUtils.readString(
                                GitLabSnippetRepositoryStorageMove.class, "snippet-repository-storage-move.json")
                        + "]"));

        final List<GitLabSnippetRepositoryStorageMove> items =
                call(api -> api.listRepositoryStorageMoves("group/sub/project").all());

        assertThat(items)
                .containsExactly(
                        CommonCatalogFixtures.snippetRepositoryStorageMove(),
                        CommonCatalogFixtures.snippetRepositoryStorageMove());
        HTTP.verifyRequested(GET, "/api/v4/snippets/group%2Fsub%2Fproject/repository_storage_moves", 2);
    }

    @Test
    void createRepositoryStorageMove_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/snippets/group%2Fsub%2Fproject/repository_storage_moves",
                GitLabApiStubSupport.okJson(FileUtils.readString(
                        GitLabSnippetRepositoryStorageMove.class, "snippet-repository-storage-move.json")));

        final GitLabSnippetRepositoryStorageMove result = call(api -> api.createRepositoryStorageMove(
                "group/sub/project", CodeSnippetsCatalogFixtures.codeSnippetsCreateRepositoryStorageMovePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.snippetRepositoryStorageMove());
        HTTP.verifyRequested(POST, "/api/v4/snippets/group%2Fsub%2Fproject/repository_storage_moves");
        HTTP.verifyBody(
                POST,
                "/api/v4/snippets/group%2Fsub%2Fproject/repository_storage_moves",
                GitLabApiStubSupport.json(
                        CodeSnippetsCatalogFixtures.codeSnippetsCreateRepositoryStorageMovePayload()));
        HTTP.verifyHeader(
                POST,
                "/api/v4/snippets/group%2Fsub%2Fproject/repository_storage_moves",
                "Content-Type",
                "application/json");
    }

    @Test
    void createRepositoryStorageMove_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/snippets/group%2Fsub%2Fproject/repository_storage_moves",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabCodeSnippetsApi, Object> request = api -> api.createRepositoryStorageMove(
                "group/sub/project", CodeSnippetsCatalogFixtures.codeSnippetsCreateRepositoryStorageMovePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/snippets/group%2Fsub%2Fproject/repository_storage_moves");
    }

    @Test
    void createRepositoryStorageMoveWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/snippets/group%2Fsub%2Fproject/repository_storage_moves",
                GitLabApiStubSupport.okJson(FileUtils.readString(
                        GitLabSnippetRepositoryStorageMove.class, "snippet-repository-storage-move.json")));

        final GitLabSnippetRepositoryStorageMove result =
                call(api -> api.createRepositoryStorageMove("group/sub/project"));

        assertThat(result).isEqualTo(CommonCatalogFixtures.snippetRepositoryStorageMove());
        HTTP.verifyRequested(POST, "/api/v4/snippets/group%2Fsub%2Fproject/repository_storage_moves");
        HTTP.verifyAbsentBody(POST, "/api/v4/snippets/group%2Fsub%2Fproject/repository_storage_moves");
    }

    @Test
    void createRepositoryStorageMoveWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/snippets/group%2Fsub%2Fproject/repository_storage_moves",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabCodeSnippetsApi, Object> request =
                api -> api.createRepositoryStorageMove("group/sub/project");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/snippets/group%2Fsub%2Fproject/repository_storage_moves");
    }

    @Test
    void getRepositoryStorageMove_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/snippets/group%2Fsub%2Fproject/repository_storage_moves/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(
                        GitLabSnippetRepositoryStorageMove.class, "snippet-repository-storage-move.json")));

        final Optional<GitLabSnippetRepositoryStorageMove> result =
                call(api -> api.getRepositoryStorageMove("group/sub/project", 3_000_000_000L));

        assertThat(result).contains(CommonCatalogFixtures.snippetRepositoryStorageMove());
        HTTP.verifyRequested(GET, "/api/v4/snippets/group%2Fsub%2Fproject/repository_storage_moves/3000000000");
        HTTP.verifyAbsentBody(GET, "/api/v4/snippets/group%2Fsub%2Fproject/repository_storage_moves/3000000000");
    }

    @Test
    void getRepositoryStorageMove_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/snippets/group%2Fsub%2Fproject/repository_storage_moves/3000000000",
                GitLabApiStubSupport.notFound());

        final Optional<GitLabSnippetRepositoryStorageMove> result =
                call(api -> api.getRepositoryStorageMove("group/sub/project", 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/api/v4/snippets/group%2Fsub%2Fproject/repository_storage_moves/3000000000");
    }

    @Test
    void list_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/snippets",
                GitLabApiStubSupport.okJson("[" + FileUtils.readString(GitLabSnippet.class, "snippet.json") + "]")
                        .header("Link", "<" + base + "/api/v4/snippets?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson("[" + FileUtils.readString(GitLabSnippet.class, "snippet.json") + "]"));

        final List<GitLabSnippet> items = call(api -> api.list().all());

        assertThat(items).containsExactly(CommonCatalogFixtures.snippet(), CommonCatalogFixtures.snippet());
        HTTP.verifyRequested(GET, "/api/v4/snippets", 2);
    }

    @Test
    void create_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/snippets",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabPersonalSnippet.class, "personal-snippet.json")));

        final GitLabPersonalSnippet result =
                call(api -> api.create(CodeSnippetsCatalogFixtures.codeSnippetsCreatePayload()));

        assertThat(result).isEqualTo(CodeSnippetsCatalogFixtures.personalSnippet());
        HTTP.verifyRequested(POST, "/api/v4/snippets");
        HTTP.verifyBody(
                POST,
                "/api/v4/snippets",
                GitLabApiStubSupport.json(CodeSnippetsCatalogFixtures.codeSnippetsCreatePayload()));
        HTTP.verifyHeader(POST, "/api/v4/snippets", "Content-Type", "application/json");
    }

    @Test
    void create_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/snippets", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabCodeSnippetsApi, Object> request =
                api -> api.create(CodeSnippetsCatalogFixtures.codeSnippetsCreatePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/snippets");
    }

    @Test
    void listPublic_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/snippets/public",
                GitLabApiStubSupport.okJson(
                                "[" + FileUtils.readString(GitLabPersonalSnippet.class, "personal-snippet.json") + "]")
                        .header("Link", "<" + base + "/api/v4/snippets/public?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitLabPersonalSnippet.class, "personal-snippet.json") + "]"));

        final List<GitLabPersonalSnippet> items = call(api -> api.listPublic().all());

        assertThat(items)
                .containsExactly(
                        CodeSnippetsCatalogFixtures.personalSnippet(), CodeSnippetsCatalogFixtures.personalSnippet());
        HTTP.verifyRequested(GET, "/api/v4/snippets/public", 2);
    }

    @Test
    void listAll_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/snippets/all",
                GitLabApiStubSupport.okJson("[" + FileUtils.readString(GitLabSnippet.class, "snippet.json") + "]")
                        .header("Link", "<" + base + "/api/v4/snippets/all?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson("[" + FileUtils.readString(GitLabSnippet.class, "snippet.json") + "]"));

        final List<GitLabSnippet> items = call(api -> api.listAll().all());

        assertThat(items).containsExactly(CommonCatalogFixtures.snippet(), CommonCatalogFixtures.snippet());
        HTTP.verifyRequested(GET, "/api/v4/snippets/all", 2);
    }

    @Test
    void get_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/snippets/3000000000",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabPersonalSnippet.class, "personal-snippet.json")));

        final Optional<GitLabPersonalSnippet> result = call(api -> api.get(3_000_000_000L));

        assertThat(result).contains(CodeSnippetsCatalogFixtures.personalSnippet());
        HTTP.verifyRequested(GET, "/api/v4/snippets/3000000000");
        HTTP.verifyAbsentBody(GET, "/api/v4/snippets/3000000000");
    }

    @Test
    void get_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/api/v4/snippets/3000000000", GitLabApiStubSupport.notFound());

        final Optional<GitLabPersonalSnippet> result = call(api -> api.get(3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/api/v4/snippets/3000000000");
    }

    @Test
    void update_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/snippets/3000000000",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabPersonalSnippet.class, "personal-snippet.json")));

        final GitLabPersonalSnippet result =
                call(api -> api.update(3_000_000_000L, CodeSnippetsCatalogFixtures.codeSnippetsUpdatePayload()));

        assertThat(result).isEqualTo(CodeSnippetsCatalogFixtures.personalSnippet());
        HTTP.verifyRequested(PUT, "/api/v4/snippets/3000000000");
        HTTP.verifyBody(
                PUT,
                "/api/v4/snippets/3000000000",
                GitLabApiStubSupport.json(CodeSnippetsCatalogFixtures.codeSnippetsUpdatePayload()));
        HTTP.verifyHeader(PUT, "/api/v4/snippets/3000000000", "Content-Type", "application/json");
    }

    @Test
    void update_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/snippets/3000000000", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabCodeSnippetsApi, Object> request =
                api -> api.update(3_000_000_000L, CodeSnippetsCatalogFixtures.codeSnippetsUpdatePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/snippets/3000000000");
    }

    @Test
    void updateWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/snippets/3000000000",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabPersonalSnippet.class, "personal-snippet.json")));

        final GitLabPersonalSnippet result = call(api -> api.update(3_000_000_000L));

        assertThat(result).isEqualTo(CodeSnippetsCatalogFixtures.personalSnippet());
        HTTP.verifyRequested(PUT, "/api/v4/snippets/3000000000");
        HTTP.verifyAbsentBody(PUT, "/api/v4/snippets/3000000000");
    }

    @Test
    void updateWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/snippets/3000000000", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabCodeSnippetsApi, Object> request = api -> api.update(3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/snippets/3000000000");
    }

    @Test
    void delete_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                DELETE,
                "/api/v4/snippets/3000000000",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabPersonalSnippet.class, "personal-snippet.json")));

        final Optional<GitLabPersonalSnippet> result = call(api -> api.delete(3_000_000_000L));

        assertThat(result).contains(CodeSnippetsCatalogFixtures.personalSnippet());
        HTTP.verifyRequested(DELETE, "/api/v4/snippets/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/api/v4/snippets/3000000000");
    }

    @Test
    void delete_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/api/v4/snippets/3000000000", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabCodeSnippetsApi, Object> request = api -> api.delete(3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/api/v4/snippets/3000000000");
    }

    @Test
    void delete_shouldReturnEmpty_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/api/v4/snippets/3000000000", GitLabApiStubSupport.noContent());

        final Optional<GitLabPersonalSnippet> result = call(api -> api.delete(3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(DELETE, "/api/v4/snippets/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/api/v4/snippets/3000000000");
    }

    @Test
    void getRaw_shouldReturnTheText_whenResponseIsOk() throws Exception {
        HTTP.stub(GET, "/api/v4/snippets/3000000000/raw", GitLabApiStubSupport.okJson("echo hi"));

        final String text = call(api -> api.getRaw(3_000_000_000L));

        assertThat(text).isEqualTo("echo hi");
        HTTP.verifyRequested(GET, "/api/v4/snippets/3000000000/raw");
        HTTP.verifyAbsentBody(GET, "/api/v4/snippets/3000000000/raw");
    }

    @Test
    void getFilesRaw_shouldReturnTheText_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/snippets/group%2Fsub%2Fproject/files/ref/file_path/raw",
                GitLabApiStubSupport.okJson("echo hi"));

        final String text = call(api -> api.getFilesRaw("group/sub/project", "ref", "file_path"));

        assertThat(text).isEqualTo("echo hi");
        HTTP.verifyRequested(GET, "/api/v4/snippets/group%2Fsub%2Fproject/files/ref/file_path/raw");
        HTTP.verifyAbsentBody(GET, "/api/v4/snippets/group%2Fsub%2Fproject/files/ref/file_path/raw");
    }

    @Test
    void getUserAgentDetail_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/snippets/3000000000/user_agent_detail",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabUserAgentDetail.class, "user-agent-detail.json")));

        final Optional<GitLabUserAgentDetail> result = call(api -> api.getUserAgentDetail(3_000_000_000L));

        assertThat(result).contains(CommonCatalogFixtures.userAgentDetail());
        HTTP.verifyRequested(GET, "/api/v4/snippets/3000000000/user_agent_detail");
        HTTP.verifyAbsentBody(GET, "/api/v4/snippets/3000000000/user_agent_detail");
    }

    @Test
    void getUserAgentDetail_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/api/v4/snippets/3000000000/user_agent_detail", GitLabApiStubSupport.notFound());

        final Optional<GitLabUserAgentDetail> result = call(api -> api.getUserAgentDetail(3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/api/v4/snippets/3000000000/user_agent_detail");
    }
}
