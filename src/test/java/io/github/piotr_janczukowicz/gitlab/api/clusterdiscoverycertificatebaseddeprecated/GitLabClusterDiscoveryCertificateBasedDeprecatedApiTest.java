package io.github.piotr_janczukowicz.gitlab.api.clusterdiscoverycertificatebaseddeprecated;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.gitlab.client.exception.GitLabNotFoundException;
import io.github.piotr_janczukowicz.gitlab.test.GitLabApiTestClients;
import io.github.piotr_janczukowicz.http.HttpRequest;
import io.github.piotr_janczukowicz.http.transport.HttpTransport;
import io.github.piotr_janczukowicz.test.http.HttpTransportMocks;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.util.FileUtils;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabClusterDiscoveryCertificateBasedDeprecatedApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitLabClusterDiscoveryCertificateBasedDeprecatedApi api() {
        return new GitLabClusterDiscoveryCertificateBasedDeprecatedApi(GitLabApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitLabClusterDiscoveryCertificateBasedDeprecatedApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void get_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitLabDiscoveredClusters.class, "discovered-clusters.json")));

        final GitLabDiscoveredClusters result =
                api().get(GitLabClusterDiscoveryCertificateBasedDeprecatedGetFilter.of(3_000_000_000L));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result)
                    .isEqualTo(ClusterDiscoveryCertificateBasedDeprecatedCatalogFixtures.discoveredClusters());
            softly.assertThat(GitLabApiTestClients.line(request)).isEqualTo("GET /api/v4/discover-cert-based-clusters");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
            softly.assertThat(request.uri()).hasParameter("group_id", "3000000000");
        });
    }

    @Test
    void get_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().get(GitLabClusterDiscoveryCertificateBasedDeprecatedGetFilter.of(3_000_000_000L)));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void get_shouldSendTheFilter_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitLabDiscoveredClusters.class, "discovered-clusters.json")));

        api().get(
                        ClusterDiscoveryCertificateBasedDeprecatedCatalogFixtures
                                .clusterDiscoveryCertificateBasedDeprecatedGetFilter());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertThat(request.uri()).hasParameter("group_id", "3000000000");
    }

    @Test
    void get_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitLabClusterDiscoveryCertificateBasedDeprecatedApi api = api();

        final Throwable thrown = catchThrowable(() -> api.get(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitLabApiTestClients.verifyNoRequest(transport);
    }
}
