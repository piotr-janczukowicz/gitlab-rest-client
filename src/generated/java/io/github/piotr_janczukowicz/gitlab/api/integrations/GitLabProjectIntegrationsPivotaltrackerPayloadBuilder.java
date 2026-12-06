package io.github.piotr_janczukowicz.gitlab.api.integrations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectIntegrationsPivotaltrackerPayloadBuilder {

    private String token;
    private String restrictToBranch;
    private Boolean pushEvents;
    private Boolean useInheritedSettings;

    private GitLabProjectIntegrationsPivotaltrackerPayloadBuilder() {}

    public static GitLabProjectIntegrationsPivotaltrackerPayloadBuilder builder() {
        return new GitLabProjectIntegrationsPivotaltrackerPayloadBuilder();
    }

    public static GitLabProjectIntegrationsPivotaltrackerPayloadBuilder builder(final GitLabProjectIntegrationsPivotaltrackerPayload from) {
        return new GitLabProjectIntegrationsPivotaltrackerPayloadBuilder()
                .token(from.token())
                .restrictToBranch(from.restrictToBranch())
                .pushEvents(from.pushEvents())
                .useInheritedSettings(from.useInheritedSettings());
    }

    public GitLabProjectIntegrationsPivotaltrackerPayloadBuilder token(final String token) {
        this.token = token;
        return this;
    }

    public GitLabProjectIntegrationsPivotaltrackerPayloadBuilder restrictToBranch(final String restrictToBranch) {
        this.restrictToBranch = restrictToBranch;
        return this;
    }

    public GitLabProjectIntegrationsPivotaltrackerPayloadBuilder pushEvents(final Boolean pushEvents) {
        this.pushEvents = pushEvents;
        return this;
    }

    public GitLabProjectIntegrationsPivotaltrackerPayloadBuilder useInheritedSettings(final Boolean useInheritedSettings) {
        this.useInheritedSettings = useInheritedSettings;
        return this;
    }

    public GitLabProjectIntegrationsPivotaltrackerPayload build() {
        return new GitLabProjectIntegrationsPivotaltrackerPayload(token, restrictToBranch, pushEvents, useInheritedSettings);
    }
}
