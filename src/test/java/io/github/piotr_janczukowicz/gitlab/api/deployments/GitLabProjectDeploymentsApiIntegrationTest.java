package io.github.piotr_janczukowicz.gitlab.api.deployments;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static io.github.piotr_janczukowicz.http.HttpMethod.PUT;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.gitlab.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabDeployment;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabMergeRequestBasic;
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
class GitLabProjectDeploymentsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabProjectDeploymentsApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabProjectDeploymentsApi(GitLabCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitLabProjectDeploymentsApi> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            request.accept(new GitLabProjectDeploymentsApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void list_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/deployments",
                GitLabApiStubSupport.okJson("[" + FileUtils.readString(GitLabDeployment.class, "deployment.json") + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/api/v4/projects/group%2Fsub%2Fproject/deployments?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitLabDeployment.class, "deployment.json") + "]"));

        final List<GitLabDeployment> items =
                call(api -> api.list("group/sub/project").all());

        assertThat(items).containsExactly(CommonCatalogFixtures.deployment(), CommonCatalogFixtures.deployment());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/deployments", 2);
    }

    @Test
    void create_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/deployments",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabDeploymentExtended.class, "deployment-extended.json")));

        final GitLabDeploymentExtended result = call(
                api -> api.create("group/sub/project", DeploymentsCatalogFixtures.projectDeploymentsCreatePayload()));

        assertThat(result).isEqualTo(DeploymentsCatalogFixtures.deploymentExtended());
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/deployments");
        HTTP.verifyBody(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/deployments",
                GitLabApiStubSupport.json(DeploymentsCatalogFixtures.projectDeploymentsCreatePayload()));
        HTTP.verifyHeader(
                POST, "/api/v4/projects/group%2Fsub%2Fproject/deployments", "Content-Type", "application/json");
    }

    @Test
    void create_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/projects/group%2Fsub%2Fproject/deployments", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectDeploymentsApi, Object> request =
                api -> api.create("group/sub/project", DeploymentsCatalogFixtures.projectDeploymentsCreatePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/deployments");
    }

    @Test
    void get_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/deployments/3000000000",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabDeploymentExtended.class, "deployment-extended.json")));

        final Optional<GitLabDeploymentExtended> result = call(api -> api.get("group/sub/project", 3_000_000_000L));

        assertThat(result).contains(DeploymentsCatalogFixtures.deploymentExtended());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/deployments/3000000000");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/deployments/3000000000");
    }

    @Test
    void get_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/deployments/3000000000", GitLabApiStubSupport.notFound());

        final Optional<GitLabDeploymentExtended> result = call(api -> api.get("group/sub/project", 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/deployments/3000000000");
    }

    @Test
    void update_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/deployments/3000000000",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabDeploymentExtended.class, "deployment-extended.json")));

        final GitLabDeploymentExtended result = call(api -> api.update(
                "group/sub/project", 3_000_000_000L, DeploymentsCatalogFixtures.projectDeploymentsUpdatePayload()));

        assertThat(result).isEqualTo(DeploymentsCatalogFixtures.deploymentExtended());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/deployments/3000000000");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/deployments/3000000000",
                GitLabApiStubSupport.json(DeploymentsCatalogFixtures.projectDeploymentsUpdatePayload()));
        HTTP.verifyHeader(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/deployments/3000000000",
                "Content-Type",
                "application/json");
    }

    @Test
    void update_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT, "/api/v4/projects/group%2Fsub%2Fproject/deployments/3000000000", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectDeploymentsApi, Object> request = api -> api.update(
                "group/sub/project", 3_000_000_000L, DeploymentsCatalogFixtures.projectDeploymentsUpdatePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/deployments/3000000000");
    }

    @Test
    void delete_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/deployments/3000000000",
                GitLabApiStubSupport.noContent());

        run(api -> api.delete("group/sub/project", 3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/deployments/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/deployments/3000000000");
    }

    @Test
    void delete_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/deployments/3000000000",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectDeploymentsApi> request = api -> api.delete("group/sub/project", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/deployments/3000000000");
    }

    @Test
    void listMergeRequests_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/deployments/3000000000/merge_requests",
                GitLabApiStubSupport.okJson("["
                                + FileUtils.readString(GitLabMergeRequestBasic.class, "merge-request-basic.json") + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/api/v4/projects/group%2Fsub%2Fproject/deployments/3000000000/merge_requests?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitLabMergeRequestBasic.class, "merge-request-basic.json") + "]"));

        final List<GitLabMergeRequestBasic> items = call(api ->
                api.listMergeRequests("group/sub/project", 3_000_000_000L).all());

        assertThat(items)
                .containsExactly(CommonCatalogFixtures.mergeRequestBasic(), CommonCatalogFixtures.mergeRequestBasic());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/deployments/3000000000/merge_requests", 2);
    }

    @Test
    void approval_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/deployments/3000000000/approval",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabDeploymentApproval.class, "deployment-approval.json")));

        final GitLabDeploymentApproval result = call(api -> api.approval(
                "group/sub/project", 3_000_000_000L, DeploymentsCatalogFixtures.projectDeploymentsApprovalPayload()));

        assertThat(result).isEqualTo(DeploymentsCatalogFixtures.deploymentApproval());
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/deployments/3000000000/approval");
        HTTP.verifyBody(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/deployments/3000000000/approval",
                GitLabApiStubSupport.json(DeploymentsCatalogFixtures.projectDeploymentsApprovalPayload()));
        HTTP.verifyHeader(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/deployments/3000000000/approval",
                "Content-Type",
                "application/json");
    }

    @Test
    void approval_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/deployments/3000000000/approval",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectDeploymentsApi, Object> request = api -> api.approval(
                "group/sub/project", 3_000_000_000L, DeploymentsCatalogFixtures.projectDeploymentsApprovalPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/deployments/3000000000/approval");
    }
}
