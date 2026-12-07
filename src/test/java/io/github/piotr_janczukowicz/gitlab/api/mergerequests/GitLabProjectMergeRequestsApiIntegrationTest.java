package io.github.piotr_janczukowicz.gitlab.api.mergerequests;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static io.github.piotr_janczukowicz.http.HttpMethod.PUT;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.gitlab.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabCiPipeline;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabCiPipelineBasic;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabCommit;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabDiff;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabIssuableTimeStats;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabMergeRequest;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabMergeRequestApprovals;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabMergeRequestBasic;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabProjectMergeRequestsListClosesIssuesItem;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabProjectMergeRequestsListRelatedIssuesItem;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabTodo;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabUserBasic;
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
class GitLabProjectMergeRequestsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabProjectMergeRequestsApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabProjectMergeRequestsApi(GitLabCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitLabProjectMergeRequestsApi> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            request.accept(new GitLabProjectMergeRequestsApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void listBlocks_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/blocks",
                GitLabApiStubSupport.okJson("["
                                + FileUtils.readString(
                                        GitLabMergeRequestDependency.class, "merge-request-dependency.json")
                                + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/blocks?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitLabMergeRequestDependency.class, "merge-request-dependency.json")
                                + "]"));

        final List<GitLabMergeRequestDependency> items =
                call(api -> api.listBlocks("group/sub/project", 3_000_000_000L).all());

        assertThat(items)
                .containsExactly(
                        MergeRequestsCatalogFixtures.mergeRequestDependency(),
                        MergeRequestsCatalogFixtures.mergeRequestDependency());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/blocks", 2);
    }

    @Test
    void createBlock_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/blocks",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabMergeRequestDependency.class, "merge-request-dependency.json")));

        final GitLabMergeRequestDependency result = call(api -> api.createBlock(
                "group/sub/project",
                3_000_000_000L,
                MergeRequestsCatalogFixtures.projectMergeRequestsCreateBlockPayload()));

        assertThat(result).isEqualTo(MergeRequestsCatalogFixtures.mergeRequestDependency());
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/blocks");
        HTTP.verifyBody(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/blocks",
                GitLabApiStubSupport.json(MergeRequestsCatalogFixtures.projectMergeRequestsCreateBlockPayload()));
        HTTP.verifyHeader(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/blocks",
                "Content-Type",
                "application/json");
    }

    @Test
    void createBlock_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/blocks",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectMergeRequestsApi, Object> request = api -> api.createBlock(
                "group/sub/project",
                3_000_000_000L,
                MergeRequestsCatalogFixtures.projectMergeRequestsCreateBlockPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/blocks");
    }

    @Test
    void createBlockWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/blocks",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabMergeRequestDependency.class, "merge-request-dependency.json")));

        final GitLabMergeRequestDependency result = call(api -> api.createBlock("group/sub/project", 3_000_000_000L));

        assertThat(result).isEqualTo(MergeRequestsCatalogFixtures.mergeRequestDependency());
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/blocks");
        HTTP.verifyAbsentBody(POST, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/blocks");
    }

    @Test
    void createBlockWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/blocks",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectMergeRequestsApi, Object> request =
                api -> api.createBlock("group/sub/project", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/blocks");
    }

    @Test
    void getBlock_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/blocks/3000000000",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabMergeRequestDependency.class, "merge-request-dependency.json")));

        final Optional<GitLabMergeRequestDependency> result =
                call(api -> api.getBlock("group/sub/project", 3_000_000_000L, 3_000_000_000L));

        assertThat(result).contains(MergeRequestsCatalogFixtures.mergeRequestDependency());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/blocks/3000000000");
        HTTP.verifyAbsentBody(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/blocks/3000000000");
    }

    @Test
    void getBlock_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/blocks/3000000000",
                GitLabApiStubSupport.notFound());

        final Optional<GitLabMergeRequestDependency> result =
                call(api -> api.getBlock("group/sub/project", 3_000_000_000L, 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/blocks/3000000000");
    }

    @Test
    void deleteBlock_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/blocks/3000000000",
                GitLabApiStubSupport.noContent());

        run(api -> api.deleteBlock("group/sub/project", 3_000_000_000L, 3_000_000_000L));

        HTTP.verifyRequested(
                DELETE, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/blocks/3000000000");
        HTTP.verifyAbsentBody(
                DELETE, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/blocks/3000000000");
    }

    @Test
    void deleteBlock_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/blocks/3000000000",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectMergeRequestsApi> request =
                api -> api.deleteBlock("group/sub/project", 3_000_000_000L, 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                DELETE, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/blocks/3000000000");
    }

    @Test
    void listBlockees_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/blockees",
                GitLabApiStubSupport.okJson("["
                                + FileUtils.readString(
                                        GitLabMergeRequestDependency.class, "merge-request-dependency.json")
                                + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/blockees?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitLabMergeRequestDependency.class, "merge-request-dependency.json")
                                + "]"));

        final List<GitLabMergeRequestDependency> items = call(
                api -> api.listBlockees("group/sub/project", 3_000_000_000L).all());

        assertThat(items)
                .containsExactly(
                        MergeRequestsCatalogFixtures.mergeRequestDependency(),
                        MergeRequestsCatalogFixtures.mergeRequestDependency());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/blockees", 2);
    }

    @Test
    void createStatusCheckResponse_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/status_check_responses",
                GitLabApiStubSupport.okJson(FileUtils.readString(
                        GitLabMergeRequestsStatusCheckResponse.class, "merge-requests-status-check-response.json")));

        final GitLabMergeRequestsStatusCheckResponse result = call(api -> api.createStatusCheckResponse(
                "group/sub/project",
                3_000_000_000L,
                MergeRequestsCatalogFixtures.projectMergeRequestsCreateStatusCheckResponsePayload()));

        assertThat(result).isEqualTo(MergeRequestsCatalogFixtures.mergeRequestsStatusCheckResponse());
        HTTP.verifyRequested(
                POST, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/status_check_responses");
        HTTP.verifyBody(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/status_check_responses",
                GitLabApiStubSupport.json(
                        MergeRequestsCatalogFixtures.projectMergeRequestsCreateStatusCheckResponsePayload()));
        HTTP.verifyHeader(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/status_check_responses",
                "Content-Type",
                "application/json");
    }

    @Test
    void createStatusCheckResponse_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/status_check_responses",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectMergeRequestsApi, Object> request = api -> api.createStatusCheckResponse(
                "group/sub/project",
                3_000_000_000L,
                MergeRequestsCatalogFixtures.projectMergeRequestsCreateStatusCheckResponsePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                POST, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/status_check_responses");
    }

    @Test
    void createSuggestedReviewer_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/suggested_reviewers",
                GitLabApiStubSupport.okJson("["
                        + FileUtils.readString(GitLabAiSuggestedReviewer.class, "ai-suggested-reviewer.json") + "]"));

        final List<GitLabAiSuggestedReviewer> result = call(api -> api.createSuggestedReviewer(
                "group/sub/project",
                3_000_000_000L,
                MergeRequestsCatalogFixtures.projectSuggestedReviewerCreatePayload()));

        assertThat(result).containsExactly(MergeRequestsCatalogFixtures.aiSuggestedReviewer());
        HTTP.verifyRequested(
                POST, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/suggested_reviewers");
        HTTP.verifyBody(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/suggested_reviewers",
                GitLabApiStubSupport.json(MergeRequestsCatalogFixtures.projectSuggestedReviewerCreatePayload()));
        HTTP.verifyHeader(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/suggested_reviewers",
                "Content-Type",
                "application/json");
    }

    @Test
    void todo_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/todo",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabTodo.class, "todo.json")));

        final GitLabTodo result = call(api -> api.todo("group/sub/project", 3_000_000_000L));

        assertThat(result).isEqualTo(CommonCatalogFixtures.todo());
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/todo");
        HTTP.verifyAbsentBody(POST, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/todo");
    }

    @Test
    void todo_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/todo",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectMergeRequestsApi, Object> request =
                api -> api.todo("group/sub/project", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/todo");
    }

    @Test
    void subscribe_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/subscribable_id/subscribe",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabMergeRequest.class, "merge-request.json")));

        final GitLabMergeRequest result = call(api -> api.subscribe("group/sub/project", "subscribable_id"));

        assertThat(result).isEqualTo(CommonCatalogFixtures.mergeRequest());
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/subscribable_id/subscribe");
        HTTP.verifyAbsentBody(POST, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/subscribable_id/subscribe");
    }

    @Test
    void subscribe_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/subscribable_id/subscribe",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectMergeRequestsApi, Object> request =
                api -> api.subscribe("group/sub/project", "subscribable_id");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/subscribable_id/subscribe");
    }

    @Test
    void unsubscribe_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/subscribable_id/unsubscribe",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabMergeRequest.class, "merge-request.json")));

        final GitLabMergeRequest result = call(api -> api.unsubscribe("group/sub/project", "subscribable_id"));

        assertThat(result).isEqualTo(CommonCatalogFixtures.mergeRequest());
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/subscribable_id/unsubscribe");
        HTTP.verifyAbsentBody(
                POST, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/subscribable_id/unsubscribe");
    }

    @Test
    void unsubscribe_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/subscribable_id/unsubscribe",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectMergeRequestsApi, Object> request =
                api -> api.unsubscribe("group/sub/project", "subscribable_id");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/subscribable_id/unsubscribe");
    }

    @Test
    void listVersions_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/versions",
                GitLabApiStubSupport.okJson("["
                                + FileUtils.readString(GitLabMergeRequestDiff.class, "merge-request-diff.json") + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/versions?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitLabMergeRequestDiff.class, "merge-request-diff.json") + "]"));

        final List<GitLabMergeRequestDiff> items = call(
                api -> api.listVersions("group/sub/project", 3_000_000_000L).all());

        assertThat(items)
                .containsExactly(
                        MergeRequestsCatalogFixtures.mergeRequestDiff(),
                        MergeRequestsCatalogFixtures.mergeRequestDiff());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/versions", 2);
    }

    @Test
    void getVersion_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/versions/3000000000",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabMergeRequestDiffFull.class, "merge-request-diff-full.json")));

        final Optional<GitLabMergeRequestDiffFull> result =
                call(api -> api.getVersion("group/sub/project", 3_000_000_000L, 3_000_000_000L));

        assertThat(result).contains(MergeRequestsCatalogFixtures.mergeRequestDiffFull());
        HTTP.verifyRequested(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/versions/3000000000");
        HTTP.verifyNoQueryParam(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/versions/3000000000", "unidiff");
        HTTP.verifyAbsentBody(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/versions/3000000000");
    }

    @Test
    void getVersion_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/versions/3000000000",
                GitLabApiStubSupport.notFound());

        final Optional<GitLabMergeRequestDiffFull> result =
                call(api -> api.getVersion("group/sub/project", 3_000_000_000L, 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/versions/3000000000");
    }

    @Test
    void approve_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/approve",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabMergeRequestApprovals.class, "merge-request-approvals.json")));

        final GitLabMergeRequestApprovals result = call(api -> api.approve(
                "group/sub/project",
                3_000_000_000L,
                MergeRequestsCatalogFixtures.projectMergeRequestsApprovePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.mergeRequestApprovals());
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/approve");
        HTTP.verifyBody(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/approve",
                GitLabApiStubSupport.json(MergeRequestsCatalogFixtures.projectMergeRequestsApprovePayload()));
        HTTP.verifyHeader(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/approve",
                "Content-Type",
                "application/json");
    }

    @Test
    void approve_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/approve",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectMergeRequestsApi, Object> request = api -> api.approve(
                "group/sub/project", 3_000_000_000L, MergeRequestsCatalogFixtures.projectMergeRequestsApprovePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/approve");
    }

    @Test
    void approveWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/approve",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabMergeRequestApprovals.class, "merge-request-approvals.json")));

        final GitLabMergeRequestApprovals result = call(api -> api.approve("group/sub/project", 3_000_000_000L));

        assertThat(result).isEqualTo(CommonCatalogFixtures.mergeRequestApprovals());
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/approve");
        HTTP.verifyAbsentBody(POST, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/approve");
    }

    @Test
    void approveWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/approve",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectMergeRequestsApi, Object> request =
                api -> api.approve("group/sub/project", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/approve");
    }

    @Test
    void unapprove_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/unapprove",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabMergeRequestApprovals.class, "merge-request-approvals.json")));

        final GitLabMergeRequestApprovals result = call(api -> api.unapprove("group/sub/project", 3_000_000_000L));

        assertThat(result).isEqualTo(CommonCatalogFixtures.mergeRequestApprovals());
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/unapprove");
        HTTP.verifyAbsentBody(POST, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/unapprove");
    }

    @Test
    void unapprove_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/unapprove",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectMergeRequestsApi, Object> request =
                api -> api.unapprove("group/sub/project", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/unapprove");
    }

    @Test
    void updateResetApproval_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/reset_approvals",
                GitLabApiStubSupport.noContent());

        run(api -> api.updateResetApproval("group/sub/project", 3_000_000_000L));

        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/reset_approvals");
        HTTP.verifyAbsentBody(PUT, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/reset_approvals");
    }

    @Test
    void updateResetApproval_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/reset_approvals",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectMergeRequestsApi> request =
                api -> api.updateResetApproval("group/sub/project", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/reset_approvals");
    }

    @Test
    void getApprovalState_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/approval_state",
                GitLabApiStubSupport.okJson(FileUtils.readString(
                        GitLabMergeRequestApprovalState.class, "merge-request-approval-state.json")));

        final Optional<GitLabMergeRequestApprovalState> result =
                call(api -> api.getApprovalState("group/sub/project", 3_000_000_000L));

        assertThat(result).contains(MergeRequestsCatalogFixtures.mergeRequestApprovalState());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/approval_state");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/approval_state");
    }

    @Test
    void getApprovalState_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/approval_state",
                GitLabApiStubSupport.notFound());

        final Optional<GitLabMergeRequestApprovalState> result =
                call(api -> api.getApprovalState("group/sub/project", 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/approval_state");
    }

    @Test
    void timeEstimate_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/time_estimate",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIssuableTimeStats.class, "issuable-time-stats.json")));

        final GitLabIssuableTimeStats result = call(api -> api.timeEstimate(
                "group/sub/project",
                3_000_000_000L,
                MergeRequestsCatalogFixtures.projectMergeRequestsTimeEstimatePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.issuableTimeStats());
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/time_estimate");
        HTTP.verifyBody(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/time_estimate",
                GitLabApiStubSupport.json(MergeRequestsCatalogFixtures.projectMergeRequestsTimeEstimatePayload()));
        HTTP.verifyHeader(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/time_estimate",
                "Content-Type",
                "application/json");
    }

    @Test
    void timeEstimate_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/time_estimate",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectMergeRequestsApi, Object> request = api -> api.timeEstimate(
                "group/sub/project",
                3_000_000_000L,
                MergeRequestsCatalogFixtures.projectMergeRequestsTimeEstimatePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/time_estimate");
    }

    @Test
    void resetTimeEstimate_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/reset_time_estimate",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIssuableTimeStats.class, "issuable-time-stats.json")));

        final GitLabIssuableTimeStats result = call(api -> api.resetTimeEstimate("group/sub/project", 3_000_000_000L));

        assertThat(result).isEqualTo(CommonCatalogFixtures.issuableTimeStats());
        HTTP.verifyRequested(
                POST, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/reset_time_estimate");
        HTTP.verifyAbsentBody(
                POST, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/reset_time_estimate");
    }

    @Test
    void resetTimeEstimate_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/reset_time_estimate",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectMergeRequestsApi, Object> request =
                api -> api.resetTimeEstimate("group/sub/project", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                POST, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/reset_time_estimate");
    }

    @Test
    void addSpentTime_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/add_spent_time",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIssuableTimeStats.class, "issuable-time-stats.json")));

        final GitLabIssuableTimeStats result = call(api -> api.addSpentTime(
                "group/sub/project",
                3_000_000_000L,
                MergeRequestsCatalogFixtures.projectMergeRequestsAddSpentTimePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.issuableTimeStats());
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/add_spent_time");
        HTTP.verifyBody(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/add_spent_time",
                GitLabApiStubSupport.json(MergeRequestsCatalogFixtures.projectMergeRequestsAddSpentTimePayload()));
        HTTP.verifyHeader(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/add_spent_time",
                "Content-Type",
                "application/json");
    }

    @Test
    void addSpentTime_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/add_spent_time",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectMergeRequestsApi, Object> request = api -> api.addSpentTime(
                "group/sub/project",
                3_000_000_000L,
                MergeRequestsCatalogFixtures.projectMergeRequestsAddSpentTimePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/add_spent_time");
    }

    @Test
    void resetSpentTime_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/reset_spent_time",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIssuableTimeStats.class, "issuable-time-stats.json")));

        final GitLabIssuableTimeStats result = call(api -> api.resetSpentTime("group/sub/project", 3_000_000_000L));

        assertThat(result).isEqualTo(CommonCatalogFixtures.issuableTimeStats());
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/reset_spent_time");
        HTTP.verifyAbsentBody(
                POST, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/reset_spent_time");
    }

    @Test
    void resetSpentTime_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/reset_spent_time",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectMergeRequestsApi, Object> request =
                api -> api.resetSpentTime("group/sub/project", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/reset_spent_time");
    }

    @Test
    void getTimeStats_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/time_stats",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabIssuableTimeStats.class, "issuable-time-stats.json")));

        final Optional<GitLabIssuableTimeStats> result =
                call(api -> api.getTimeStats("group/sub/project", 3_000_000_000L));

        assertThat(result).contains(CommonCatalogFixtures.issuableTimeStats());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/time_stats");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/time_stats");
    }

    @Test
    void getTimeStats_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/time_stats",
                GitLabApiStubSupport.notFound());

        final Optional<GitLabIssuableTimeStats> result =
                call(api -> api.getTimeStats("group/sub/project", 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/time_stats");
    }

    @Test
    void list_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests",
                GitLabApiStubSupport.okJson("["
                                + FileUtils.readString(GitLabMergeRequestBasic.class, "merge-request-basic.json") + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/api/v4/projects/group%2Fsub%2Fproject/merge_requests?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitLabMergeRequestBasic.class, "merge-request-basic.json") + "]"));

        final List<GitLabMergeRequestBasic> items =
                call(api -> api.list("group/sub/project").all());

        assertThat(items)
                .containsExactly(CommonCatalogFixtures.mergeRequestBasic(), CommonCatalogFixtures.mergeRequestBasic());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests", 2);
    }

    @Test
    void create_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabMergeRequest.class, "merge-request.json")));

        final GitLabMergeRequest result = call(api ->
                api.create("group/sub/project", MergeRequestsCatalogFixtures.projectMergeRequestsCreatePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.mergeRequest());
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests");
        HTTP.verifyBody(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests",
                GitLabApiStubSupport.json(MergeRequestsCatalogFixtures.projectMergeRequestsCreatePayload()));
        HTTP.verifyHeader(
                POST, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests", "Content-Type", "application/json");
    }

    @Test
    void create_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectMergeRequestsApi, Object> request = api ->
                api.create("group/sub/project", MergeRequestsCatalogFixtures.projectMergeRequestsCreatePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests");
    }

    @Test
    void get_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabMergeRequest.class, "merge-request.json")));

        final Optional<GitLabMergeRequest> result = call(api -> api.get("group/sub/project", 3_000_000_000L));

        assertThat(result).contains(CommonCatalogFixtures.mergeRequest());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000");
        HTTP.verifyNoQueryParam(GET, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000", "render_html");
        HTTP.verifyNoQueryParam(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000",
                "include_diverged_commits_count");
        HTTP.verifyNoQueryParam(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000", "include_rebase_in_progress");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000");
    }

    @Test
    void get_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000",
                GitLabApiStubSupport.notFound());

        final Optional<GitLabMergeRequest> result = call(api -> api.get("group/sub/project", 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000");
    }

    @Test
    void update_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabMergeRequest.class, "merge-request.json")));

        final GitLabMergeRequest result = call(api -> api.update(
                "group/sub/project", 3_000_000_000L, MergeRequestsCatalogFixtures.projectMergeRequestsUpdatePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.mergeRequest());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000",
                GitLabApiStubSupport.json(MergeRequestsCatalogFixtures.projectMergeRequestsUpdatePayload()));
        HTTP.verifyHeader(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000",
                "Content-Type",
                "application/json");
    }

    @Test
    void update_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectMergeRequestsApi, Object> request = api -> api.update(
                "group/sub/project", 3_000_000_000L, MergeRequestsCatalogFixtures.projectMergeRequestsUpdatePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000");
    }

    @Test
    void updateWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabMergeRequest.class, "merge-request.json")));

        final GitLabMergeRequest result = call(api -> api.update("group/sub/project", 3_000_000_000L));

        assertThat(result).isEqualTo(CommonCatalogFixtures.mergeRequest());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000");
        HTTP.verifyAbsentBody(PUT, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000");
    }

    @Test
    void updateWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectMergeRequestsApi, Object> request =
                api -> api.update("group/sub/project", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000");
    }

    @Test
    void delete_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000",
                GitLabApiStubSupport.noContent());

        run(api -> api.delete("group/sub/project", 3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000");
    }

    @Test
    void delete_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectMergeRequestsApi> request =
                api -> api.delete("group/sub/project", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000");
    }

    @Test
    void listParticipants_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/participants",
                GitLabApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitLabUserBasic.class, "user-basic.json") + "]"));

        final List<GitLabUserBasic> result = call(api -> api.listParticipants("group/sub/project", 3_000_000_000L));

        assertThat(result).containsExactly(CommonCatalogFixtures.userBasic());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/participants");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/participants");
    }

    @Test
    void listReviewers_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/reviewers",
                GitLabApiStubSupport.okJson("["
                        + FileUtils.readString(GitLabMergeRequestReviewer.class, "merge-request-reviewer.json") + "]"));

        final List<GitLabMergeRequestReviewer> result =
                call(api -> api.listReviewers("group/sub/project", 3_000_000_000L));

        assertThat(result).containsExactly(MergeRequestsCatalogFixtures.mergeRequestReviewer());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/reviewers");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/reviewers");
    }

    @Test
    void listCommits_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/commits",
                GitLabApiStubSupport.okJson("[" + FileUtils.readString(GitLabCommit.class, "commit.json") + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/commits?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson("[" + FileUtils.readString(GitLabCommit.class, "commit.json") + "]"));

        final List<GitLabCommit> items =
                call(api -> api.listCommits("group/sub/project", 3_000_000_000L).all());

        assertThat(items).containsExactly(CommonCatalogFixtures.commit(), CommonCatalogFixtures.commit());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/commits", 2);
    }

    @Test
    void getChanges_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/changes",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabMergeRequestChanges.class, "merge-request-changes.json")));

        final Optional<GitLabMergeRequestChanges> result =
                call(api -> api.getChanges("group/sub/project", 3_000_000_000L));

        assertThat(result).contains(MergeRequestsCatalogFixtures.mergeRequestChanges());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/changes");
        HTTP.verifyNoQueryParam(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/changes", "unidiff");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/changes");
    }

    @Test
    void getChanges_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/changes",
                GitLabApiStubSupport.notFound());

        final Optional<GitLabMergeRequestChanges> result =
                call(api -> api.getChanges("group/sub/project", 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/changes");
    }

    @Test
    void listDiffs_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/diffs",
                GitLabApiStubSupport.okJson("[" + FileUtils.readString(GitLabDiff.class, "diff.json") + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/diffs?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson("[" + FileUtils.readString(GitLabDiff.class, "diff.json") + "]"));

        final List<GitLabDiff> items =
                call(api -> api.listDiffs("group/sub/project", 3_000_000_000L).all());

        assertThat(items).containsExactly(CommonCatalogFixtures.diff(), CommonCatalogFixtures.diff());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/diffs", 2);
    }

    @Test
    void callRawDiffs_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/raw_diffs",
                GitLabApiStubSupport.noContent());

        run(api -> api.callRawDiffs("group/sub/project", 3_000_000_000L));

        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/raw_diffs");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/raw_diffs");
    }

    @Test
    void callRawDiffs_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/raw_diffs",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectMergeRequestsApi> request =
                api -> api.callRawDiffs("group/sub/project", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/raw_diffs");
    }

    @Test
    void listPipelines_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/pipelines",
                GitLabApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitLabCiPipelineBasic.class, "ci-pipeline-basic.json") + "]"));

        final List<GitLabCiPipelineBasic> result = call(api -> api.listPipelines("group/sub/project", 3_000_000_000L));

        assertThat(result).containsExactly(CommonCatalogFixtures.ciPipelineBasic());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/pipelines");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/pipelines");
    }

    @Test
    void createPipeline_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/pipelines",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabCiPipeline.class, "ci-pipeline.json")));

        final GitLabCiPipeline result = call(api -> api.createPipeline(
                "group/sub/project",
                3_000_000_000L,
                MergeRequestsCatalogFixtures.projectMergeRequestsCreatePipelinePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.ciPipeline());
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/pipelines");
        HTTP.verifyBody(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/pipelines",
                GitLabApiStubSupport.json(MergeRequestsCatalogFixtures.projectMergeRequestsCreatePipelinePayload()));
        HTTP.verifyHeader(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/pipelines",
                "Content-Type",
                "application/json");
    }

    @Test
    void createPipeline_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/pipelines",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectMergeRequestsApi, Object> request = api -> api.createPipeline(
                "group/sub/project",
                3_000_000_000L,
                MergeRequestsCatalogFixtures.projectMergeRequestsCreatePipelinePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/pipelines");
    }

    @Test
    void createPipelineWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/pipelines",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabCiPipeline.class, "ci-pipeline.json")));

        final GitLabCiPipeline result = call(api -> api.createPipeline("group/sub/project", 3_000_000_000L));

        assertThat(result).isEqualTo(CommonCatalogFixtures.ciPipeline());
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/pipelines");
        HTTP.verifyAbsentBody(POST, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/pipelines");
    }

    @Test
    void createPipelineWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/pipelines",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectMergeRequestsApi, Object> request =
                api -> api.createPipeline("group/sub/project", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/pipelines");
    }

    @Test
    void merge_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/merge",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabMergeRequest.class, "merge-request.json")));

        final GitLabMergeRequest result = call(api -> api.merge(
                "group/sub/project", 3_000_000_000L, MergeRequestsCatalogFixtures.projectMergeRequestsMergePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.mergeRequest());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/merge");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/merge",
                GitLabApiStubSupport.json(MergeRequestsCatalogFixtures.projectMergeRequestsMergePayload()));
        HTTP.verifyHeader(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/merge",
                "Content-Type",
                "application/json");
    }

    @Test
    void merge_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/merge",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectMergeRequestsApi, Object> request = api -> api.merge(
                "group/sub/project", 3_000_000_000L, MergeRequestsCatalogFixtures.projectMergeRequestsMergePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/merge");
    }

    @Test
    void mergeWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/merge",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabMergeRequest.class, "merge-request.json")));

        final GitLabMergeRequest result = call(api -> api.merge("group/sub/project", 3_000_000_000L));

        assertThat(result).isEqualTo(CommonCatalogFixtures.mergeRequest());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/merge");
        HTTP.verifyAbsentBody(PUT, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/merge");
    }

    @Test
    void mergeWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/merge",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectMergeRequestsApi, Object> request =
                api -> api.merge("group/sub/project", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/merge");
    }

    @Test
    void callMergeRef_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/merge_ref",
                GitLabApiStubSupport.noContent());

        run(api -> api.callMergeRef("group/sub/project", 3_000_000_000L));

        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/merge_ref");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/merge_ref");
    }

    @Test
    void callMergeRef_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/merge_ref",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectMergeRequestsApi> request =
                api -> api.callMergeRef("group/sub/project", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/merge_ref");
    }

    @Test
    void createCancelMergeWhenPipelineSucceed_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/cancel_merge_when_pipeline_succeeds",
                GitLabApiStubSupport.noContent());

        run(api -> api.createCancelMergeWhenPipelineSucceed("group/sub/project", 3_000_000_000L));

        HTTP.verifyRequested(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/cancel_merge_when_pipeline_succeeds");
        HTTP.verifyAbsentBody(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/cancel_merge_when_pipeline_succeeds");
    }

    @Test
    void createCancelMergeWhenPipelineSucceed_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/cancel_merge_when_pipeline_succeeds",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectMergeRequestsApi> request =
                api -> api.createCancelMergeWhenPipelineSucceed("group/sub/project", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/cancel_merge_when_pipeline_succeeds");
    }

    @Test
    void cancelAutoMerge_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/cancel_auto_merge",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabMergeRequest.class, "merge-request.json")));

        final GitLabMergeRequest result = call(api -> api.cancelAutoMerge("group/sub/project", 3_000_000_000L));

        assertThat(result).isEqualTo(CommonCatalogFixtures.mergeRequest());
        HTTP.verifyRequested(
                POST, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/cancel_auto_merge");
        HTTP.verifyAbsentBody(
                POST, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/cancel_auto_merge");
    }

    @Test
    void cancelAutoMerge_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/cancel_auto_merge",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectMergeRequestsApi, Object> request =
                api -> api.cancelAutoMerge("group/sub/project", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                POST, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/cancel_auto_merge");
    }

    @Test
    void rebase_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/rebase",
                GitLabApiStubSupport.noContent());

        run(api -> api.rebase(
                "group/sub/project", 3_000_000_000L, MergeRequestsCatalogFixtures.projectMergeRequestsRebasePayload()));

        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/rebase");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/rebase",
                GitLabApiStubSupport.json(MergeRequestsCatalogFixtures.projectMergeRequestsRebasePayload()));
        HTTP.verifyHeader(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/rebase",
                "Content-Type",
                "application/json");
    }

    @Test
    void rebase_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/rebase",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectMergeRequestsApi> request = api -> api.rebase(
                "group/sub/project", 3_000_000_000L, MergeRequestsCatalogFixtures.projectMergeRequestsRebasePayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/rebase");
    }

    @Test
    void rebaseWithoutBody_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/rebase",
                GitLabApiStubSupport.noContent());

        run(api -> api.rebase("group/sub/project", 3_000_000_000L));

        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/rebase");
        HTTP.verifyAbsentBody(PUT, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/rebase");
    }

    @Test
    void rebaseWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/rebase",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectMergeRequestsApi> request =
                api -> api.rebase("group/sub/project", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/rebase");
    }

    @Test
    void listClosesIssues_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/closes_issues",
                GitLabApiStubSupport.okJson("["
                                + FileUtils.readString(
                                        GitLabProjectMergeRequestsListClosesIssuesItem.class, "issue-basic.json")
                                + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/closes_issues?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson("["
                        + FileUtils.readString(GitLabProjectMergeRequestsListClosesIssuesItem.class, "issue-basic.json")
                        + "]"));

        final List<GitLabProjectMergeRequestsListClosesIssuesItem> items = call(
                api -> api.listClosesIssues("group/sub/project", 3_000_000_000L).all());

        assertThat(items).containsExactly(CommonCatalogFixtures.issueBasic(), CommonCatalogFixtures.issueBasic());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/closes_issues", 2);
    }

    @Test
    void listRelatedIssues_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/related_issues",
                GitLabApiStubSupport.okJson("["
                                + FileUtils.readString(
                                        GitLabProjectMergeRequestsListRelatedIssuesItem.class, "issue-basic.json")
                                + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/related_issues?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson("["
                        + FileUtils.readString(
                                GitLabProjectMergeRequestsListRelatedIssuesItem.class, "issue-basic.json")
                        + "]"));

        final List<GitLabProjectMergeRequestsListRelatedIssuesItem> items = call(api ->
                api.listRelatedIssues("group/sub/project", 3_000_000_000L).all());

        assertThat(items).containsExactly(CommonCatalogFixtures.issueBasic(), CommonCatalogFixtures.issueBasic());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/related_issues", 2);
    }
}
