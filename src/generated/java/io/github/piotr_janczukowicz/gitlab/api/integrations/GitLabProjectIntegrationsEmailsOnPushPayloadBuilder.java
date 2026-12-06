package io.github.piotr_janczukowicz.gitlab.api.integrations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectIntegrationsEmailsOnPushPayloadBuilder {

    private Boolean sendFromCommitterEmail;
    private Boolean disableDiffs;
    private String branchesToBeNotified;
    private String recipients;
    private Boolean pushEvents;
    private Boolean tagPushEvents;
    private Boolean useInheritedSettings;

    private GitLabProjectIntegrationsEmailsOnPushPayloadBuilder() {}

    public static GitLabProjectIntegrationsEmailsOnPushPayloadBuilder builder() {
        return new GitLabProjectIntegrationsEmailsOnPushPayloadBuilder();
    }

    public static GitLabProjectIntegrationsEmailsOnPushPayloadBuilder builder(final GitLabProjectIntegrationsEmailsOnPushPayload from) {
        return new GitLabProjectIntegrationsEmailsOnPushPayloadBuilder()
                .sendFromCommitterEmail(from.sendFromCommitterEmail())
                .disableDiffs(from.disableDiffs())
                .branchesToBeNotified(from.branchesToBeNotified())
                .recipients(from.recipients())
                .pushEvents(from.pushEvents())
                .tagPushEvents(from.tagPushEvents())
                .useInheritedSettings(from.useInheritedSettings());
    }

    public GitLabProjectIntegrationsEmailsOnPushPayloadBuilder sendFromCommitterEmail(final Boolean sendFromCommitterEmail) {
        this.sendFromCommitterEmail = sendFromCommitterEmail;
        return this;
    }

    public GitLabProjectIntegrationsEmailsOnPushPayloadBuilder disableDiffs(final Boolean disableDiffs) {
        this.disableDiffs = disableDiffs;
        return this;
    }

    public GitLabProjectIntegrationsEmailsOnPushPayloadBuilder branchesToBeNotified(final String branchesToBeNotified) {
        this.branchesToBeNotified = branchesToBeNotified;
        return this;
    }

    public GitLabProjectIntegrationsEmailsOnPushPayloadBuilder recipients(final String recipients) {
        this.recipients = recipients;
        return this;
    }

    public GitLabProjectIntegrationsEmailsOnPushPayloadBuilder pushEvents(final Boolean pushEvents) {
        this.pushEvents = pushEvents;
        return this;
    }

    public GitLabProjectIntegrationsEmailsOnPushPayloadBuilder tagPushEvents(final Boolean tagPushEvents) {
        this.tagPushEvents = tagPushEvents;
        return this;
    }

    public GitLabProjectIntegrationsEmailsOnPushPayloadBuilder useInheritedSettings(final Boolean useInheritedSettings) {
        this.useInheritedSettings = useInheritedSettings;
        return this;
    }

    public GitLabProjectIntegrationsEmailsOnPushPayload build() {
        return new GitLabProjectIntegrationsEmailsOnPushPayload(sendFromCommitterEmail, disableDiffs, branchesToBeNotified, recipients, pushEvents, tagPushEvents, useInheritedSettings);
    }
}
