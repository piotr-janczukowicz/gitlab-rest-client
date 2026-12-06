package io.github.piotr_janczukowicz.gitlab.api.issues;

import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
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
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitLabInstanceIssuesApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabInstanceIssuesApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabInstanceIssuesApi(GitLabCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitLabInstanceIssuesApi> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            request.accept(new GitLabInstanceIssuesApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void callIssuesStatistics_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(GET, "/api/v4/issues_statistics", GitLabApiStubSupport.noContent());

        run(GitLabInstanceIssuesApi::callIssuesStatistics);

        HTTP.verifyRequested(GET, "/api/v4/issues_statistics");
        HTTP.verifyNoQueryParam(GET, "/api/v4/issues_statistics", "labels");
        HTTP.verifyNoQueryParam(GET, "/api/v4/issues_statistics", "milestone");
        HTTP.verifyNoQueryParam(GET, "/api/v4/issues_statistics", "milestone_id");
        HTTP.verifyNoQueryParam(GET, "/api/v4/issues_statistics", "iids");
        HTTP.verifyNoQueryParam(GET, "/api/v4/issues_statistics", "search");
        HTTP.verifyNoQueryParam(GET, "/api/v4/issues_statistics", "in");
        HTTP.verifyNoQueryParam(GET, "/api/v4/issues_statistics", "author_id");
        HTTP.verifyNoQueryParam(GET, "/api/v4/issues_statistics", "author_username");
        HTTP.verifyNoQueryParam(GET, "/api/v4/issues_statistics", "assignee_id");
        HTTP.verifyNoQueryParam(GET, "/api/v4/issues_statistics", "assignee_username");
        HTTP.verifyNoQueryParam(GET, "/api/v4/issues_statistics", "created_after");
        HTTP.verifyNoQueryParam(GET, "/api/v4/issues_statistics", "created_before");
        HTTP.verifyNoQueryParam(GET, "/api/v4/issues_statistics", "updated_after");
        HTTP.verifyNoQueryParam(GET, "/api/v4/issues_statistics", "updated_before");
        HTTP.verifyNoQueryParam(GET, "/api/v4/issues_statistics", "not");
        HTTP.verifyNoQueryParam(GET, "/api/v4/issues_statistics", "not[labels]");
        HTTP.verifyNoQueryParam(GET, "/api/v4/issues_statistics", "not[milestone]");
        HTTP.verifyNoQueryParam(GET, "/api/v4/issues_statistics", "not[milestone_id]");
        HTTP.verifyNoQueryParam(GET, "/api/v4/issues_statistics", "not[iids]");
        HTTP.verifyNoQueryParam(GET, "/api/v4/issues_statistics", "not[author_id]");
        HTTP.verifyNoQueryParam(GET, "/api/v4/issues_statistics", "not[author_username]");
        HTTP.verifyNoQueryParam(GET, "/api/v4/issues_statistics", "not[assignee_id]");
        HTTP.verifyNoQueryParam(GET, "/api/v4/issues_statistics", "not[assignee_username]");
        HTTP.verifyNoQueryParam(GET, "/api/v4/issues_statistics", "not[weight]");
        HTTP.verifyNoQueryParam(GET, "/api/v4/issues_statistics", "not[iteration_id]");
        HTTP.verifyNoQueryParam(GET, "/api/v4/issues_statistics", "not[iteration_title]");
        HTTP.verifyNoQueryParam(GET, "/api/v4/issues_statistics", "scope");
        HTTP.verifyNoQueryParam(GET, "/api/v4/issues_statistics", "my_reaction_emoji");
        HTTP.verifyNoQueryParam(GET, "/api/v4/issues_statistics", "confidential");
        HTTP.verifyNoQueryParam(GET, "/api/v4/issues_statistics", "weight");
        HTTP.verifyNoQueryParam(GET, "/api/v4/issues_statistics", "epic_id");
        HTTP.verifyNoQueryParam(GET, "/api/v4/issues_statistics", "health_status");
        HTTP.verifyNoQueryParam(GET, "/api/v4/issues_statistics", "iteration_id");
        HTTP.verifyNoQueryParam(GET, "/api/v4/issues_statistics", "iteration_title");
        HTTP.verifyAbsentBody(GET, "/api/v4/issues_statistics");
    }

    @Test
    void callIssuesStatistics_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/api/v4/issues_statistics", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabInstanceIssuesApi> request = GitLabInstanceIssuesApi::callIssuesStatistics;

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(GET, "/api/v4/issues_statistics");
    }

    @Test
    void list_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/issues",
                GitLabApiStubSupport.okJson("[" + FileUtils.readString(GitLabIssue.class, "issue.json") + "]")
                        .header("Link", "<" + base + "/api/v4/issues?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson("[" + FileUtils.readString(GitLabIssue.class, "issue.json") + "]"));

        final List<GitLabIssue> items = call(api -> api.list().all());

        assertThat(items).containsExactly(IssuesCatalogFixtures.issue(), IssuesCatalogFixtures.issue());
        HTTP.verifyRequested(GET, "/api/v4/issues", 2);
    }

    @Test
    void get_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/issues/group%2Fsub%2Fproject",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabIssue.class, "issue.json")));

        final Optional<GitLabIssue> result = call(api -> api.get("group/sub/project"));

        assertThat(result).contains(IssuesCatalogFixtures.issue());
        HTTP.verifyRequested(GET, "/api/v4/issues/group%2Fsub%2Fproject");
        HTTP.verifyAbsentBody(GET, "/api/v4/issues/group%2Fsub%2Fproject");
    }

    @Test
    void get_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/api/v4/issues/group%2Fsub%2Fproject", GitLabApiStubSupport.notFound());

        final Optional<GitLabIssue> result = call(api -> api.get("group/sub/project"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/api/v4/issues/group%2Fsub%2Fproject");
    }
}
