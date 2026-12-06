package io.github.piotr_janczukowicz.gitlab.api.groupenterpriseusers;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.time.Instant;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGroupEnterpriseUsersListFilter(
        @Nullable String username,
        @Nullable String search,
        @Nullable Boolean active,
        @Nullable Boolean blocked,
        @Nullable Instant createdAfter,
        @Nullable Instant createdBefore,
        @Nullable String twoFactor) {
    public static GitLabGroupEnterpriseUsersListFilter empty() {
        return GitLabGroupEnterpriseUsersListFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .text("username", username)
                .text("search", search)
                .value("active", active)
                .value("blocked", blocked)
                .value("created_after", createdAfter)
                .value("created_before", createdBefore)
                .text("two_factor", twoFactor)
                .build();
    }
}
