package io.github.piotr_janczukowicz.gitlab.api.attestations;

import java.time.Instant;

public final class AttestationsCatalogFixtures {

    private AttestationsCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabSupplyChainAttestation supplyChainAttestation() {
        return GitLabSupplyChainAttestationBuilder.builder()
                .id(3_000_000_000L)
                .iid(3_000_000_000L)
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .expireAt(Instant.parse("2026-01-01T00:00:00Z"))
                .projectId(3_000_000_000L)
                .buildId(3_000_000_000L)
                .status("success")
                .predicateKind("provenance")
                .predicateType("https://slsa.dev/provenance/v1")
                .subjectDigest("5db1fee4b5703808c48078a76768b155b421b210c0761cd6a5d223f4d99f1eaa")
                .signingMethod(GitLabSupplyChainAttestationSigningMethod.SIGSTORE)
                .downloadUrl("download_url")
                .build();
    }

    public static GitLabSupplyChainSigningCertificate supplyChainSigningCertificate() {
        return GitLabSupplyChainSigningCertificateBuilder.builder()
                .id(3_000_000_000L)
                .certificate("-----BEGIN CERTIFICATE-----\nMIIBszCCAVqgAwIBAgIUJ...\n-----END CERTIFICATE-----\n")
                .active(true)
                .expiresAt(Instant.parse("2026-01-01T00:00:00Z"))
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }
}
