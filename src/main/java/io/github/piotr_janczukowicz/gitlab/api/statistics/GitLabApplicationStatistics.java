package io.github.piotr_janczukowicz.gitlab.api.statistics;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabApplicationStatistics(
        @Nullable Integer forks,
        @Nullable Integer issues,
        @Nullable Integer mergeRequests,
        @Nullable Integer notes,
        @Nullable Integer snippets,
        @Nullable Integer sshKeys,
        @Nullable Integer milestones,
        @Nullable Integer users,
        @Nullable Integer projects,
        @Nullable Integer groups,
        @Nullable Integer activeUsers) {}
