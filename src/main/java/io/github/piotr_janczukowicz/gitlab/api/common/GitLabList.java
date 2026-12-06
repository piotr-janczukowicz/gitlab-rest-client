package io.github.piotr_janczukowicz.gitlab.api.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabList(
        @Nullable Long id,
        @Nullable GitLabLabelBasic label,
        @Nullable Integer position,
        @Nullable GitLabMilestone milestone,
        @Nullable GitLabIteration iteration,
        @Nullable GitLabUserSafe assignee,
        @Nullable GitLabWorkItemsStatus status,
        @Nullable Integer maxIssueCount,
        @Nullable Integer maxIssueWeight,
        @Nullable String limitMetric) {}
