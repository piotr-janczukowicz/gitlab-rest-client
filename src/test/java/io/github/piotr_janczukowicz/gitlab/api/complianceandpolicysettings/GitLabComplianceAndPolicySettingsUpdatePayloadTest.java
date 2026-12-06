package io.github.piotr_janczukowicz.gitlab.api.complianceandpolicysettings;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabComplianceAndPolicySettingsUpdatePayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenCspNamespaceIdIsNull() {
        final GitLabComplianceAndPolicySettingsUpdatePayloadBuilder builder =
                GitLabComplianceAndPolicySettingsUpdatePayloadBuilder.builder(
                                ComplianceAndPolicySettingsCatalogFixtures.complianceAndPolicySettingsUpdatePayload())
                        .cspNamespaceId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("cspNamespaceId");
    }
}
