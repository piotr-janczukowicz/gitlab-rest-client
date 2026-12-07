package io.github.piotr_janczukowicz.gitlab.api.integrations;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class GitLabProjectIntegrationsMattermostPayloadBuilder {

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
    private Boolean useInheritedSettings;
    private Map<String, Object> filter;

    private GitLabProjectIntegrationsMattermostPayloadBuilder() {}

    public static GitLabProjectIntegrationsMattermostPayloadBuilder builder() {
        return new GitLabProjectIntegrationsMattermostPayloadBuilder();
    }

    public static GitLabProjectIntegrationsMattermostPayloadBuilder builder(final GitLabProjectIntegrationsMattermostPayload from) {
        return new GitLabProjectIntegrationsMattermostPayloadBuilder()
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
                .useInheritedSettings(from.useInheritedSettings())
                .filter(from.filter());
    }

    public GitLabProjectIntegrationsMattermostPayloadBuilder webhook(final String webhook) {
        this.webhook = webhook;
        return this;
    }

    public GitLabProjectIntegrationsMattermostPayloadBuilder username(final String username) {
        this.username = username;
        return this;
    }

    public GitLabProjectIntegrationsMattermostPayloadBuilder channel(final String channel) {
        this.channel = channel;
        return this;
    }

    public GitLabProjectIntegrationsMattermostPayloadBuilder notifyOnlyBrokenPipelines(final Boolean notifyOnlyBrokenPipelines) {
        this.notifyOnlyBrokenPipelines = notifyOnlyBrokenPipelines;
        return this;
    }

    public GitLabProjectIntegrationsMattermostPayloadBuilder notifyOnlyWhenPipelineStatusChanges(final Boolean notifyOnlyWhenPipelineStatusChanges) {
        this.notifyOnlyWhenPipelineStatusChanges = notifyOnlyWhenPipelineStatusChanges;
        return this;
    }

    public GitLabProjectIntegrationsMattermostPayloadBuilder branchesToBeNotified(final String branchesToBeNotified) {
        this.branchesToBeNotified = branchesToBeNotified;
        return this;
    }

    public GitLabProjectIntegrationsMattermostPayloadBuilder labelsToBeNotified(final String labelsToBeNotified) {
        this.labelsToBeNotified = labelsToBeNotified;
        return this;
    }

    public GitLabProjectIntegrationsMattermostPayloadBuilder labelsToBeNotifiedBehavior(final String labelsToBeNotifiedBehavior) {
        this.labelsToBeNotifiedBehavior = labelsToBeNotifiedBehavior;
        return this;
    }

    public GitLabProjectIntegrationsMattermostPayloadBuilder pushChannel(final String pushChannel) {
        this.pushChannel = pushChannel;
        return this;
    }

    public GitLabProjectIntegrationsMattermostPayloadBuilder issueChannel(final String issueChannel) {
        this.issueChannel = issueChannel;
        return this;
    }

    public GitLabProjectIntegrationsMattermostPayloadBuilder incidentChannel(final String incidentChannel) {
        this.incidentChannel = incidentChannel;
        return this;
    }

    public GitLabProjectIntegrationsMattermostPayloadBuilder alertChannel(final String alertChannel) {
        this.alertChannel = alertChannel;
        return this;
    }

    public GitLabProjectIntegrationsMattermostPayloadBuilder confidentialIssueChannel(final String confidentialIssueChannel) {
        this.confidentialIssueChannel = confidentialIssueChannel;
        return this;
    }

    public GitLabProjectIntegrationsMattermostPayloadBuilder mergeRequestChannel(final String mergeRequestChannel) {
        this.mergeRequestChannel = mergeRequestChannel;
        return this;
    }

    public GitLabProjectIntegrationsMattermostPayloadBuilder noteChannel(final String noteChannel) {
        this.noteChannel = noteChannel;
        return this;
    }

    public GitLabProjectIntegrationsMattermostPayloadBuilder confidentialNoteChannel(final String confidentialNoteChannel) {
        this.confidentialNoteChannel = confidentialNoteChannel;
        return this;
    }

    public GitLabProjectIntegrationsMattermostPayloadBuilder tagPushChannel(final String tagPushChannel) {
        this.tagPushChannel = tagPushChannel;
        return this;
    }

    public GitLabProjectIntegrationsMattermostPayloadBuilder deploymentChannel(final String deploymentChannel) {
        this.deploymentChannel = deploymentChannel;
        return this;
    }

    public GitLabProjectIntegrationsMattermostPayloadBuilder pipelineChannel(final String pipelineChannel) {
        this.pipelineChannel = pipelineChannel;
        return this;
    }

    public GitLabProjectIntegrationsMattermostPayloadBuilder wikiPageChannel(final String wikiPageChannel) {
        this.wikiPageChannel = wikiPageChannel;
        return this;
    }

    public GitLabProjectIntegrationsMattermostPayloadBuilder vulnerabilityChannel(final String vulnerabilityChannel) {
        this.vulnerabilityChannel = vulnerabilityChannel;
        return this;
    }

    public GitLabProjectIntegrationsMattermostPayloadBuilder pushEvents(final Boolean pushEvents) {
        this.pushEvents = pushEvents;
        return this;
    }

    public GitLabProjectIntegrationsMattermostPayloadBuilder issuesEvents(final Boolean issuesEvents) {
        this.issuesEvents = issuesEvents;
        return this;
    }

    public GitLabProjectIntegrationsMattermostPayloadBuilder confidentialIssuesEvents(final Boolean confidentialIssuesEvents) {
        this.confidentialIssuesEvents = confidentialIssuesEvents;
        return this;
    }

    public GitLabProjectIntegrationsMattermostPayloadBuilder mergeRequestsEvents(final Boolean mergeRequestsEvents) {
        this.mergeRequestsEvents = mergeRequestsEvents;
        return this;
    }

    public GitLabProjectIntegrationsMattermostPayloadBuilder noteEvents(final Boolean noteEvents) {
        this.noteEvents = noteEvents;
        return this;
    }

    public GitLabProjectIntegrationsMattermostPayloadBuilder confidentialNoteEvents(final Boolean confidentialNoteEvents) {
        this.confidentialNoteEvents = confidentialNoteEvents;
        return this;
    }

    public GitLabProjectIntegrationsMattermostPayloadBuilder tagPushEvents(final Boolean tagPushEvents) {
        this.tagPushEvents = tagPushEvents;
        return this;
    }

    public GitLabProjectIntegrationsMattermostPayloadBuilder pipelineEvents(final Boolean pipelineEvents) {
        this.pipelineEvents = pipelineEvents;
        return this;
    }

    public GitLabProjectIntegrationsMattermostPayloadBuilder wikiPageEvents(final Boolean wikiPageEvents) {
        this.wikiPageEvents = wikiPageEvents;
        return this;
    }

    public GitLabProjectIntegrationsMattermostPayloadBuilder deploymentEvents(final Boolean deploymentEvents) {
        this.deploymentEvents = deploymentEvents;
        return this;
    }

    public GitLabProjectIntegrationsMattermostPayloadBuilder incidentEvents(final Boolean incidentEvents) {
        this.incidentEvents = incidentEvents;
        return this;
    }

    public GitLabProjectIntegrationsMattermostPayloadBuilder workItemEvents(final Boolean workItemEvents) {
        this.workItemEvents = workItemEvents;
        return this;
    }

    public GitLabProjectIntegrationsMattermostPayloadBuilder confidentialWorkItemEvents(final Boolean confidentialWorkItemEvents) {
        this.confidentialWorkItemEvents = confidentialWorkItemEvents;
        return this;
    }

    public GitLabProjectIntegrationsMattermostPayloadBuilder vulnerabilityEvents(final Boolean vulnerabilityEvents) {
        this.vulnerabilityEvents = vulnerabilityEvents;
        return this;
    }

    public GitLabProjectIntegrationsMattermostPayloadBuilder useInheritedSettings(final Boolean useInheritedSettings) {
        this.useInheritedSettings = useInheritedSettings;
        return this;
    }

    public GitLabProjectIntegrationsMattermostPayloadBuilder filter(final Map<String, Object> filter) {
        this.filter = filter;
        return this;
    }

    public GitLabProjectIntegrationsMattermostPayload build() {
        return new GitLabProjectIntegrationsMattermostPayload(webhook, username, channel, notifyOnlyBrokenPipelines, notifyOnlyWhenPipelineStatusChanges, branchesToBeNotified, labelsToBeNotified, labelsToBeNotifiedBehavior, pushChannel, issueChannel, incidentChannel, alertChannel, confidentialIssueChannel, mergeRequestChannel, noteChannel, confidentialNoteChannel, tagPushChannel, deploymentChannel, pipelineChannel, wikiPageChannel, vulnerabilityChannel, pushEvents, issuesEvents, confidentialIssuesEvents, mergeRequestsEvents, noteEvents, confidentialNoteEvents, tagPushEvents, pipelineEvents, wikiPageEvents, deploymentEvents, incidentEvents, workItemEvents, confidentialWorkItemEvents, vulnerabilityEvents, useInheritedSettings, filter);
    }
}
