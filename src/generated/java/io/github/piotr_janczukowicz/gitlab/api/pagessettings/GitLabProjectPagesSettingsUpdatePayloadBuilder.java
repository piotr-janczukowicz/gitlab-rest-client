package io.github.piotr_janczukowicz.gitlab.api.pagessettings;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectPagesSettingsUpdatePayloadBuilder {

    private Boolean pagesUniqueDomainEnabled;
    private Boolean pagesHttpsOnly;
    private String pagesPrimaryDomain;

    private GitLabProjectPagesSettingsUpdatePayloadBuilder() {}

    public static GitLabProjectPagesSettingsUpdatePayloadBuilder builder() {
        return new GitLabProjectPagesSettingsUpdatePayloadBuilder();
    }

    public static GitLabProjectPagesSettingsUpdatePayloadBuilder builder(final GitLabProjectPagesSettingsUpdatePayload from) {
        return new GitLabProjectPagesSettingsUpdatePayloadBuilder()
                .pagesUniqueDomainEnabled(from.pagesUniqueDomainEnabled())
                .pagesHttpsOnly(from.pagesHttpsOnly())
                .pagesPrimaryDomain(from.pagesPrimaryDomain());
    }

    public GitLabProjectPagesSettingsUpdatePayloadBuilder pagesUniqueDomainEnabled(final Boolean pagesUniqueDomainEnabled) {
        this.pagesUniqueDomainEnabled = pagesUniqueDomainEnabled;
        return this;
    }

    public GitLabProjectPagesSettingsUpdatePayloadBuilder pagesHttpsOnly(final Boolean pagesHttpsOnly) {
        this.pagesHttpsOnly = pagesHttpsOnly;
        return this;
    }

    public GitLabProjectPagesSettingsUpdatePayloadBuilder pagesPrimaryDomain(final String pagesPrimaryDomain) {
        this.pagesPrimaryDomain = pagesPrimaryDomain;
        return this;
    }

    public GitLabProjectPagesSettingsUpdatePayload build() {
        return new GitLabProjectPagesSettingsUpdatePayload(pagesUniqueDomainEnabled, pagesHttpsOnly, pagesPrimaryDomain);
    }
}
