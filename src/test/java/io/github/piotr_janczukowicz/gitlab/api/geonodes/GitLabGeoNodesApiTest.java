package io.github.piotr_janczukowicz.gitlab.api.geonodes;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.gitlab.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabGeoNodeStatus;
import io.github.piotr_janczukowicz.gitlab.client.GitLabTier;
import io.github.piotr_janczukowicz.gitlab.client.exception.GitLabNotFoundException;
import io.github.piotr_janczukowicz.gitlab.client.exception.GitLabTierException;
import io.github.piotr_janczukowicz.gitlab.pagination.GitLabKeysetRequest;
import io.github.piotr_janczukowicz.gitlab.pagination.GitLabPage;
import io.github.piotr_janczukowicz.gitlab.pagination.GitLabPageNumberRequest;
import io.github.piotr_janczukowicz.gitlab.pagination.GitLabPageRequest;
import io.github.piotr_janczukowicz.gitlab.test.GitLabApiTestClients;
import io.github.piotr_janczukowicz.http.HttpRequest;
import io.github.piotr_janczukowicz.http.transport.HttpTransport;
import io.github.piotr_janczukowicz.test.http.HttpTransportMocks;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.util.Optional;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabGeoNodesApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitLabGeoNodesApi api() {
        return new GitLabGeoNodesApi(GitLabApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitLabGeoNodesApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void list_shouldRefuse_whenTheTierIsTooLow() {
        final GitLabGeoNodesApi lowTier =
                new GitLabGeoNodesApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(lowTier::list);

        assertThat(thrown).isInstanceOf(GitLabTierException.class);
    }

    @Test
    void list_shouldSendNoRequest_whenTheTierIsTooLow() throws Exception {
        final GitLabGeoNodesApi lowTier =
                new GitLabGeoNodesApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(lowTier::list);

        GitLabApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void list_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitLabGeoNode.class, "geo-node.json") + "]"));

        final GitLabPage<GitLabGeoNode> page = api().list();
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(GeoNodesCatalogFixtures.geoNode());
            softly.assertThat(GitLabApiTestClients.line(request)).isEqualTo("GET /api/v4/geo_nodes");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void list_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitLabGeoNode.class, "geo-node.json") + "]"));

        final GitLabPage<GitLabGeoNode> page = api().list(GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(GeoNodesCatalogFixtures.geoNode());
            softly.assertThat(GitLabApiTestClients.line(request)).isEqualTo("GET /api/v4/geo_nodes");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void list_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitLabGeoNodesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.list(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void list_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitLabGeoNodesApi api = api();
        final GitLabPageRequest request = GitLabKeysetRequest.of("id", "asc");

        final Throwable thrown = catchThrowable(() -> api.list(request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a KEYSET page request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void create_shouldRefuse_whenTheTierIsTooLow() {
        final GitLabGeoNodesApi lowTier =
                new GitLabGeoNodesApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.create(GeoNodesCatalogFixtures.geoNodesCreatePayload()));

        assertThat(thrown).isInstanceOf(GitLabTierException.class);
    }

    @Test
    void create_shouldSendNoRequest_whenTheTierIsTooLow() throws Exception {
        final GitLabGeoNodesApi lowTier =
                new GitLabGeoNodesApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.create(GeoNodesCatalogFixtures.geoNodesCreatePayload()));

        GitLabApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void create_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitLabGeoNode.class, "geo-node.json")));

        final GitLabGeoNode result = api().create(GeoNodesCatalogFixtures.geoNodesCreatePayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(GeoNodesCatalogFixtures.geoNode());
            softly.assertThat(GitLabApiTestClients.line(request)).isEqualTo("POST /api/v4/geo_nodes");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"primary\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void create_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().create(GeoNodesCatalogFixtures.geoNodesCreatePayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void create_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabGeoNodesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.create(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listStatus_shouldRefuse_whenTheTierIsTooLow() {
        final GitLabGeoNodesApi lowTier =
                new GitLabGeoNodesApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(lowTier::listStatus);

        assertThat(thrown).isInstanceOf(GitLabTierException.class);
    }

    @Test
    void listStatus_shouldSendNoRequest_whenTheTierIsTooLow() throws Exception {
        final GitLabGeoNodesApi lowTier =
                new GitLabGeoNodesApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(lowTier::listStatus);

        GitLabApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void listStatus_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, "[" + FileUtils.readString(GitLabGeoNodeStatus.class, "geo-node-status.json") + "]"));

        final GitLabPage<GitLabGeoNodeStatus> page = api().listStatus();
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.geoNodeStatus());
            softly.assertThat(GitLabApiTestClients.line(request)).isEqualTo("GET /api/v4/geo_nodes/status");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listStatus_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, "[" + FileUtils.readString(GitLabGeoNodeStatus.class, "geo-node-status.json") + "]"));

        final GitLabPage<GitLabGeoNodeStatus> page = api().listStatus(GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.geoNodeStatus());
            softly.assertThat(GitLabApiTestClients.line(request)).isEqualTo("GET /api/v4/geo_nodes/status");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listStatus_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitLabGeoNodesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listStatus(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listStatus_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitLabGeoNodesApi api = api();
        final GitLabPageRequest request = GitLabKeysetRequest.of("id", "asc");

        final Throwable thrown = catchThrowable(() -> api.listStatus(request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a KEYSET page request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void get_shouldRefuse_whenTheTierIsTooLow() {
        final GitLabGeoNodesApi lowTier =
                new GitLabGeoNodesApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.get(3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitLabTierException.class);
    }

    @Test
    void get_shouldSendNoRequest_whenTheTierIsTooLow() throws Exception {
        final GitLabGeoNodesApi lowTier =
                new GitLabGeoNodesApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.get(3_000_000_000L));

        GitLabApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void get_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitLabGeoNode.class, "geo-node.json")));

        final Optional<GitLabGeoNode> result = api().get(3_000_000_000L);
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(GeoNodesCatalogFixtures.geoNode());
            softly.assertThat(GitLabApiTestClients.line(request)).isEqualTo("GET /api/v4/geo_nodes/3000000000");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void get_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitLabGeoNode> result = api().get(3_000_000_000L);

        assertThat(result).isEmpty();
    }

    @Test
    void update_shouldRefuse_whenTheTierIsTooLow() {
        final GitLabGeoNodesApi lowTier =
                new GitLabGeoNodesApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown =
                catchThrowable(() -> lowTier.update(3_000_000_000L, GeoNodesCatalogFixtures.geoNodesUpdatePayload()));

        assertThat(thrown).isInstanceOf(GitLabTierException.class);
    }

    @Test
    void update_shouldSendNoRequest_whenTheTierIsTooLow() throws Exception {
        final GitLabGeoNodesApi lowTier =
                new GitLabGeoNodesApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown =
                catchThrowable(() -> lowTier.update(3_000_000_000L, GeoNodesCatalogFixtures.geoNodesUpdatePayload()));

        GitLabApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void update_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitLabGeoNode.class, "geo-node.json")));

        final GitLabGeoNode result = api().update(3_000_000_000L, GeoNodesCatalogFixtures.geoNodesUpdatePayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(GeoNodesCatalogFixtures.geoNode());
            softly.assertThat(GitLabApiTestClients.line(request)).isEqualTo("PUT /api/v4/geo_nodes/3000000000");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"enabled\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void update_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().update(3_000_000_000L, GeoNodesCatalogFixtures.geoNodesUpdatePayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void update_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabGeoNodesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.update(3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateWithoutBody_shouldRefuse_whenTheTierIsTooLow() {
        final GitLabGeoNodesApi lowTier =
                new GitLabGeoNodesApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.update(3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitLabTierException.class);
    }

    @Test
    void updateWithoutBody_shouldSendNoRequest_whenTheTierIsTooLow() throws Exception {
        final GitLabGeoNodesApi lowTier =
                new GitLabGeoNodesApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.update(3_000_000_000L));

        GitLabApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void updateWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitLabGeoNode.class, "geo-node.json")));

        final GitLabGeoNode result = api().update(3_000_000_000L);
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(GeoNodesCatalogFixtures.geoNode());
            softly.assertThat(GitLabApiTestClients.line(request)).isEqualTo("PUT /api/v4/geo_nodes/3000000000");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void updateWithoutBody_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().update(3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void delete_shouldRefuse_whenTheTierIsTooLow() {
        final GitLabGeoNodesApi lowTier =
                new GitLabGeoNodesApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.delete(3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitLabTierException.class);
    }

    @Test
    void delete_shouldSendNoRequest_whenTheTierIsTooLow() throws Exception {
        final GitLabGeoNodesApi lowTier =
                new GitLabGeoNodesApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.delete(3_000_000_000L));

        GitLabApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void delete_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().delete(3_000_000_000L);

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request)).isEqualTo("DELETE /api/v4/geo_nodes/3000000000");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void delete_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().delete(3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void getStatus_shouldRefuse_whenTheTierIsTooLow() {
        final GitLabGeoNodesApi lowTier =
                new GitLabGeoNodesApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.getStatus(3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitLabTierException.class);
    }

    @Test
    void getStatus_shouldSendNoRequest_whenTheTierIsTooLow() throws Exception {
        final GitLabGeoNodesApi lowTier =
                new GitLabGeoNodesApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.getStatus(3_000_000_000L));

        GitLabApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getStatus_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitLabGeoNodeStatus.class, "geo-node-status.json")));

        final Optional<GitLabGeoNodeStatus> result = api().getStatus(3_000_000_000L);
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(CommonCatalogFixtures.geoNodeStatus());
            softly.assertThat(GitLabApiTestClients.line(request)).isEqualTo("GET /api/v4/geo_nodes/3000000000/status");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getStatus_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitLabGeoNodeStatus> result = api().getStatus(3_000_000_000L);

        assertThat(result).isEmpty();
    }

    @Test
    void getStatus_shouldSendTheFilter_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitLabGeoNodeStatus.class, "geo-node-status.json")));

        api().getStatus(3_000_000_000L, GeoNodesCatalogFixtures.geoNodesGetStatusFilter());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertThat(request.uri()).hasParameter("refresh", "true");
    }

    @Test
    void getStatus_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitLabGeoNodesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getStatus(3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void repair_shouldRefuse_whenTheTierIsTooLow() {
        final GitLabGeoNodesApi lowTier =
                new GitLabGeoNodesApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.repair(3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitLabTierException.class);
    }

    @Test
    void repair_shouldSendNoRequest_whenTheTierIsTooLow() throws Exception {
        final GitLabGeoNodesApi lowTier =
                new GitLabGeoNodesApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.repair(3_000_000_000L));

        GitLabApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void repair_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitLabGeoNodeStatus.class, "geo-node-status.json")));

        final GitLabGeoNodeStatus result = api().repair(3_000_000_000L);
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.geoNodeStatus());
            softly.assertThat(GitLabApiTestClients.line(request)).isEqualTo("POST /api/v4/geo_nodes/3000000000/repair");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void repair_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().repair(3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }
}
