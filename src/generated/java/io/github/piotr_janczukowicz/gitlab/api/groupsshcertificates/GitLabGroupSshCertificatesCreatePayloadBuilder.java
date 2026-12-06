package io.github.piotr_janczukowicz.gitlab.api.groupsshcertificates;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupSshCertificatesCreatePayloadBuilder {

    private String title;
    private String key;

    private GitLabGroupSshCertificatesCreatePayloadBuilder() {}

    public static GitLabGroupSshCertificatesCreatePayloadBuilder builder() {
        return new GitLabGroupSshCertificatesCreatePayloadBuilder();
    }

    public static GitLabGroupSshCertificatesCreatePayloadBuilder builder(final GitLabGroupSshCertificatesCreatePayload from) {
        return new GitLabGroupSshCertificatesCreatePayloadBuilder()
                .title(from.title())
                .key(from.key());
    }

    public GitLabGroupSshCertificatesCreatePayloadBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitLabGroupSshCertificatesCreatePayloadBuilder key(final String key) {
        this.key = key;
        return this;
    }

    public GitLabGroupSshCertificatesCreatePayload build() {
        return new GitLabGroupSshCertificatesCreatePayload(title, key);
    }
}
