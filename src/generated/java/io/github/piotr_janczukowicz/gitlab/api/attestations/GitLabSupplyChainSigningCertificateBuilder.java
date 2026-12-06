package io.github.piotr_janczukowicz.gitlab.api.attestations;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabSupplyChainSigningCertificateBuilder {

    private Long id;
    private String certificate;
    private Boolean active;
    private Instant expiresAt;
    private Instant createdAt;

    private GitLabSupplyChainSigningCertificateBuilder() {}

    public static GitLabSupplyChainSigningCertificateBuilder builder() {
        return new GitLabSupplyChainSigningCertificateBuilder();
    }

    public static GitLabSupplyChainSigningCertificateBuilder builder(final GitLabSupplyChainSigningCertificate from) {
        return new GitLabSupplyChainSigningCertificateBuilder()
                .id(from.id())
                .certificate(from.certificate())
                .active(from.active())
                .expiresAt(from.expiresAt())
                .createdAt(from.createdAt());
    }

    public GitLabSupplyChainSigningCertificateBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabSupplyChainSigningCertificateBuilder certificate(final String certificate) {
        this.certificate = certificate;
        return this;
    }

    public GitLabSupplyChainSigningCertificateBuilder active(final Boolean active) {
        this.active = active;
        return this;
    }

    public GitLabSupplyChainSigningCertificateBuilder expiresAt(final Instant expiresAt) {
        this.expiresAt = expiresAt;
        return this;
    }

    public GitLabSupplyChainSigningCertificateBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabSupplyChainSigningCertificate build() {
        return new GitLabSupplyChainSigningCertificate(id, certificate, active, expiresAt, createdAt);
    }
}
