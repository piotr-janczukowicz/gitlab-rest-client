package io.github.piotr_janczukowicz.gitlab.api.integrations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectIntegrationsExternalWikiPayloadBuilder {

    private String externalWikiUrl;
    private Boolean useInheritedSettings;

    private GitLabProjectIntegrationsExternalWikiPayloadBuilder() {}

    public static GitLabProjectIntegrationsExternalWikiPayloadBuilder builder() {
        return new GitLabProjectIntegrationsExternalWikiPayloadBuilder();
    }

    public static GitLabProjectIntegrationsExternalWikiPayloadBuilder builder(final GitLabProjectIntegrationsExternalWikiPayload from) {
        return new GitLabProjectIntegrationsExternalWikiPayloadBuilder()
                .externalWikiUrl(from.externalWikiUrl())
                .useInheritedSettings(from.useInheritedSettings());
    }

    public GitLabProjectIntegrationsExternalWikiPayloadBuilder externalWikiUrl(final String externalWikiUrl) {
        this.externalWikiUrl = externalWikiUrl;
        return this;
    }

    public GitLabProjectIntegrationsExternalWikiPayloadBuilder useInheritedSettings(final Boolean useInheritedSettings) {
        this.useInheritedSettings = useInheritedSettings;
        return this;
    }

    public GitLabProjectIntegrationsExternalWikiPayload build() {
        return new GitLabProjectIntegrationsExternalWikiPayload(externalWikiUrl, useInheritedSettings);
    }
}
