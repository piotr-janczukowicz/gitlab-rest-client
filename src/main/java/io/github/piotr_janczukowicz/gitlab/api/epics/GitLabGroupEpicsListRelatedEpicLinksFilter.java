package io.github.piotr_janczukowicz.gitlab.api.epics;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.time.Instant;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGroupEpicsListRelatedEpicLinksFilter(
        @Nullable Instant updatedBefore,
        @Nullable Instant updatedAfter,
        @Nullable Instant createdBefore,
        @Nullable Instant createdAfter) {
    public static GitLabGroupEpicsListRelatedEpicLinksFilter empty() {
        return GitLabGroupEpicsListRelatedEpicLinksFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .value("updated_before", updatedBefore)
                .value("updated_after", updatedAfter)
                .value("created_before", createdBefore)
                .value("created_after", createdAfter)
                .build();
    }
}
