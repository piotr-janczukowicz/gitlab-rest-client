package io.github.piotr_janczukowicz.gitlab.api.integrations;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class GitLabProjectIntegrationsSlackServicePayloadBuilder {

    private String webhook;
    private String username;
    private String channel;
    private Boolean notifyOnlyBrokenPipelines;
    private Boolean notifyOnlyWhenPipelineStatusChanges;
    private String branchesToBeNotified;
    private String labelsToBeNotified;
    private String labelsToBeNotifiedBehavior;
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
    private Boolean mergeRequestsEvents;
    private Boolean noteEvents;
    private Boolean confidentialNoteEvents;
    private Boolean tagPushEvents;
    private Boolean pipelineEvents;
    private Boolean wikiPageEvents;
    private Boolean deploymentEvents;
    private Boolean incidentEvents;
    private Boolean workItemEvents;
    private Boolean confidentialWorkItemEvents;
    private Boolean vulnerabilityEvents;
    private Boolean alertEvents;
    private Boolean useInheritedSettings;
    private Map<String, Object> filter;

    private GitLabProjectIntegrationsSlackServicePayloadBuilder() {}

    public static GitLabProjectIntegrationsSlackServicePayloadBuilder builder() {
        return new GitLabProjectIntegrationsSlackServicePayloadBuilder();
    }

    public static GitLabProjectIntegrationsSlackServicePayloadBuilder builder(final GitLabProjectIntegrationsSlackServicePayload from) {
        return new GitLabProjectIntegrationsSlackServicePayloadBuilder()
                .webhook(from.webhook())
                .username(from.username())
                .channel(from.channel())
                .notifyOnlyBrokenPipelines(from.notifyOnlyBrokenPipelines())
                .notifyOnlyWhenPipelineStatusChanges(from.notifyOnlyWhenPipelineStatusChanges())
                .branchesToBeNotified(from.branchesToBeNotified())
                .labelsToBeNotified(from.labelsToBeNotified())
                .labelsToBeNotifiedBehavior(from.labelsToBeNotifiedBehavior())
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
                .mergeRequestsEvents(from.mergeRequestsEvents())
                .noteEvents(from.noteEvents())
                .confidentialNoteEvents(from.confidentialNoteEvents())
                .tagPushEvents(from.tagPushEvents())
                .pipelineEvents(from.pipelineEvents())
                .wikiPageEvents(from.wikiPageEvents())
                .deploymentEvents(from.deploymentEvents())
                .incidentEvents(from.incidentEvents())
                .workItemEvents(from.workItemEvents())
                .confidentialWorkItemEvents(from.confidentialWorkItemEvents())
                .vulnerabilityEvents(from.vulnerabilityEvents())
                .alertEvents(from.alertEvents())
                .useInheritedSettings(from.useInheritedSettings())
                .filter(from.filter());
    }

    public GitLabProjectIntegrationsSlackServicePayloadBuilder webhook(final String webhook) {
        this.webhook = webhook;
        return this;
    }

    public GitLabProjectIntegrationsSlackServicePayloadBuilder username(final String username) {
        this.username = username;
        return this;
    }

    public GitLabProjectIntegrationsSlackServicePayloadBuilder channel(final String channel) {
        this.channel = channel;
        return this;
    }

    public GitLabProjectIntegrationsSlackServicePayloadBuilder notifyOnlyBrokenPipelines(final Boolean notifyOnlyBrokenPipelines) {
        this.notifyOnlyBrokenPipelines = notifyOnlyBrokenPipelines;
        return this;
    }

    public GitLabProjectIntegrationsSlackServicePayloadBuilder notifyOnlyWhenPipelineStatusChanges(final Boolean notifyOnlyWhenPipelineStatusChanges) {
        this.notifyOnlyWhenPipelineStatusChanges = notifyOnlyWhenPipelineStatusChanges;
        return this;
    }

    public GitLabProjectIntegrationsSlackServicePayloadBuilder branchesToBeNotified(final String branchesToBeNotified) {
        this.branchesToBeNotified = branchesToBeNotified;
        return this;
    }

    public GitLabProjectIntegrationsSlackServicePayloadBuilder labelsToBeNotified(final String labelsToBeNotified) {
        this.labelsToBeNotified = labelsToBeNotified;
        return this;
    }

    public GitLabProjectIntegrationsSlackServicePayloadBuilder labelsToBeNotifiedBehavior(final String labelsToBeNotifiedBehavior) {
        this.labelsToBeNotifiedBehavior = labelsToBeNotifiedBehavior;
        return this;
    }

    public GitLabProjectIntegrationsSlackServicePayloadBuilder pushChannel(final String pushChannel) {
        this.pushChannel = pushChannel;
        return this;
    }

    public GitLabProjectIntegrationsSlackServicePayloadBuilder issueChannel(final String issueChannel) {
        this.issueChannel = issueChannel;
        return this;
    }

    public GitLabProjectIntegrationsSlackServicePayloadBuilder incidentChannel(final String incidentChannel) {
        this.incidentChannel = incidentChannel;
        return this;
    }

    public GitLabProjectIntegrationsSlackServicePayloadBuilder alertChannel(final String alertChannel) {
        this.alertChannel = alertChannel;
        return this;
    }

    public GitLabProjectIntegrationsSlackServicePayloadBuilder confidentialIssueChannel(final String confidentialIssueChannel) {
        this.confidentialIssueChannel = confidentialIssueChannel;
        return this;
    }

    public GitLabProjectIntegrationsSlackServicePayloadBuilder mergeRequestChannel(final String mergeRequestChannel) {
        this.mergeRequestChannel = mergeRequestChannel;
        return this;
    }

    public GitLabProjectIntegrationsSlackServicePayloadBuilder noteChannel(final String noteChannel) {
        this.noteChannel = noteChannel;
        return this;
    }

    public GitLabProjectIntegrationsSlackServicePayloadBuilder confidentialNoteChannel(final String confidentialNoteChannel) {
        this.confidentialNoteChannel = confidentialNoteChannel;
        return this;
    }

    public GitLabProjectIntegrationsSlackServicePayloadBuilder tagPushChannel(final String tagPushChannel) {
        this.tagPushChannel = tagPushChannel;
        return this;
    }

    public GitLabProjectIntegrationsSlackServicePayloadBuilder deploymentChannel(final String deploymentChannel) {
        this.deploymentChannel = deploymentChannel;
        return this;
    }

    public GitLabProjectIntegrationsSlackServicePayloadBuilder pipelineChannel(final String pipelineChannel) {
        this.pipelineChannel = pipelineChannel;
        return this;
    }

    public GitLabProjectIntegrationsSlackServicePayloadBuilder wikiPageChannel(final String wikiPageChannel) {
        this.wikiPageChannel = wikiPageChannel;
        return this;
    }

    public GitLabProjectIntegrationsSlackServicePayloadBuilder vulnerabilityChannel(final String vulnerabilityChannel) {
        this.vulnerabilityChannel = vulnerabilityChannel;
        return this;
    }

    public GitLabProjectIntegrationsSlackServicePayloadBuilder pushEvents(final Boolean pushEvents) {
        this.pushEvents = pushEvents;
        return this;
    }

    public GitLabProjectIntegrationsSlackServicePayloadBuilder issuesEvents(final Boolean issuesEvents) {
        this.issuesEvents = issuesEvents;
        return this;
    }

    public GitLabProjectIntegrationsSlackServicePayloadBuilder confidentialIssuesEvents(final Boolean confidentialIssuesEvents) {
        this.confidentialIssuesEvents = confidentialIssuesEvents;
        return this;
    }

    public GitLabProjectIntegrationsSlackServicePayloadBuilder mergeRequestsEvents(final Boolean mergeRequestsEvents) {
        this.mergeRequestsEvents = mergeRequestsEvents;
        return this;
    }

    public GitLabProjectIntegrationsSlackServicePayloadBuilder noteEvents(final Boolean noteEvents) {
        this.noteEvents = noteEvents;
        return this;
    }

    public GitLabProjectIntegrationsSlackServicePayloadBuilder confidentialNoteEvents(final Boolean confidentialNoteEvents) {
        this.confidentialNoteEvents = confidentialNoteEvents;
        return this;
    }

    public GitLabProjectIntegrationsSlackServicePayloadBuilder tagPushEvents(final Boolean tagPushEvents) {
        this.tagPushEvents = tagPushEvents;
        return this;
    }

    public GitLabProjectIntegrationsSlackServicePayloadBuilder pipelineEvents(final Boolean pipelineEvents) {
        this.pipelineEvents = pipelineEvents;
        return this;
    }

    public GitLabProjectIntegrationsSlackServicePayloadBuilder wikiPageEvents(final Boolean wikiPageEvents) {
        this.wikiPageEvents = wikiPageEvents;
        return this;
    }

    public GitLabProjectIntegrationsSlackServicePayloadBuilder deploymentEvents(final Boolean deploymentEvents) {
        this.deploymentEvents = deploymentEvents;
        return this;
    }

    public GitLabProjectIntegrationsSlackServicePayloadBuilder incidentEvents(final Boolean incidentEvents) {
        this.incidentEvents = incidentEvents;
        return this;
    }

    public GitLabProjectIntegrationsSlackServicePayloadBuilder workItemEvents(final Boolean workItemEvents) {
        this.workItemEvents = workItemEvents;
        return this;
    }

    public GitLabProjectIntegrationsSlackServicePayloadBuilder confidentialWorkItemEvents(final Boolean confidentialWorkItemEvents) {
        this.confidentialWorkItemEvents = confidentialWorkItemEvents;
        return this;
    }

    public GitLabProjectIntegrationsSlackServicePayloadBuilder vulnerabilityEvents(final Boolean vulnerabilityEvents) {
        this.vulnerabilityEvents = vulnerabilityEvents;
        return this;
    }

    public GitLabProjectIntegrationsSlackServicePayloadBuilder alertEvents(final Boolean alertEvents) {
        this.alertEvents = alertEvents;
        return this;
    }

    public GitLabProjectIntegrationsSlackServicePayloadBuilder useInheritedSettings(final Boolean useInheritedSettings) {
        this.useInheritedSettings = useInheritedSettings;
        return this;
    }

    public GitLabProjectIntegrationsSlackServicePayloadBuilder filter(final Map<String, Object> filter) {
        this.filter = filter;
        return this;
    }

    public GitLabProjectIntegrationsSlackServicePayload build() {
        return new GitLabProjectIntegrationsSlackServicePayload(webhook, username, channel, notifyOnlyBrokenPipelines, notifyOnlyWhenPipelineStatusChanges, branchesToBeNotified, labelsToBeNotified, labelsToBeNotifiedBehavior, pushChannel, issueChannel, incidentChannel, alertChannel, confidentialIssueChannel, mergeRequestChannel, noteChannel, confidentialNoteChannel, tagPushChannel, deploymentChannel, pipelineChannel, wikiPageChannel, vulnerabilityChannel, pushEvents, issuesEvents, confidentialIssuesEvents, mergeRequestsEvents, noteEvents, confidentialNoteEvents, tagPushEvents, pipelineEvents, wikiPageEvents, deploymentEvents, incidentEvents, workItemEvents, confidentialWorkItemEvents, vulnerabilityEvents, alertEvents, useInheritedSettings, filter);
    }
}
