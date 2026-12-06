package io.github.piotr_janczukowicz.gitlab.api.events;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.time.LocalDate;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectEventsListFilter(
        @Nullable String action,
        @Nullable GitLabProjectEventsListTargetType targetType,
        @Nullable LocalDate before,
        @Nullable LocalDate after,
        @Nullable GitLabProjectEventsListSort sort) {
    public static GitLabProjectEventsListFilter empty() {
        return GitLabProjectEventsListFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .text("action", action)
                .value("target_type", targetType, GitLabProjectEventsListTargetType::value)
                .value("before", before)
                .value("after", after)
                .value("sort", sort, GitLabProjectEventsListSort::value)
                .build();
    }
}
