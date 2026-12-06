package io.github.piotr_janczukowicz.gitlab.api.integrations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectIntegrationsZentaoPayloadBuilder {

    private String url;
    private String apiUrl;
    private String apiToken;
    private String zentaoProductXid;
    private Boolean useInheritedSettings;

    private GitLabProjectIntegrationsZentaoPayloadBuilder() {}

    public static GitLabProjectIntegrationsZentaoPayloadBuilder builder() {
        return new GitLabProjectIntegrationsZentaoPayloadBuilder();
    }

    public static GitLabProjectIntegrationsZentaoPayloadBuilder builder(final GitLabProjectIntegrationsZentaoPayload from) {
        return new GitLabProjectIntegrationsZentaoPayloadBuilder()
                .url(from.url())
                .apiUrl(from.apiUrl())
                .apiToken(from.apiToken())
                .zentaoProductXid(from.zentaoProductXid())
                .useInheritedSettings(from.useInheritedSettings());
    }

    public GitLabProjectIntegrationsZentaoPayloadBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitLabProjectIntegrationsZentaoPayloadBuilder apiUrl(final String apiUrl) {
        this.apiUrl = apiUrl;
        return this;
    }

    public GitLabProjectIntegrationsZentaoPayloadBuilder apiToken(final String apiToken) {
        this.apiToken = apiToken;
        return this;
    }

    public GitLabProjectIntegrationsZentaoPayloadBuilder zentaoProductXid(final String zentaoProductXid) {
        this.zentaoProductXid = zentaoProductXid;
        return this;
    }

    public GitLabProjectIntegrationsZentaoPayloadBuilder useInheritedSettings(final Boolean useInheritedSettings) {
        this.useInheritedSettings = useInheritedSettings;
        return this;
    }

    public GitLabProjectIntegrationsZentaoPayload build() {
        return new GitLabProjectIntegrationsZentaoPayload(url, apiUrl, apiToken, zentaoProductXid, useInheritedSettings);
    }
}
