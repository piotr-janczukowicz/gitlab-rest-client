package io.github.piotr_janczukowicz.gitlab.api.groupintegrations;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class GitLabGroupIntegrationsGitlabSlackApplicationPayloadBuilder {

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

    private GitLabGroupIntegrationsGitlabSlackApplicationPayloadBuilder() {}

    public static GitLabGroupIntegrationsGitlabSlackApplicationPayloadBuilder builder() {
        return new GitLabGroupIntegrationsGitlabSlackApplicationPayloadBuilder();
    }

    public static GitLabGroupIntegrationsGitlabSlackApplicationPayloadBuilder builder(final GitLabGroupIntegrationsGitlabSlackApplicationPayload from) {
        return new GitLabGroupIntegrationsGitlabSlackApplicationPayloadBuilder()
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

    public GitLabGroupIntegrationsGitlabSlackApplicationPayloadBuilder channel(final String channel) {
        this.channel = channel;
        return this;
    }

    public GitLabGroupIntegrationsGitlabSlackApplicationPayloadBuilder notifyOnlyBrokenPipelines(final Boolean notifyOnlyBrokenPipelines) {
        this.notifyOnlyBrokenPipelines = notifyOnlyBrokenPipelines;
        return this;
    }

    public GitLabGroupIntegrationsGitlabSlackApplicationPayloadBuilder notifyOnlyWhenPipelineStatusChanges(final Boolean notifyOnlyWhenPipelineStatusChanges) {
        this.notifyOnlyWhenPipelineStatusChanges = notifyOnlyWhenPipelineStatusChanges;
        return this;
    }

    public GitLabGroupIntegrationsGitlabSlackApplicationPayloadBuilder branchesToBeNotified(final String branchesToBeNotified) {
        this.branchesToBeNotified = branchesToBeNotified;
        return this;
    }

    public GitLabGroupIntegrationsGitlabSlackApplicationPayloadBuilder labelsToBeNotified(final String labelsToBeNotified) {
        this.labelsToBeNotified = labelsToBeNotified;
        return this;
    }

    public GitLabGroupIntegrationsGitlabSlackApplicationPayloadBuilder labelsToBeNotifiedBehavior(final String labelsToBeNotifiedBehavior) {
        this.labelsToBeNotifiedBehavior = labelsToBeNotifiedBehavior;
        return this;
    }

    public GitLabGroupIntegrationsGitlabSlackApplicationPayloadBuilder pushChannel(final String pushChannel) {
        this.pushChannel = pushChannel;
        return this;
    }

    public GitLabGroupIntegrationsGitlabSlackApplicationPayloadBuilder issueChannel(final String issueChannel) {
        this.issueChannel = issueChannel;
        return this;
    }

    public GitLabGroupIntegrationsGitlabSlackApplicationPayloadBuilder incidentChannel(final String incidentChannel) {
        this.incidentChannel = incidentChannel;
        return this;
    }

    public GitLabGroupIntegrationsGitlabSlackApplicationPayloadBuilder alertChannel(final String alertChannel) {
        this.alertChannel = alertChannel;
        return this;
    }

    public GitLabGroupIntegrationsGitlabSlackApplicationPayloadBuilder confidentialIssueChannel(final String confidentialIssueChannel) {
        this.confidentialIssueChannel = confidentialIssueChannel;
        return this;
    }

    public GitLabGroupIntegrationsGitlabSlackApplicationPayloadBuilder mergeRequestChannel(final String mergeRequestChannel) {
        this.mergeRequestChannel = mergeRequestChannel;
        return this;
    }

    public GitLabGroupIntegrationsGitlabSlackApplicationPayloadBuilder noteChannel(final String noteChannel) {
        this.noteChannel = noteChannel;
        return this;
    }

    public GitLabGroupIntegrationsGitlabSlackApplicationPayloadBuilder confidentialNoteChannel(final String confidentialNoteChannel) {
        this.confidentialNoteChannel = confidentialNoteChannel;
        return this;
    }

    public GitLabGroupIntegrationsGitlabSlackApplicationPayloadBuilder tagPushChannel(final String tagPushChannel) {
        this.tagPushChannel = tagPushChannel;
        return this;
    }

    public GitLabGroupIntegrationsGitlabSlackApplicationPayloadBuilder deploymentChannel(final String deploymentChannel) {
        this.deploymentChannel = deploymentChannel;
        return this;
    }

    public GitLabGroupIntegrationsGitlabSlackApplicationPayloadBuilder pipelineChannel(final String pipelineChannel) {
        this.pipelineChannel = pipelineChannel;
        return this;
    }

    public GitLabGroupIntegrationsGitlabSlackApplicationPayloadBuilder wikiPageChannel(final String wikiPageChannel) {
        this.wikiPageChannel = wikiPageChannel;
        return this;
    }

    public GitLabGroupIntegrationsGitlabSlackApplicationPayloadBuilder vulnerabilityChannel(final String vulnerabilityChannel) {
        this.vulnerabilityChannel = vulnerabilityChannel;
        return this;
    }

    public GitLabGroupIntegrationsGitlabSlackApplicationPayloadBuilder pushEvents(final Boolean pushEvents) {
        this.pushEvents = pushEvents;
        return this;
    }

    public GitLabGroupIntegrationsGitlabSlackApplicationPayloadBuilder issuesEvents(final Boolean issuesEvents) {
        this.issuesEvents = issuesEvents;
        return this;
    }

    public GitLabGroupIntegrationsGitlabSlackApplicationPayloadBuilder confidentialIssuesEvents(final Boolean confidentialIssuesEvents) {
        this.confidentialIssuesEvents = confidentialIssuesEvents;
        return this;
    }

    public GitLabGroupIntegrationsGitlabSlackApplicationPayloadBuilder mergeRequestsEvents(final Boolean mergeRequestsEvents) {
        this.mergeRequestsEvents = mergeRequestsEvents;
        return this;
    }

    public GitLabGroupIntegrationsGitlabSlackApplicationPayloadBuilder noteEvents(final Boolean noteEvents) {
        this.noteEvents = noteEvents;
        return this;
    }

    public GitLabGroupIntegrationsGitlabSlackApplicationPayloadBuilder confidentialNoteEvents(final Boolean confidentialNoteEvents) {
        this.confidentialNoteEvents = confidentialNoteEvents;
        return this;
    }

    public GitLabGroupIntegrationsGitlabSlackApplicationPayloadBuilder tagPushEvents(final Boolean tagPushEvents) {
        this.tagPushEvents = tagPushEvents;
        return this;
    }

    public GitLabGroupIntegrationsGitlabSlackApplicationPayloadBuilder pipelineEvents(final Boolean pipelineEvents) {
        this.pipelineEvents = pipelineEvents;
        return this;
    }

    public GitLabGroupIntegrationsGitlabSlackApplicationPayloadBuilder wikiPageEvents(final Boolean wikiPageEvents) {
        this.wikiPageEvents = wikiPageEvents;
        return this;
    }

    public GitLabGroupIntegrationsGitlabSlackApplicationPayloadBuilder deploymentEvents(final Boolean deploymentEvents) {
        this.deploymentEvents = deploymentEvents;
        return this;
    }

    public GitLabGroupIntegrationsGitlabSlackApplicationPayloadBuilder incidentEvents(final Boolean incidentEvents) {
        this.incidentEvents = incidentEvents;
        return this;
    }

    public GitLabGroupIntegrationsGitlabSlackApplicationPayloadBuilder workItemEvents(final Boolean workItemEvents) {
        this.workItemEvents = workItemEvents;
        return this;
    }

    public GitLabGroupIntegrationsGitlabSlackApplicationPayloadBuilder confidentialWorkItemEvents(final Boolean confidentialWorkItemEvents) {
        this.confidentialWorkItemEvents = confidentialWorkItemEvents;
        return this;
    }

    public GitLabGroupIntegrationsGitlabSlackApplicationPayloadBuilder vulnerabilityEvents(final Boolean vulnerabilityEvents) {
        this.vulnerabilityEvents = vulnerabilityEvents;
        return this;
    }

    public GitLabGroupIntegrationsGitlabSlackApplicationPayloadBuilder alertEvents(final Boolean alertEvents) {
        this.alertEvents = alertEvents;
        return this;
    }

    public GitLabGroupIntegrationsGitlabSlackApplicationPayloadBuilder useInheritedSettings(final Boolean useInheritedSettings) {
        this.useInheritedSettings = useInheritedSettings;
        return this;
    }

    public GitLabGroupIntegrationsGitlabSlackApplicationPayloadBuilder filter(final Map<String, Object> filter) {
        this.filter = filter;
        return this;
    }

    public GitLabGroupIntegrationsGitlabSlackApplicationPayload build() {
        return new GitLabGroupIntegrationsGitlabSlackApplicationPayload(channel, notifyOnlyBrokenPipelines, notifyOnlyWhenPipelineStatusChanges, branchesToBeNotified, labelsToBeNotified, labelsToBeNotifiedBehavior, pushChannel, issueChannel, incidentChannel, alertChannel, confidentialIssueChannel, mergeRequestChannel, noteChannel, confidentialNoteChannel, tagPushChannel, deploymentChannel, pipelineChannel, wikiPageChannel, vulnerabilityChannel, pushEvents, issuesEvents, confidentialIssuesEvents, mergeRequestsEvents, noteEvents, confidentialNoteEvents, tagPushEvents, pipelineEvents, wikiPageEvents, deploymentEvents, incidentEvents, workItemEvents, confidentialWorkItemEvents, vulnerabilityEvents, alertEvents, useInheritedSettings, filter);
    }
}
