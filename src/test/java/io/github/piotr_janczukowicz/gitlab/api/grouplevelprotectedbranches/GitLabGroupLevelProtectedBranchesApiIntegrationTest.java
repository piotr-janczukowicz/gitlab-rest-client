package io.github.piotr_janczukowicz.gitlab.api.grouplevelprotectedbranches;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.PATCH;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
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
class GitLabGroupLevelProtectedBranchesApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabGroupLevelProtectedBranchesApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabGroupLevelProtectedBranchesApi(GitLabCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitLabGroupLevelProtectedBranchesApi> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            request.accept(new GitLabGroupLevelProtectedBranchesApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void list_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/groups/group%2Fsub%2Fproject/protected_branches",
                GitLabApiStubSupport.okJson("["
                                + FileUtils.readString(GitLabGroupProtectedBranch.class, "group-protected-branch.json")
                                + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/api/v4/groups/group%2Fsub%2Fproject/protected_branches?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson("["
                        + FileUtils.readString(GitLabGroupProtectedBranch.class, "group-protected-branch.json") + "]"));

        final List<GitLabGroupProtectedBranch> items =
                call(api -> api.list("group/sub/project").all());

        assertThat(items)
                .containsExactly(
                        GroupLevelProtectedBranchesCatalogFixtures.groupProtectedBranch(),
                        GroupLevelProtectedBranchesCatalogFixtures.groupProtectedBranch());
        HTTP.verifyRequested(GET, "/api/v4/groups/group%2Fsub%2Fproject/protected_branches", 2);
    }

    @Test
    void create_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/groups/group%2Fsub%2Fproject/protected_branches",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabGroupProtectedBranch.class, "group-protected-branch.json")));

        final GitLabGroupProtectedBranch result = call(api -> api.create(
                "group/sub/project",
                GroupLevelProtectedBranchesCatalogFixtures.groupLevelProtectedBranchesCreatePayload()));

        assertThat(result).isEqualTo(GroupLevelProtectedBranchesCatalogFixtures.groupProtectedBranch());
        HTTP.verifyRequested(POST, "/api/v4/groups/group%2Fsub%2Fproject/protected_branches");
        HTTP.verifyBody(
                POST,
                "/api/v4/groups/group%2Fsub%2Fproject/protected_branches",
                GitLabApiStubSupport.json(
                        GroupLevelProtectedBranchesCatalogFixtures.groupLevelProtectedBranchesCreatePayload()));
        HTTP.verifyHeader(
                POST, "/api/v4/groups/group%2Fsub%2Fproject/protected_branches", "Content-Type", "application/json");
    }

    @Test
    void create_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/groups/group%2Fsub%2Fproject/protected_branches", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabGroupLevelProtectedBranchesApi, Object> request = api -> api.create(
                "group/sub/project",
                GroupLevelProtectedBranchesCatalogFixtures.groupLevelProtectedBranchesCreatePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/groups/group%2Fsub%2Fproject/protected_branches");
    }

    @Test
    void get_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/groups/group%2Fsub%2Fproject/protected_branches/name",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabGroupProtectedBranch.class, "group-protected-branch.json")));

        final Optional<GitLabGroupProtectedBranch> result = call(api -> api.get("group/sub/project", "name"));

        assertThat(result).contains(GroupLevelProtectedBranchesCatalogFixtures.groupProtectedBranch());
        HTTP.verifyRequested(GET, "/api/v4/groups/group%2Fsub%2Fproject/protected_branches/name");
        HTTP.verifyAbsentBody(GET, "/api/v4/groups/group%2Fsub%2Fproject/protected_branches/name");
    }

    @Test
    void get_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/api/v4/groups/group%2Fsub%2Fproject/protected_branches/name", GitLabApiStubSupport.notFound());

        final Optional<GitLabGroupProtectedBranch> result = call(api -> api.get("group/sub/project", "name"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/api/v4/groups/group%2Fsub%2Fproject/protected_branches/name");
    }

    @Test
    void update_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/api/v4/groups/group%2Fsub%2Fproject/protected_branches/name",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabGroupProtectedBranch.class, "group-protected-branch.json")));

        final GitLabGroupProtectedBranch result = call(api -> api.update(
                "group/sub/project",
                "name",
                GroupLevelProtectedBranchesCatalogFixtures.groupLevelProtectedBranchesUpdatePayload()));

        assertThat(result).isEqualTo(GroupLevelProtectedBranchesCatalogFixtures.groupProtectedBranch());
        HTTP.verifyRequested(PATCH, "/api/v4/groups/group%2Fsub%2Fproject/protected_branches/name");
        HTTP.verifyBody(
                PATCH,
                "/api/v4/groups/group%2Fsub%2Fproject/protected_branches/name",
                GitLabApiStubSupport.json(
                        GroupLevelProtectedBranchesCatalogFixtures.groupLevelProtectedBranchesUpdatePayload()));
        HTTP.verifyHeader(
                PATCH,
                "/api/v4/groups/group%2Fsub%2Fproject/protected_branches/name",
                "Content-Type",
                "application/json");
    }

    @Test
    void update_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PATCH, "/api/v4/groups/group%2Fsub%2Fproject/protected_branches/name", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabGroupLevelProtectedBranchesApi, Object> request = api -> api.update(
                "group/sub/project",
                "name",
                GroupLevelProtectedBranchesCatalogFixtures.groupLevelProtectedBranchesUpdatePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/api/v4/groups/group%2Fsub%2Fproject/protected_branches/name");
    }

    @Test
    void updateWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/api/v4/groups/group%2Fsub%2Fproject/protected_branches/name",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabGroupProtectedBranch.class, "group-protected-branch.json")));

        final GitLabGroupProtectedBranch result = call(api -> api.update("group/sub/project", "name"));

        assertThat(result).isEqualTo(GroupLevelProtectedBranchesCatalogFixtures.groupProtectedBranch());
        HTTP.verifyRequested(PATCH, "/api/v4/groups/group%2Fsub%2Fproject/protected_branches/name");
        HTTP.verifyAbsentBody(PATCH, "/api/v4/groups/group%2Fsub%2Fproject/protected_branches/name");
    }

    @Test
    void updateWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PATCH, "/api/v4/groups/group%2Fsub%2Fproject/protected_branches/name", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabGroupLevelProtectedBranchesApi, Object> request =
                api -> api.update("group/sub/project", "name");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/api/v4/groups/group%2Fsub%2Fproject/protected_branches/name");
    }

    @Test
    void delete_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/api/v4/groups/group%2Fsub%2Fproject/protected_branches/name",
                GitLabApiStubSupport.noContent());

        run(api -> api.delete("group/sub/project", "name"));

        HTTP.verifyRequested(DELETE, "/api/v4/groups/group%2Fsub%2Fproject/protected_branches/name");
        HTTP.verifyAbsentBody(DELETE, "/api/v4/groups/group%2Fsub%2Fproject/protected_branches/name");
    }

    @Test
    void delete_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/api/v4/groups/group%2Fsub%2Fproject/protected_branches/name",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabGroupLevelProtectedBranchesApi> request = api -> api.delete("group/sub/project", "name");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/api/v4/groups/group%2Fsub%2Fproject/protected_branches/name");
    }
}
