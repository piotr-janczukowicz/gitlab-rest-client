package io.github.piotr_janczukowicz.gitlab.api.integrations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectIntegrationsExternalWikiServicePayloadBuilder {

    private String externalWikiUrl;
    private Boolean useInheritedSettings;

    private GitLabProjectIntegrationsExternalWikiServicePayloadBuilder() {}

    public static GitLabProjectIntegrationsExternalWikiServicePayloadBuilder builder() {
        return new GitLabProjectIntegrationsExternalWikiServicePayloadBuilder();
    }

    public static GitLabProjectIntegrationsExternalWikiServicePayloadBuilder builder(final GitLabProjectIntegrationsExternalWikiServicePayload from) {
        return new GitLabProjectIntegrationsExternalWikiServicePayloadBuilder()
                .externalWikiUrl(from.externalWikiUrl())
                .useInheritedSettings(from.useInheritedSettings());
    }

    public GitLabProjectIntegrationsExternalWikiServicePayloadBuilder externalWikiUrl(final String externalWikiUrl) {
        this.externalWikiUrl = externalWikiUrl;
        return this;
    }

    public GitLabProjectIntegrationsExternalWikiServicePayloadBuilder useInheritedSettings(final Boolean useInheritedSettings) {
        this.useInheritedSettings = useInheritedSettings;
        return this;
    }

    public GitLabProjectIntegrationsExternalWikiServicePayload build() {
        return new GitLabProjectIntegrationsExternalWikiServicePayload(externalWikiUrl, useInheritedSettings);
    }
}
