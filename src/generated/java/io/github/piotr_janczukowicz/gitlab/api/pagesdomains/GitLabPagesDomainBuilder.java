package io.github.piotr_janczukowicz.gitlab.api.pagesdomains;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabPagesDomainBuilder {

    private String domain;
    private String url;
    private Boolean verified;
    private String verificationCode;
    private Instant enabledUntil;
    private Boolean autoSslEnabled;
    private GitLabPagesDomainCertificate certificate;

    private GitLabPagesDomainBuilder() {}

    public static GitLabPagesDomainBuilder builder() {
        return new GitLabPagesDomainBuilder();
    }

    public static GitLabPagesDomainBuilder builder(final GitLabPagesDomain from) {
        return new GitLabPagesDomainBuilder()
                .domain(from.domain())
                .url(from.url())
                .verified(from.verified())
                .verificationCode(from.verificationCode())
                .enabledUntil(from.enabledUntil())
                .autoSslEnabled(from.autoSslEnabled())
                .certificate(from.certificate());
    }

    public GitLabPagesDomainBuilder domain(final String domain) {
        this.domain = domain;
        return this;
    }

    public GitLabPagesDomainBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitLabPagesDomainBuilder verified(final Boolean verified) {
        this.verified = verified;
        return this;
    }

    public GitLabPagesDomainBuilder verificationCode(final String verificationCode) {
        this.verificationCode = verificationCode;
        return this;
    }

    public GitLabPagesDomainBuilder enabledUntil(final Instant enabledUntil) {
        this.enabledUntil = enabledUntil;
        return this;
    }

    public GitLabPagesDomainBuilder autoSslEnabled(final Boolean autoSslEnabled) {
        this.autoSslEnabled = autoSslEnabled;
        return this;
    }

    public GitLabPagesDomainBuilder certificate(final GitLabPagesDomainCertificate certificate) {
        this.certificate = certificate;
        return this;
    }

    public GitLabPagesDomain build() {
        return new GitLabPagesDomain(domain, url, verified, verificationCode, enabledUntil, autoSslEnabled, certificate);
    }
}
