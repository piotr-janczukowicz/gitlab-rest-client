package io.github.piotr_janczukowicz.gitlab.api.integrations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectIntegrationsZentaoServicePayloadBuilder {

    private String url;
    private String apiUrl;
    private String apiToken;
    private String zentaoProductXid;
    private Boolean useInheritedSettings;

    private GitLabProjectIntegrationsZentaoServicePayloadBuilder() {}

    public static GitLabProjectIntegrationsZentaoServicePayloadBuilder builder() {
        return new GitLabProjectIntegrationsZentaoServicePayloadBuilder();
    }

    public static GitLabProjectIntegrationsZentaoServicePayloadBuilder builder(final GitLabProjectIntegrationsZentaoServicePayload from) {
        return new GitLabProjectIntegrationsZentaoServicePayloadBuilder()
                .url(from.url())
                .apiUrl(from.apiUrl())
                .apiToken(from.apiToken())
                .zentaoProductXid(from.zentaoProductXid())
                .useInheritedSettings(from.useInheritedSettings());
    }

    public GitLabProjectIntegrationsZentaoServicePayloadBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitLabProjectIntegrationsZentaoServicePayloadBuilder apiUrl(final String apiUrl) {
        this.apiUrl = apiUrl;
        return this;
    }

    public GitLabProjectIntegrationsZentaoServicePayloadBuilder apiToken(final String apiToken) {
        this.apiToken = apiToken;
        return this;
    }

    public GitLabProjectIntegrationsZentaoServicePayloadBuilder zentaoProductXid(final String zentaoProductXid) {
        this.zentaoProductXid = zentaoProductXid;
        return this;
    }

    public GitLabProjectIntegrationsZentaoServicePayloadBuilder useInheritedSettings(final Boolean useInheritedSettings) {
        this.useInheritedSettings = useInheritedSettings;
        return this;
    }

    public GitLabProjectIntegrationsZentaoServicePayload build() {
        return new GitLabProjectIntegrationsZentaoServicePayload(url, apiUrl, apiToken, zentaoProductXid, useInheritedSettings);
    }
}
