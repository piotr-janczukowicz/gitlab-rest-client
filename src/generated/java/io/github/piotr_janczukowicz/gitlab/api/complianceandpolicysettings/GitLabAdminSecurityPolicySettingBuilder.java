package io.github.piotr_janczukowicz.gitlab.api.complianceandpolicysettings;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabAdminSecurityPolicySettingBuilder {

    private Long cspNamespaceId;

    private GitLabAdminSecurityPolicySettingBuilder() {}

    public static GitLabAdminSecurityPolicySettingBuilder builder() {
        return new GitLabAdminSecurityPolicySettingBuilder();
    }

    public static GitLabAdminSecurityPolicySettingBuilder builder(final GitLabAdminSecurityPolicySetting from) {
        return new GitLabAdminSecurityPolicySettingBuilder()
                .cspNamespaceId(from.cspNamespaceId());
    }

    public GitLabAdminSecurityPolicySettingBuilder cspNamespaceId(final Long cspNamespaceId) {
        this.cspNamespaceId = cspNamespaceId;
        return this;
    }

    public GitLabAdminSecurityPolicySetting build() {
        return new GitLabAdminSecurityPolicySetting(cspNamespaceId);
    }
}
