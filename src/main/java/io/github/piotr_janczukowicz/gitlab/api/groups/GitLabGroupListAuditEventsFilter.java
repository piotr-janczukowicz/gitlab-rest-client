package io.github.piotr_janczukowicz.gitlab.api.groups;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.time.Instant;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGroupListAuditEventsFilter(
        @Nullable Instant createdAfter, @Nullable Instant createdBefore) {
    public static GitLabGroupListAuditEventsFilter empty() {
        return GitLabGroupListAuditEventsFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .value("created_after", createdAfter)
                .value("created_before", createdBefore)
                .build();
    }
}
