package io.github.piotr_janczukowicz.gitlab.api.issues;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabIssueDetailsLinks(
        @Nullable String self,
        @Nullable String notes,
        @Nullable String awardEmoji,
        @Nullable String project,
        @Nullable String closedAsDuplicateOf) {}
