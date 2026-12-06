package io.github.piotr_janczukowicz.gitlab.api.mergerequestapprovals;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static io.github.piotr_janczukowicz.http.HttpMethod.PUT;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.gitlab.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabMergeRequestApprovals;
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
class GitLabProjectMergeRequestApprovalsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabProjectMergeRequestApprovalsApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabProjectMergeRequestApprovalsApi(GitLabCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitLabProjectMergeRequestApprovalsApi> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            request.accept(new GitLabProjectMergeRequestApprovalsApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void listMergeRequestsApprovalRules_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/approval_rules",
                GitLabApiStubSupport.okJson("["
                                + FileUtils.readString(
                                        GitLabMergeRequestApprovalRule.class, "merge-request-approval-rule.json")
                                + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/approval_rules?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson("["
                        + FileUtils.readString(GitLabMergeRequestApprovalRule.class, "merge-request-approval-rule.json")
                        + "]"));

        final List<GitLabMergeRequestApprovalRule> items =
                call(api -> api.listMergeRequestsApprovalRules("group/sub/project", 3_000_000_000L)
                        .all());

        assertThat(items)
                .containsExactly(
                        MergeRequestApprovalsCatalogFixtures.mergeRequestApprovalRule(),
                        MergeRequestApprovalsCatalogFixtures.mergeRequestApprovalRule());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/approval_rules", 2);
    }

    @Test
    void createMergeRequestsApprovalRule_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/approval_rules",
                GitLabApiStubSupport.okJson(FileUtils.readString(
                        GitLabMergeRequestApprovalRule.class, "merge-request-approval-rule.json")));

        final GitLabMergeRequestApprovalRule result = call(api -> api.createMergeRequestsApprovalRule(
                "group/sub/project",
                3_000_000_000L,
                MergeRequestApprovalsCatalogFixtures
                        .projectMergeRequestApprovalsCreateMergeRequestsApprovalRulePayload()));

        assertThat(result).isEqualTo(MergeRequestApprovalsCatalogFixtures.mergeRequestApprovalRule());
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/approval_rules");
        HTTP.verifyBody(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/approval_rules",
                GitLabApiStubSupport.json(
                        MergeRequestApprovalsCatalogFixtures
                                .projectMergeRequestApprovalsCreateMergeRequestsApprovalRulePayload()));
        HTTP.verifyHeader(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/approval_rules",
                "Content-Type",
                "application/json");
    }

    @Test
    void createMergeRequestsApprovalRule_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/approval_rules",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectMergeRequestApprovalsApi, Object> request =
                api -> api.createMergeRequestsApprovalRule(
                        "group/sub/project",
                        3_000_000_000L,
                        MergeRequestApprovalsCatalogFixtures
                                .projectMergeRequestApprovalsCreateMergeRequestsApprovalRulePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/approval_rules");
    }

    @Test
    void getMergeRequestsApprovalRule_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/approval_rules/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(
                        GitLabMergeRequestApprovalRule.class, "merge-request-approval-rule.json")));

        final Optional<GitLabMergeRequestApprovalRule> result =
                call(api -> api.getMergeRequestsApprovalRule("group/sub/project", 3_000_000_000L, 3_000_000_000L));

        assertThat(result).contains(MergeRequestApprovalsCatalogFixtures.mergeRequestApprovalRule());
        HTTP.verifyRequested(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/approval_rules/3000000000");
        HTTP.verifyAbsentBody(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/approval_rules/3000000000");
    }

    @Test
    void getMergeRequestsApprovalRule_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/approval_rules/3000000000",
                GitLabApiStubSupport.notFound());

        final Optional<GitLabMergeRequestApprovalRule> result =
                call(api -> api.getMergeRequestsApprovalRule("group/sub/project", 3_000_000_000L, 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/approval_rules/3000000000");
    }

    @Test
    void updateMergeRequestsApprovalRule_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/approval_rules/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(
                        GitLabMergeRequestApprovalRule.class, "merge-request-approval-rule.json")));

        final GitLabMergeRequestApprovalRule result = call(api -> api.updateMergeRequestsApprovalRule(
                "group/sub/project",
                3_000_000_000L,
                3_000_000_000L,
                MergeRequestApprovalsCatalogFixtures
                        .projectMergeRequestApprovalsUpdateMergeRequestsApprovalRulePayload()));

        assertThat(result).isEqualTo(MergeRequestApprovalsCatalogFixtures.mergeRequestApprovalRule());
        HTTP.verifyRequested(
                PUT, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/approval_rules/3000000000");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/approval_rules/3000000000",
                GitLabApiStubSupport.json(
                        MergeRequestApprovalsCatalogFixtures
                                .projectMergeRequestApprovalsUpdateMergeRequestsApprovalRulePayload()));
        HTTP.verifyHeader(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/approval_rules/3000000000",
                "Content-Type",
                "application/json");
    }

    @Test
    void updateMergeRequestsApprovalRule_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/approval_rules/3000000000",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectMergeRequestApprovalsApi, Object> request =
                api -> api.updateMergeRequestsApprovalRule(
                        "group/sub/project",
                        3_000_000_000L,
                        3_000_000_000L,
                        MergeRequestApprovalsCatalogFixtures
                                .projectMergeRequestApprovalsUpdateMergeRequestsApprovalRulePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                PUT, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/approval_rules/3000000000");
    }

    @Test
    void updateMergeRequestsApprovalRuleWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/approval_rules/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(
                        GitLabMergeRequestApprovalRule.class, "merge-request-approval-rule.json")));

        final GitLabMergeRequestApprovalRule result =
                call(api -> api.updateMergeRequestsApprovalRule("group/sub/project", 3_000_000_000L, 3_000_000_000L));

        assertThat(result).isEqualTo(MergeRequestApprovalsCatalogFixtures.mergeRequestApprovalRule());
        HTTP.verifyRequested(
                PUT, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/approval_rules/3000000000");
        HTTP.verifyAbsentBody(
                PUT, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/approval_rules/3000000000");
    }

    @Test
    void updateMergeRequestsApprovalRuleWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/approval_rules/3000000000",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectMergeRequestApprovalsApi, Object> request =
                api -> api.updateMergeRequestsApprovalRule("group/sub/project", 3_000_000_000L, 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                PUT, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/approval_rules/3000000000");
    }

    @Test
    void deleteMergeRequestsApprovalRule_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/approval_rules/3000000000",
                GitLabApiStubSupport.noContent());

        run(api -> api.deleteMergeRequestsApprovalRule("group/sub/project", 3_000_000_000L, 3_000_000_000L));

        HTTP.verifyRequested(
                DELETE, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/approval_rules/3000000000");
        HTTP.verifyAbsentBody(
                DELETE, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/approval_rules/3000000000");
    }

    @Test
    void deleteMergeRequestsApprovalRule_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/approval_rules/3000000000",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectMergeRequestApprovalsApi> request =
                api -> api.deleteMergeRequestsApprovalRule("group/sub/project", 3_000_000_000L, 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                DELETE, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/approval_rules/3000000000");
    }

    @Test
    void getApprovals_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/approvals",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabApprovalSettings.class, "approval-settings.json")));

        final GitLabApprovalSettings result = call(api -> api.getApprovals("group/sub/project"));

        assertThat(result).isEqualTo(MergeRequestApprovalsCatalogFixtures.approvalSettings());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/approvals");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/approvals");
    }

    @Test
    void getApprovals_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/api/v4/projects/group%2Fsub%2Fproject/approvals", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectMergeRequestApprovalsApi, Object> request =
                api -> api.getApprovals("group/sub/project");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/approvals");
    }

    @Test
    void createApprovals_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/approvals",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabApprovalSettings.class, "approval-settings.json")));

        final GitLabApprovalSettings result = call(api -> api.createApprovals(
                "group/sub/project",
                MergeRequestApprovalsCatalogFixtures.projectMergeRequestApprovalsCreateApprovalsPayload()));

        assertThat(result).isEqualTo(MergeRequestApprovalsCatalogFixtures.approvalSettings());
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/approvals");
        HTTP.verifyBody(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/approvals",
                GitLabApiStubSupport.json(
                        MergeRequestApprovalsCatalogFixtures.projectMergeRequestApprovalsCreateApprovalsPayload()));
        HTTP.verifyHeader(POST, "/api/v4/projects/group%2Fsub%2Fproject/approvals", "Content-Type", "application/json");
    }

    @Test
    void createApprovals_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/projects/group%2Fsub%2Fproject/approvals", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectMergeRequestApprovalsApi, Object> request = api -> api.createApprovals(
                "group/sub/project",
                MergeRequestApprovalsCatalogFixtures.projectMergeRequestApprovalsCreateApprovalsPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/approvals");
    }

    @Test
    void createApprovalsWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/approvals",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabApprovalSettings.class, "approval-settings.json")));

        final GitLabApprovalSettings result = call(api -> api.createApprovals("group/sub/project"));

        assertThat(result).isEqualTo(MergeRequestApprovalsCatalogFixtures.approvalSettings());
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/approvals");
        HTTP.verifyAbsentBody(POST, "/api/v4/projects/group%2Fsub%2Fproject/approvals");
    }

    @Test
    void createApprovalsWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/projects/group%2Fsub%2Fproject/approvals", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectMergeRequestApprovalsApi, Object> request =
                api -> api.createApprovals("group/sub/project");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/approvals");
    }

    @Test
    void getRequestsApprovals_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/approvals",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabMergeRequestApprovals.class, "merge-request-approvals.json")));

        final Optional<GitLabMergeRequestApprovals> result =
                call(api -> api.getRequestsApprovals("group/sub/project", 3_000_000_000L));

        assertThat(result).contains(CommonCatalogFixtures.mergeRequestApprovals());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/approvals");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/approvals");
    }

    @Test
    void getRequestsApprovals_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/approvals",
                GitLabApiStubSupport.notFound());

        final Optional<GitLabMergeRequestApprovals> result =
                call(api -> api.getRequestsApprovals("group/sub/project", 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/approvals");
    }

    @Test
    void createRequestsApprovals_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/approvals",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabApprovalState.class, "approval-state.json")));

        final GitLabApprovalState result = call(api -> api.createRequestsApprovals(
                "group/sub/project",
                3_000_000_000L,
                MergeRequestApprovalsCatalogFixtures.projectMergeRequestApprovalsCreateRequestsApprovalsPayload()));

        assertThat(result).isEqualTo(MergeRequestApprovalsCatalogFixtures.approvalState());
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/approvals");
        HTTP.verifyBody(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/approvals",
                GitLabApiStubSupport.json(
                        MergeRequestApprovalsCatalogFixtures
                                .projectMergeRequestApprovalsCreateRequestsApprovalsPayload()));
        HTTP.verifyHeader(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/approvals",
                "Content-Type",
                "application/json");
    }

    @Test
    void createRequestsApprovals_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/approvals",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectMergeRequestApprovalsApi, Object> request = api -> api.createRequestsApprovals(
                "group/sub/project",
                3_000_000_000L,
                MergeRequestApprovalsCatalogFixtures.projectMergeRequestApprovalsCreateRequestsApprovalsPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/approvals");
    }
}
