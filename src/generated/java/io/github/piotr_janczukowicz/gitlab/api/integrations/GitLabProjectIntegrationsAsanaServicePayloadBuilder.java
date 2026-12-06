package io.github.piotr_janczukowicz.gitlab.api.integrations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectIntegrationsAsanaServicePayloadBuilder {

    private String apiKey;
    private String restrictToBranch;
    private Boolean pushEvents;
    private Boolean useInheritedSettings;

    private GitLabProjectIntegrationsAsanaServicePayloadBuilder() {}

    public static GitLabProjectIntegrationsAsanaServicePayloadBuilder builder() {
        return new GitLabProjectIntegrationsAsanaServicePayloadBuilder();
    }

    public static GitLabProjectIntegrationsAsanaServicePayloadBuilder builder(final GitLabProjectIntegrationsAsanaServicePayload from) {
        return new GitLabProjectIntegrationsAsanaServicePayloadBuilder()
                .apiKey(from.apiKey())
                .restrictToBranch(from.restrictToBranch())
                .pushEvents(from.pushEvents())
                .useInheritedSettings(from.useInheritedSettings());
    }

    public GitLabProjectIntegrationsAsanaServicePayloadBuilder apiKey(final String apiKey) {
        this.apiKey = apiKey;
        return this;
    }

    public GitLabProjectIntegrationsAsanaServicePayloadBuilder restrictToBranch(final String restrictToBranch) {
        this.restrictToBranch = restrictToBranch;
        return this;
    }

    public GitLabProjectIntegrationsAsanaServicePayloadBuilder pushEvents(final Boolean pushEvents) {
        this.pushEvents = pushEvents;
        return this;
    }

    public GitLabProjectIntegrationsAsanaServicePayloadBuilder useInheritedSettings(final Boolean useInheritedSettings) {
        this.useInheritedSettings = useInheritedSettings;
        return this;
    }

    public GitLabProjectIntegrationsAsanaServicePayload build() {
        return new GitLabProjectIntegrationsAsanaServicePayload(apiKey, restrictToBranch, pushEvents, useInheritedSettings);
    }
}
