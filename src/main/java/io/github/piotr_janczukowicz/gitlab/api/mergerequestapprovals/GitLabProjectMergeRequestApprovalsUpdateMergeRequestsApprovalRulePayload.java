package io.github.piotr_janczukowicz.gitlab.api.mergerequestapprovals;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectMergeRequestApprovalsUpdateMergeRequestsApprovalRulePayload(
        @Nullable String name,
        @Nullable Integer approvalsRequired,
        @Nullable List<Long> userIds,
        @Nullable List<Long> groupIds,
        @Nullable List<String> usernames,
        @Nullable Boolean removeHiddenGroups) {
    public GitLabProjectMergeRequestApprovalsUpdateMergeRequestsApprovalRulePayload {
        userIds = ListUtils.copy(userIds);
        groupIds = ListUtils.copy(groupIds);
        usernames = ListUtils.copy(usernames);
    }
}
