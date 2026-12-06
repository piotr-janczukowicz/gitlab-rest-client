package io.github.piotr_janczukowicz.gitlab.api.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabReleaseLinks(
        @Nullable String closedIssuesUrl,
        @Nullable String closedMergeRequestsUrl,
        @Nullable String editUrl,
        @Nullable String mergedMergeRequestsUrl,
        @Nullable String openedIssuesUrl,
        @Nullable String openedMergeRequestsUrl,
        @Nullable String self) {}
