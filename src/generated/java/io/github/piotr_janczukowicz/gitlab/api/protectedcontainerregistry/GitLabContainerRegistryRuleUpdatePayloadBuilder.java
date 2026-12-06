package io.github.piotr_janczukowicz.gitlab.api.protectedcontainerregistry;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabContainerRegistryRuleUpdatePayloadBuilder {

    private String repositoryPathPattern;
    private GitLabContainerRegistryRuleUpdateMinimumAccessLevelForPush minimumAccessLevelForPush;
    private GitLabContainerRegistryRuleUpdateMinimumAccessLevelForDelete minimumAccessLevelForDelete;

    private GitLabContainerRegistryRuleUpdatePayloadBuilder() {}

    public static GitLabContainerRegistryRuleUpdatePayloadBuilder builder() {
        return new GitLabContainerRegistryRuleUpdatePayloadBuilder();
    }

    public static GitLabContainerRegistryRuleUpdatePayloadBuilder builder(final GitLabContainerRegistryRuleUpdatePayload from) {
        return new GitLabContainerRegistryRuleUpdatePayloadBuilder()
                .repositoryPathPattern(from.repositoryPathPattern())
                .minimumAccessLevelForPush(from.minimumAccessLevelForPush())
                .minimumAccessLevelForDelete(from.minimumAccessLevelForDelete());
    }

    public GitLabContainerRegistryRuleUpdatePayloadBuilder repositoryPathPattern(final String repositoryPathPattern) {
        this.repositoryPathPattern = repositoryPathPattern;
        return this;
    }

    public GitLabContainerRegistryRuleUpdatePayloadBuilder minimumAccessLevelForPush(final GitLabContainerRegistryRuleUpdateMinimumAccessLevelForPush minimumAccessLevelForPush) {
        this.minimumAccessLevelForPush = minimumAccessLevelForPush;
        return this;
    }

    public GitLabContainerRegistryRuleUpdatePayloadBuilder minimumAccessLevelForDelete(final GitLabContainerRegistryRuleUpdateMinimumAccessLevelForDelete minimumAccessLevelForDelete) {
        this.minimumAccessLevelForDelete = minimumAccessLevelForDelete;
        return this;
    }

    public GitLabContainerRegistryRuleUpdatePayload build() {
        return new GitLabContainerRegistryRuleUpdatePayload(repositoryPathPattern, minimumAccessLevelForPush, minimumAccessLevelForDelete);
    }
}
