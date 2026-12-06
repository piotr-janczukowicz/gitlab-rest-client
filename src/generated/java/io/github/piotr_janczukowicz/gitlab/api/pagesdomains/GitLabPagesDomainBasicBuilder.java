package io.github.piotr_janczukowicz.gitlab.api.pagesdomains;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabPagesDomainBasicBuilder {

    private String domain;
    private String url;
    private Long projectId;
    private Boolean verified;
    private String verificationCode;
    private Instant enabledUntil;
    private Boolean autoSslEnabled;
    private GitLabPagesDomainCertificateExpiration certificateExpiration;

    private GitLabPagesDomainBasicBuilder() {}

    public static GitLabPagesDomainBasicBuilder builder() {
        return new GitLabPagesDomainBasicBuilder();
    }

    public static GitLabPagesDomainBasicBuilder builder(final GitLabPagesDomainBasic from) {
        return new GitLabPagesDomainBasicBuilder()
                .domain(from.domain())
                .url(from.url())
                .projectId(from.projectId())
                .verified(from.verified())
                .verificationCode(from.verificationCode())
                .enabledUntil(from.enabledUntil())
                .autoSslEnabled(from.autoSslEnabled())
                .certificateExpiration(from.certificateExpiration());
    }

    public GitLabPagesDomainBasicBuilder domain(final String domain) {
        this.domain = domain;
        return this;
    }

    public GitLabPagesDomainBasicBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitLabPagesDomainBasicBuilder projectId(final Long projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitLabPagesDomainBasicBuilder verified(final Boolean verified) {
        this.verified = verified;
        return this;
    }

    public GitLabPagesDomainBasicBuilder verificationCode(final String verificationCode) {
        this.verificationCode = verificationCode;
        return this;
    }

    public GitLabPagesDomainBasicBuilder enabledUntil(final Instant enabledUntil) {
        this.enabledUntil = enabledUntil;
        return this;
    }

    public GitLabPagesDomainBasicBuilder autoSslEnabled(final Boolean autoSslEnabled) {
        this.autoSslEnabled = autoSslEnabled;
        return this;
    }

    public GitLabPagesDomainBasicBuilder certificateExpiration(final GitLabPagesDomainCertificateExpiration certificateExpiration) {
        this.certificateExpiration = certificateExpiration;
        return this;
    }

    public GitLabPagesDomainBasic build() {
        return new GitLabPagesDomainBasic(domain, url, projectId, verified, verificationCode, enabledUntil, autoSslEnabled, certificateExpiration);
    }
}
