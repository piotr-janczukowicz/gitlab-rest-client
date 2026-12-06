package io.github.piotr_janczukowicz.gitlab.api.integrations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectIntegrationsPivotaltrackerServicePayloadBuilder {

    private String token;
    private String restrictToBranch;
    private Boolean pushEvents;
    private Boolean useInheritedSettings;

    private GitLabProjectIntegrationsPivotaltrackerServicePayloadBuilder() {}

    public static GitLabProjectIntegrationsPivotaltrackerServicePayloadBuilder builder() {
        return new GitLabProjectIntegrationsPivotaltrackerServicePayloadBuilder();
    }

    public static GitLabProjectIntegrationsPivotaltrackerServicePayloadBuilder builder(final GitLabProjectIntegrationsPivotaltrackerServicePayload from) {
        return new GitLabProjectIntegrationsPivotaltrackerServicePayloadBuilder()
                .token(from.token())
                .restrictToBranch(from.restrictToBranch())
                .pushEvents(from.pushEvents())
                .useInheritedSettings(from.useInheritedSettings());
    }

    public GitLabProjectIntegrationsPivotaltrackerServicePayloadBuilder token(final String token) {
        this.token = token;
        return this;
    }

    public GitLabProjectIntegrationsPivotaltrackerServicePayloadBuilder restrictToBranch(final String restrictToBranch) {
        this.restrictToBranch = restrictToBranch;
        return this;
    }

    public GitLabProjectIntegrationsPivotaltrackerServicePayloadBuilder pushEvents(final Boolean pushEvents) {
        this.pushEvents = pushEvents;
        return this;
    }

    public GitLabProjectIntegrationsPivotaltrackerServicePayloadBuilder useInheritedSettings(final Boolean useInheritedSettings) {
        this.useInheritedSettings = useInheritedSettings;
        return this;
    }

    public GitLabProjectIntegrationsPivotaltrackerServicePayload build() {
        return new GitLabProjectIntegrationsPivotaltrackerServicePayload(token, restrictToBranch, pushEvents, useInheritedSettings);
    }
}
