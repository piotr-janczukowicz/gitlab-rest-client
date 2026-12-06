package io.github.piotr_janczukowicz.gitlab.api.protectedenvironments;

import java.util.List;

public final class ProtectedEnvironmentsCatalogFixtures {

    private ProtectedEnvironmentsCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabProjectProtectedEnvironmentCreateApprovalRule projectProtectedEnvironmentCreateApprovalRule() {
        return GitLabProjectProtectedEnvironmentCreateApprovalRuleBuilder.builder()
                .userId(3_000_000_000L)
                .groupId(3_000_000_000L)
                .groupInheritanceType(GitLabProjectProtectedEnvironmentCreateApprovalRuleGroupInheritanceType.N_0)
                .id(3_000_000_000L)
                .destroy(true)
                .accessLevel(GitLabProjectProtectedEnvironmentCreateApprovalRuleAccessLevel.MAINTAINER)
                .requiredApprovals(1)
                .build();
    }

    public static GitLabProjectProtectedEnvironmentCreateDeployAccessLevel
            projectProtectedEnvironmentCreateDeployAccessLevel() {
        return GitLabProjectProtectedEnvironmentCreateDeployAccessLevelBuilder.builder()
                .userId(3_000_000_000L)
                .groupId(3_000_000_000L)
                .groupInheritanceType(GitLabProjectProtectedEnvironmentCreateDeployAccessLevelGroupInheritanceType.N_0)
                .accessLevel(GitLabProjectProtectedEnvironmentCreateDeployAccessLevelAccessLevel.MAINTAINER)
                .build();
    }

    public static GitLabProjectProtectedEnvironmentCreatePayload projectProtectedEnvironmentCreatePayload() {
        return GitLabProjectProtectedEnvironmentCreatePayloadBuilder.builder()
                .name("name")
                .requiredApprovalCount(1)
                .deployAccessLevels(List.of(projectProtectedEnvironmentCreateDeployAccessLevel()))
                .approvalRules(List.of(projectProtectedEnvironmentCreateApprovalRule()))
                .build();
    }

    public static GitLabProjectProtectedEnvironmentUpdateApprovalRule projectProtectedEnvironmentUpdateApprovalRule() {
        return GitLabProjectProtectedEnvironmentUpdateApprovalRuleBuilder.builder()
                .userId(3_000_000_000L)
                .groupId(3_000_000_000L)
                .groupInheritanceType(GitLabProjectProtectedEnvironmentUpdateApprovalRuleGroupInheritanceType.N_0)
                .id(3_000_000_000L)
                .destroy(true)
                .accessLevel(GitLabProjectProtectedEnvironmentUpdateApprovalRuleAccessLevel.MAINTAINER)
                .requiredApprovals(1)
                .build();
    }

    public static GitLabProjectProtectedEnvironmentUpdateDeployAccessLevel
            projectProtectedEnvironmentUpdateDeployAccessLevel() {
        return GitLabProjectProtectedEnvironmentUpdateDeployAccessLevelBuilder.builder()
                .userId(3_000_000_000L)
                .groupId(3_000_000_000L)
                .groupInheritanceType(GitLabProjectProtectedEnvironmentUpdateDeployAccessLevelGroupInheritanceType.N_0)
                .id(3_000_000_000L)
                .destroy(true)
                .accessLevel(GitLabProjectProtectedEnvironmentUpdateDeployAccessLevelAccessLevel.MAINTAINER)
                .build();
    }

    public static GitLabProjectProtectedEnvironmentUpdatePayload projectProtectedEnvironmentUpdatePayload() {
        return GitLabProjectProtectedEnvironmentUpdatePayloadBuilder.builder()
                .requiredApprovalCount(1)
                .deployAccessLevels(List.of(projectProtectedEnvironmentUpdateDeployAccessLevel()))
                .approvalRules(List.of(projectProtectedEnvironmentUpdateApprovalRule()))
                .build();
    }
}
