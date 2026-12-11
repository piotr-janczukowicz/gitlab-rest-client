package io.github.piotr_janczukowicz.gitlab.api.auditevents;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.time.Instant;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabAuditEventsListFilter(
        @Nullable GitLabAuditEventsListEntityType entityType,
        @Nullable Long entityId,
        @Nullable Instant createdAfter,
        @Nullable Instant createdBefore) {
    public static GitLabAuditEventsListFilter empty() {
        return GitLabAuditEventsListFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .value("entity_type", entityType, GitLabAuditEventsListEntityType::value)
                .value("entity_id", entityId)
                .value("created_after", createdAfter)
                .value("created_before", createdBefore)
                .build();
    }
}
