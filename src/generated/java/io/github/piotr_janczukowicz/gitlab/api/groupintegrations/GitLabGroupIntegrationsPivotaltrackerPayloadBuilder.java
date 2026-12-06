package io.github.piotr_janczukowicz.gitlab.api.groupintegrations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupIntegrationsPivotaltrackerPayloadBuilder {

    private String token;
    private String restrictToBranch;
    private Boolean pushEvents;
    private Boolean useInheritedSettings;

    private GitLabGroupIntegrationsPivotaltrackerPayloadBuilder() {}

    public static GitLabGroupIntegrationsPivotaltrackerPayloadBuilder builder() {
        return new GitLabGroupIntegrationsPivotaltrackerPayloadBuilder();
    }

    public static GitLabGroupIntegrationsPivotaltrackerPayloadBuilder builder(final GitLabGroupIntegrationsPivotaltrackerPayload from) {
        return new GitLabGroupIntegrationsPivotaltrackerPayloadBuilder()
                .token(from.token())
                .restrictToBranch(from.restrictToBranch())
                .pushEvents(from.pushEvents())
                .useInheritedSettings(from.useInheritedSettings());
    }

    public GitLabGroupIntegrationsPivotaltrackerPayloadBuilder token(final String token) {
        this.token = token;
        return this;
    }

    public GitLabGroupIntegrationsPivotaltrackerPayloadBuilder restrictToBranch(final String restrictToBranch) {
        this.restrictToBranch = restrictToBranch;
        return this;
    }

    public GitLabGroupIntegrationsPivotaltrackerPayloadBuilder pushEvents(final Boolean pushEvents) {
        this.pushEvents = pushEvents;
        return this;
    }

    public GitLabGroupIntegrationsPivotaltrackerPayloadBuilder useInheritedSettings(final Boolean useInheritedSettings) {
        this.useInheritedSettings = useInheritedSettings;
        return this;
    }

    public GitLabGroupIntegrationsPivotaltrackerPayload build() {
        return new GitLabGroupIntegrationsPivotaltrackerPayload(token, restrictToBranch, pushEvents, useInheritedSettings);
    }
}
