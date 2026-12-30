package io.github.piotr_janczukowicz.gitlab.api.groupepicboards;

import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.client.GitLabCaller;
import io.github.piotr_janczukowicz.gitlab.client.GitLabClient;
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
class GitLabGroupEpicBoardsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabGroupEpicBoardsApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabGroupEpicBoardsApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void list_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/groups/group%2Fsub%2Fproject/epic_boards",
                GitLabApiStubSupport.okJson("[" + FileUtils.readString(GitLabEpicBoard.class, "epic-board.json") + "]")
                        .header(
                                "Link",
                                "<" + base + "/api/v4/groups/group%2Fsub%2Fproject/epic_boards?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitLabEpicBoard.class, "epic-board.json") + "]"));

        final List<GitLabEpicBoard> items =
                call(api -> api.list("group/sub/project").all());

        assertThat(items)
                .containsExactly(
                        GroupEpicBoardsCatalogFixtures.epicBoard(), GroupEpicBoardsCatalogFixtures.epicBoard());
        HTTP.verifyRequested(GET, "/api/v4/groups/group%2Fsub%2Fproject/epic_boards", 2);
    }

    @Test
    void get_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/groups/group%2Fsub%2Fproject/epic_boards/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabEpicBoard.class, "epic-board.json")));

        final Optional<GitLabEpicBoard> result = call(api -> api.get("group/sub/project", 3_000_000_000L));

        assertThat(result).contains(GroupEpicBoardsCatalogFixtures.epicBoard());
        HTTP.verifyRequested(GET, "/api/v4/groups/group%2Fsub%2Fproject/epic_boards/3000000000");
        HTTP.verifyAbsentBody(GET, "/api/v4/groups/group%2Fsub%2Fproject/epic_boards/3000000000");
    }

    @Test
    void get_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/api/v4/groups/group%2Fsub%2Fproject/epic_boards/3000000000", GitLabApiStubSupport.notFound());

        final Optional<GitLabEpicBoard> result = call(api -> api.get("group/sub/project", 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/api/v4/groups/group%2Fsub%2Fproject/epic_boards/3000000000");
    }

    @Test
    void listLists_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/groups/group%2Fsub%2Fproject/epic_boards/3000000000/lists",
                GitLabApiStubSupport.okJson("["
                                + FileUtils.readString(
                                        GitLabEpicBoardsListDetails.class, "epic-boards-list-details.json")
                                + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/api/v4/groups/group%2Fsub%2Fproject/epic_boards/3000000000/lists?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitLabEpicBoardsListDetails.class, "epic-boards-list-details.json")
                                + "]"));

        final List<GitLabEpicBoardsListDetails> items =
                call(api -> api.listLists("group/sub/project", 3_000_000_000L).all());

        assertThat(items)
                .containsExactly(
                        GroupEpicBoardsCatalogFixtures.epicBoardsListDetails(),
                        GroupEpicBoardsCatalogFixtures.epicBoardsListDetails());
        HTTP.verifyRequested(GET, "/api/v4/groups/group%2Fsub%2Fproject/epic_boards/3000000000/lists", 2);
    }

    @Test
    void getList_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/groups/group%2Fsub%2Fproject/epic_boards/3000000000/lists/3000000000",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabEpicBoardsListDetails.class, "epic-boards-list-details.json")));

        final Optional<GitLabEpicBoardsListDetails> result =
                call(api -> api.getList("group/sub/project", 3_000_000_000L, 3_000_000_000L));

        assertThat(result).contains(GroupEpicBoardsCatalogFixtures.epicBoardsListDetails());
        HTTP.verifyRequested(GET, "/api/v4/groups/group%2Fsub%2Fproject/epic_boards/3000000000/lists/3000000000");
        HTTP.verifyAbsentBody(GET, "/api/v4/groups/group%2Fsub%2Fproject/epic_boards/3000000000/lists/3000000000");
    }

    @Test
    void getList_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/groups/group%2Fsub%2Fproject/epic_boards/3000000000/lists/3000000000",
                GitLabApiStubSupport.notFound());

        final Optional<GitLabEpicBoardsListDetails> result =
                call(api -> api.getList("group/sub/project", 3_000_000_000L, 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/api/v4/groups/group%2Fsub%2Fproject/epic_boards/3000000000/lists/3000000000");
    }
}
