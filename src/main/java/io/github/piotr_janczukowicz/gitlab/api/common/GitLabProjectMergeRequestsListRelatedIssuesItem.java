package io.github.piotr_janczukowicz.gitlab.api.common;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

@JsonSubTypes({@JsonSubTypes.Type(GitLabIssueBasic.class), @JsonSubTypes.Type(GitLabExternalIssue.class)})
@JsonTypeInfo(use = JsonTypeInfo.Id.DEDUCTION, defaultImpl = GitLabExternalIssue.class)
public sealed interface GitLabProjectMergeRequestsListRelatedIssuesItem permits GitLabIssueBasic, GitLabExternalIssue {}
