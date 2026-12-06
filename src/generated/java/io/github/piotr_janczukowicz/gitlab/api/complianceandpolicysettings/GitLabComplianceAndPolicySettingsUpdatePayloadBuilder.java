package io.github.piotr_janczukowicz.gitlab.api.complianceandpolicysettings;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.json.OptionalNull;

@Generated
public final class GitLabComplianceAndPolicySettingsUpdatePayloadBuilder {

    private OptionalNull<Long> cspNamespaceId;

    private GitLabComplianceAndPolicySettingsUpdatePayloadBuilder() {}

    public static GitLabComplianceAndPolicySettingsUpdatePayloadBuilder builder() {
        return new GitLabComplianceAndPolicySettingsUpdatePayloadBuilder();
    }

    public static GitLabComplianceAndPolicySettingsUpdatePayloadBuilder builder(final GitLabComplianceAndPolicySettingsUpdatePayload from) {
        return new GitLabComplianceAndPolicySettingsUpdatePayloadBuilder()
                .cspNamespaceId(from.cspNamespaceId());
    }

    public GitLabComplianceAndPolicySettingsUpdatePayloadBuilder cspNamespaceId(final OptionalNull<Long> cspNamespaceId) {
        this.cspNamespaceId = cspNamespaceId;
        return this;
    }

    public GitLabComplianceAndPolicySettingsUpdatePayload build() {
        return new GitLabComplianceAndPolicySettingsUpdatePayload(cspNamespaceId);
    }
}
