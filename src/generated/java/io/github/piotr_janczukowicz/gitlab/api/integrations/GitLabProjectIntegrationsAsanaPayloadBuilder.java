package io.github.piotr_janczukowicz.gitlab.api.integrations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectIntegrationsAsanaPayloadBuilder {

    private String apiKey;
    private String restrictToBranch;
    private Boolean pushEvents;
    private Boolean useInheritedSettings;

    private GitLabProjectIntegrationsAsanaPayloadBuilder() {}

    public static GitLabProjectIntegrationsAsanaPayloadBuilder builder() {
        return new GitLabProjectIntegrationsAsanaPayloadBuilder();
    }

    public static GitLabProjectIntegrationsAsanaPayloadBuilder builder(final GitLabProjectIntegrationsAsanaPayload from) {
        return new GitLabProjectIntegrationsAsanaPayloadBuilder()
                .apiKey(from.apiKey())
                .restrictToBranch(from.restrictToBranch())
                .pushEvents(from.pushEvents())
                .useInheritedSettings(from.useInheritedSettings());
    }

    public GitLabProjectIntegrationsAsanaPayloadBuilder apiKey(final String apiKey) {
        this.apiKey = apiKey;
        return this;
    }

    public GitLabProjectIntegrationsAsanaPayloadBuilder restrictToBranch(final String restrictToBranch) {
        this.restrictToBranch = restrictToBranch;
        return this;
    }

    public GitLabProjectIntegrationsAsanaPayloadBuilder pushEvents(final Boolean pushEvents) {
        this.pushEvents = pushEvents;
        return this;
    }

    public GitLabProjectIntegrationsAsanaPayloadBuilder useInheritedSettings(final Boolean useInheritedSettings) {
        this.useInheritedSettings = useInheritedSettings;
        return this;
    }

    public GitLabProjectIntegrationsAsanaPayload build() {
        return new GitLabProjectIntegrationsAsanaPayload(apiKey, restrictToBranch, pushEvents, useInheritedSettings);
    }
}
