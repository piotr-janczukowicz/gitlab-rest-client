package io.github.piotr_janczukowicz.gitlab.api.integrations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectIntegrationsConfluencePayloadBuilder {

    private String confluenceUrl;
    private Boolean useInheritedSettings;

    private GitLabProjectIntegrationsConfluencePayloadBuilder() {}

    public static GitLabProjectIntegrationsConfluencePayloadBuilder builder() {
        return new GitLabProjectIntegrationsConfluencePayloadBuilder();
    }

    public static GitLabProjectIntegrationsConfluencePayloadBuilder builder(final GitLabProjectIntegrationsConfluencePayload from) {
        return new GitLabProjectIntegrationsConfluencePayloadBuilder()
                .confluenceUrl(from.confluenceUrl())
                .useInheritedSettings(from.useInheritedSettings());
    }

    public GitLabProjectIntegrationsConfluencePayloadBuilder confluenceUrl(final String confluenceUrl) {
        this.confluenceUrl = confluenceUrl;
        return this;
    }

    public GitLabProjectIntegrationsConfluencePayloadBuilder useInheritedSettings(final Boolean useInheritedSettings) {
        this.useInheritedSettings = useInheritedSettings;
        return this;
    }

    public GitLabProjectIntegrationsConfluencePayload build() {
        return new GitLabProjectIntegrationsConfluencePayload(confluenceUrl, useInheritedSettings);
    }
}
