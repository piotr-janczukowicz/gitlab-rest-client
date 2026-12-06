package io.github.piotr_janczukowicz.gitlab.api.grouplevelprotectedenvironments;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabGroupProtectedEnvironmentCreatePayloadBuilder {

    private GitLabGroupProtectedEnvironmentCreateName name;
    private Integer requiredApprovalCount;
    private List<GitLabGroupProtectedEnvironmentCreateDeployAccessLevel> deployAccessLevels;
    private List<GitLabGroupProtectedEnvironmentCreateApprovalRule> approvalRules;

    private GitLabGroupProtectedEnvironmentCreatePayloadBuilder() {}

    public static GitLabGroupProtectedEnvironmentCreatePayloadBuilder builder() {
        return new GitLabGroupProtectedEnvironmentCreatePayloadBuilder();
    }

    public static GitLabGroupProtectedEnvironmentCreatePayloadBuilder builder(final GitLabGroupProtectedEnvironmentCreatePayload from) {
        return new GitLabGroupProtectedEnvironmentCreatePayloadBuilder()
                .name(from.name())
                .requiredApprovalCount(from.requiredApprovalCount())
                .deployAccessLevels(from.deployAccessLevels())
                .approvalRules(from.approvalRules());
    }

    public GitLabGroupProtectedEnvironmentCreatePayloadBuilder name(final GitLabGroupProtectedEnvironmentCreateName name) {
        this.name = name;
        return this;
    }

    public GitLabGroupProtectedEnvironmentCreatePayloadBuilder requiredApprovalCount(final Integer requiredApprovalCount) {
        this.requiredApprovalCount = requiredApprovalCount;
        return this;
    }

    public GitLabGroupProtectedEnvironmentCreatePayloadBuilder deployAccessLevels(final List<GitLabGroupProtectedEnvironmentCreateDeployAccessLevel> deployAccessLevels) {
        this.deployAccessLevels = deployAccessLevels;
        return this;
    }

    public GitLabGroupProtectedEnvironmentCreatePayloadBuilder approvalRules(final List<GitLabGroupProtectedEnvironmentCreateApprovalRule> approvalRules) {
        this.approvalRules = approvalRules;
        return this;
    }

    public GitLabGroupProtectedEnvironmentCreatePayload build() {
        return new GitLabGroupProtectedEnvironmentCreatePayload(name, requiredApprovalCount, deployAccessLevels, approvalRules);
    }
}
