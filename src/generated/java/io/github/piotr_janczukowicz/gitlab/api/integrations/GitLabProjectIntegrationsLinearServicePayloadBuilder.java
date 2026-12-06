package io.github.piotr_janczukowicz.gitlab.api.integrations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectIntegrationsLinearServicePayloadBuilder {

    private String workspaceUrl;
    private Boolean pushEvents;
    private Boolean useInheritedSettings;

    private GitLabProjectIntegrationsLinearServicePayloadBuilder() {}

    public static GitLabProjectIntegrationsLinearServicePayloadBuilder builder() {
        return new GitLabProjectIntegrationsLinearServicePayloadBuilder();
    }

    public static GitLabProjectIntegrationsLinearServicePayloadBuilder builder(final GitLabProjectIntegrationsLinearServicePayload from) {
        return new GitLabProjectIntegrationsLinearServicePayloadBuilder()
                .workspaceUrl(from.workspaceUrl())
                .pushEvents(from.pushEvents())
                .useInheritedSettings(from.useInheritedSettings());
    }

    public GitLabProjectIntegrationsLinearServicePayloadBuilder workspaceUrl(final String workspaceUrl) {
        this.workspaceUrl = workspaceUrl;
        return this;
    }

    public GitLabProjectIntegrationsLinearServicePayloadBuilder pushEvents(final Boolean pushEvents) {
        this.pushEvents = pushEvents;
        return this;
    }

    public GitLabProjectIntegrationsLinearServicePayloadBuilder useInheritedSettings(final Boolean useInheritedSettings) {
        this.useInheritedSettings = useInheritedSettings;
        return this;
    }

    public GitLabProjectIntegrationsLinearServicePayload build() {
        return new GitLabProjectIntegrationsLinearServicePayload(workspaceUrl, pushEvents, useInheritedSettings);
    }
}
