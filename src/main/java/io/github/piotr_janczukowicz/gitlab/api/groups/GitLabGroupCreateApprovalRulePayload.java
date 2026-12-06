package io.github.piotr_janczukowicz.gitlab.api.groups;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGroupCreateApprovalRulePayload(
        String name,
        int approvalsRequired,
        @Nullable String ruleType,
        @Nullable List<Long> userIds,
        @Nullable List<Long> groupIds) {
    public GitLabGroupCreateApprovalRulePayload {
        requireNonNull(name, "name");
        userIds = ListUtils.copy(userIds);
        groupIds = ListUtils.copy(groupIds);
    }
}
