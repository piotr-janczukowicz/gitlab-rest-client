package io.github.piotr_janczukowicz.gitlab.api.auditevents;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.time.Instant;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabAuditEventsListFilter(
        GitLabAuditEventsListEntityType entityType,
        @Nullable Long entityId,
        @Nullable Instant createdAfter,
        @Nullable Instant createdBefore) {
    public GitLabAuditEventsListFilter {
        requireNonNull(entityType, "entityType");
    }

    public static GitLabAuditEventsListFilter of(final GitLabAuditEventsListEntityType entityType) {
        return GitLabAuditEventsListFilterBuilder.builder()
                .entityType(entityType)
                .build();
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
