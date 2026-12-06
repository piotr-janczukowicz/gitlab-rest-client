package io.github.piotr_janczukowicz.gitlab.api.geonodes;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static io.github.piotr_janczukowicz.http.HttpMethod.PUT;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.gitlab.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabGeoNodeStatus;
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
class GitLabGeoNodesApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabGeoNodesApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabGeoNodesApi(GitLabCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitLabGeoNodesApi> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            request.accept(new GitLabGeoNodesApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void list_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/geo_nodes",
                GitLabApiStubSupport.okJson("[" + FileUtils.readString(GitLabGeoNode.class, "geo-node.json") + "]")
                        .header("Link", "<" + base + "/api/v4/geo_nodes?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson("[" + FileUtils.readString(GitLabGeoNode.class, "geo-node.json") + "]"));

        final List<GitLabGeoNode> items = call(api -> api.list().all());

        assertThat(items).containsExactly(GeoNodesCatalogFixtures.geoNode(), GeoNodesCatalogFixtures.geoNode());
        HTTP.verifyRequested(GET, "/api/v4/geo_nodes", 2);
    }

    @Test
    void create_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/geo_nodes",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabGeoNode.class, "geo-node.json")));

        final GitLabGeoNode result = call(api -> api.create(GeoNodesCatalogFixtures.geoNodesCreatePayload()));

        assertThat(result).isEqualTo(GeoNodesCatalogFixtures.geoNode());
        HTTP.verifyRequested(POST, "/api/v4/geo_nodes");
        HTTP.verifyBody(
                POST, "/api/v4/geo_nodes", GitLabApiStubSupport.json(GeoNodesCatalogFixtures.geoNodesCreatePayload()));
        HTTP.verifyHeader(POST, "/api/v4/geo_nodes", "Content-Type", "application/json");
    }

    @Test
    void create_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/geo_nodes", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabGeoNodesApi, Object> request =
                api -> api.create(GeoNodesCatalogFixtures.geoNodesCreatePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/geo_nodes");
    }

    @Test
    void listStatus_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/geo_nodes/status",
                GitLabApiStubSupport.okJson(
                                "[" + FileUtils.readString(GitLabGeoNodeStatus.class, "geo-node-status.json") + "]")
                        .header("Link", "<" + base + "/api/v4/geo_nodes/status?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitLabGeoNodeStatus.class, "geo-node-status.json") + "]"));

        final List<GitLabGeoNodeStatus> items = call(api -> api.listStatus().all());

        assertThat(items).containsExactly(CommonCatalogFixtures.geoNodeStatus(), CommonCatalogFixtures.geoNodeStatus());
        HTTP.verifyRequested(GET, "/api/v4/geo_nodes/status", 2);
    }

    @Test
    void get_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/geo_nodes/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabGeoNode.class, "geo-node.json")));

        final Optional<GitLabGeoNode> result = call(api -> api.get(3_000_000_000L));

        assertThat(result).contains(GeoNodesCatalogFixtures.geoNode());
        HTTP.verifyRequested(GET, "/api/v4/geo_nodes/3000000000");
        HTTP.verifyAbsentBody(GET, "/api/v4/geo_nodes/3000000000");
    }

    @Test
    void get_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/api/v4/geo_nodes/3000000000", GitLabApiStubSupport.notFound());

        final Optional<GitLabGeoNode> result = call(api -> api.get(3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/api/v4/geo_nodes/3000000000");
    }

    @Test
    void update_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/geo_nodes/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabGeoNode.class, "geo-node.json")));

        final GitLabGeoNode result =
                call(api -> api.update(3_000_000_000L, GeoNodesCatalogFixtures.geoNodesUpdatePayload()));

        assertThat(result).isEqualTo(GeoNodesCatalogFixtures.geoNode());
        HTTP.verifyRequested(PUT, "/api/v4/geo_nodes/3000000000");
        HTTP.verifyBody(
                PUT,
                "/api/v4/geo_nodes/3000000000",
                GitLabApiStubSupport.json(GeoNodesCatalogFixtures.geoNodesUpdatePayload()));
        HTTP.verifyHeader(PUT, "/api/v4/geo_nodes/3000000000", "Content-Type", "application/json");
    }

    @Test
    void update_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/geo_nodes/3000000000", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabGeoNodesApi, Object> request =
                api -> api.update(3_000_000_000L, GeoNodesCatalogFixtures.geoNodesUpdatePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/geo_nodes/3000000000");
    }

    @Test
    void updateWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/geo_nodes/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabGeoNode.class, "geo-node.json")));

        final GitLabGeoNode result = call(api -> api.update(3_000_000_000L));

        assertThat(result).isEqualTo(GeoNodesCatalogFixtures.geoNode());
        HTTP.verifyRequested(PUT, "/api/v4/geo_nodes/3000000000");
        HTTP.verifyAbsentBody(PUT, "/api/v4/geo_nodes/3000000000");
    }

    @Test
    void updateWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/geo_nodes/3000000000", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabGeoNodesApi, Object> request = api -> api.update(3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/geo_nodes/3000000000");
    }

    @Test
    void delete_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/api/v4/geo_nodes/3000000000", GitLabApiStubSupport.noContent());

        run(api -> api.delete(3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/api/v4/geo_nodes/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/api/v4/geo_nodes/3000000000");
    }

    @Test
    void delete_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/api/v4/geo_nodes/3000000000", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabGeoNodesApi> request = api -> api.delete(3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/api/v4/geo_nodes/3000000000");
    }

    @Test
    void getStatus_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/geo_nodes/3000000000/status",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabGeoNodeStatus.class, "geo-node-status.json")));

        final Optional<GitLabGeoNodeStatus> result = call(api -> api.getStatus(3_000_000_000L));

        assertThat(result).contains(CommonCatalogFixtures.geoNodeStatus());
        HTTP.verifyRequested(GET, "/api/v4/geo_nodes/3000000000/status");
        HTTP.verifyNoQueryParam(GET, "/api/v4/geo_nodes/3000000000/status", "refresh");
        HTTP.verifyAbsentBody(GET, "/api/v4/geo_nodes/3000000000/status");
    }

    @Test
    void getStatus_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/api/v4/geo_nodes/3000000000/status", GitLabApiStubSupport.notFound());

        final Optional<GitLabGeoNodeStatus> result = call(api -> api.getStatus(3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/api/v4/geo_nodes/3000000000/status");
    }

    @Test
    void repair_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/geo_nodes/3000000000/repair",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabGeoNodeStatus.class, "geo-node-status.json")));

        final GitLabGeoNodeStatus result = call(api -> api.repair(3_000_000_000L));

        assertThat(result).isEqualTo(CommonCatalogFixtures.geoNodeStatus());
        HTTP.verifyRequested(POST, "/api/v4/geo_nodes/3000000000/repair");
        HTTP.verifyAbsentBody(POST, "/api/v4/geo_nodes/3000000000/repair");
    }

    @Test
    void repair_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/geo_nodes/3000000000/repair", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabGeoNodesApi, Object> request = api -> api.repair(3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/geo_nodes/3000000000/repair");
    }
}
