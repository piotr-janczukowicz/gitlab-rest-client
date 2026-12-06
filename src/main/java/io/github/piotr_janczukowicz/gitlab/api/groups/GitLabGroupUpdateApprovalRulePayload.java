package io.github.piotr_janczukowicz.gitlab.api.groups;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGroupUpdateApprovalRulePayload(
        @Nullable String name,
        @Nullable Integer approvalsRequired,
        @Nullable String ruleType,
        @Nullable List<Long> userIds,
        @Nullable List<Long> groupIds) {
    public GitLabGroupUpdateApprovalRulePayload {
        userIds = ListUtils.copy(userIds);
        groupIds = ListUtils.copy(groupIds);
    }
}
