package io.github.piotr_janczukowicz.gitlab.api.complianceandpolicysettings;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class ComplianceAndPolicySettingsCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenAdminSecurityPolicySettingIsCopied() {
        final GitLabAdminSecurityPolicySetting fixture =
                ComplianceAndPolicySettingsCatalogFixtures.adminSecurityPolicySetting();

        assertThat(GitLabAdminSecurityPolicySettingBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenComplianceAndPolicySettingsUpdatePayloadIsCopied() {
        final GitLabComplianceAndPolicySettingsUpdatePayload fixture =
                ComplianceAndPolicySettingsCatalogFixtures.complianceAndPolicySettingsUpdatePayload();

        assertThat(GitLabComplianceAndPolicySettingsUpdatePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
