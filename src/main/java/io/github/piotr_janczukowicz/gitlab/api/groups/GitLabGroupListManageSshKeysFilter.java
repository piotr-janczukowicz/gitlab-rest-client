package io.github.piotr_janczukowicz.gitlab.api.groups;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.time.Instant;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGroupListManageSshKeysFilter(
        @Nullable Instant createdBefore,
        @Nullable Instant createdAfter,
        @Nullable Instant expiresBefore,
        @Nullable Instant expiresAfter) {
    public static GitLabGroupListManageSshKeysFilter empty() {
        return GitLabGroupListManageSshKeysFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .value("created_before", createdBefore)
                .value("created_after", createdAfter)
                .value("expires_before", expiresBefore)
                .value("expires_after", expiresAfter)
                .build();
    }
}
