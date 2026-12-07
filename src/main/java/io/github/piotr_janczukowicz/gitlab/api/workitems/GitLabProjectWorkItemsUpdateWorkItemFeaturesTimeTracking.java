package io.github.piotr_janczukowicz.gitlab.api.workitems;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectWorkItemsUpdateWorkItemFeaturesTimeTracking(
        @Nullable String timeEstimate,
        @Nullable GitLabProjectWorkItemsUpdateWorkItemFeaturesTimeTrackingTimelog timelog) {}
