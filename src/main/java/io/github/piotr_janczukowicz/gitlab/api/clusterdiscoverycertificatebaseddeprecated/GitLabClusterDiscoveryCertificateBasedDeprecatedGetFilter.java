package io.github.piotr_janczukowicz.gitlab.api.clusterdiscoverycertificatebaseddeprecated;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabClusterDiscoveryCertificateBasedDeprecatedGetFilter(long groupId) {
    public static GitLabClusterDiscoveryCertificateBasedDeprecatedGetFilter of(final long groupId) {
        return GitLabClusterDiscoveryCertificateBasedDeprecatedGetFilterBuilder.builder()
                .groupId(groupId)
                .build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder().value("group_id", groupId).build();
    }
}
