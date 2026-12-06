package io.github.piotr_janczukowicz.gitlab.api.issueboards;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static io.github.piotr_janczukowicz.http.HttpMethod.PUT;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.gitlab.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabBoard;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabList;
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
class GitLabProjectIssueBoardsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabProjectIssueBoardsApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabProjectIssueBoardsApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void list_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/boards",
                GitLabApiStubSupport.okJson("[" + FileUtils.readString(GitLabBoard.class, "board.json") + "]")
                        .header(
                                "Link",
                                "<" + base + "/api/v4/projects/group%2Fsub%2Fproject/boards?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson("[" + FileUtils.readString(GitLabBoard.class, "board.json") + "]"));

        final List<GitLabBoard> items =
                call(api -> api.list("group/sub/project").all());

        assertThat(items).containsExactly(CommonCatalogFixtures.board(), CommonCatalogFixtures.board());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/boards", 2);
    }

    @Test
    void create_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/boards",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabBoard.class, "board.json")));

        final GitLabBoard result = call(
                api -> api.create("group/sub/project", IssueBoardsCatalogFixtures.projectIssueBoardsCreatePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.board());
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/boards");
        HTTP.verifyBody(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/boards",
                GitLabApiStubSupport.json(IssueBoardsCatalogFixtures.projectIssueBoardsCreatePayload()));
        HTTP.verifyHeader(POST, "/api/v4/projects/group%2Fsub%2Fproject/boards", "Content-Type", "application/json");
    }

    @Test
    void create_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/projects/group%2Fsub%2Fproject/boards", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectIssueBoardsApi, Object> request =
                api -> api.create("group/sub/project", IssueBoardsCatalogFixtures.projectIssueBoardsCreatePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/boards");
    }

    @Test
    void get_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/boards/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabBoard.class, "board.json")));

        final Optional<GitLabBoard> result = call(api -> api.get("group/sub/project", 3_000_000_000L));

        assertThat(result).contains(CommonCatalogFixtures.board());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/boards/3000000000");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/boards/3000000000");
    }

    @Test
    void get_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/api/v4/projects/group%2Fsub%2Fproject/boards/3000000000", GitLabApiStubSupport.notFound());

        final Optional<GitLabBoard> result = call(api -> api.get("group/sub/project", 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/boards/3000000000");
    }

    @Test
    void update_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/boards/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabBoard.class, "board.json")));

        final GitLabBoard result = call(api -> api.update(
                "group/sub/project", 3_000_000_000L, IssueBoardsCatalogFixtures.projectIssueBoardsUpdatePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.board());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/boards/3000000000");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/boards/3000000000",
                GitLabApiStubSupport.json(IssueBoardsCatalogFixtures.projectIssueBoardsUpdatePayload()));
        HTTP.verifyHeader(
                PUT, "/api/v4/projects/group%2Fsub%2Fproject/boards/3000000000", "Content-Type", "application/json");
    }

    @Test
    void update_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/projects/group%2Fsub%2Fproject/boards/3000000000", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectIssueBoardsApi, Object> request = api -> api.update(
                "group/sub/project", 3_000_000_000L, IssueBoardsCatalogFixtures.projectIssueBoardsUpdatePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/boards/3000000000");
    }

    @Test
    void updateWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/boards/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabBoard.class, "board.json")));

        final GitLabBoard result = call(api -> api.update("group/sub/project", 3_000_000_000L));

        assertThat(result).isEqualTo(CommonCatalogFixtures.board());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/boards/3000000000");
        HTTP.verifyAbsentBody(PUT, "/api/v4/projects/group%2Fsub%2Fproject/boards/3000000000");
    }

    @Test
    void updateWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/projects/group%2Fsub%2Fproject/boards/3000000000", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectIssueBoardsApi, Object> request =
                api -> api.update("group/sub/project", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/boards/3000000000");
    }

    @Test
    void delete_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/boards/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabBoard.class, "board.json")));

        final Optional<GitLabBoard> result = call(api -> api.delete("group/sub/project", 3_000_000_000L));

        assertThat(result).contains(CommonCatalogFixtures.board());
        HTTP.verifyRequested(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/boards/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/boards/3000000000");
    }

    @Test
    void delete_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/boards/3000000000", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectIssueBoardsApi, Object> request =
                api -> api.delete("group/sub/project", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/boards/3000000000");
    }

    @Test
    void delete_shouldReturnEmpty_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/boards/3000000000", GitLabApiStubSupport.noContent());

        final Optional<GitLabBoard> result = call(api -> api.delete("group/sub/project", 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/boards/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/boards/3000000000");
    }

    @Test
    void listLists_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/boards/3000000000/lists",
                GitLabApiStubSupport.okJson("[" + FileUtils.readString(GitLabList.class, "list.json") + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/api/v4/projects/group%2Fsub%2Fproject/boards/3000000000/lists?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson("[" + FileUtils.readString(GitLabList.class, "list.json") + "]"));

        final List<GitLabList> items =
                call(api -> api.listLists("group/sub/project", 3_000_000_000L).all());

        assertThat(items).containsExactly(CommonCatalogFixtures.list(), CommonCatalogFixtures.list());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/boards/3000000000/lists", 2);
    }

    @Test
    void createList_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/boards/3000000000/lists",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabList.class, "list.json")));

        final GitLabList result = call(api -> api.createList(
                "group/sub/project", 3_000_000_000L, IssueBoardsCatalogFixtures.projectIssueBoardsCreateListPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.list());
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/boards/3000000000/lists");
        HTTP.verifyBody(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/boards/3000000000/lists",
                GitLabApiStubSupport.json(IssueBoardsCatalogFixtures.projectIssueBoardsCreateListPayload()));
        HTTP.verifyHeader(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/boards/3000000000/lists",
                "Content-Type",
                "application/json");
    }

    @Test
    void createList_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/boards/3000000000/lists",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectIssueBoardsApi, Object> request = api -> api.createList(
                "group/sub/project", 3_000_000_000L, IssueBoardsCatalogFixtures.projectIssueBoardsCreateListPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/boards/3000000000/lists");
    }

    @Test
    void createListWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/boards/3000000000/lists",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabList.class, "list.json")));

        final GitLabList result = call(api -> api.createList("group/sub/project", 3_000_000_000L));

        assertThat(result).isEqualTo(CommonCatalogFixtures.list());
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/boards/3000000000/lists");
        HTTP.verifyAbsentBody(POST, "/api/v4/projects/group%2Fsub%2Fproject/boards/3000000000/lists");
    }

    @Test
    void createListWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/boards/3000000000/lists",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectIssueBoardsApi, Object> request =
                api -> api.createList("group/sub/project", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/boards/3000000000/lists");
    }

    @Test
    void getList_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/boards/3000000000/lists/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabList.class, "list.json")));

        final Optional<GitLabList> result =
                call(api -> api.getList("group/sub/project", 3_000_000_000L, 3_000_000_000L));

        assertThat(result).contains(CommonCatalogFixtures.list());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/boards/3000000000/lists/3000000000");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/boards/3000000000/lists/3000000000");
    }

    @Test
    void getList_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/boards/3000000000/lists/3000000000",
                GitLabApiStubSupport.notFound());

        final Optional<GitLabList> result =
                call(api -> api.getList("group/sub/project", 3_000_000_000L, 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/boards/3000000000/lists/3000000000");
    }

    @Test
    void updateList_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/boards/3000000000/lists/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabList.class, "list.json")));

        final GitLabList result = call(api -> api.updateList(
                "group/sub/project",
                3_000_000_000L,
                3_000_000_000L,
                IssueBoardsCatalogFixtures.projectIssueBoardsUpdateListPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.list());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/boards/3000000000/lists/3000000000");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/boards/3000000000/lists/3000000000",
                GitLabApiStubSupport.json(IssueBoardsCatalogFixtures.projectIssueBoardsUpdateListPayload()));
        HTTP.verifyHeader(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/boards/3000000000/lists/3000000000",
                "Content-Type",
                "application/json");
    }

    @Test
    void updateList_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/boards/3000000000/lists/3000000000",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectIssueBoardsApi, Object> request = api -> api.updateList(
                "group/sub/project",
                3_000_000_000L,
                3_000_000_000L,
                IssueBoardsCatalogFixtures.projectIssueBoardsUpdateListPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/boards/3000000000/lists/3000000000");
    }

    @Test
    void deleteList_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/boards/3000000000/lists/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabList.class, "list.json")));

        final Optional<GitLabList> result =
                call(api -> api.deleteList("group/sub/project", 3_000_000_000L, 3_000_000_000L));

        assertThat(result).contains(CommonCatalogFixtures.list());
        HTTP.verifyRequested(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/boards/3000000000/lists/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/boards/3000000000/lists/3000000000");
    }

    @Test
    void deleteList_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/boards/3000000000/lists/3000000000",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectIssueBoardsApi, Object> request =
                api -> api.deleteList("group/sub/project", 3_000_000_000L, 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/boards/3000000000/lists/3000000000");
    }

    @Test
    void deleteList_shouldReturnEmpty_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/boards/3000000000/lists/3000000000",
                GitLabApiStubSupport.noContent());

        final Optional<GitLabList> result =
                call(api -> api.deleteList("group/sub/project", 3_000_000_000L, 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/boards/3000000000/lists/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/boards/3000000000/lists/3000000000");
    }
}
