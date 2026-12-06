package io.github.piotr_janczukowicz.gitlab.api.integrations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectIntegrationsConfluenceServicePayloadBuilder {

    private String confluenceUrl;
    private Boolean useInheritedSettings;

    private GitLabProjectIntegrationsConfluenceServicePayloadBuilder() {}

    public static GitLabProjectIntegrationsConfluenceServicePayloadBuilder builder() {
        return new GitLabProjectIntegrationsConfluenceServicePayloadBuilder();
    }

    public static GitLabProjectIntegrationsConfluenceServicePayloadBuilder builder(final GitLabProjectIntegrationsConfluenceServicePayload from) {
        return new GitLabProjectIntegrationsConfluenceServicePayloadBuilder()
                .confluenceUrl(from.confluenceUrl())
                .useInheritedSettings(from.useInheritedSettings());
    }

    public GitLabProjectIntegrationsConfluenceServicePayloadBuilder confluenceUrl(final String confluenceUrl) {
        this.confluenceUrl = confluenceUrl;
        return this;
    }

    public GitLabProjectIntegrationsConfluenceServicePayloadBuilder useInheritedSettings(final Boolean useInheritedSettings) {
        this.useInheritedSettings = useInheritedSettings;
        return this;
    }

    public GitLabProjectIntegrationsConfluenceServicePayload build() {
        return new GitLabProjectIntegrationsConfluenceServicePayload(confluenceUrl, useInheritedSettings);
    }
}
