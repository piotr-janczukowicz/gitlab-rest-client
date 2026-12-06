package io.github.piotr_janczukowicz.gitlab.api.integrations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectIntegrationsLinearPayloadBuilder {

    private String workspaceUrl;
    private Boolean pushEvents;
    private Boolean useInheritedSettings;

    private GitLabProjectIntegrationsLinearPayloadBuilder() {}

    public static GitLabProjectIntegrationsLinearPayloadBuilder builder() {
        return new GitLabProjectIntegrationsLinearPayloadBuilder();
    }

    public static GitLabProjectIntegrationsLinearPayloadBuilder builder(final GitLabProjectIntegrationsLinearPayload from) {
        return new GitLabProjectIntegrationsLinearPayloadBuilder()
                .workspaceUrl(from.workspaceUrl())
                .pushEvents(from.pushEvents())
                .useInheritedSettings(from.useInheritedSettings());
    }

    public GitLabProjectIntegrationsLinearPayloadBuilder workspaceUrl(final String workspaceUrl) {
        this.workspaceUrl = workspaceUrl;
        return this;
    }

    public GitLabProjectIntegrationsLinearPayloadBuilder pushEvents(final Boolean pushEvents) {
        this.pushEvents = pushEvents;
        return this;
    }

    public GitLabProjectIntegrationsLinearPayloadBuilder useInheritedSettings(final Boolean useInheritedSettings) {
        this.useInheritedSettings = useInheritedSettings;
        return this;
    }

    public GitLabProjectIntegrationsLinearPayload build() {
        return new GitLabProjectIntegrationsLinearPayload(workspaceUrl, pushEvents, useInheritedSettings);
    }
}
