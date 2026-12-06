package io.github.piotr_janczukowicz.gitlab.api.grouplevelprotectedenvironments;

import java.util.List;

public final class GroupLevelProtectedEnvironmentsCatalogFixtures {

    private GroupLevelProtectedEnvironmentsCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabGroupProtectedEnvironmentCreateApprovalRule groupProtectedEnvironmentCreateApprovalRule() {
        return GitLabGroupProtectedEnvironmentCreateApprovalRuleBuilder.builder()
                .userId(3_000_000_000L)
                .groupId(3_000_000_000L)
                .groupInheritanceType(GitLabGroupProtectedEnvironmentCreateApprovalRuleGroupInheritanceType.N_0)
                .id(3_000_000_000L)
                .destroy(true)
                .accessLevel(GitLabGroupProtectedEnvironmentCreateApprovalRuleAccessLevel.MAINTAINER)
                .requiredApprovals(1)
                .build();
    }

    public static GitLabGroupProtectedEnvironmentCreateDeployAccessLevel
            groupProtectedEnvironmentCreateDeployAccessLevel() {
        return GitLabGroupProtectedEnvironmentCreateDeployAccessLevelBuilder.builder()
                .userId(3_000_000_000L)
                .groupId(3_000_000_000L)
                .groupInheritanceType(GitLabGroupProtectedEnvironmentCreateDeployAccessLevelGroupInheritanceType.N_0)
                .accessLevel(GitLabGroupProtectedEnvironmentCreateDeployAccessLevelAccessLevel.MAINTAINER)
                .build();
    }

    public static GitLabGroupProtectedEnvironmentCreatePayload groupProtectedEnvironmentCreatePayload() {
        return GitLabGroupProtectedEnvironmentCreatePayloadBuilder.builder()
                .name(GitLabGroupProtectedEnvironmentCreateName.PRODUCTION)
                .requiredApprovalCount(1)
                .deployAccessLevels(List.of(groupProtectedEnvironmentCreateDeployAccessLevel()))
                .approvalRules(List.of(groupProtectedEnvironmentCreateApprovalRule()))
                .build();
    }

    public static GitLabGroupProtectedEnvironmentUpdateApprovalRule groupProtectedEnvironmentUpdateApprovalRule() {
        return GitLabGroupProtectedEnvironmentUpdateApprovalRuleBuilder.builder()
                .userId(3_000_000_000L)
                .groupId(3_000_000_000L)
                .groupInheritanceType(GitLabGroupProtectedEnvironmentUpdateApprovalRuleGroupInheritanceType.N_0)
                .id(3_000_000_000L)
                .destroy(true)
                .accessLevel(GitLabGroupProtectedEnvironmentUpdateApprovalRuleAccessLevel.MAINTAINER)
                .requiredApprovals(1)
                .build();
    }

    public static GitLabGroupProtectedEnvironmentUpdateDeployAccessLevel
            groupProtectedEnvironmentUpdateDeployAccessLevel() {
        return GitLabGroupProtectedEnvironmentUpdateDeployAccessLevelBuilder.builder()
                .userId(3_000_000_000L)
                .groupId(3_000_000_000L)
                .groupInheritanceType(GitLabGroupProtectedEnvironmentUpdateDeployAccessLevelGroupInheritanceType.N_0)
                .id(3_000_000_000L)
                .destroy(true)
                .accessLevel(GitLabGroupProtectedEnvironmentUpdateDeployAccessLevelAccessLevel.MAINTAINER)
                .build();
    }

    public static GitLabGroupProtectedEnvironmentUpdatePayload groupProtectedEnvironmentUpdatePayload() {
        return GitLabGroupProtectedEnvironmentUpdatePayloadBuilder.builder()
                .requiredApprovalCount(1)
                .deployAccessLevels(List.of(groupProtectedEnvironmentUpdateDeployAccessLevel()))
                .approvalRules(List.of(groupProtectedEnvironmentUpdateApprovalRule()))
                .build();
    }
}
