package io.github.piotr_janczukowicz.gitlab.api.groupintegrations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupIntegrationsZentaoPayloadBuilder {

    private String url;
    private String apiUrl;
    private String apiToken;
    private String zentaoProductXid;
    private Boolean useInheritedSettings;

    private GitLabGroupIntegrationsZentaoPayloadBuilder() {}

    public static GitLabGroupIntegrationsZentaoPayloadBuilder builder() {
        return new GitLabGroupIntegrationsZentaoPayloadBuilder();
    }

    public static GitLabGroupIntegrationsZentaoPayloadBuilder builder(final GitLabGroupIntegrationsZentaoPayload from) {
        return new GitLabGroupIntegrationsZentaoPayloadBuilder()
                .url(from.url())
                .apiUrl(from.apiUrl())
                .apiToken(from.apiToken())
                .zentaoProductXid(from.zentaoProductXid())
                .useInheritedSettings(from.useInheritedSettings());
    }

    public GitLabGroupIntegrationsZentaoPayloadBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitLabGroupIntegrationsZentaoPayloadBuilder apiUrl(final String apiUrl) {
        this.apiUrl = apiUrl;
        return this;
    }

    public GitLabGroupIntegrationsZentaoPayloadBuilder apiToken(final String apiToken) {
        this.apiToken = apiToken;
        return this;
    }

    public GitLabGroupIntegrationsZentaoPayloadBuilder zentaoProductXid(final String zentaoProductXid) {
        this.zentaoProductXid = zentaoProductXid;
        return this;
    }

    public GitLabGroupIntegrationsZentaoPayloadBuilder useInheritedSettings(final Boolean useInheritedSettings) {
        this.useInheritedSettings = useInheritedSettings;
        return this;
    }

    public GitLabGroupIntegrationsZentaoPayload build() {
        return new GitLabGroupIntegrationsZentaoPayload(url, apiUrl, apiToken, zentaoProductXid, useInheritedSettings);
    }
}
