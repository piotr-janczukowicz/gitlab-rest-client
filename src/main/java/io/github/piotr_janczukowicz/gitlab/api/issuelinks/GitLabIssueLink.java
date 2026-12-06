package io.github.piotr_janczukowicz.gitlab.api.issuelinks;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabIssueBasic;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabIssueLink(
        @Nullable Long id,
        @Nullable GitLabIssueBasic sourceIssue,
        @Nullable GitLabIssueBasic targetIssue,
        @Nullable GitLabIssueLinkType linkType) {}
