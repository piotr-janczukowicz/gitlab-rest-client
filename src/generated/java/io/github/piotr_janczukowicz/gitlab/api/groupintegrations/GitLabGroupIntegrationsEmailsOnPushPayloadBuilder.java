package io.github.piotr_janczukowicz.gitlab.api.groupintegrations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupIntegrationsEmailsOnPushPayloadBuilder {

    private Boolean sendFromCommitterEmail;
    private Boolean disableDiffs;
    private String branchesToBeNotified;
    private String recipients;
    private Boolean pushEvents;
    private Boolean tagPushEvents;
    private Boolean useInheritedSettings;

    private GitLabGroupIntegrationsEmailsOnPushPayloadBuilder() {}

    public static GitLabGroupIntegrationsEmailsOnPushPayloadBuilder builder() {
        return new GitLabGroupIntegrationsEmailsOnPushPayloadBuilder();
    }

    public static GitLabGroupIntegrationsEmailsOnPushPayloadBuilder builder(final GitLabGroupIntegrationsEmailsOnPushPayload from) {
        return new GitLabGroupIntegrationsEmailsOnPushPayloadBuilder()
                .sendFromCommitterEmail(from.sendFromCommitterEmail())
                .disableDiffs(from.disableDiffs())
                .branchesToBeNotified(from.branchesToBeNotified())
                .recipients(from.recipients())
                .pushEvents(from.pushEvents())
                .tagPushEvents(from.tagPushEvents())
                .useInheritedSettings(from.useInheritedSettings());
    }

    public GitLabGroupIntegrationsEmailsOnPushPayloadBuilder sendFromCommitterEmail(final Boolean sendFromCommitterEmail) {
        this.sendFromCommitterEmail = sendFromCommitterEmail;
        return this;
    }

    public GitLabGroupIntegrationsEmailsOnPushPayloadBuilder disableDiffs(final Boolean disableDiffs) {
        this.disableDiffs = disableDiffs;
        return this;
    }

    public GitLabGroupIntegrationsEmailsOnPushPayloadBuilder branchesToBeNotified(final String branchesToBeNotified) {
        this.branchesToBeNotified = branchesToBeNotified;
        return this;
    }

    public GitLabGroupIntegrationsEmailsOnPushPayloadBuilder recipients(final String recipients) {
        this.recipients = recipients;
        return this;
    }

    public GitLabGroupIntegrationsEmailsOnPushPayloadBuilder pushEvents(final Boolean pushEvents) {
        this.pushEvents = pushEvents;
        return this;
    }

    public GitLabGroupIntegrationsEmailsOnPushPayloadBuilder tagPushEvents(final Boolean tagPushEvents) {
        this.tagPushEvents = tagPushEvents;
        return this;
    }

    public GitLabGroupIntegrationsEmailsOnPushPayloadBuilder useInheritedSettings(final Boolean useInheritedSettings) {
        this.useInheritedSettings = useInheritedSettings;
        return this;
    }

    public GitLabGroupIntegrationsEmailsOnPushPayload build() {
        return new GitLabGroupIntegrationsEmailsOnPushPayload(sendFromCommitterEmail, disableDiffs, branchesToBeNotified, recipients, pushEvents, tagPushEvents, useInheritedSettings);
    }
}
