package io.github.piotr_janczukowicz.gitlab.api.protectedcontainerregistry;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabContainerRegistryRuleCreatePayloadBuilder {

    private String repositoryPathPattern;
    private GitLabContainerRegistryRuleCreateMinimumAccessLevelForPush minimumAccessLevelForPush;
    private GitLabContainerRegistryRuleCreateMinimumAccessLevelForDelete minimumAccessLevelForDelete;

    private GitLabContainerRegistryRuleCreatePayloadBuilder() {}

    public static GitLabContainerRegistryRuleCreatePayloadBuilder builder() {
        return new GitLabContainerRegistryRuleCreatePayloadBuilder();
    }

    public static GitLabContainerRegistryRuleCreatePayloadBuilder builder(final GitLabContainerRegistryRuleCreatePayload from) {
        return new GitLabContainerRegistryRuleCreatePayloadBuilder()
                .repositoryPathPattern(from.repositoryPathPattern())
                .minimumAccessLevelForPush(from.minimumAccessLevelForPush())
                .minimumAccessLevelForDelete(from.minimumAccessLevelForDelete());
    }

    public GitLabContainerRegistryRuleCreatePayloadBuilder repositoryPathPattern(final String repositoryPathPattern) {
        this.repositoryPathPattern = repositoryPathPattern;
        return this;
    }

    public GitLabContainerRegistryRuleCreatePayloadBuilder minimumAccessLevelForPush(final GitLabContainerRegistryRuleCreateMinimumAccessLevelForPush minimumAccessLevelForPush) {
        this.minimumAccessLevelForPush = minimumAccessLevelForPush;
        return this;
    }

    public GitLabContainerRegistryRuleCreatePayloadBuilder minimumAccessLevelForDelete(final GitLabContainerRegistryRuleCreateMinimumAccessLevelForDelete minimumAccessLevelForDelete) {
        this.minimumAccessLevelForDelete = minimumAccessLevelForDelete;
        return this;
    }

    public GitLabContainerRegistryRuleCreatePayload build() {
        return new GitLabContainerRegistryRuleCreatePayload(repositoryPathPattern, minimumAccessLevelForPush, minimumAccessLevelForDelete);
    }
}
