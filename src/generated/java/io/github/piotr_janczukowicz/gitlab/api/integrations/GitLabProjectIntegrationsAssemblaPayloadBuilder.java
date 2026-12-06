package io.github.piotr_janczukowicz.gitlab.api.integrations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectIntegrationsAssemblaPayloadBuilder {

    private String token;
    private String subdomain;
    private Boolean pushEvents;
    private Boolean useInheritedSettings;

    private GitLabProjectIntegrationsAssemblaPayloadBuilder() {}

    public static GitLabProjectIntegrationsAssemblaPayloadBuilder builder() {
        return new GitLabProjectIntegrationsAssemblaPayloadBuilder();
    }

    public static GitLabProjectIntegrationsAssemblaPayloadBuilder builder(final GitLabProjectIntegrationsAssemblaPayload from) {
        return new GitLabProjectIntegrationsAssemblaPayloadBuilder()
                .token(from.token())
                .subdomain(from.subdomain())
                .pushEvents(from.pushEvents())
                .useInheritedSettings(from.useInheritedSettings());
    }

    public GitLabProjectIntegrationsAssemblaPayloadBuilder token(final String token) {
        this.token = token;
        return this;
    }

    public GitLabProjectIntegrationsAssemblaPayloadBuilder subdomain(final String subdomain) {
        this.subdomain = subdomain;
        return this;
    }

    public GitLabProjectIntegrationsAssemblaPayloadBuilder pushEvents(final Boolean pushEvents) {
        this.pushEvents = pushEvents;
        return this;
    }

    public GitLabProjectIntegrationsAssemblaPayloadBuilder useInheritedSettings(final Boolean useInheritedSettings) {
        this.useInheritedSettings = useInheritedSettings;
        return this;
    }

    public GitLabProjectIntegrationsAssemblaPayload build() {
        return new GitLabProjectIntegrationsAssemblaPayload(token, subdomain, pushEvents, useInheritedSettings);
    }
}
