package io.github.piotr_janczukowicz.gitlab.api.groupsshcertificates;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabSshCertificateBuilder {

    private Long id;
    private String title;
    private String key;
    private String fingerprint;
    private Instant createdAt;

    private GitLabSshCertificateBuilder() {}

    public static GitLabSshCertificateBuilder builder() {
        return new GitLabSshCertificateBuilder();
    }

    public static GitLabSshCertificateBuilder builder(final GitLabSshCertificate from) {
        return new GitLabSshCertificateBuilder()
                .id(from.id())
                .title(from.title())
                .key(from.key())
                .fingerprint(from.fingerprint())
                .createdAt(from.createdAt());
    }

    public GitLabSshCertificateBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabSshCertificateBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitLabSshCertificateBuilder key(final String key) {
        this.key = key;
        return this;
    }

    public GitLabSshCertificateBuilder fingerprint(final String fingerprint) {
        this.fingerprint = fingerprint;
        return this;
    }

    public GitLabSshCertificateBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabSshCertificate build() {
        return new GitLabSshCertificate(id, title, key, fingerprint, createdAt);
    }
}
