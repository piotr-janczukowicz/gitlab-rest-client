package io.github.piotr_janczukowicz.gitlab.api.events;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.time.LocalDate;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabInstanceEventsListUsersEventsFilter(
        @Nullable String action,
        @Nullable GitLabInstanceEventsListUsersEventsTargetType targetType,
        @Nullable LocalDate before,
        @Nullable LocalDate after,
        @Nullable GitLabInstanceEventsListUsersEventsSort sort) {
    public static GitLabInstanceEventsListUsersEventsFilter empty() {
        return GitLabInstanceEventsListUsersEventsFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .text("action", action)
                .value("target_type", targetType, GitLabInstanceEventsListUsersEventsTargetType::value)
                .value("before", before)
                .value("after", after)
                .value("sort", sort, GitLabInstanceEventsListUsersEventsSort::value)
                .build();
    }
}
