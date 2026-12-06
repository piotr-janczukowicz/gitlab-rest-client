package io.github.piotr_janczukowicz.gitlab.api.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonTypeInfo(use = JsonTypeInfo.Id.NONE)
public record GitLabExternalIssue(
        @Nullable String title, @Nullable String id)
        implements GitLabProjectMergeRequestsListClosesIssuesItem, GitLabProjectMergeRequestsListRelatedIssuesItem {}
