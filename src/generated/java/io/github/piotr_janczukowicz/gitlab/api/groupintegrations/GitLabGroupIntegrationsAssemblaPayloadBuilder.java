package io.github.piotr_janczukowicz.gitlab.api.groupintegrations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupIntegrationsAssemblaPayloadBuilder {

    private String token;
    private String subdomain;
    private Boolean pushEvents;
    private Boolean useInheritedSettings;

    private GitLabGroupIntegrationsAssemblaPayloadBuilder() {}

    public static GitLabGroupIntegrationsAssemblaPayloadBuilder builder() {
        return new GitLabGroupIntegrationsAssemblaPayloadBuilder();
    }

    public static GitLabGroupIntegrationsAssemblaPayloadBuilder builder(final GitLabGroupIntegrationsAssemblaPayload from) {
        return new GitLabGroupIntegrationsAssemblaPayloadBuilder()
                .token(from.token())
                .subdomain(from.subdomain())
                .pushEvents(from.pushEvents())
                .useInheritedSettings(from.useInheritedSettings());
    }

    public GitLabGroupIntegrationsAssemblaPayloadBuilder token(final String token) {
        this.token = token;
        return this;
    }

    public GitLabGroupIntegrationsAssemblaPayloadBuilder subdomain(final String subdomain) {
        this.subdomain = subdomain;
        return this;
    }

    public GitLabGroupIntegrationsAssemblaPayloadBuilder pushEvents(final Boolean pushEvents) {
        this.pushEvents = pushEvents;
        return this;
    }

    public GitLabGroupIntegrationsAssemblaPayloadBuilder useInheritedSettings(final Boolean useInheritedSettings) {
        this.useInheritedSettings = useInheritedSettings;
        return this;
    }

    public GitLabGroupIntegrationsAssemblaPayload build() {
        return new GitLabGroupIntegrationsAssemblaPayload(token, subdomain, pushEvents, useInheritedSettings);
    }
}
