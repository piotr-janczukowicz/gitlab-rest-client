package io.github.piotr_janczukowicz.gitlab.api.protectedcontainerregistry;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectContainerRegistryProtectionRuleBuilder {

    private Long id;
    private Long projectId;
    private String repositoryPathPattern;
    private String minimumAccessLevelForPush;
    private String minimumAccessLevelForDelete;

    private GitLabProjectContainerRegistryProtectionRuleBuilder() {}

    public static GitLabProjectContainerRegistryProtectionRuleBuilder builder() {
        return new GitLabProjectContainerRegistryProtectionRuleBuilder();
    }

    public static GitLabProjectContainerRegistryProtectionRuleBuilder builder(final GitLabProjectContainerRegistryProtectionRule from) {
        return new GitLabProjectContainerRegistryProtectionRuleBuilder()
                .id(from.id())
                .projectId(from.projectId())
                .repositoryPathPattern(from.repositoryPathPattern())
                .minimumAccessLevelForPush(from.minimumAccessLevelForPush())
                .minimumAccessLevelForDelete(from.minimumAccessLevelForDelete());
    }

    public GitLabProjectContainerRegistryProtectionRuleBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabProjectContainerRegistryProtectionRuleBuilder projectId(final Long projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitLabProjectContainerRegistryProtectionRuleBuilder repositoryPathPattern(final String repositoryPathPattern) {
        this.repositoryPathPattern = repositoryPathPattern;
        return this;
    }

    public GitLabProjectContainerRegistryProtectionRuleBuilder minimumAccessLevelForPush(final String minimumAccessLevelForPush) {
        this.minimumAccessLevelForPush = minimumAccessLevelForPush;
        return this;
    }

    public GitLabProjectContainerRegistryProtectionRuleBuilder minimumAccessLevelForDelete(final String minimumAccessLevelForDelete) {
        this.minimumAccessLevelForDelete = minimumAccessLevelForDelete;
        return this;
    }

    public GitLabProjectContainerRegistryProtectionRule build() {
        return new GitLabProjectContainerRegistryProtectionRule(id, projectId, repositoryPathPattern, minimumAccessLevelForPush, minimumAccessLevelForDelete);
    }
}
