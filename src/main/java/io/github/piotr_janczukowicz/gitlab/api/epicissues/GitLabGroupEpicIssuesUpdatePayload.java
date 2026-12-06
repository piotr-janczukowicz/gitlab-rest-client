package io.github.piotr_janczukowicz.gitlab.api.epicissues;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGroupEpicIssuesUpdatePayload(
        @Nullable GitLabGroupEpicIssuesUpdateMoveBeforeId moveBeforeId,
        @Nullable GitLabGroupEpicIssuesUpdateMoveAfterId moveAfterId,
        @Nullable Integer page,
        @Nullable Integer perPage) {}
