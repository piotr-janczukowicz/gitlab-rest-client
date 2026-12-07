package io.github.piotr_janczukowicz.gitlab.api.integrations;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class GitLabProjectIntegrationsWebexTeamsServicePayloadBuilder {

    private String webhook;
    private Boolean notifyOnlyBrokenPipelines;
    private Boolean notifyOnlyWhenPipelineStatusChanges;
    private String branchesToBeNotified;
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
    private Boolean useInheritedSettings;
    private Map<String, Object> filter;

    private GitLabProjectIntegrationsWebexTeamsServicePayloadBuilder() {}

    public static GitLabProjectIntegrationsWebexTeamsServicePayloadBuilder builder() {
        return new GitLabProjectIntegrationsWebexTeamsServicePayloadBuilder();
    }

    public static GitLabProjectIntegrationsWebexTeamsServicePayloadBuilder builder(final GitLabProjectIntegrationsWebexTeamsServicePayload from) {
        return new GitLabProjectIntegrationsWebexTeamsServicePayloadBuilder()
                .webhook(from.webhook())
                .notifyOnlyBrokenPipelines(from.notifyOnlyBrokenPipelines())
                .notifyOnlyWhenPipelineStatusChanges(from.notifyOnlyWhenPipelineStatusChanges())
                .branchesToBeNotified(from.branchesToBeNotified())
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
                .useInheritedSettings(from.useInheritedSettings())
                .filter(from.filter());
    }

    public GitLabProjectIntegrationsWebexTeamsServicePayloadBuilder webhook(final String webhook) {
        this.webhook = webhook;
        return this;
    }

    public GitLabProjectIntegrationsWebexTeamsServicePayloadBuilder notifyOnlyBrokenPipelines(final Boolean notifyOnlyBrokenPipelines) {
        this.notifyOnlyBrokenPipelines = notifyOnlyBrokenPipelines;
        return this;
    }

    public GitLabProjectIntegrationsWebexTeamsServicePayloadBuilder notifyOnlyWhenPipelineStatusChanges(final Boolean notifyOnlyWhenPipelineStatusChanges) {
        this.notifyOnlyWhenPipelineStatusChanges = notifyOnlyWhenPipelineStatusChanges;
        return this;
    }

    public GitLabProjectIntegrationsWebexTeamsServicePayloadBuilder branchesToBeNotified(final String branchesToBeNotified) {
        this.branchesToBeNotified = branchesToBeNotified;
        return this;
    }

    public GitLabProjectIntegrationsWebexTeamsServicePayloadBuilder pushEvents(final Boolean pushEvents) {
        this.pushEvents = pushEvents;
        return this;
    }

    public GitLabProjectIntegrationsWebexTeamsServicePayloadBuilder issuesEvents(final Boolean issuesEvents) {
        this.issuesEvents = issuesEvents;
        return this;
    }

    public GitLabProjectIntegrationsWebexTeamsServicePayloadBuilder confidentialIssuesEvents(final Boolean confidentialIssuesEvents) {
        this.confidentialIssuesEvents = confidentialIssuesEvents;
        return this;
    }

    public GitLabProjectIntegrationsWebexTeamsServicePayloadBuilder workItemEvents(final Boolean workItemEvents) {
        this.workItemEvents = workItemEvents;
        return this;
    }

    public GitLabProjectIntegrationsWebexTeamsServicePayloadBuilder confidentialWorkItemEvents(final Boolean confidentialWorkItemEvents) {
        this.confidentialWorkItemEvents = confidentialWorkItemEvents;
        return this;
    }

    public GitLabProjectIntegrationsWebexTeamsServicePayloadBuilder mergeRequestsEvents(final Boolean mergeRequestsEvents) {
        this.mergeRequestsEvents = mergeRequestsEvents;
        return this;
    }

    public GitLabProjectIntegrationsWebexTeamsServicePayloadBuilder noteEvents(final Boolean noteEvents) {
        this.noteEvents = noteEvents;
        return this;
    }

    public GitLabProjectIntegrationsWebexTeamsServicePayloadBuilder confidentialNoteEvents(final Boolean confidentialNoteEvents) {
        this.confidentialNoteEvents = confidentialNoteEvents;
        return this;
    }

    public GitLabProjectIntegrationsWebexTeamsServicePayloadBuilder tagPushEvents(final Boolean tagPushEvents) {
        this.tagPushEvents = tagPushEvents;
        return this;
    }

    public GitLabProjectIntegrationsWebexTeamsServicePayloadBuilder pipelineEvents(final Boolean pipelineEvents) {
        this.pipelineEvents = pipelineEvents;
        return this;
    }

    public GitLabProjectIntegrationsWebexTeamsServicePayloadBuilder wikiPageEvents(final Boolean wikiPageEvents) {
        this.wikiPageEvents = wikiPageEvents;
        return this;
    }

    public GitLabProjectIntegrationsWebexTeamsServicePayloadBuilder useInheritedSettings(final Boolean useInheritedSettings) {
        this.useInheritedSettings = useInheritedSettings;
        return this;
    }

    public GitLabProjectIntegrationsWebexTeamsServicePayloadBuilder filter(final Map<String, Object> filter) {
        this.filter = filter;
        return this;
    }

    public GitLabProjectIntegrationsWebexTeamsServicePayload build() {
        return new GitLabProjectIntegrationsWebexTeamsServicePayload(webhook, notifyOnlyBrokenPipelines, notifyOnlyWhenPipelineStatusChanges, branchesToBeNotified, pushEvents, issuesEvents, confidentialIssuesEvents, workItemEvents, confidentialWorkItemEvents, mergeRequestsEvents, noteEvents, confidentialNoteEvents, tagPushEvents, pipelineEvents, wikiPageEvents, useInheritedSettings, filter);
    }
}
