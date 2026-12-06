package io.github.piotr_janczukowicz.gitlab.api.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGroupLabel(
        @Nullable Long id,
        @Nullable String name,
        @Nullable String description,
        @Nullable String textColor,
        @Nullable String descriptionHtml,
        @Nullable String color,
        @Nullable Boolean archived,
        @Nullable Integer openIssuesCount,
        @Nullable Integer closedIssuesCount,
        @Nullable Integer openMergeRequestsCount,
        @Nullable Boolean subscribed) {}
