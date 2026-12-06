package io.github.piotr_janczukowicz.gitlab.api.groupintegrations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupIntegrationsAsanaPayloadBuilder {

    private String apiKey;
    private String restrictToBranch;
    private Boolean pushEvents;
    private Boolean useInheritedSettings;

    private GitLabGroupIntegrationsAsanaPayloadBuilder() {}

    public static GitLabGroupIntegrationsAsanaPayloadBuilder builder() {
        return new GitLabGroupIntegrationsAsanaPayloadBuilder();
    }

    public static GitLabGroupIntegrationsAsanaPayloadBuilder builder(final GitLabGroupIntegrationsAsanaPayload from) {
        return new GitLabGroupIntegrationsAsanaPayloadBuilder()
                .apiKey(from.apiKey())
                .restrictToBranch(from.restrictToBranch())
                .pushEvents(from.pushEvents())
                .useInheritedSettings(from.useInheritedSettings());
    }

    public GitLabGroupIntegrationsAsanaPayloadBuilder apiKey(final String apiKey) {
        this.apiKey = apiKey;
        return this;
    }

    public GitLabGroupIntegrationsAsanaPayloadBuilder restrictToBranch(final String restrictToBranch) {
        this.restrictToBranch = restrictToBranch;
        return this;
    }

    public GitLabGroupIntegrationsAsanaPayloadBuilder pushEvents(final Boolean pushEvents) {
        this.pushEvents = pushEvents;
        return this;
    }

    public GitLabGroupIntegrationsAsanaPayloadBuilder useInheritedSettings(final Boolean useInheritedSettings) {
        this.useInheritedSettings = useInheritedSettings;
        return this;
    }

    public GitLabGroupIntegrationsAsanaPayload build() {
        return new GitLabGroupIntegrationsAsanaPayload(apiKey, restrictToBranch, pushEvents, useInheritedSettings);
    }
}
