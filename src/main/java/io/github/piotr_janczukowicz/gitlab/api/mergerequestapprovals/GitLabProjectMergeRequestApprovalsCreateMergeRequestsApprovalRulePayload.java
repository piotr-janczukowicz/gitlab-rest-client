package io.github.piotr_janczukowicz.gitlab.api.mergerequestapprovals;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectMergeRequestApprovalsCreateMergeRequestsApprovalRulePayload(
        String name,
        int approvalsRequired,
        @Nullable Long approvalProjectRuleId,
        @Nullable List<Long> userIds,
        @Nullable List<Long> groupIds,
        @Nullable List<String> usernames) {
    public GitLabProjectMergeRequestApprovalsCreateMergeRequestsApprovalRulePayload {
        requireNonNull(name, "name");
        userIds = ListUtils.copy(userIds);
        groupIds = ListUtils.copy(groupIds);
        usernames = ListUtils.copy(usernames);
    }
}
