package io.github.piotr_janczukowicz.gitlab.api.pagesdomains;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabPagesDomainCertificateBuilder {

    private String subject;
    private Boolean expired;
    private String certificate;
    private String certificateText;

    private GitLabPagesDomainCertificateBuilder() {}

    public static GitLabPagesDomainCertificateBuilder builder() {
        return new GitLabPagesDomainCertificateBuilder();
    }

    public static GitLabPagesDomainCertificateBuilder builder(final GitLabPagesDomainCertificate from) {
        return new GitLabPagesDomainCertificateBuilder()
                .subject(from.subject())
                .expired(from.expired())
                .certificate(from.certificate())
                .certificateText(from.certificateText());
    }

    public GitLabPagesDomainCertificateBuilder subject(final String subject) {
        this.subject = subject;
        return this;
    }

    public GitLabPagesDomainCertificateBuilder expired(final Boolean expired) {
        this.expired = expired;
        return this;
    }

    public GitLabPagesDomainCertificateBuilder certificate(final String certificate) {
        this.certificate = certificate;
        return this;
    }

    public GitLabPagesDomainCertificateBuilder certificateText(final String certificateText) {
        this.certificateText = certificateText;
        return this;
    }

    public GitLabPagesDomainCertificate build() {
        return new GitLabPagesDomainCertificate(subject, expired, certificate, certificateText);
    }
}
