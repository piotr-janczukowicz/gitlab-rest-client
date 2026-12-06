package io.github.piotr_janczukowicz.gitlab.api.softwarecompositionanalysis;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class SoftwareCompositionAnalysisCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenSecurityVulnerabilityScanningSbomScanIsCopied() {
        final GitLabSecurityVulnerabilityScanningSbomScan fixture =
                SoftwareCompositionAnalysisCatalogFixtures.securityVulnerabilityScanningSbomScan();

        assertThat(GitLabSecurityVulnerabilityScanningSbomScanBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSoftwareCompositionAnalysisAuthorizePayloadIsCopied() {
        final GitLabSoftwareCompositionAnalysisAuthorizePayload fixture =
                SoftwareCompositionAnalysisCatalogFixtures.softwareCompositionAnalysisAuthorizePayload();

        assertThat(GitLabSoftwareCompositionAnalysisAuthorizePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSoftwareCompositionAnalysisCreateBySbomDigestPayloadIsCopied() {
        final GitLabSoftwareCompositionAnalysisCreateBySbomDigestPayload fixture =
                SoftwareCompositionAnalysisCatalogFixtures.softwareCompositionAnalysisCreateBySbomDigestPayload();

        assertThat(GitLabSoftwareCompositionAnalysisCreateBySbomDigestPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
