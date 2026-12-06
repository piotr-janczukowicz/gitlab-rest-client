package io.github.piotr_janczukowicz.gitlab.api.complianceandpolicysettings;

import io.github.piotr_janczukowicz.json.OptionalNull;

public final class ComplianceAndPolicySettingsCatalogFixtures {

    private ComplianceAndPolicySettingsCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabAdminSecurityPolicySetting adminSecurityPolicySetting() {
        return GitLabAdminSecurityPolicySettingBuilder.builder()
                .cspNamespaceId(3_000_000_000L)
                .build();
    }

    public static GitLabComplianceAndPolicySettingsUpdatePayload complianceAndPolicySettingsUpdatePayload() {
        return GitLabComplianceAndPolicySettingsUpdatePayloadBuilder.builder()
                .cspNamespaceId(OptionalNull.of(3_000_000_000L))
                .build();
    }
}
