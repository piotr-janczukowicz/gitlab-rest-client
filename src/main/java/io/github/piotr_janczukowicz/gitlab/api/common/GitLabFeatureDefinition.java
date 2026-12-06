package io.github.piotr_janczukowicz.gitlab.api.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabFeatureDefinition(
        @Nullable String name,
        @Nullable String featureIssueUrl,
        @Nullable String introducedByUrl,
        @Nullable String rolloutIssueUrl,
        @Nullable String milestone,
        @Nullable Boolean logStateChanges,
        @Nullable String type,
        @Nullable String group,
        @Nullable Boolean defaultEnabled,
        @Nullable String intendedToRolloutBy) {}
