package io.github.piotr_janczukowicz.gitlab.api.groupintegrations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupIntegrationsExternalWikiPayloadBuilder {

    private String externalWikiUrl;
    private Boolean useInheritedSettings;

    private GitLabGroupIntegrationsExternalWikiPayloadBuilder() {}

    public static GitLabGroupIntegrationsExternalWikiPayloadBuilder builder() {
        return new GitLabGroupIntegrationsExternalWikiPayloadBuilder();
    }

    public static GitLabGroupIntegrationsExternalWikiPayloadBuilder builder(final GitLabGroupIntegrationsExternalWikiPayload from) {
        return new GitLabGroupIntegrationsExternalWikiPayloadBuilder()
                .externalWikiUrl(from.externalWikiUrl())
                .useInheritedSettings(from.useInheritedSettings());
    }

    public GitLabGroupIntegrationsExternalWikiPayloadBuilder externalWikiUrl(final String externalWikiUrl) {
        this.externalWikiUrl = externalWikiUrl;
        return this;
    }

    public GitLabGroupIntegrationsExternalWikiPayloadBuilder useInheritedSettings(final Boolean useInheritedSettings) {
        this.useInheritedSettings = useInheritedSettings;
        return this;
    }

    public GitLabGroupIntegrationsExternalWikiPayload build() {
        return new GitLabGroupIntegrationsExternalWikiPayload(externalWikiUrl, useInheritedSettings);
    }
}
