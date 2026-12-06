package io.github.piotr_janczukowicz.gitlab.api.analytics;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabAnalyticsGroupActivityMergeRequestsCount(
        @Nullable Integer mergeRequestsCount, @Nullable Boolean tooLarge) {}
