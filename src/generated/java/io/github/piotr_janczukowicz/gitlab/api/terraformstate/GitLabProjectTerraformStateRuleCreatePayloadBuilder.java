package io.github.piotr_janczukowicz.gitlab.api.terraformstate;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectTerraformStateRuleCreatePayloadBuilder {

    private String stateName;
    private GitLabProjectTerraformStateRuleCreateMinimumAccessLevelForWrite minimumAccessLevelForWrite;
    private GitLabProjectTerraformStateRuleCreateAllowedFrom allowedFrom;

    private GitLabProjectTerraformStateRuleCreatePayloadBuilder() {}

    public static GitLabProjectTerraformStateRuleCreatePayloadBuilder builder() {
        return new GitLabProjectTerraformStateRuleCreatePayloadBuilder();
    }

    public static GitLabProjectTerraformStateRuleCreatePayloadBuilder builder(final GitLabProjectTerraformStateRuleCreatePayload from) {
        return new GitLabProjectTerraformStateRuleCreatePayloadBuilder()
                .stateName(from.stateName())
                .minimumAccessLevelForWrite(from.minimumAccessLevelForWrite())
                .allowedFrom(from.allowedFrom());
    }

    public GitLabProjectTerraformStateRuleCreatePayloadBuilder stateName(final String stateName) {
        this.stateName = stateName;
        return this;
    }

    public GitLabProjectTerraformStateRuleCreatePayloadBuilder minimumAccessLevelForWrite(final GitLabProjectTerraformStateRuleCreateMinimumAccessLevelForWrite minimumAccessLevelForWrite) {
        this.minimumAccessLevelForWrite = minimumAccessLevelForWrite;
        return this;
    }

    public GitLabProjectTerraformStateRuleCreatePayloadBuilder allowedFrom(final GitLabProjectTerraformStateRuleCreateAllowedFrom allowedFrom) {
        this.allowedFrom = allowedFrom;
        return this;
    }

    public GitLabProjectTerraformStateRuleCreatePayload build() {
        return new GitLabProjectTerraformStateRuleCreatePayload(stateName, minimumAccessLevelForWrite, allowedFrom);
    }
}
