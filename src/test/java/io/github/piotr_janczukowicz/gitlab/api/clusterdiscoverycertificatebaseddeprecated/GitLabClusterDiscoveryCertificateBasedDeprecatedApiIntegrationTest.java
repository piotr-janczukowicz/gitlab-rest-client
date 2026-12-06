package io.github.piotr_janczukowicz.gitlab.api.clusterdiscoverycertificatebaseddeprecated;

import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.gitlab.client.GitLabCaller;
import io.github.piotr_janczukowicz.gitlab.client.GitLabClient;
import io.github.piotr_janczukowicz.gitlab.client.exception.GitLabNotFoundException;
import io.github.piotr_janczukowicz.gitlab.test.GitLabApiStubSupport;
import io.github.piotr_janczukowicz.test.http.StubHttpServer;
import io.github.piotr_janczukowicz.testsupport.IntegrationTest;
import io.github.piotr_janczukowicz.testsupport.IoFunction;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.io.IOException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitLabClusterDiscoveryCertificateBasedDeprecatedApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabClusterDiscoveryCertificateBasedDeprecatedApi, R> request)
            throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabClusterDiscoveryCertificateBasedDeprecatedApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void get_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/discover-cert-based-clusters",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabDiscoveredClusters.class, "discovered-clusters.json")));

        final GitLabDiscoveredClusters result =
                call(api -> api.get(GitLabClusterDiscoveryCertificateBasedDeprecatedGetFilter.of(3_000_000_000L)));

        assertThat(result).isEqualTo(ClusterDiscoveryCertificateBasedDeprecatedCatalogFixtures.discoveredClusters());
        HTTP.verifyRequested(GET, "/api/v4/discover-cert-based-clusters");
        HTTP.verifyQueryParam(GET, "/api/v4/discover-cert-based-clusters", "group_id", "3000000000");
        HTTP.verifyAbsentBody(GET, "/api/v4/discover-cert-based-clusters");
    }

    @Test
    void get_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/api/v4/discover-cert-based-clusters", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabClusterDiscoveryCertificateBasedDeprecatedApi, Object> request =
                api -> api.get(GitLabClusterDiscoveryCertificateBasedDeprecatedGetFilter.of(3_000_000_000L));

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(GET, "/api/v4/discover-cert-based-clusters");
    }
}
