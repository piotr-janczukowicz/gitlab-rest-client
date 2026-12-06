package io.github.piotr_janczukowicz.gitlab.api.users;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabUserCounts(
        @Deprecated @Nullable Integer mergeRequests,
        @Nullable Integer assignedIssues,
        @Nullable Integer assignedMergeRequests,
        @Nullable Integer reviewRequestedMergeRequests,
        @Nullable Integer todos) {}
