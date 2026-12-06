package io.github.piotr_janczukowicz.gitlab.api.containerregistryprotectiontagrules;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabContainerTagRuleUpdatePayloadBuilder {

    private String tagNamePattern;
    private GitLabContainerTagRuleUpdateMinimumAccessLevelForPush minimumAccessLevelForPush;
    private GitLabContainerTagRuleUpdateMinimumAccessLevelForDelete minimumAccessLevelForDelete;

    private GitLabContainerTagRuleUpdatePayloadBuilder() {}

    public static GitLabContainerTagRuleUpdatePayloadBuilder builder() {
        return new GitLabContainerTagRuleUpdatePayloadBuilder();
    }

    public static GitLabContainerTagRuleUpdatePayloadBuilder builder(final GitLabContainerTagRuleUpdatePayload from) {
        return new GitLabContainerTagRuleUpdatePayloadBuilder()
                .tagNamePattern(from.tagNamePattern())
                .minimumAccessLevelForPush(from.minimumAccessLevelForPush())
                .minimumAccessLevelForDelete(from.minimumAccessLevelForDelete());
    }

    public GitLabContainerTagRuleUpdatePayloadBuilder tagNamePattern(final String tagNamePattern) {
        this.tagNamePattern = tagNamePattern;
        return this;
    }

    public GitLabContainerTagRuleUpdatePayloadBuilder minimumAccessLevelForPush(final GitLabContainerTagRuleUpdateMinimumAccessLevelForPush minimumAccessLevelForPush) {
        this.minimumAccessLevelForPush = minimumAccessLevelForPush;
        return this;
    }

    public GitLabContainerTagRuleUpdatePayloadBuilder minimumAccessLevelForDelete(final GitLabContainerTagRuleUpdateMinimumAccessLevelForDelete minimumAccessLevelForDelete) {
        this.minimumAccessLevelForDelete = minimumAccessLevelForDelete;
        return this;
    }

    public GitLabContainerTagRuleUpdatePayload build() {
        return new GitLabContainerTagRuleUpdatePayload(tagNamePattern, minimumAccessLevelForPush, minimumAccessLevelForDelete);
    }
}
