package io.github.piotr_janczukowicz.gitlab.api.issues;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static io.github.piotr_janczukowicz.http.HttpMethod.PUT;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.gitlab.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabIssuableTimeStats;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabMergeRequestBasic;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabTodo;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabUserAgentDetail;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabUserBasic;
import io.github.piotr_janczukowicz.gitlab.client.GitLabCaller;
import io.github.piotr_janczukowicz.gitlab.client.GitLabClient;
import io.github.piotr_janczukowicz.gitlab.client.exception.GitLabNotFoundException;
import io.github.piotr_janczukowicz.gitlab.test.GitLabApiStubSupport;
import io.github.piotr_janczukowicz.http.MultipartFormData;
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
class GitLabProjectIssuesApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabProjectIssuesApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabProjectIssuesApi(GitLabCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitLabProjectIssuesApi> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            request.accept(new GitLabProjectIssuesApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void todo_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/todo",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabTodo.class, "todo.json")));

        final GitLabTodo result = call(api -> api.todo("group/sub/project", 3_000_000_000L));

        assertThat(result).isEqualTo(CommonCatalogFixtures.todo());
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/todo");
        HTTP.verifyAbsentBody(POST, "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/todo");
    }

    @Test
    void todo_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST, "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/todo", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectIssuesApi, Object> request = api -> api.todo("group/sub/project", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/todo");
    }

    @Test
    void subscribe_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/issues/subscribable_id/subscribe",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabIssue.class, "issue.json")));

        final GitLabIssue result = call(api -> api.subscribe("group/sub/project", "subscribable_id"));

        assertThat(result).isEqualTo(IssuesCatalogFixtures.issue());
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/issues/subscribable_id/subscribe");
        HTTP.verifyAbsentBody(POST, "/api/v4/projects/group%2Fsub%2Fproject/issues/subscribable_id/subscribe");
    }

    @Test
    void subscribe_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/issues/subscribable_id/subscribe",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectIssuesApi, Object> request =
                api -> api.subscribe("group/sub/project", "subscribable_id");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/issues/subscribable_id/subscribe");
    }

    @Test
    void unsubscribe_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/issues/subscribable_id/unsubscribe",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabIssue.class, "issue.json")));

        final GitLabIssue result = call(api -> api.unsubscribe("group/sub/project", "subscribable_id"));

        assertThat(result).isEqualTo(IssuesCatalogFixtures.issue());
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/issues/subscribable_id/unsubscribe");
        HTTP.verifyAbsentBody(POST, "/api/v4/projects/group%2Fsub%2Fproject/issues/subscribable_id/unsubscribe");
    }

    @Test
    void unsubscribe_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/issues/subscribable_id/unsubscribe",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectIssuesApi, Object> request =
                api -> api.unsubscribe("group/sub/project", "subscribable_id");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/issues/subscribable_id/unsubscribe");
    }

    @Test
    void timeEstimate_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/time_estimate",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIssuableTimeStats.class, "issuable-time-stats.json")));

        final GitLabIssuableTimeStats result = call(api -> api.timeEstimate(
                "group/sub/project", 3_000_000_000L, IssuesCatalogFixtures.projectIssuesTimeEstimatePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.issuableTimeStats());
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/time_estimate");
        HTTP.verifyBody(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/time_estimate",
                GitLabApiStubSupport.json(IssuesCatalogFixtures.projectIssuesTimeEstimatePayload()));
        HTTP.verifyHeader(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/time_estimate",
                "Content-Type",
                "application/json");
    }

    @Test
    void timeEstimate_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/time_estimate",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectIssuesApi, Object> request = api -> api.timeEstimate(
                "group/sub/project", 3_000_000_000L, IssuesCatalogFixtures.projectIssuesTimeEstimatePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/time_estimate");
    }

    @Test
    void resetTimeEstimate_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/reset_time_estimate",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIssuableTimeStats.class, "issuable-time-stats.json")));

        final GitLabIssuableTimeStats result = call(api -> api.resetTimeEstimate("group/sub/project", 3_000_000_000L));

        assertThat(result).isEqualTo(CommonCatalogFixtures.issuableTimeStats());
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/reset_time_estimate");
        HTTP.verifyAbsentBody(POST, "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/reset_time_estimate");
    }

    @Test
    void resetTimeEstimate_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/reset_time_estimate",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectIssuesApi, Object> request =
                api -> api.resetTimeEstimate("group/sub/project", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/reset_time_estimate");
    }

    @Test
    void addSpentTime_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/add_spent_time",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIssuableTimeStats.class, "issuable-time-stats.json")));

        final GitLabIssuableTimeStats result = call(api -> api.addSpentTime(
                "group/sub/project", 3_000_000_000L, IssuesCatalogFixtures.projectIssuesAddSpentTimePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.issuableTimeStats());
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/add_spent_time");
        HTTP.verifyBody(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/add_spent_time",
                GitLabApiStubSupport.json(IssuesCatalogFixtures.projectIssuesAddSpentTimePayload()));
        HTTP.verifyHeader(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/add_spent_time",
                "Content-Type",
                "application/json");
    }

    @Test
    void addSpentTime_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/add_spent_time",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectIssuesApi, Object> request = api -> api.addSpentTime(
                "group/sub/project", 3_000_000_000L, IssuesCatalogFixtures.projectIssuesAddSpentTimePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/add_spent_time");
    }

    @Test
    void resetSpentTime_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/reset_spent_time",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIssuableTimeStats.class, "issuable-time-stats.json")));

        final GitLabIssuableTimeStats result = call(api -> api.resetSpentTime("group/sub/project", 3_000_000_000L));

        assertThat(result).isEqualTo(CommonCatalogFixtures.issuableTimeStats());
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/reset_spent_time");
        HTTP.verifyAbsentBody(POST, "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/reset_spent_time");
    }

    @Test
    void resetSpentTime_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/reset_spent_time",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectIssuesApi, Object> request =
                api -> api.resetSpentTime("group/sub/project", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/reset_spent_time");
    }

    @Test
    void getTimeStats_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/time_stats",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIssuableTimeStats.class, "issuable-time-stats.json")));

        final Optional<GitLabIssuableTimeStats> result =
                call(api -> api.getTimeStats("group/sub/project", 3_000_000_000L));

        assertThat(result).contains(CommonCatalogFixtures.issuableTimeStats());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/time_stats");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/time_stats");
    }

    @Test
    void getTimeStats_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/time_stats",
                GitLabApiStubSupport.notFound());

        final Optional<GitLabIssuableTimeStats> result =
                call(api -> api.getTimeStats("group/sub/project", 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/time_stats");
    }

    @Test
    void list_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/issues",
                GitLabApiStubSupport.okJson("[" + FileUtils.readString(GitLabIssue.class, "issue.json") + "]")
                        .header(
                                "Link",
                                "<" + base + "/api/v4/projects/group%2Fsub%2Fproject/issues?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson("[" + FileUtils.readString(GitLabIssue.class, "issue.json") + "]"));

        final List<GitLabIssue> items =
                call(api -> api.list("group/sub/project").all());

        assertThat(items).containsExactly(IssuesCatalogFixtures.issue(), IssuesCatalogFixtures.issue());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/issues", 2);
    }

    @Test
    void create_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/issues",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabIssueDetails.class, "issue-details.json")));

        final GitLabIssueDetails result =
                call(api -> api.create("group/sub/project", IssuesCatalogFixtures.projectIssuesCreatePayload()));

        assertThat(result).isEqualTo(IssuesCatalogFixtures.issueDetails());
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/issues");
        HTTP.verifyBody(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/issues",
                GitLabApiStubSupport.json(IssuesCatalogFixtures.projectIssuesCreatePayload()));
        HTTP.verifyHeader(POST, "/api/v4/projects/group%2Fsub%2Fproject/issues", "Content-Type", "application/json");
    }

    @Test
    void create_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/projects/group%2Fsub%2Fproject/issues", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectIssuesApi, Object> request =
                api -> api.create("group/sub/project", IssuesCatalogFixtures.projectIssuesCreatePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/issues");
    }

    @Test
    void get_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabIssueDetails.class, "issue-details.json")));

        final Optional<GitLabIssueDetails> result = call(api -> api.get("group/sub/project", 3_000_000_000L));

        assertThat(result).contains(IssuesCatalogFixtures.issueDetails());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000");
    }

    @Test
    void get_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000", GitLabApiStubSupport.notFound());

        final Optional<GitLabIssueDetails> result = call(api -> api.get("group/sub/project", 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000");
    }

    @Test
    void update_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabIssueDetails.class, "issue-details.json")));

        final GitLabIssueDetails result = call(api ->
                api.update("group/sub/project", 3_000_000_000L, IssuesCatalogFixtures.projectIssuesUpdatePayload()));

        assertThat(result).isEqualTo(IssuesCatalogFixtures.issueDetails());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000",
                GitLabApiStubSupport.json(IssuesCatalogFixtures.projectIssuesUpdatePayload()));
        HTTP.verifyHeader(
                PUT, "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000", "Content-Type", "application/json");
    }

    @Test
    void update_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectIssuesApi, Object> request = api ->
                api.update("group/sub/project", 3_000_000_000L, IssuesCatalogFixtures.projectIssuesUpdatePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000");
    }

    @Test
    void updateWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabIssueDetails.class, "issue-details.json")));

        final GitLabIssueDetails result = call(api -> api.update("group/sub/project", 3_000_000_000L));

        assertThat(result).isEqualTo(IssuesCatalogFixtures.issueDetails());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000");
        HTTP.verifyAbsentBody(PUT, "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000");
    }

    @Test
    void updateWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectIssuesApi, Object> request =
                api -> api.update("group/sub/project", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000");
    }

    @Test
    void delete_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000", GitLabApiStubSupport.noContent());

        run(api -> api.delete("group/sub/project", 3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000");
    }

    @Test
    void delete_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectIssuesApi> request = api -> api.delete("group/sub/project", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000");
    }

    @Test
    void reorder_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/reorder",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabIssue.class, "issue.json")));

        final GitLabIssue result = call(api ->
                api.reorder("group/sub/project", 3_000_000_000L, IssuesCatalogFixtures.projectIssuesReorderPayload()));

        assertThat(result).isEqualTo(IssuesCatalogFixtures.issue());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/reorder");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/reorder",
                GitLabApiStubSupport.json(IssuesCatalogFixtures.projectIssuesReorderPayload()));
        HTTP.verifyHeader(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/reorder",
                "Content-Type",
                "application/json");
    }

    @Test
    void reorder_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/reorder",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectIssuesApi, Object> request = api ->
                api.reorder("group/sub/project", 3_000_000_000L, IssuesCatalogFixtures.projectIssuesReorderPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/reorder");
    }

    @Test
    void reorderWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/reorder",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabIssue.class, "issue.json")));

        final GitLabIssue result = call(api -> api.reorder("group/sub/project", 3_000_000_000L));

        assertThat(result).isEqualTo(IssuesCatalogFixtures.issue());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/reorder");
        HTTP.verifyAbsentBody(PUT, "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/reorder");
    }

    @Test
    void reorderWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/reorder",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectIssuesApi, Object> request =
                api -> api.reorder("group/sub/project", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/reorder");
    }

    @Test
    void move_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/move",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabIssue.class, "issue.json")));

        final GitLabIssue result = call(
                api -> api.move("group/sub/project", 3_000_000_000L, IssuesCatalogFixtures.projectIssuesMovePayload()));

        assertThat(result).isEqualTo(IssuesCatalogFixtures.issue());
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/move");
        HTTP.verifyBody(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/move",
                GitLabApiStubSupport.json(IssuesCatalogFixtures.projectIssuesMovePayload()));
        HTTP.verifyHeader(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/move",
                "Content-Type",
                "application/json");
    }

    @Test
    void move_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST, "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/move", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectIssuesApi, Object> request =
                api -> api.move("group/sub/project", 3_000_000_000L, IssuesCatalogFixtures.projectIssuesMovePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/move");
    }

    @Test
    void doClone_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/clone",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabIssue.class, "issue.json")));

        final GitLabIssue result = call(api ->
                api.doClone("group/sub/project", 3_000_000_000L, IssuesCatalogFixtures.projectIssuesDoClonePayload()));

        assertThat(result).isEqualTo(IssuesCatalogFixtures.issue());
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/clone");
        HTTP.verifyBody(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/clone",
                GitLabApiStubSupport.json(IssuesCatalogFixtures.projectIssuesDoClonePayload()));
        HTTP.verifyHeader(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/clone",
                "Content-Type",
                "application/json");
    }

    @Test
    void doClone_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/clone",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectIssuesApi, Object> request = api ->
                api.doClone("group/sub/project", 3_000_000_000L, IssuesCatalogFixtures.projectIssuesDoClonePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/clone");
    }

    @Test
    void listRelatedMergeRequests_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/related_merge_requests",
                GitLabApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitLabMergeRequestBasic.class, "merge-request-basic.json") + "]"));

        final List<GitLabMergeRequestBasic> result =
                call(api -> api.listRelatedMergeRequests("group/sub/project", 3_000_000_000L));

        assertThat(result).containsExactly(CommonCatalogFixtures.mergeRequestBasic());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/related_merge_requests");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/related_merge_requests");
    }

    @Test
    void listClosedBy_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/closed_by",
                GitLabApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitLabMergeRequestBasic.class, "merge-request-basic.json") + "]"));

        final List<GitLabMergeRequestBasic> result = call(api -> api.listClosedBy("group/sub/project", 3_000_000_000L));

        assertThat(result).containsExactly(CommonCatalogFixtures.mergeRequestBasic());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/closed_by");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/closed_by");
    }

    @Test
    void listParticipants_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/participants",
                GitLabApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitLabUserBasic.class, "user-basic.json") + "]"));

        final List<GitLabUserBasic> result = call(api -> api.listParticipants("group/sub/project", 3_000_000_000L));

        assertThat(result).containsExactly(CommonCatalogFixtures.userBasic());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/participants");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/participants");
    }

    @Test
    void getUserAgentDetail_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/user_agent_detail",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabUserAgentDetail.class, "user-agent-detail.json")));

        final Optional<GitLabUserAgentDetail> result =
                call(api -> api.getUserAgentDetail("group/sub/project", 3_000_000_000L));

        assertThat(result).contains(CommonCatalogFixtures.userAgentDetail());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/user_agent_detail");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/user_agent_detail");
    }

    @Test
    void getUserAgentDetail_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/user_agent_detail",
                GitLabApiStubSupport.notFound());

        final Optional<GitLabUserAgentDetail> result =
                call(api -> api.getUserAgentDetail("group/sub/project", 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/user_agent_detail");
    }

    @Test
    void authorizeMetricImage_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/metric_images/authorize",
                GitLabApiStubSupport.noContent());

        run(api -> api.authorizeMetricImage("group/sub/project", 3_000_000_000L));

        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/metric_images/authorize");
        HTTP.verifyAbsentBody(POST, "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/metric_images/authorize");
    }

    @Test
    void authorizeMetricImage_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/metric_images/authorize",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectIssuesApi> request =
                api -> api.authorizeMetricImage("group/sub/project", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/metric_images/authorize");
    }

    @Test
    void listMetricImages_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/metric_images",
                GitLabApiStubSupport.okJson("["
                        + FileUtils.readString(GitLabIssuableMetricImage.class, "issuable-metric-image.json") + "]"));

        final List<GitLabIssuableMetricImage> result =
                call(api -> api.listMetricImages("group/sub/project", 3_000_000_000L));

        assertThat(result).containsExactly(IssuesCatalogFixtures.issuableMetricImage());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/metric_images");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/metric_images");
    }

    @Test
    void createMetricImage_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/metric_images",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIssuableMetricImage.class, "issuable-metric-image.json")));

        final GitLabIssuableMetricImage result = call(api -> api.createMetricImage(
                "group/sub/project",
                3_000_000_000L,
                MultipartFormData.builder().text("field", "value").build()));

        assertThat(result).isEqualTo(IssuesCatalogFixtures.issuableMetricImage());
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/metric_images");
    }

    @Test
    void createMetricImage_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/metric_images",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectIssuesApi, Object> request = api -> api.createMetricImage(
                "group/sub/project",
                3_000_000_000L,
                MultipartFormData.builder().text("field", "value").build());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/metric_images");
    }

    @Test
    void updateMetricImage_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/metric_images/3000000000",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIssuableMetricImage.class, "issuable-metric-image.json")));

        final GitLabIssuableMetricImage result = call(api -> api.updateMetricImage(
                "group/sub/project",
                3_000_000_000L,
                3_000_000_000L,
                IssuesCatalogFixtures.projectIssuesUpdateMetricImagePayload()));

        assertThat(result).isEqualTo(IssuesCatalogFixtures.issuableMetricImage());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/metric_images/3000000000");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/metric_images/3000000000",
                GitLabApiStubSupport.json(IssuesCatalogFixtures.projectIssuesUpdateMetricImagePayload()));
        HTTP.verifyHeader(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/metric_images/3000000000",
                "Content-Type",
                "application/json");
    }

    @Test
    void updateMetricImage_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/metric_images/3000000000",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectIssuesApi, Object> request = api -> api.updateMetricImage(
                "group/sub/project",
                3_000_000_000L,
                3_000_000_000L,
                IssuesCatalogFixtures.projectIssuesUpdateMetricImagePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/metric_images/3000000000");
    }

    @Test
    void updateMetricImageWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/metric_images/3000000000",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIssuableMetricImage.class, "issuable-metric-image.json")));

        final GitLabIssuableMetricImage result =
                call(api -> api.updateMetricImage("group/sub/project", 3_000_000_000L, 3_000_000_000L));

        assertThat(result).isEqualTo(IssuesCatalogFixtures.issuableMetricImage());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/metric_images/3000000000");
        HTTP.verifyAbsentBody(PUT, "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/metric_images/3000000000");
    }

    @Test
    void updateMetricImageWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/metric_images/3000000000",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectIssuesApi, Object> request =
                api -> api.updateMetricImage("group/sub/project", 3_000_000_000L, 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/metric_images/3000000000");
    }

    @Test
    void deleteMetricImage_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/metric_images/3000000000",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIssuableMetricImage.class, "issuable-metric-image.json")));

        final Optional<GitLabIssuableMetricImage> result =
                call(api -> api.deleteMetricImage("group/sub/project", 3_000_000_000L, 3_000_000_000L));

        assertThat(result).contains(IssuesCatalogFixtures.issuableMetricImage());
        HTTP.verifyRequested(
                DELETE, "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/metric_images/3000000000");
        HTTP.verifyAbsentBody(
                DELETE, "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/metric_images/3000000000");
    }

    @Test
    void deleteMetricImage_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/metric_images/3000000000",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectIssuesApi, Object> request =
                api -> api.deleteMetricImage("group/sub/project", 3_000_000_000L, 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                DELETE, "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/metric_images/3000000000");
    }

    @Test
    void deleteMetricImage_shouldReturnEmpty_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/metric_images/3000000000",
                GitLabApiStubSupport.noContent());

        final Optional<GitLabIssuableMetricImage> result =
                call(api -> api.deleteMetricImage("group/sub/project", 3_000_000_000L, 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(
                DELETE, "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/metric_images/3000000000");
        HTTP.verifyAbsentBody(
                DELETE, "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/metric_images/3000000000");
    }
}
