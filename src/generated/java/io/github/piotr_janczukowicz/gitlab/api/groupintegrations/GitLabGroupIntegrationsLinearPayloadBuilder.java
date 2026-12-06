package io.github.piotr_janczukowicz.gitlab.api.groupintegrations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupIntegrationsLinearPayloadBuilder {

    private String workspaceUrl;
    private Boolean pushEvents;
    private Boolean useInheritedSettings;

    private GitLabGroupIntegrationsLinearPayloadBuilder() {}

    public static GitLabGroupIntegrationsLinearPayloadBuilder builder() {
        return new GitLabGroupIntegrationsLinearPayloadBuilder();
    }

    public static GitLabGroupIntegrationsLinearPayloadBuilder builder(final GitLabGroupIntegrationsLinearPayload from) {
        return new GitLabGroupIntegrationsLinearPayloadBuilder()
                .workspaceUrl(from.workspaceUrl())
                .pushEvents(from.pushEvents())
                .useInheritedSettings(from.useInheritedSettings());
    }

    public GitLabGroupIntegrationsLinearPayloadBuilder workspaceUrl(final String workspaceUrl) {
        this.workspaceUrl = workspaceUrl;
        return this;
    }

    public GitLabGroupIntegrationsLinearPayloadBuilder pushEvents(final Boolean pushEvents) {
        this.pushEvents = pushEvents;
        return this;
    }

    public GitLabGroupIntegrationsLinearPayloadBuilder useInheritedSettings(final Boolean useInheritedSettings) {
        this.useInheritedSettings = useInheritedSettings;
        return this;
    }

    public GitLabGroupIntegrationsLinearPayload build() {
        return new GitLabGroupIntegrationsLinearPayload(workspaceUrl, pushEvents, useInheritedSettings);
    }
}
