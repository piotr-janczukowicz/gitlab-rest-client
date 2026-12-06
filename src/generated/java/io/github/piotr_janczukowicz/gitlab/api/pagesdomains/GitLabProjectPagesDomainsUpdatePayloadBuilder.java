package io.github.piotr_janczukowicz.gitlab.api.pagesdomains;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectPagesDomainsUpdatePayloadBuilder {

    private String certificate;
    private String key;
    private Boolean autoSslEnabled;

    private GitLabProjectPagesDomainsUpdatePayloadBuilder() {}

    public static GitLabProjectPagesDomainsUpdatePayloadBuilder builder() {
        return new GitLabProjectPagesDomainsUpdatePayloadBuilder();
    }

    public static GitLabProjectPagesDomainsUpdatePayloadBuilder builder(final GitLabProjectPagesDomainsUpdatePayload from) {
        return new GitLabProjectPagesDomainsUpdatePayloadBuilder()
                .certificate(from.certificate())
                .key(from.key())
                .autoSslEnabled(from.autoSslEnabled());
    }

    public GitLabProjectPagesDomainsUpdatePayloadBuilder certificate(final String certificate) {
        this.certificate = certificate;
        return this;
    }

    public GitLabProjectPagesDomainsUpdatePayloadBuilder key(final String key) {
        this.key = key;
        return this;
    }

    public GitLabProjectPagesDomainsUpdatePayloadBuilder autoSslEnabled(final Boolean autoSslEnabled) {
        this.autoSslEnabled = autoSslEnabled;
        return this;
    }

    public GitLabProjectPagesDomainsUpdatePayload build() {
        return new GitLabProjectPagesDomainsUpdatePayload(certificate, key, autoSslEnabled);
    }
}
