package io.github.piotr_janczukowicz.gitlab.api.events;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.time.LocalDate;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabInstanceEventsListEventsFilter(
        @Nullable String scope,
        @Nullable String action,
        @Nullable GitLabInstanceEventsListEventsTargetType targetType,
        @Nullable LocalDate before,
        @Nullable LocalDate after,
        @Nullable GitLabInstanceEventsListEventsSort sort) {
    public static GitLabInstanceEventsListEventsFilter empty() {
        return GitLabInstanceEventsListEventsFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .text("scope", scope)
                .text("action", action)
                .value("target_type", targetType, GitLabInstanceEventsListEventsTargetType::value)
                .value("before", before)
                .value("after", after)
                .value("sort", sort, GitLabInstanceEventsListEventsSort::value)
                .build();
    }
}
