package io.github.piotr_janczukowicz.gitlab.api.pagesdomains;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectPagesDomainsCreatePayloadBuilder {

    private String domain;
    private String certificate;
    private String key;
    private Boolean autoSslEnabled;
    private String userProvidedCertificate;
    private String userProvidedKey;

    private GitLabProjectPagesDomainsCreatePayloadBuilder() {}

    public static GitLabProjectPagesDomainsCreatePayloadBuilder builder() {
        return new GitLabProjectPagesDomainsCreatePayloadBuilder();
    }

    public static GitLabProjectPagesDomainsCreatePayloadBuilder builder(final GitLabProjectPagesDomainsCreatePayload from) {
        return new GitLabProjectPagesDomainsCreatePayloadBuilder()
                .domain(from.domain())
                .certificate(from.certificate())
                .key(from.key())
                .autoSslEnabled(from.autoSslEnabled())
                .userProvidedCertificate(from.userProvidedCertificate())
                .userProvidedKey(from.userProvidedKey());
    }

    public GitLabProjectPagesDomainsCreatePayloadBuilder domain(final String domain) {
        this.domain = domain;
        return this;
    }

    public GitLabProjectPagesDomainsCreatePayloadBuilder certificate(final String certificate) {
        this.certificate = certificate;
        return this;
    }

    public GitLabProjectPagesDomainsCreatePayloadBuilder key(final String key) {
        this.key = key;
        return this;
    }

    public GitLabProjectPagesDomainsCreatePayloadBuilder autoSslEnabled(final Boolean autoSslEnabled) {
        this.autoSslEnabled = autoSslEnabled;
        return this;
    }

    public GitLabProjectPagesDomainsCreatePayloadBuilder userProvidedCertificate(final String userProvidedCertificate) {
        this.userProvidedCertificate = userProvidedCertificate;
        return this;
    }

    public GitLabProjectPagesDomainsCreatePayloadBuilder userProvidedKey(final String userProvidedKey) {
        this.userProvidedKey = userProvidedKey;
        return this;
    }

    public GitLabProjectPagesDomainsCreatePayload build() {
        return new GitLabProjectPagesDomainsCreatePayload(domain, certificate, key, autoSslEnabled, userProvidedCertificate, userProvidedKey);
    }
}
