package io.github.piotr_janczukowicz.gitlab.api.projects;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectUpdateApprovalSettingsRulePayload(
        @Nullable String name,
        @Nullable Integer approvalsRequired,
        @Deprecated @Nullable List<Long> users,
        @Nullable List<Long> userIds,
        @Deprecated @Nullable List<Long> groups,
        @Nullable List<Long> groupIds,
        @Nullable List<String> usernames,
        @Nullable List<Long> protectedBranchIds,
        @Nullable Boolean appliesToAllProtectedBranches,
        @Nullable Boolean removeHiddenGroups,
        @Nullable Double coverageMinimumThreshold,
        @Nullable Integer vulnerabilitiesAllowed,
        @Nullable List<String> scanners,
        @Nullable List<String> severityLevels,
        @Nullable List<String> vulnerabilityStates) {
    public GitLabProjectUpdateApprovalSettingsRulePayload {
        users = ListUtils.copy(users);
        userIds = ListUtils.copy(userIds);
        groups = ListUtils.copy(groups);
        groupIds = ListUtils.copy(groupIds);
        usernames = ListUtils.copy(usernames);
        protectedBranchIds = ListUtils.copy(protectedBranchIds);
        scanners = ListUtils.copy(scanners);
        severityLevels = ListUtils.copy(severityLevels);
        vulnerabilityStates = ListUtils.copy(vulnerabilityStates);
    }
}
