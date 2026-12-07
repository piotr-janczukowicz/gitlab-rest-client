package io.github.piotr_janczukowicz.gitlab.api.workitems;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabWorkItemsFeaturesTimeTracking(
        @Nullable Integer timeEstimate,
        @Nullable Integer totalTimeSpent,
        @Nullable GitLabWorkItemsFeaturesTimeTrackingHumanReadableAttributes humanReadableAttributes,
        @Nullable List<GitLabWorkItemsFeaturesTimeTrackingTimelog> timelogs) {}
