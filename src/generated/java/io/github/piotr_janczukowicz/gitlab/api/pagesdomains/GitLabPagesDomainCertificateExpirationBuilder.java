package io.github.piotr_janczukowicz.gitlab.api.pagesdomains;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabPagesDomainCertificateExpirationBuilder {

    private Boolean expired;
    private Instant expiration;

    private GitLabPagesDomainCertificateExpirationBuilder() {}

    public static GitLabPagesDomainCertificateExpirationBuilder builder() {
        return new GitLabPagesDomainCertificateExpirationBuilder();
    }

    public static GitLabPagesDomainCertificateExpirationBuilder builder(final GitLabPagesDomainCertificateExpiration from) {
        return new GitLabPagesDomainCertificateExpirationBuilder()
                .expired(from.expired())
                .expiration(from.expiration());
    }

    public GitLabPagesDomainCertificateExpirationBuilder expired(final Boolean expired) {
        this.expired = expired;
        return this;
    }

    public GitLabPagesDomainCertificateExpirationBuilder expiration(final Instant expiration) {
        this.expiration = expiration;
        return this;
    }

    public GitLabPagesDomainCertificateExpiration build() {
        return new GitLabPagesDomainCertificateExpiration(expired, expiration);
    }
}
