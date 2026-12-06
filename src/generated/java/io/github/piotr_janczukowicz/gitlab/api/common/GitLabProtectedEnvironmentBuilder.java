package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabProtectedEnvironmentBuilder {

    private String name;
    private List<GitLabProtectedEnvironmentsDeployAccessLevel> deployAccessLevels;
    private Integer requiredApprovalCount;
    private List<GitLabProtectedEnvironmentsApprovalRule> approvalRules;

    private GitLabProtectedEnvironmentBuilder() {}

    public static GitLabProtectedEnvironmentBuilder builder() {
        return new GitLabProtectedEnvironmentBuilder();
    }

    public static GitLabProtectedEnvironmentBuilder builder(final GitLabProtectedEnvironment from) {
        return new GitLabProtectedEnvironmentBuilder()
                .name(from.name())
                .deployAccessLevels(from.deployAccessLevels())
                .requiredApprovalCount(from.requiredApprovalCount())
                .approvalRules(from.approvalRules());
    }

    public GitLabProtectedEnvironmentBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabProtectedEnvironmentBuilder deployAccessLevels(final List<GitLabProtectedEnvironmentsDeployAccessLevel> deployAccessLevels) {
        this.deployAccessLevels = deployAccessLevels;
        return this;
    }

    public GitLabProtectedEnvironmentBuilder requiredApprovalCount(final Integer requiredApprovalCount) {
        this.requiredApprovalCount = requiredApprovalCount;
        return this;
    }

    public GitLabProtectedEnvironmentBuilder approvalRules(final List<GitLabProtectedEnvironmentsApprovalRule> approvalRules) {
        this.approvalRules = approvalRules;
        return this;
    }

    public GitLabProtectedEnvironment build() {
        return new GitLabProtectedEnvironment(name, deployAccessLevels, requiredApprovalCount, approvalRules);
    }
}
