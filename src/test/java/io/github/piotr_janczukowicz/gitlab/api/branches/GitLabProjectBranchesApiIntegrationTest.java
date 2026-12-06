package io.github.piotr_janczukowicz.gitlab.api.branches;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.HEAD;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static io.github.piotr_janczukowicz.http.HttpMethod.PUT;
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
class GitLabProjectBranchesApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabProjectBranchesApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabProjectBranchesApi(GitLabCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitLabProjectBranchesApi> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            request.accept(new GitLabProjectBranchesApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void list_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/repository/branches",
                GitLabApiStubSupport.okJson("[" + FileUtils.readString(GitLabBranch.class, "branch.json") + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/api/v4/projects/group%2Fsub%2Fproject/repository/branches?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson("[" + FileUtils.readString(GitLabBranch.class, "branch.json") + "]"));

        final List<GitLabBranch> items =
                call(api -> api.list("group/sub/project").all());

        assertThat(items).containsExactly(BranchesCatalogFixtures.branch(), BranchesCatalogFixtures.branch());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/repository/branches", 2);
    }

    @Test
    void create_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/repository/branches",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabBranch.class, "branch.json")));

        final GitLabBranch result =
                call(api -> api.create("group/sub/project", BranchesCatalogFixtures.projectBranchesCreatePayload()));

        assertThat(result).isEqualTo(BranchesCatalogFixtures.branch());
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/repository/branches");
        HTTP.verifyBody(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/repository/branches",
                GitLabApiStubSupport.json(BranchesCatalogFixtures.projectBranchesCreatePayload()));
        HTTP.verifyHeader(
                POST, "/api/v4/projects/group%2Fsub%2Fproject/repository/branches", "Content-Type", "application/json");
    }

    @Test
    void create_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/projects/group%2Fsub%2Fproject/repository/branches", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectBranchesApi, Object> request =
                api -> api.create("group/sub/project", BranchesCatalogFixtures.projectBranchesCreatePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/repository/branches");
    }

    @Test
    void get_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/repository/branches/branch",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabBranch.class, "branch.json")));

        final Optional<GitLabBranch> result = call(api -> api.get("group/sub/project", "branch"));

        assertThat(result).contains(BranchesCatalogFixtures.branch());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/repository/branches/branch");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/repository/branches/branch");
    }

    @Test
    void get_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/repository/branches/branch",
                GitLabApiStubSupport.notFound());

        final Optional<GitLabBranch> result = call(api -> api.get("group/sub/project", "branch"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/repository/branches/branch");
    }

    @Test
    void delete_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/repository/branches/branch",
                GitLabApiStubSupport.noContent());

        run(api -> api.delete("group/sub/project", "branch"));

        HTTP.verifyRequested(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/repository/branches/branch");
        HTTP.verifyAbsentBody(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/repository/branches/branch");
    }

    @Test
    void delete_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/repository/branches/branch",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectBranchesApi> request = api -> api.delete("group/sub/project", "branch");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/repository/branches/branch");
    }

    @Test
    void head_shouldReturnTrue_whenTheResourceExists() throws Exception {
        HTTP.stub(HEAD, "/api/v4/projects/group%2Fsub%2Fproject/repository/branches/branch", 200);

        final boolean exists = call(api -> api.head("group/sub/project", "branch"));

        assertThat(exists).isTrue();
    }

    @Test
    void protect_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/repository/branches/branch/protect",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabBranch.class, "branch.json")));

        final GitLabBranch result = call(api ->
                api.protect("group/sub/project", "branch", BranchesCatalogFixtures.projectBranchesProtectPayload()));

        assertThat(result).isEqualTo(BranchesCatalogFixtures.branch());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/repository/branches/branch/protect");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/repository/branches/branch/protect",
                GitLabApiStubSupport.json(BranchesCatalogFixtures.projectBranchesProtectPayload()));
        HTTP.verifyHeader(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/repository/branches/branch/protect",
                "Content-Type",
                "application/json");
    }

    @Test
    void protect_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/repository/branches/branch/protect",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectBranchesApi, Object> request = api ->
                api.protect("group/sub/project", "branch", BranchesCatalogFixtures.projectBranchesProtectPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/repository/branches/branch/protect");
    }

    @Test
    void protectWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/repository/branches/branch/protect",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabBranch.class, "branch.json")));

        final GitLabBranch result = call(api -> api.protect("group/sub/project", "branch"));

        assertThat(result).isEqualTo(BranchesCatalogFixtures.branch());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/repository/branches/branch/protect");
        HTTP.verifyAbsentBody(PUT, "/api/v4/projects/group%2Fsub%2Fproject/repository/branches/branch/protect");
    }

    @Test
    void protectWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/repository/branches/branch/protect",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectBranchesApi, Object> request = api -> api.protect("group/sub/project", "branch");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/repository/branches/branch/protect");
    }

    @Test
    void unprotect_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/repository/branches/branch/unprotect",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabBranch.class, "branch.json")));

        final GitLabBranch result = call(api -> api.unprotect("group/sub/project", "branch"));

        assertThat(result).isEqualTo(BranchesCatalogFixtures.branch());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/repository/branches/branch/unprotect");
        HTTP.verifyAbsentBody(PUT, "/api/v4/projects/group%2Fsub%2Fproject/repository/branches/branch/unprotect");
    }

    @Test
    void unprotect_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/repository/branches/branch/unprotect",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectBranchesApi, Object> request =
                api -> api.unprotect("group/sub/project", "branch");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/repository/branches/branch/unprotect");
    }

    @Test
    void deleteMergedBranches_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/repository/merged_branches",
                GitLabApiStubSupport.noContent());

        run(api -> api.deleteMergedBranches("group/sub/project"));

        HTTP.verifyRequested(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/repository/merged_branches");
        HTTP.verifyAbsentBody(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/repository/merged_branches");
    }

    @Test
    void deleteMergedBranches_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/repository/merged_branches",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectBranchesApi> request = api -> api.deleteMergedBranches("group/sub/project");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/repository/merged_branches");
    }
}
