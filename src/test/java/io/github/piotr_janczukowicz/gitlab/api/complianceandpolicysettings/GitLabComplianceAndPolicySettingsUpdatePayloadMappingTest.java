package io.github.piotr_janczukowicz.gitlab.api.complianceandpolicysettings;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.test.BaseMappingTest;
import io.github.piotr_janczukowicz.json.OptionalNull;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.JsonNode;

class GitLabComplianceAndPolicySettingsUpdatePayloadMappingTest extends BaseMappingTest {

    @Test
    void encode_shouldWriteJsonNull_whenCspNamespaceIdIsOfNull() {
        final GitLabComplianceAndPolicySettingsUpdatePayload value =
                GitLabComplianceAndPolicySettingsUpdatePayloadBuilder.builder(
                                ComplianceAndPolicySettingsCatalogFixtures.complianceAndPolicySettingsUpdatePayload())
                        .cspNamespaceId(OptionalNull.ofNull())
                        .build();
        final JsonNode expected = tree("compliance-and-policy-settings-update-payload-csp-namespace-id-null.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldReadOfNull_whenCspNamespaceIdIsJsonNull() {
        final GitLabComplianceAndPolicySettingsUpdatePayload decoded = decode(
                "compliance-and-policy-settings-update-payload-csp-namespace-id-null.json",
                GitLabComplianceAndPolicySettingsUpdatePayload.class);

        assertThat(decoded.cspNamespaceId()).isEqualTo(OptionalNull.ofNull());
    }
}
