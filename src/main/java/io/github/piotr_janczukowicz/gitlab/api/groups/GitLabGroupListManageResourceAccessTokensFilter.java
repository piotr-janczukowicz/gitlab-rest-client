package io.github.piotr_janczukowicz.gitlab.api.groups;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.time.Instant;
import java.time.LocalDate;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGroupListManageResourceAccessTokensFilter(
        @Nullable Boolean revoked,
        @Nullable GitLabGroupListManageResourceAccessTokensState state,
        @Nullable Instant createdBefore,
        @Nullable Instant createdAfter,
        @Nullable Instant lastUsedBefore,
        @Nullable Instant lastUsedAfter,
        @Nullable LocalDate expiresBefore,
        @Nullable LocalDate expiresAfter,
        @Nullable String search,
        @Nullable String sort) {
    public static GitLabGroupListManageResourceAccessTokensFilter empty() {
        return GitLabGroupListManageResourceAccessTokensFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .value("revoked", revoked)
                .value("state", state, GitLabGroupListManageResourceAccessTokensState::value)
                .value("created_before", createdBefore)
                .value("created_after", createdAfter)
                .value("last_used_before", lastUsedBefore)
                .value("last_used_after", lastUsedAfter)
                .value("expires_before", expiresBefore)
                .value("expires_after", expiresAfter)
                .text("search", search)
                .text("sort", sort)
                .build();
    }
}
