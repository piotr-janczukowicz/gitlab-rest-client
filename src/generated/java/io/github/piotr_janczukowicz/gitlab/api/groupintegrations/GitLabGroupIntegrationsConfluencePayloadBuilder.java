package io.github.piotr_janczukowicz.gitlab.api.groupintegrations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupIntegrationsConfluencePayloadBuilder {

    private String confluenceUrl;
    private Boolean useInheritedSettings;

    private GitLabGroupIntegrationsConfluencePayloadBuilder() {}

    public static GitLabGroupIntegrationsConfluencePayloadBuilder builder() {
        return new GitLabGroupIntegrationsConfluencePayloadBuilder();
    }

    public static GitLabGroupIntegrationsConfluencePayloadBuilder builder(final GitLabGroupIntegrationsConfluencePayload from) {
        return new GitLabGroupIntegrationsConfluencePayloadBuilder()
                .confluenceUrl(from.confluenceUrl())
                .useInheritedSettings(from.useInheritedSettings());
    }

    public GitLabGroupIntegrationsConfluencePayloadBuilder confluenceUrl(final String confluenceUrl) {
        this.confluenceUrl = confluenceUrl;
        return this;
    }

    public GitLabGroupIntegrationsConfluencePayloadBuilder useInheritedSettings(final Boolean useInheritedSettings) {
        this.useInheritedSettings = useInheritedSettings;
        return this;
    }

    public GitLabGroupIntegrationsConfluencePayload build() {
        return new GitLabGroupIntegrationsConfluencePayload(confluenceUrl, useInheritedSettings);
    }
}
