package io.github.piotr_janczukowicz.gitlab.api.instanceclusters;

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
class GitLabInstanceClustersApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabInstanceClustersApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabInstanceClustersApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void list_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/admin/clusters",
                GitLabApiStubSupport.okJson("[" + FileUtils.readString(GitLabCluster.class, "cluster.json") + "]"));

        final List<GitLabCluster> result = call(GitLabInstanceClustersApi::list);

        assertThat(result).containsExactly(CommonCatalogFixtures.cluster());
        HTTP.verifyRequested(GET, "/api/v4/admin/clusters");
        HTTP.verifyAbsentBody(GET, "/api/v4/admin/clusters");
    }

    @Test
    void get_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/admin/clusters/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabCluster.class, "cluster.json")));

        final Optional<GitLabCluster> result = call(api -> api.get(3_000_000_000L));

        assertThat(result).contains(CommonCatalogFixtures.cluster());
        HTTP.verifyRequested(GET, "/api/v4/admin/clusters/3000000000");
        HTTP.verifyAbsentBody(GET, "/api/v4/admin/clusters/3000000000");
    }

    @Test
    void get_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/api/v4/admin/clusters/3000000000", GitLabApiStubSupport.notFound());

        final Optional<GitLabCluster> result = call(api -> api.get(3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/api/v4/admin/clusters/3000000000");
    }

    @Test
    void update_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/admin/clusters/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabCluster.class, "cluster.json")));

        final GitLabCluster result = call(
                api -> api.update(3_000_000_000L, InstanceClustersCatalogFixtures.instanceClustersUpdatePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.cluster());
        HTTP.verifyRequested(PUT, "/api/v4/admin/clusters/3000000000");
        HTTP.verifyBody(
                PUT,
                "/api/v4/admin/clusters/3000000000",
                GitLabApiStubSupport.json(InstanceClustersCatalogFixtures.instanceClustersUpdatePayload()));
        HTTP.verifyHeader(PUT, "/api/v4/admin/clusters/3000000000", "Content-Type", "application/json");
    }

    @Test
    void update_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/admin/clusters/3000000000", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabInstanceClustersApi, Object> request =
                api -> api.update(3_000_000_000L, InstanceClustersCatalogFixtures.instanceClustersUpdatePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/admin/clusters/3000000000");
    }

    @Test
    void updateWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/admin/clusters/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabCluster.class, "cluster.json")));

        final GitLabCluster result = call(api -> api.update(3_000_000_000L));

        assertThat(result).isEqualTo(CommonCatalogFixtures.cluster());
        HTTP.verifyRequested(PUT, "/api/v4/admin/clusters/3000000000");
        HTTP.verifyAbsentBody(PUT, "/api/v4/admin/clusters/3000000000");
    }

    @Test
    void updateWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/admin/clusters/3000000000", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabInstanceClustersApi, Object> request = api -> api.update(3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/admin/clusters/3000000000");
    }

    @Test
    void delete_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                DELETE,
                "/api/v4/admin/clusters/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabCluster.class, "cluster.json")));

        final Optional<GitLabCluster> result = call(api -> api.delete(3_000_000_000L));

        assertThat(result).contains(CommonCatalogFixtures.cluster());
        HTTP.verifyRequested(DELETE, "/api/v4/admin/clusters/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/api/v4/admin/clusters/3000000000");
    }

    @Test
    void delete_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/api/v4/admin/clusters/3000000000", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabInstanceClustersApi, Object> request = api -> api.delete(3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/api/v4/admin/clusters/3000000000");
    }

    @Test
    void delete_shouldReturnEmpty_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/api/v4/admin/clusters/3000000000", GitLabApiStubSupport.noContent());

        final Optional<GitLabCluster> result = call(api -> api.delete(3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(DELETE, "/api/v4/admin/clusters/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/api/v4/admin/clusters/3000000000");
    }

    @Test
    void add_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/admin/clusters/add",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabCluster.class, "cluster.json")));

        final GitLabCluster result = call(api -> api.add(InstanceClustersCatalogFixtures.instanceClustersAddPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.cluster());
        HTTP.verifyRequested(POST, "/api/v4/admin/clusters/add");
        HTTP.verifyBody(
                POST,
                "/api/v4/admin/clusters/add",
                GitLabApiStubSupport.json(InstanceClustersCatalogFixtures.instanceClustersAddPayload()));
        HTTP.verifyHeader(POST, "/api/v4/admin/clusters/add", "Content-Type", "application/json");
    }

    @Test
    void add_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/admin/clusters/add", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabInstanceClustersApi, Object> request =
                api -> api.add(InstanceClustersCatalogFixtures.instanceClustersAddPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/admin/clusters/add");
    }
}
