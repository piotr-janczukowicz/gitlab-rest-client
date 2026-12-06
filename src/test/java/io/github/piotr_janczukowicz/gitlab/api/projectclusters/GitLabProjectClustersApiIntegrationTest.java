package io.github.piotr_janczukowicz.gitlab.api.projectclusters;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static io.github.piotr_janczukowicz.http.HttpMethod.PUT;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.gitlab.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabCluster;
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
class GitLabProjectClustersApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabProjectClustersApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabProjectClustersApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void list_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/clusters",
                GitLabApiStubSupport.okJson("[" + FileUtils.readString(GitLabCluster.class, "cluster.json") + "]")
                        .header(
                                "Link",
                                "<" + base + "/api/v4/projects/group%2Fsub%2Fproject/clusters?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson("[" + FileUtils.readString(GitLabCluster.class, "cluster.json") + "]"));

        final List<GitLabCluster> items =
                call(api -> api.list("group/sub/project").all());

        assertThat(items).containsExactly(CommonCatalogFixtures.cluster(), CommonCatalogFixtures.cluster());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/clusters", 2);
    }

    @Test
    void get_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/clusters/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabClusterProject.class, "cluster-project.json")));

        final Optional<GitLabClusterProject> result = call(api -> api.get("group/sub/project", 3_000_000_000L));

        assertThat(result).contains(ProjectClustersCatalogFixtures.clusterProject());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/clusters/3000000000");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/clusters/3000000000");
    }

    @Test
    void get_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/api/v4/projects/group%2Fsub%2Fproject/clusters/3000000000", GitLabApiStubSupport.notFound());

        final Optional<GitLabClusterProject> result = call(api -> api.get("group/sub/project", 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/clusters/3000000000");
    }

    @Test
    void update_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/clusters/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabClusterProject.class, "cluster-project.json")));

        final GitLabClusterProject result = call(api -> api.update(
                "group/sub/project", 3_000_000_000L, ProjectClustersCatalogFixtures.projectClustersUpdatePayload()));

        assertThat(result).isEqualTo(ProjectClustersCatalogFixtures.clusterProject());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/clusters/3000000000");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/clusters/3000000000",
                GitLabApiStubSupport.json(ProjectClustersCatalogFixtures.projectClustersUpdatePayload()));
        HTTP.verifyHeader(
                PUT, "/api/v4/projects/group%2Fsub%2Fproject/clusters/3000000000", "Content-Type", "application/json");
    }

    @Test
    void update_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/projects/group%2Fsub%2Fproject/clusters/3000000000", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectClustersApi, Object> request = api -> api.update(
                "group/sub/project", 3_000_000_000L, ProjectClustersCatalogFixtures.projectClustersUpdatePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/clusters/3000000000");
    }

    @Test
    void updateWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/clusters/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabClusterProject.class, "cluster-project.json")));

        final GitLabClusterProject result = call(api -> api.update("group/sub/project", 3_000_000_000L));

        assertThat(result).isEqualTo(ProjectClustersCatalogFixtures.clusterProject());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/clusters/3000000000");
        HTTP.verifyAbsentBody(PUT, "/api/v4/projects/group%2Fsub%2Fproject/clusters/3000000000");
    }

    @Test
    void updateWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/projects/group%2Fsub%2Fproject/clusters/3000000000", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectClustersApi, Object> request =
                api -> api.update("group/sub/project", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/clusters/3000000000");
    }

    @Test
    void delete_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/clusters/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabClusterProject.class, "cluster-project.json")));

        final Optional<GitLabClusterProject> result = call(api -> api.delete("group/sub/project", 3_000_000_000L));

        assertThat(result).contains(ProjectClustersCatalogFixtures.clusterProject());
        HTTP.verifyRequested(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/clusters/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/clusters/3000000000");
    }

    @Test
    void delete_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE, "/api/v4/projects/group%2Fsub%2Fproject/clusters/3000000000", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectClustersApi, Object> request =
                api -> api.delete("group/sub/project", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/clusters/3000000000");
    }

    @Test
    void delete_shouldReturnEmpty_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE, "/api/v4/projects/group%2Fsub%2Fproject/clusters/3000000000", GitLabApiStubSupport.noContent());

        final Optional<GitLabClusterProject> result = call(api -> api.delete("group/sub/project", 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/clusters/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/clusters/3000000000");
    }

    @Test
    void user_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/clusters/user",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabClusterProject.class, "cluster-project.json")));

        final GitLabClusterProject result = call(
                api -> api.user("group/sub/project", ProjectClustersCatalogFixtures.projectClusterUserCreatePayload()));

        assertThat(result).isEqualTo(ProjectClustersCatalogFixtures.clusterProject());
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/clusters/user");
        HTTP.verifyBody(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/clusters/user",
                GitLabApiStubSupport.json(ProjectClustersCatalogFixtures.projectClusterUserCreatePayload()));
        HTTP.verifyHeader(
                POST, "/api/v4/projects/group%2Fsub%2Fproject/clusters/user", "Content-Type", "application/json");
    }

    @Test
    void user_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/projects/group%2Fsub%2Fproject/clusters/user", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectClustersApi, Object> request =
                api -> api.user("group/sub/project", ProjectClustersCatalogFixtures.projectClusterUserCreatePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/clusters/user");
    }
}
