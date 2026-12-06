package io.github.piotr_janczukowicz.gitlab.api.epicissues;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabEpic;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabIssueBasic;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabEpicIssueLink(
        @Nullable Long id,
        @Nullable Integer relativePosition,
        @Nullable GitLabEpic epic,
        @Nullable GitLabIssueBasic issue) {}
