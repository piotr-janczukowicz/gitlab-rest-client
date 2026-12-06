package io.github.piotr_janczukowicz.gitlab.api.protectedpackages;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectPackagesProtectionRuleBuilder {

    private Long id;
    private Long projectId;
    private String packageNamePattern;
    private String packageType;
    private String minimumAccessLevelForDelete;
    private String minimumAccessLevelForPush;

    private GitLabProjectPackagesProtectionRuleBuilder() {}

    public static GitLabProjectPackagesProtectionRuleBuilder builder() {
        return new GitLabProjectPackagesProtectionRuleBuilder();
    }

    public static GitLabProjectPackagesProtectionRuleBuilder builder(final GitLabProjectPackagesProtectionRule from) {
        return new GitLabProjectPackagesProtectionRuleBuilder()
                .id(from.id())
                .projectId(from.projectId())
                .packageNamePattern(from.packageNamePattern())
                .packageType(from.packageType())
                .minimumAccessLevelForDelete(from.minimumAccessLevelForDelete())
                .minimumAccessLevelForPush(from.minimumAccessLevelForPush());
    }

    public GitLabProjectPackagesProtectionRuleBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabProjectPackagesProtectionRuleBuilder projectId(final Long projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitLabProjectPackagesProtectionRuleBuilder packageNamePattern(final String packageNamePattern) {
        this.packageNamePattern = packageNamePattern;
        return this;
    }

    public GitLabProjectPackagesProtectionRuleBuilder packageType(final String packageType) {
        this.packageType = packageType;
        return this;
    }

    public GitLabProjectPackagesProtectionRuleBuilder minimumAccessLevelForDelete(final String minimumAccessLevelForDelete) {
        this.minimumAccessLevelForDelete = minimumAccessLevelForDelete;
        return this;
    }

    public GitLabProjectPackagesProtectionRuleBuilder minimumAccessLevelForPush(final String minimumAccessLevelForPush) {
        this.minimumAccessLevelForPush = minimumAccessLevelForPush;
        return this;
    }

    public GitLabProjectPackagesProtectionRule build() {
        return new GitLabProjectPackagesProtectionRule(id, projectId, packageNamePattern, packageType, minimumAccessLevelForDelete, minimumAccessLevelForPush);
    }
}
