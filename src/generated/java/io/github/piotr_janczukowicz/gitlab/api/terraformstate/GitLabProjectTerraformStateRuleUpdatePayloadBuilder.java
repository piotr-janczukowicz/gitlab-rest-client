package io.github.piotr_janczukowicz.gitlab.api.terraformstate;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectTerraformStateRuleUpdatePayloadBuilder {

    private String stateName;
    private GitLabProjectTerraformStateRuleUpdateMinimumAccessLevelForWrite minimumAccessLevelForWrite;
    private GitLabProjectTerraformStateRuleUpdateAllowedFrom allowedFrom;

    private GitLabProjectTerraformStateRuleUpdatePayloadBuilder() {}

    public static GitLabProjectTerraformStateRuleUpdatePayloadBuilder builder() {
        return new GitLabProjectTerraformStateRuleUpdatePayloadBuilder();
    }

    public static GitLabProjectTerraformStateRuleUpdatePayloadBuilder builder(final GitLabProjectTerraformStateRuleUpdatePayload from) {
        return new GitLabProjectTerraformStateRuleUpdatePayloadBuilder()
                .stateName(from.stateName())
                .minimumAccessLevelForWrite(from.minimumAccessLevelForWrite())
                .allowedFrom(from.allowedFrom());
    }

    public GitLabProjectTerraformStateRuleUpdatePayloadBuilder stateName(final String stateName) {
        this.stateName = stateName;
        return this;
    }

    public GitLabProjectTerraformStateRuleUpdatePayloadBuilder minimumAccessLevelForWrite(final GitLabProjectTerraformStateRuleUpdateMinimumAccessLevelForWrite minimumAccessLevelForWrite) {
        this.minimumAccessLevelForWrite = minimumAccessLevelForWrite;
        return this;
    }

    public GitLabProjectTerraformStateRuleUpdatePayloadBuilder allowedFrom(final GitLabProjectTerraformStateRuleUpdateAllowedFrom allowedFrom) {
        this.allowedFrom = allowedFrom;
        return this;
    }

    public GitLabProjectTerraformStateRuleUpdatePayload build() {
        return new GitLabProjectTerraformStateRuleUpdatePayload(stateName, minimumAccessLevelForWrite, allowedFrom);
    }
}
