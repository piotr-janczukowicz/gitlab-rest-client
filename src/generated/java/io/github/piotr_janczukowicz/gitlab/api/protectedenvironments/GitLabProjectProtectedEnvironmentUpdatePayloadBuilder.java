package io.github.piotr_janczukowicz.gitlab.api.protectedenvironments;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabProjectProtectedEnvironmentUpdatePayloadBuilder {

    private Integer requiredApprovalCount;
    private List<GitLabProjectProtectedEnvironmentUpdateDeployAccessLevel> deployAccessLevels;
    private List<GitLabProjectProtectedEnvironmentUpdateApprovalRule> approvalRules;

    private GitLabProjectProtectedEnvironmentUpdatePayloadBuilder() {}

    public static GitLabProjectProtectedEnvironmentUpdatePayloadBuilder builder() {
        return new GitLabProjectProtectedEnvironmentUpdatePayloadBuilder();
    }

    public static GitLabProjectProtectedEnvironmentUpdatePayloadBuilder builder(final GitLabProjectProtectedEnvironmentUpdatePayload from) {
        return new GitLabProjectProtectedEnvironmentUpdatePayloadBuilder()
                .requiredApprovalCount(from.requiredApprovalCount())
                .deployAccessLevels(from.deployAccessLevels())
                .approvalRules(from.approvalRules());
    }

    public GitLabProjectProtectedEnvironmentUpdatePayloadBuilder requiredApprovalCount(final Integer requiredApprovalCount) {
        this.requiredApprovalCount = requiredApprovalCount;
        return this;
    }

    public GitLabProjectProtectedEnvironmentUpdatePayloadBuilder deployAccessLevels(final List<GitLabProjectProtectedEnvironmentUpdateDeployAccessLevel> deployAccessLevels) {
        this.deployAccessLevels = deployAccessLevels;
        return this;
    }

    public GitLabProjectProtectedEnvironmentUpdatePayloadBuilder approvalRules(final List<GitLabProjectProtectedEnvironmentUpdateApprovalRule> approvalRules) {
        this.approvalRules = approvalRules;
        return this;
    }

    public GitLabProjectProtectedEnvironmentUpdatePayload build() {
        return new GitLabProjectProtectedEnvironmentUpdatePayload(requiredApprovalCount, deployAccessLevels, approvalRules);
    }
}
