package io.github.piotr_janczukowicz.gitlab.api.clusterdiscoverycertificatebaseddeprecated;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.client.GitLabCaller;
import io.github.piotr_janczukowicz.gitlab.client.GitLabResourceApi;
import io.github.piotr_janczukowicz.gitlab.client.exception.GitLabApiException;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;

public final class GitLabClusterDiscoveryCertificateBasedDeprecatedApi extends GitLabResourceApi {
    private static final PathTemplate GET = PathTemplate.of("/discover-cert-based-clusters");

    public GitLabClusterDiscoveryCertificateBasedDeprecatedApi(final GitLabCaller caller) {
        super(caller);
    }

    /**
     * Get ({@code GET /discover-cert-based-clusters}).
     *
     * @param filter the query parameters
     * @return the resource
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabDiscoveredClusters get(final GitLabClusterDiscoveryCertificateBasedDeprecatedGetFilter filter)
            throws IOException {
        requireNonNull(filter, "filter");
        return caller.fetch(get(GET).withQuery(filter.toQueryParameters()), GitLabDiscoveredClusters.class);
    }
}
