package io.github.piotr_janczukowicz.gitlab.api.attestations;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class AttestationsCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenSupplyChainAttestationIsCopied() {
        final GitLabSupplyChainAttestation fixture = AttestationsCatalogFixtures.supplyChainAttestation();

        assertThat(GitLabSupplyChainAttestationBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSupplyChainSigningCertificateIsCopied() {
        final GitLabSupplyChainSigningCertificate fixture = AttestationsCatalogFixtures.supplyChainSigningCertificate();

        assertThat(GitLabSupplyChainSigningCertificateBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}
