package io.github.piotr_janczukowicz.gitlab.api.grouplevelprotectedenvironments;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabGroupProtectedEnvironmentUpdatePayloadBuilder {

    private Integer requiredApprovalCount;
    private List<GitLabGroupProtectedEnvironmentUpdateDeployAccessLevel> deployAccessLevels;
    private List<GitLabGroupProtectedEnvironmentUpdateApprovalRule> approvalRules;

    private GitLabGroupProtectedEnvironmentUpdatePayloadBuilder() {}

    public static GitLabGroupProtectedEnvironmentUpdatePayloadBuilder builder() {
        return new GitLabGroupProtectedEnvironmentUpdatePayloadBuilder();
    }

    public static GitLabGroupProtectedEnvironmentUpdatePayloadBuilder builder(final GitLabGroupProtectedEnvironmentUpdatePayload from) {
        return new GitLabGroupProtectedEnvironmentUpdatePayloadBuilder()
                .requiredApprovalCount(from.requiredApprovalCount())
                .deployAccessLevels(from.deployAccessLevels())
                .approvalRules(from.approvalRules());
    }

    public GitLabGroupProtectedEnvironmentUpdatePayloadBuilder requiredApprovalCount(final Integer requiredApprovalCount) {
        this.requiredApprovalCount = requiredApprovalCount;
        return this;
    }

    public GitLabGroupProtectedEnvironmentUpdatePayloadBuilder deployAccessLevels(final List<GitLabGroupProtectedEnvironmentUpdateDeployAccessLevel> deployAccessLevels) {
        this.deployAccessLevels = deployAccessLevels;
        return this;
    }

    public GitLabGroupProtectedEnvironmentUpdatePayloadBuilder approvalRules(final List<GitLabGroupProtectedEnvironmentUpdateApprovalRule> approvalRules) {
        this.approvalRules = approvalRules;
        return this;
    }

    public GitLabGroupProtectedEnvironmentUpdatePayload build() {
        return new GitLabGroupProtectedEnvironmentUpdatePayload(requiredApprovalCount, deployAccessLevels, approvalRules);
    }
}
