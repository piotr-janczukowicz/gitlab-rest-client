package io.github.piotr_janczukowicz.gitlab.api.groups;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.time.Instant;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGroupListSamlUsersFilter(
        @Nullable String username,
        @Nullable String search,
        @Nullable Boolean active,
        @Nullable Boolean blocked,
        @Nullable Instant createdAfter,
        @Nullable Instant createdBefore) {
    public static GitLabGroupListSamlUsersFilter empty() {
        return GitLabGroupListSamlUsersFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .text("username", username)
                .text("search", search)
                .value("active", active)
                .value("blocked", blocked)
                .value("created_after", createdAfter)
                .value("created_before", createdBefore)
                .build();
    }
}
