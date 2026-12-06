package io.github.piotr_janczukowicz.gitlab.api.terraformstate;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabTerraformStateProtectionRuleBuilder {

    private Long id;
    private Long projectId;
    private String stateName;
    private String minimumAccessLevelForWrite;
    private String allowedFrom;

    private GitLabTerraformStateProtectionRuleBuilder() {}

    public static GitLabTerraformStateProtectionRuleBuilder builder() {
        return new GitLabTerraformStateProtectionRuleBuilder();
    }

    public static GitLabTerraformStateProtectionRuleBuilder builder(final GitLabTerraformStateProtectionRule from) {
        return new GitLabTerraformStateProtectionRuleBuilder()
                .id(from.id())
                .projectId(from.projectId())
                .stateName(from.stateName())
                .minimumAccessLevelForWrite(from.minimumAccessLevelForWrite())
                .allowedFrom(from.allowedFrom());
    }

    public GitLabTerraformStateProtectionRuleBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabTerraformStateProtectionRuleBuilder projectId(final Long projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitLabTerraformStateProtectionRuleBuilder stateName(final String stateName) {
        this.stateName = stateName;
        return this;
    }

    public GitLabTerraformStateProtectionRuleBuilder minimumAccessLevelForWrite(final String minimumAccessLevelForWrite) {
        this.minimumAccessLevelForWrite = minimumAccessLevelForWrite;
        return this;
    }

    public GitLabTerraformStateProtectionRuleBuilder allowedFrom(final String allowedFrom) {
        this.allowedFrom = allowedFrom;
        return this;
    }

    public GitLabTerraformStateProtectionRule build() {
        return new GitLabTerraformStateProtectionRule(id, projectId, stateName, minimumAccessLevelForWrite, allowedFrom);
    }
}
