package io.github.piotr_janczukowicz.gitlab.api.projectcicdjobtokenscope;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.PATCH;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.gitlab.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabBasicGroupDetails;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabBasicProjectDetails;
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
class GitLabProjectCiCdJobTokenScopeApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabProjectCiCdJobTokenScopeApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabProjectCiCdJobTokenScopeApi(GitLabCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitLabProjectCiCdJobTokenScopeApi> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            request.accept(new GitLabProjectCiCdJobTokenScopeApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void get_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/job_token_scope",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabProjectJobTokenScope.class, "project-job-token-scope.json")));

        final GitLabProjectJobTokenScope result = call(api -> api.get("group/sub/project"));

        assertThat(result).isEqualTo(ProjectCiCdJobTokenScopeCatalogFixtures.projectJobTokenScope());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/job_token_scope");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/job_token_scope");
    }

    @Test
    void get_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/api/v4/projects/group%2Fsub%2Fproject/job_token_scope", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectCiCdJobTokenScopeApi, Object> request = api -> api.get("group/sub/project");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/job_token_scope");
    }

    @Test
    void update_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(PATCH, "/api/v4/projects/group%2Fsub%2Fproject/job_token_scope", GitLabApiStubSupport.noContent());

        run(api -> api.update(
                "group/sub/project", ProjectCiCdJobTokenScopeCatalogFixtures.projectCiCdJobTokenScopeUpdatePayload()));

        HTTP.verifyRequested(PATCH, "/api/v4/projects/group%2Fsub%2Fproject/job_token_scope");
        HTTP.verifyBody(
                PATCH,
                "/api/v4/projects/group%2Fsub%2Fproject/job_token_scope",
                GitLabApiStubSupport.json(
                        ProjectCiCdJobTokenScopeCatalogFixtures.projectCiCdJobTokenScopeUpdatePayload()));
        HTTP.verifyHeader(
                PATCH, "/api/v4/projects/group%2Fsub%2Fproject/job_token_scope", "Content-Type", "application/json");
    }

    @Test
    void update_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PATCH, "/api/v4/projects/group%2Fsub%2Fproject/job_token_scope", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectCiCdJobTokenScopeApi> request = api -> api.update(
                "group/sub/project", ProjectCiCdJobTokenScopeCatalogFixtures.projectCiCdJobTokenScopeUpdatePayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/api/v4/projects/group%2Fsub%2Fproject/job_token_scope");
    }

    @Test
    void listAllowlist_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/job_token_scope/allowlist",
                GitLabApiStubSupport.okJson("["
                                + FileUtils.readString(GitLabBasicProjectDetails.class, "basic-project-details.json")
                                + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/api/v4/projects/group%2Fsub%2Fproject/job_token_scope/allowlist?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson("["
                        + FileUtils.readString(GitLabBasicProjectDetails.class, "basic-project-details.json") + "]"));

        final List<GitLabBasicProjectDetails> items =
                call(api -> api.listAllowlist("group/sub/project").all());

        assertThat(items)
                .containsExactly(
                        CommonCatalogFixtures.basicProjectDetails(), CommonCatalogFixtures.basicProjectDetails());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/job_token_scope/allowlist", 2);
    }

    @Test
    void createAllowlist_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/3000000000/job_token_scope/allowlist",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabProjectScopeLink.class, "project-scope-link.json")));

        final GitLabProjectScopeLink result = call(api -> api.createAllowlist(
                3_000_000_000L,
                ProjectCiCdJobTokenScopeCatalogFixtures.projectCiCdJobTokenScopeCreateAllowlistPayload()));

        assertThat(result).isEqualTo(ProjectCiCdJobTokenScopeCatalogFixtures.projectScopeLink());
        HTTP.verifyRequested(POST, "/api/v4/projects/3000000000/job_token_scope/allowlist");
        HTTP.verifyBody(
                POST,
                "/api/v4/projects/3000000000/job_token_scope/allowlist",
                GitLabApiStubSupport.json(
                        ProjectCiCdJobTokenScopeCatalogFixtures.projectCiCdJobTokenScopeCreateAllowlistPayload()));
        HTTP.verifyHeader(
                POST, "/api/v4/projects/3000000000/job_token_scope/allowlist", "Content-Type", "application/json");
    }

    @Test
    void createAllowlist_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/projects/3000000000/job_token_scope/allowlist", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectCiCdJobTokenScopeApi, Object> request = api -> api.createAllowlist(
                3_000_000_000L,
                ProjectCiCdJobTokenScopeCatalogFixtures.projectCiCdJobTokenScopeCreateAllowlistPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/3000000000/job_token_scope/allowlist");
    }

    @Test
    void listGroupsAllowlist_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/job_token_scope/groups_allowlist",
                GitLabApiStubSupport.okJson("["
                                + FileUtils.readString(GitLabBasicGroupDetails.class, "basic-group-details.json") + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/api/v4/projects/group%2Fsub%2Fproject/job_token_scope/groups_allowlist?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitLabBasicGroupDetails.class, "basic-group-details.json") + "]"));

        final List<GitLabBasicGroupDetails> items =
                call(api -> api.listGroupsAllowlist("group/sub/project").all());

        assertThat(items)
                .containsExactly(CommonCatalogFixtures.basicGroupDetails(), CommonCatalogFixtures.basicGroupDetails());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/job_token_scope/groups_allowlist", 2);
    }

    @Test
    void createGroupsAllowlist_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/3000000000/job_token_scope/groups_allowlist",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabGroupScopeLink.class, "group-scope-link.json")));

        final GitLabGroupScopeLink result = call(api -> api.createGroupsAllowlist(
                3_000_000_000L,
                ProjectCiCdJobTokenScopeCatalogFixtures.projectCiCdJobTokenScopeCreateGroupsAllowlistPayload()));

        assertThat(result).isEqualTo(ProjectCiCdJobTokenScopeCatalogFixtures.groupScopeLink());
        HTTP.verifyRequested(POST, "/api/v4/projects/3000000000/job_token_scope/groups_allowlist");
        HTTP.verifyBody(
                POST,
                "/api/v4/projects/3000000000/job_token_scope/groups_allowlist",
                GitLabApiStubSupport.json(
                        ProjectCiCdJobTokenScopeCatalogFixtures
                                .projectCiCdJobTokenScopeCreateGroupsAllowlistPayload()));
        HTTP.verifyHeader(
                POST,
                "/api/v4/projects/3000000000/job_token_scope/groups_allowlist",
                "Content-Type",
                "application/json");
    }

    @Test
    void createGroupsAllowlist_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST, "/api/v4/projects/3000000000/job_token_scope/groups_allowlist", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectCiCdJobTokenScopeApi, Object> request = api -> api.createGroupsAllowlist(
                3_000_000_000L,
                ProjectCiCdJobTokenScopeCatalogFixtures.projectCiCdJobTokenScopeCreateGroupsAllowlistPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/3000000000/job_token_scope/groups_allowlist");
    }

    @Test
    void deleteGroupsAllowlist_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/3000000000/job_token_scope/groups_allowlist/3000000000",
                GitLabApiStubSupport.noContent());

        run(api -> api.deleteGroupsAllowlist(3_000_000_000L, 3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/api/v4/projects/3000000000/job_token_scope/groups_allowlist/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/api/v4/projects/3000000000/job_token_scope/groups_allowlist/3000000000");
    }

    @Test
    void deleteGroupsAllowlist_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/3000000000/job_token_scope/groups_allowlist/3000000000",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectCiCdJobTokenScopeApi> request =
                api -> api.deleteGroupsAllowlist(3_000_000_000L, 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/api/v4/projects/3000000000/job_token_scope/groups_allowlist/3000000000");
    }

    @Test
    void deleteAllowlist_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/3000000000/job_token_scope/allowlist/3000000000",
                GitLabApiStubSupport.noContent());

        run(api -> api.deleteAllowlist(3_000_000_000L, 3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/api/v4/projects/3000000000/job_token_scope/allowlist/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/api/v4/projects/3000000000/job_token_scope/allowlist/3000000000");
    }

    @Test
    void deleteAllowlist_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/3000000000/job_token_scope/allowlist/3000000000",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectCiCdJobTokenScopeApi> request =
                api -> api.deleteAllowlist(3_000_000_000L, 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/api/v4/projects/3000000000/job_token_scope/allowlist/3000000000");
    }
}
