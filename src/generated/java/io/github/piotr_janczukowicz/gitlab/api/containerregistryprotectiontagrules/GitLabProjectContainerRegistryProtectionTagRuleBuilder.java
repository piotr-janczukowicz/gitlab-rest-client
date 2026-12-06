package io.github.piotr_janczukowicz.gitlab.api.containerregistryprotectiontagrules;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectContainerRegistryProtectionTagRuleBuilder {

    private Long id;
    private Long projectId;
    private String tagNamePattern;
    private String minimumAccessLevelForPush;
    private String minimumAccessLevelForDelete;

    private GitLabProjectContainerRegistryProtectionTagRuleBuilder() {}

    public static GitLabProjectContainerRegistryProtectionTagRuleBuilder builder() {
        return new GitLabProjectContainerRegistryProtectionTagRuleBuilder();
    }

    public static GitLabProjectContainerRegistryProtectionTagRuleBuilder builder(final GitLabProjectContainerRegistryProtectionTagRule from) {
        return new GitLabProjectContainerRegistryProtectionTagRuleBuilder()
                .id(from.id())
                .projectId(from.projectId())
                .tagNamePattern(from.tagNamePattern())
                .minimumAccessLevelForPush(from.minimumAccessLevelForPush())
                .minimumAccessLevelForDelete(from.minimumAccessLevelForDelete());
    }

    public GitLabProjectContainerRegistryProtectionTagRuleBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabProjectContainerRegistryProtectionTagRuleBuilder projectId(final Long projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitLabProjectContainerRegistryProtectionTagRuleBuilder tagNamePattern(final String tagNamePattern) {
        this.tagNamePattern = tagNamePattern;
        return this;
    }

    public GitLabProjectContainerRegistryProtectionTagRuleBuilder minimumAccessLevelForPush(final String minimumAccessLevelForPush) {
        this.minimumAccessLevelForPush = minimumAccessLevelForPush;
        return this;
    }

    public GitLabProjectContainerRegistryProtectionTagRuleBuilder minimumAccessLevelForDelete(final String minimumAccessLevelForDelete) {
        this.minimumAccessLevelForDelete = minimumAccessLevelForDelete;
        return this;
    }

    public GitLabProjectContainerRegistryProtectionTagRule build() {
        return new GitLabProjectContainerRegistryProtectionTagRule(id, projectId, tagNamePattern, minimumAccessLevelForPush, minimumAccessLevelForDelete);
    }
}
