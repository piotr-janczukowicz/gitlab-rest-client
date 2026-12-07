package io.github.piotr_janczukowicz.gitlab.api.integrations;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class GitLabProjectIntegrationsGitlabSlackApplicationPayloadBuilder {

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

    private GitLabProjectIntegrationsGitlabSlackApplicationPayloadBuilder() {}

    public static GitLabProjectIntegrationsGitlabSlackApplicationPayloadBuilder builder() {
        return new GitLabProjectIntegrationsGitlabSlackApplicationPayloadBuilder();
    }

    public static GitLabProjectIntegrationsGitlabSlackApplicationPayloadBuilder builder(final GitLabProjectIntegrationsGitlabSlackApplicationPayload from) {
        return new GitLabProjectIntegrationsGitlabSlackApplicationPayloadBuilder()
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

    public GitLabProjectIntegrationsGitlabSlackApplicationPayloadBuilder channel(final String channel) {
        this.channel = channel;
        return this;
    }

    public GitLabProjectIntegrationsGitlabSlackApplicationPayloadBuilder notifyOnlyBrokenPipelines(final Boolean notifyOnlyBrokenPipelines) {
        this.notifyOnlyBrokenPipelines = notifyOnlyBrokenPipelines;
        return this;
    }

    public GitLabProjectIntegrationsGitlabSlackApplicationPayloadBuilder notifyOnlyWhenPipelineStatusChanges(final Boolean notifyOnlyWhenPipelineStatusChanges) {
        this.notifyOnlyWhenPipelineStatusChanges = notifyOnlyWhenPipelineStatusChanges;
        return this;
    }

    public GitLabProjectIntegrationsGitlabSlackApplicationPayloadBuilder branchesToBeNotified(final String branchesToBeNotified) {
        this.branchesToBeNotified = branchesToBeNotified;
        return this;
    }

    public GitLabProjectIntegrationsGitlabSlackApplicationPayloadBuilder labelsToBeNotified(final String labelsToBeNotified) {
        this.labelsToBeNotified = labelsToBeNotified;
        return this;
    }

    public GitLabProjectIntegrationsGitlabSlackApplicationPayloadBuilder labelsToBeNotifiedBehavior(final String labelsToBeNotifiedBehavior) {
        this.labelsToBeNotifiedBehavior = labelsToBeNotifiedBehavior;
        return this;
    }

    public GitLabProjectIntegrationsGitlabSlackApplicationPayloadBuilder pushChannel(final String pushChannel) {
        this.pushChannel = pushChannel;
        return this;
    }

    public GitLabProjectIntegrationsGitlabSlackApplicationPayloadBuilder issueChannel(final String issueChannel) {
        this.issueChannel = issueChannel;
        return this;
    }

    public GitLabProjectIntegrationsGitlabSlackApplicationPayloadBuilder incidentChannel(final String incidentChannel) {
        this.incidentChannel = incidentChannel;
        return this;
    }

    public GitLabProjectIntegrationsGitlabSlackApplicationPayloadBuilder alertChannel(final String alertChannel) {
        this.alertChannel = alertChannel;
        return this;
    }

    public GitLabProjectIntegrationsGitlabSlackApplicationPayloadBuilder confidentialIssueChannel(final String confidentialIssueChannel) {
        this.confidentialIssueChannel = confidentialIssueChannel;
        return this;
    }

    public GitLabProjectIntegrationsGitlabSlackApplicationPayloadBuilder mergeRequestChannel(final String mergeRequestChannel) {
        this.mergeRequestChannel = mergeRequestChannel;
        return this;
    }

    public GitLabProjectIntegrationsGitlabSlackApplicationPayloadBuilder noteChannel(final String noteChannel) {
        this.noteChannel = noteChannel;
        return this;
    }

    public GitLabProjectIntegrationsGitlabSlackApplicationPayloadBuilder confidentialNoteChannel(final String confidentialNoteChannel) {
        this.confidentialNoteChannel = confidentialNoteChannel;
        return this;
    }

    public GitLabProjectIntegrationsGitlabSlackApplicationPayloadBuilder tagPushChannel(final String tagPushChannel) {
        this.tagPushChannel = tagPushChannel;
        return this;
    }

    public GitLabProjectIntegrationsGitlabSlackApplicationPayloadBuilder deploymentChannel(final String deploymentChannel) {
        this.deploymentChannel = deploymentChannel;
        return this;
    }

    public GitLabProjectIntegrationsGitlabSlackApplicationPayloadBuilder pipelineChannel(final String pipelineChannel) {
        this.pipelineChannel = pipelineChannel;
        return this;
    }

    public GitLabProjectIntegrationsGitlabSlackApplicationPayloadBuilder wikiPageChannel(final String wikiPageChannel) {
        this.wikiPageChannel = wikiPageChannel;
        return this;
    }

    public GitLabProjectIntegrationsGitlabSlackApplicationPayloadBuilder vulnerabilityChannel(final String vulnerabilityChannel) {
        this.vulnerabilityChannel = vulnerabilityChannel;
        return this;
    }

    public GitLabProjectIntegrationsGitlabSlackApplicationPayloadBuilder pushEvents(final Boolean pushEvents) {
        this.pushEvents = pushEvents;
        return this;
    }

    public GitLabProjectIntegrationsGitlabSlackApplicationPayloadBuilder issuesEvents(final Boolean issuesEvents) {
        this.issuesEvents = issuesEvents;
        return this;
    }

    public GitLabProjectIntegrationsGitlabSlackApplicationPayloadBuilder confidentialIssuesEvents(final Boolean confidentialIssuesEvents) {
        this.confidentialIssuesEvents = confidentialIssuesEvents;
        return this;
    }

    public GitLabProjectIntegrationsGitlabSlackApplicationPayloadBuilder mergeRequestsEvents(final Boolean mergeRequestsEvents) {
        this.mergeRequestsEvents = mergeRequestsEvents;
        return this;
    }

    public GitLabProjectIntegrationsGitlabSlackApplicationPayloadBuilder noteEvents(final Boolean noteEvents) {
        this.noteEvents = noteEvents;
        return this;
    }

    public GitLabProjectIntegrationsGitlabSlackApplicationPayloadBuilder confidentialNoteEvents(final Boolean confidentialNoteEvents) {
        this.confidentialNoteEvents = confidentialNoteEvents;
        return this;
    }

    public GitLabProjectIntegrationsGitlabSlackApplicationPayloadBuilder tagPushEvents(final Boolean tagPushEvents) {
        this.tagPushEvents = tagPushEvents;
        return this;
    }

    public GitLabProjectIntegrationsGitlabSlackApplicationPayloadBuilder pipelineEvents(final Boolean pipelineEvents) {
        this.pipelineEvents = pipelineEvents;
        return this;
    }

    public GitLabProjectIntegrationsGitlabSlackApplicationPayloadBuilder wikiPageEvents(final Boolean wikiPageEvents) {
        this.wikiPageEvents = wikiPageEvents;
        return this;
    }

    public GitLabProjectIntegrationsGitlabSlackApplicationPayloadBuilder deploymentEvents(final Boolean deploymentEvents) {
        this.deploymentEvents = deploymentEvents;
        return this;
    }

    public GitLabProjectIntegrationsGitlabSlackApplicationPayloadBuilder incidentEvents(final Boolean incidentEvents) {
        this.incidentEvents = incidentEvents;
        return this;
    }

    public GitLabProjectIntegrationsGitlabSlackApplicationPayloadBuilder workItemEvents(final Boolean workItemEvents) {
        this.workItemEvents = workItemEvents;
        return this;
    }

    public GitLabProjectIntegrationsGitlabSlackApplicationPayloadBuilder confidentialWorkItemEvents(final Boolean confidentialWorkItemEvents) {
        this.confidentialWorkItemEvents = confidentialWorkItemEvents;
        return this;
    }

    public GitLabProjectIntegrationsGitlabSlackApplicationPayloadBuilder vulnerabilityEvents(final Boolean vulnerabilityEvents) {
        this.vulnerabilityEvents = vulnerabilityEvents;
        return this;
    }

    public GitLabProjectIntegrationsGitlabSlackApplicationPayloadBuilder alertEvents(final Boolean alertEvents) {
        this.alertEvents = alertEvents;
        return this;
    }

    public GitLabProjectIntegrationsGitlabSlackApplicationPayloadBuilder useInheritedSettings(final Boolean useInheritedSettings) {
        this.useInheritedSettings = useInheritedSettings;
        return this;
    }

    public GitLabProjectIntegrationsGitlabSlackApplicationPayloadBuilder filter(final Map<String, Object> filter) {
        this.filter = filter;
        return this;
    }

    public GitLabProjectIntegrationsGitlabSlackApplicationPayload build() {
        return new GitLabProjectIntegrationsGitlabSlackApplicationPayload(channel, notifyOnlyBrokenPipelines, notifyOnlyWhenPipelineStatusChanges, branchesToBeNotified, labelsToBeNotified, labelsToBeNotifiedBehavior, pushChannel, issueChannel, incidentChannel, alertChannel, confidentialIssueChannel, mergeRequestChannel, noteChannel, confidentialNoteChannel, tagPushChannel, deploymentChannel, pipelineChannel, wikiPageChannel, vulnerabilityChannel, pushEvents, issuesEvents, confidentialIssuesEvents, mergeRequestsEvents, noteEvents, confidentialNoteEvents, tagPushEvents, pipelineEvents, wikiPageEvents, deploymentEvents, incidentEvents, workItemEvents, confidentialWorkItemEvents, vulnerabilityEvents, alertEvents, useInheritedSettings, filter);
    }
}
