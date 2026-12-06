package io.github.piotr_janczukowicz.gitlab.api.integrations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectIntegrationsEmailsOnPushServicePayloadBuilder {

    private Boolean sendFromCommitterEmail;
    private Boolean disableDiffs;
    private String branchesToBeNotified;
    private String recipients;
    private Boolean pushEvents;
    private Boolean tagPushEvents;
    private Boolean useInheritedSettings;

    private GitLabProjectIntegrationsEmailsOnPushServicePayloadBuilder() {}

    public static GitLabProjectIntegrationsEmailsOnPushServicePayloadBuilder builder() {
        return new GitLabProjectIntegrationsEmailsOnPushServicePayloadBuilder();
    }

    public static GitLabProjectIntegrationsEmailsOnPushServicePayloadBuilder builder(final GitLabProjectIntegrationsEmailsOnPushServicePayload from) {
        return new GitLabProjectIntegrationsEmailsOnPushServicePayloadBuilder()
                .sendFromCommitterEmail(from.sendFromCommitterEmail())
                .disableDiffs(from.disableDiffs())
                .branchesToBeNotified(from.branchesToBeNotified())
                .recipients(from.recipients())
                .pushEvents(from.pushEvents())
                .tagPushEvents(from.tagPushEvents())
                .useInheritedSettings(from.useInheritedSettings());
    }

    public GitLabProjectIntegrationsEmailsOnPushServicePayloadBuilder sendFromCommitterEmail(final Boolean sendFromCommitterEmail) {
        this.sendFromCommitterEmail = sendFromCommitterEmail;
        return this;
    }

    public GitLabProjectIntegrationsEmailsOnPushServicePayloadBuilder disableDiffs(final Boolean disableDiffs) {
        this.disableDiffs = disableDiffs;
        return this;
    }

    public GitLabProjectIntegrationsEmailsOnPushServicePayloadBuilder branchesToBeNotified(final String branchesToBeNotified) {
        this.branchesToBeNotified = branchesToBeNotified;
        return this;
    }

    public GitLabProjectIntegrationsEmailsOnPushServicePayloadBuilder recipients(final String recipients) {
        this.recipients = recipients;
        return this;
    }

    public GitLabProjectIntegrationsEmailsOnPushServicePayloadBuilder pushEvents(final Boolean pushEvents) {
        this.pushEvents = pushEvents;
        return this;
    }

    public GitLabProjectIntegrationsEmailsOnPushServicePayloadBuilder tagPushEvents(final Boolean tagPushEvents) {
        this.tagPushEvents = tagPushEvents;
        return this;
    }

    public GitLabProjectIntegrationsEmailsOnPushServicePayloadBuilder useInheritedSettings(final Boolean useInheritedSettings) {
        this.useInheritedSettings = useInheritedSettings;
        return this;
    }

    public GitLabProjectIntegrationsEmailsOnPushServicePayload build() {
        return new GitLabProjectIntegrationsEmailsOnPushServicePayload(sendFromCommitterEmail, disableDiffs, branchesToBeNotified, recipients, pushEvents, tagPushEvents, useInheritedSettings);
    }
}
