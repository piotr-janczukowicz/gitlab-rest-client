package io.github.piotr_janczukowicz.gitlab.api.integrations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectIntegrationsAssemblaServicePayloadBuilder {

    private String token;
    private String subdomain;
    private Boolean pushEvents;
    private Boolean useInheritedSettings;

    private GitLabProjectIntegrationsAssemblaServicePayloadBuilder() {}

    public static GitLabProjectIntegrationsAssemblaServicePayloadBuilder builder() {
        return new GitLabProjectIntegrationsAssemblaServicePayloadBuilder();
    }

    public static GitLabProjectIntegrationsAssemblaServicePayloadBuilder builder(final GitLabProjectIntegrationsAssemblaServicePayload from) {
        return new GitLabProjectIntegrationsAssemblaServicePayloadBuilder()
                .token(from.token())
                .subdomain(from.subdomain())
                .pushEvents(from.pushEvents())
                .useInheritedSettings(from.useInheritedSettings());
    }

    public GitLabProjectIntegrationsAssemblaServicePayloadBuilder token(final String token) {
        this.token = token;
        return this;
    }

    public GitLabProjectIntegrationsAssemblaServicePayloadBuilder subdomain(final String subdomain) {
        this.subdomain = subdomain;
        return this;
    }

    public GitLabProjectIntegrationsAssemblaServicePayloadBuilder pushEvents(final Boolean pushEvents) {
        this.pushEvents = pushEvents;
        return this;
    }

    public GitLabProjectIntegrationsAssemblaServicePayloadBuilder useInheritedSettings(final Boolean useInheritedSettings) {
        this.useInheritedSettings = useInheritedSettings;
        return this;
    }

    public GitLabProjectIntegrationsAssemblaServicePayload build() {
        return new GitLabProjectIntegrationsAssemblaServicePayload(token, subdomain, pushEvents, useInheritedSettings);
    }
}
