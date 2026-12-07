package io.github.piotr_janczukowicz.gitlab.api.groupissueboards;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMaxLength;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGroupIssueBoardsUpdatePayload(
        @Nullable String name,
        @Nullable Boolean hideBacklogList,
        @Nullable Boolean hideClosedList,
        @Nullable Long assigneeId,
        @Nullable Long milestoneId,
        @Nullable String labels,
        @Nullable Integer weight) {
    public GitLabGroupIssueBoardsUpdatePayload {
        requireMaxLength(name, 255, "name");
    }
}
