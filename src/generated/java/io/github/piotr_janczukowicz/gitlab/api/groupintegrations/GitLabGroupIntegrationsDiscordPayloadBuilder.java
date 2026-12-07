package io.github.piotr_janczukowicz.gitlab.api.groupintegrations;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class GitLabGroupIntegrationsDiscordPayloadBuilder {

    private String webhook;
    private Boolean notifyOnlyBrokenPipelines;
    private Boolean notifyOnlyWhenPipelineStatusChanges;
    private String branchesToBeNotified;
    private String pushChannel;
    private String issueChannel;
    private String incidentChannel;
    private String alertChannel;
    private String confidentialIssueChannel;
    private String mergeRequestChannel;
    private String noteChannel;
    private String confidentialNoteChannel;
    private String tagPushChannel;
    private String deploymentChannel;
    private String pipelineChannel;
    private String wikiPageChannel;
    private String vulnerabilityChannel;
    private Boolean pushEvents;
    private Boolean issuesEvents;
    private Boolean confidentialIssuesEvents;
    private Boolean workItemEvents;
    private Boolean confidentialWorkItemEvents;
    private Boolean mergeRequestsEvents;
    private Boolean noteEvents;
    private Boolean confidentialNoteEvents;
    private Boolean tagPushEvents;
    private Boolean pipelineEvents;
    private Boolean wikiPageEvents;
    private Boolean deploymentEvents;
    private Boolean useInheritedSettings;
    private Map<String, Object> filter;

    private GitLabGroupIntegrationsDiscordPayloadBuilder() {}

    public static GitLabGroupIntegrationsDiscordPayloadBuilder builder() {
        return new GitLabGroupIntegrationsDiscordPayloadBuilder();
    }

    public static GitLabGroupIntegrationsDiscordPayloadBuilder builder(final GitLabGroupIntegrationsDiscordPayload from) {
        return new GitLabGroupIntegrationsDiscordPayloadBuilder()
                .webhook(from.webhook())
                .notifyOnlyBrokenPipelines(from.notifyOnlyBrokenPipelines())
                .notifyOnlyWhenPipelineStatusChanges(from.notifyOnlyWhenPipelineStatusChanges())
                .branchesToBeNotified(from.branchesToBeNotified())
                .pushChannel(from.pushChannel())
                .issueChannel(from.issueChannel())
                .incidentChannel(from.incidentChannel())
                .alertChannel(from.alertChannel())
                .confidentialIssueChannel(from.confidentialIssueChannel())
                .mergeRequestChannel(from.mergeRequestChannel())
                .noteChannel(from.noteChannel())
                .confidentialNoteChannel(from.confidentialNoteChannel())
                .tagPushChannel(from.tagPushChannel())
                .deploymentChannel(from.deploymentChannel())
                .pipelineChannel(from.pipelineChannel())
                .wikiPageChannel(from.wikiPageChannel())
                .vulnerabilityChannel(from.vulnerabilityChannel())
                .pushEvents(from.pushEvents())
                .issuesEvents(from.issuesEvents())
                .confidentialIssuesEvents(from.confidentialIssuesEvents())
                .workItemEvents(from.workItemEvents())
                .confidentialWorkItemEvents(from.confidentialWorkItemEvents())
                .mergeRequestsEvents(from.mergeRequestsEvents())
                .noteEvents(from.noteEvents())
                .confidentialNoteEvents(from.confidentialNoteEvents())
                .tagPushEvents(from.tagPushEvents())
                .pipelineEvents(from.pipelineEvents())
                .wikiPageEvents(from.wikiPageEvents())
                .deploymentEvents(from.deploymentEvents())
                .useInheritedSettings(from.useInheritedSettings())
                .filter(from.filter());
    }

    public GitLabGroupIntegrationsDiscordPayloadBuilder webhook(final String webhook) {
        this.webhook = webhook;
        return this;
    }

    public GitLabGroupIntegrationsDiscordPayloadBuilder notifyOnlyBrokenPipelines(final Boolean notifyOnlyBrokenPipelines) {
        this.notifyOnlyBrokenPipelines = notifyOnlyBrokenPipelines;
        return this;
    }

    public GitLabGroupIntegrationsDiscordPayloadBuilder notifyOnlyWhenPipelineStatusChanges(final Boolean notifyOnlyWhenPipelineStatusChanges) {
        this.notifyOnlyWhenPipelineStatusChanges = notifyOnlyWhenPipelineStatusChanges;
        return this;
    }

    public GitLabGroupIntegrationsDiscordPayloadBuilder branchesToBeNotified(final String branchesToBeNotified) {
        this.branchesToBeNotified = branchesToBeNotified;
        return this;
    }

    public GitLabGroupIntegrationsDiscordPayloadBuilder pushChannel(final String pushChannel) {
        this.pushChannel = pushChannel;
        return this;
    }

    public GitLabGroupIntegrationsDiscordPayloadBuilder issueChannel(final String issueChannel) {
        this.issueChannel = issueChannel;
        return this;
    }

    public GitLabGroupIntegrationsDiscordPayloadBuilder incidentChannel(final String incidentChannel) {
        this.incidentChannel = incidentChannel;
        return this;
    }

    public GitLabGroupIntegrationsDiscordPayloadBuilder alertChannel(final String alertChannel) {
        this.alertChannel = alertChannel;
        return this;
    }

    public GitLabGroupIntegrationsDiscordPayloadBuilder confidentialIssueChannel(final String confidentialIssueChannel) {
        this.confidentialIssueChannel = confidentialIssueChannel;
        return this;
    }

    public GitLabGroupIntegrationsDiscordPayloadBuilder mergeRequestChannel(final String mergeRequestChannel) {
        this.mergeRequestChannel = mergeRequestChannel;
        return this;
    }

    public GitLabGroupIntegrationsDiscordPayloadBuilder noteChannel(final String noteChannel) {
        this.noteChannel = noteChannel;
        return this;
    }

    public GitLabGroupIntegrationsDiscordPayloadBuilder confidentialNoteChannel(final String confidentialNoteChannel) {
        this.confidentialNoteChannel = confidentialNoteChannel;
        return this;
    }

    public GitLabGroupIntegrationsDiscordPayloadBuilder tagPushChannel(final String tagPushChannel) {
        this.tagPushChannel = tagPushChannel;
        return this;
    }

    public GitLabGroupIntegrationsDiscordPayloadBuilder deploymentChannel(final String deploymentChannel) {
        this.deploymentChannel = deploymentChannel;
        return this;
    }

    public GitLabGroupIntegrationsDiscordPayloadBuilder pipelineChannel(final String pipelineChannel) {
        this.pipelineChannel = pipelineChannel;
        return this;
    }

    public GitLabGroupIntegrationsDiscordPayloadBuilder wikiPageChannel(final String wikiPageChannel) {
        this.wikiPageChannel = wikiPageChannel;
        return this;
    }

    public GitLabGroupIntegrationsDiscordPayloadBuilder vulnerabilityChannel(final String vulnerabilityChannel) {
        this.vulnerabilityChannel = vulnerabilityChannel;
        return this;
    }

    public GitLabGroupIntegrationsDiscordPayloadBuilder pushEvents(final Boolean pushEvents) {
        this.pushEvents = pushEvents;
        return this;
    }

    public GitLabGroupIntegrationsDiscordPayloadBuilder issuesEvents(final Boolean issuesEvents) {
        this.issuesEvents = issuesEvents;
        return this;
    }

    public GitLabGroupIntegrationsDiscordPayloadBuilder confidentialIssuesEvents(final Boolean confidentialIssuesEvents) {
        this.confidentialIssuesEvents = confidentialIssuesEvents;
        return this;
    }

    public GitLabGroupIntegrationsDiscordPayloadBuilder workItemEvents(final Boolean workItemEvents) {
        this.workItemEvents = workItemEvents;
        return this;
    }

    public GitLabGroupIntegrationsDiscordPayloadBuilder confidentialWorkItemEvents(final Boolean confidentialWorkItemEvents) {
        this.confidentialWorkItemEvents = confidentialWorkItemEvents;
        return this;
    }

    public GitLabGroupIntegrationsDiscordPayloadBuilder mergeRequestsEvents(final Boolean mergeRequestsEvents) {
        this.mergeRequestsEvents = mergeRequestsEvents;
        return this;
    }

    public GitLabGroupIntegrationsDiscordPayloadBuilder noteEvents(final Boolean noteEvents) {
        this.noteEvents = noteEvents;
        return this;
    }

    public GitLabGroupIntegrationsDiscordPayloadBuilder confidentialNoteEvents(final Boolean confidentialNoteEvents) {
        this.confidentialNoteEvents = confidentialNoteEvents;
        return this;
    }

    public GitLabGroupIntegrationsDiscordPayloadBuilder tagPushEvents(final Boolean tagPushEvents) {
        this.tagPushEvents = tagPushEvents;
        return this;
    }

    public GitLabGroupIntegrationsDiscordPayloadBuilder pipelineEvents(final Boolean pipelineEvents) {
        this.pipelineEvents = pipelineEvents;
        return this;
    }

    public GitLabGroupIntegrationsDiscordPayloadBuilder wikiPageEvents(final Boolean wikiPageEvents) {
        this.wikiPageEvents = wikiPageEvents;
        return this;
    }

    public GitLabGroupIntegrationsDiscordPayloadBuilder deploymentEvents(final Boolean deploymentEvents) {
        this.deploymentEvents = deploymentEvents;
        return this;
    }

    public GitLabGroupIntegrationsDiscordPayloadBuilder useInheritedSettings(final Boolean useInheritedSettings) {
        this.useInheritedSettings = useInheritedSettings;
        return this;
    }

    public GitLabGroupIntegrationsDiscordPayloadBuilder filter(final Map<String, Object> filter) {
        this.filter = filter;
        return this;
    }

    public GitLabGroupIntegrationsDiscordPayload build() {
        return new GitLabGroupIntegrationsDiscordPayload(webhook, notifyOnlyBrokenPipelines, notifyOnlyWhenPipelineStatusChanges, branchesToBeNotified, pushChannel, issueChannel, incidentChannel, alertChannel, confidentialIssueChannel, mergeRequestChannel, noteChannel, confidentialNoteChannel, tagPushChannel, deploymentChannel, pipelineChannel, wikiPageChannel, vulnerabilityChannel, pushEvents, issuesEvents, confidentialIssuesEvents, workItemEvents, confidentialWorkItemEvents, mergeRequestsEvents, noteEvents, confidentialNoteEvents, tagPushEvents, pipelineEvents, wikiPageEvents, deploymentEvents, useInheritedSettings, filter);
    }
}
