package io.github.piotr_janczukowicz.gitlab.api.containerregistryprotectiontagrules;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabContainerTagRuleCreatePayloadBuilder {

    private String tagNamePattern;
    private GitLabContainerTagRuleCreateMinimumAccessLevelForPush minimumAccessLevelForPush;
    private GitLabContainerTagRuleCreateMinimumAccessLevelForDelete minimumAccessLevelForDelete;

    private GitLabContainerTagRuleCreatePayloadBuilder() {}

    public static GitLabContainerTagRuleCreatePayloadBuilder builder() {
        return new GitLabContainerTagRuleCreatePayloadBuilder();
    }

    public static GitLabContainerTagRuleCreatePayloadBuilder builder(final GitLabContainerTagRuleCreatePayload from) {
        return new GitLabContainerTagRuleCreatePayloadBuilder()
                .tagNamePattern(from.tagNamePattern())
                .minimumAccessLevelForPush(from.minimumAccessLevelForPush())
                .minimumAccessLevelForDelete(from.minimumAccessLevelForDelete());
    }

    public GitLabContainerTagRuleCreatePayloadBuilder tagNamePattern(final String tagNamePattern) {
        this.tagNamePattern = tagNamePattern;
        return this;
    }

    public GitLabContainerTagRuleCreatePayloadBuilder minimumAccessLevelForPush(final GitLabContainerTagRuleCreateMinimumAccessLevelForPush minimumAccessLevelForPush) {
        this.minimumAccessLevelForPush = minimumAccessLevelForPush;
        return this;
    }

    public GitLabContainerTagRuleCreatePayloadBuilder minimumAccessLevelForDelete(final GitLabContainerTagRuleCreateMinimumAccessLevelForDelete minimumAccessLevelForDelete) {
        this.minimumAccessLevelForDelete = minimumAccessLevelForDelete;
        return this;
    }

    public GitLabContainerTagRuleCreatePayload build() {
        return new GitLabContainerTagRuleCreatePayload(tagNamePattern, minimumAccessLevelForPush, minimumAccessLevelForDelete);
    }
}
