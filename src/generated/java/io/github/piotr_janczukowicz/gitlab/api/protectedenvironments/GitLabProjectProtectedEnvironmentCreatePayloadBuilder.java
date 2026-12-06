package io.github.piotr_janczukowicz.gitlab.api.protectedenvironments;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabProjectProtectedEnvironmentCreatePayloadBuilder {

    private String name;
    private Integer requiredApprovalCount;
    private List<GitLabProjectProtectedEnvironmentCreateDeployAccessLevel> deployAccessLevels;
    private List<GitLabProjectProtectedEnvironmentCreateApprovalRule> approvalRules;

    private GitLabProjectProtectedEnvironmentCreatePayloadBuilder() {}

    public static GitLabProjectProtectedEnvironmentCreatePayloadBuilder builder() {
        return new GitLabProjectProtectedEnvironmentCreatePayloadBuilder();
    }

    public static GitLabProjectProtectedEnvironmentCreatePayloadBuilder builder(final GitLabProjectProtectedEnvironmentCreatePayload from) {
        return new GitLabProjectProtectedEnvironmentCreatePayloadBuilder()
                .name(from.name())
                .requiredApprovalCount(from.requiredApprovalCount())
                .deployAccessLevels(from.deployAccessLevels())
                .approvalRules(from.approvalRules());
    }

    public GitLabProjectProtectedEnvironmentCreatePayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabProjectProtectedEnvironmentCreatePayloadBuilder requiredApprovalCount(final Integer requiredApprovalCount) {
        this.requiredApprovalCount = requiredApprovalCount;
        return this;
    }

    public GitLabProjectProtectedEnvironmentCreatePayloadBuilder deployAccessLevels(final List<GitLabProjectProtectedEnvironmentCreateDeployAccessLevel> deployAccessLevels) {
        this.deployAccessLevels = deployAccessLevels;
        return this;
    }

    public GitLabProjectProtectedEnvironmentCreatePayloadBuilder approvalRules(final List<GitLabProjectProtectedEnvironmentCreateApprovalRule> approvalRules) {
        this.approvalRules = approvalRules;
        return this;
    }

    public GitLabProjectProtectedEnvironmentCreatePayload build() {
        return new GitLabProjectProtectedEnvironmentCreatePayload(name, requiredApprovalCount, deployAccessLevels, approvalRules);
    }
}
