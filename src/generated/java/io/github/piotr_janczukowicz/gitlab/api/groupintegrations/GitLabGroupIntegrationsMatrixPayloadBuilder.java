package io.github.piotr_janczukowicz.gitlab.api.groupintegrations;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class GitLabGroupIntegrationsMatrixPayloadBuilder {

    private String hostname;
    private String token;
    private String room;
    private Boolean notifyOnlyBrokenPipelines;
    private Boolean notifyOnlyWhenPipelineStatusChanges;
    private String branchesToBeNotified;
    private Boolean pushEvents;
    private Boolean issuesEvents;
    private Boolean confidentialIssuesEvents;
    private Boolean mergeRequestsEvents;
    private Boolean noteEvents;
    private Boolean confidentialNoteEvents;
    private Boolean tagPushEvents;
    private Boolean pipelineEvents;
    private Boolean wikiPageEvents;
    private Boolean incidentEvents;
    private Boolean workItemEvents;
    private Boolean confidentialWorkItemEvents;
    private Boolean vulnerabilityEvents;
    private Boolean useInheritedSettings;
    private Map<String, Object> filter;

    private GitLabGroupIntegrationsMatrixPayloadBuilder() {}

    public static GitLabGroupIntegrationsMatrixPayloadBuilder builder() {
        return new GitLabGroupIntegrationsMatrixPayloadBuilder();
    }

    public static GitLabGroupIntegrationsMatrixPayloadBuilder builder(final GitLabGroupIntegrationsMatrixPayload from) {
        return new GitLabGroupIntegrationsMatrixPayloadBuilder()
                .hostname(from.hostname())
                .token(from.token())
                .room(from.room())
                .notifyOnlyBrokenPipelines(from.notifyOnlyBrokenPipelines())
                .notifyOnlyWhenPipelineStatusChanges(from.notifyOnlyWhenPipelineStatusChanges())
                .branchesToBeNotified(from.branchesToBeNotified())
                .pushEvents(from.pushEvents())
                .issuesEvents(from.issuesEvents())
                .confidentialIssuesEvents(from.confidentialIssuesEvents())
                .mergeRequestsEvents(from.mergeRequestsEvents())
                .noteEvents(from.noteEvents())
                .confidentialNoteEvents(from.confidentialNoteEvents())
                .tagPushEvents(from.tagPushEvents())
                .pipelineEvents(from.pipelineEvents())
                .wikiPageEvents(from.wikiPageEvents())
                .incidentEvents(from.incidentEvents())
                .workItemEvents(from.workItemEvents())
                .confidentialWorkItemEvents(from.confidentialWorkItemEvents())
                .vulnerabilityEvents(from.vulnerabilityEvents())
                .useInheritedSettings(from.useInheritedSettings())
                .filter(from.filter());
    }

    public GitLabGroupIntegrationsMatrixPayloadBuilder hostname(final String hostname) {
        this.hostname = hostname;
        return this;
    }

    public GitLabGroupIntegrationsMatrixPayloadBuilder token(final String token) {
        this.token = token;
        return this;
    }

    public GitLabGroupIntegrationsMatrixPayloadBuilder room(final String room) {
        this.room = room;
        return this;
    }

    public GitLabGroupIntegrationsMatrixPayloadBuilder notifyOnlyBrokenPipelines(final Boolean notifyOnlyBrokenPipelines) {
        this.notifyOnlyBrokenPipelines = notifyOnlyBrokenPipelines;
        return this;
    }

    public GitLabGroupIntegrationsMatrixPayloadBuilder notifyOnlyWhenPipelineStatusChanges(final Boolean notifyOnlyWhenPipelineStatusChanges) {
        this.notifyOnlyWhenPipelineStatusChanges = notifyOnlyWhenPipelineStatusChanges;
        return this;
    }

    public GitLabGroupIntegrationsMatrixPayloadBuilder branchesToBeNotified(final String branchesToBeNotified) {
        this.branchesToBeNotified = branchesToBeNotified;
        return this;
    }

    public GitLabGroupIntegrationsMatrixPayloadBuilder pushEvents(final Boolean pushEvents) {
        this.pushEvents = pushEvents;
        return this;
    }

    public GitLabGroupIntegrationsMatrixPayloadBuilder issuesEvents(final Boolean issuesEvents) {
        this.issuesEvents = issuesEvents;
        return this;
    }

    public GitLabGroupIntegrationsMatrixPayloadBuilder confidentialIssuesEvents(final Boolean confidentialIssuesEvents) {
        this.confidentialIssuesEvents = confidentialIssuesEvents;
        return this;
    }

    public GitLabGroupIntegrationsMatrixPayloadBuilder mergeRequestsEvents(final Boolean mergeRequestsEvents) {
        this.mergeRequestsEvents = mergeRequestsEvents;
        return this;
    }

    public GitLabGroupIntegrationsMatrixPayloadBuilder noteEvents(final Boolean noteEvents) {
        this.noteEvents = noteEvents;
        return this;
    }

    public GitLabGroupIntegrationsMatrixPayloadBuilder confidentialNoteEvents(final Boolean confidentialNoteEvents) {
        this.confidentialNoteEvents = confidentialNoteEvents;
        return this;
    }

    public GitLabGroupIntegrationsMatrixPayloadBuilder tagPushEvents(final Boolean tagPushEvents) {
        this.tagPushEvents = tagPushEvents;
        return this;
    }

    public GitLabGroupIntegrationsMatrixPayloadBuilder pipelineEvents(final Boolean pipelineEvents) {
        this.pipelineEvents = pipelineEvents;
        return this;
    }

    public GitLabGroupIntegrationsMatrixPayloadBuilder wikiPageEvents(final Boolean wikiPageEvents) {
        this.wikiPageEvents = wikiPageEvents;
        return this;
    }

    public GitLabGroupIntegrationsMatrixPayloadBuilder incidentEvents(final Boolean incidentEvents) {
        this.incidentEvents = incidentEvents;
        return this;
    }

    public GitLabGroupIntegrationsMatrixPayloadBuilder workItemEvents(final Boolean workItemEvents) {
        this.workItemEvents = workItemEvents;
        return this;
    }

    public GitLabGroupIntegrationsMatrixPayloadBuilder confidentialWorkItemEvents(final Boolean confidentialWorkItemEvents) {
        this.confidentialWorkItemEvents = confidentialWorkItemEvents;
        return this;
    }

    public GitLabGroupIntegrationsMatrixPayloadBuilder vulnerabilityEvents(final Boolean vulnerabilityEvents) {
        this.vulnerabilityEvents = vulnerabilityEvents;
        return this;
    }

    public GitLabGroupIntegrationsMatrixPayloadBuilder useInheritedSettings(final Boolean useInheritedSettings) {
        this.useInheritedSettings = useInheritedSettings;
        return this;
    }

    public GitLabGroupIntegrationsMatrixPayloadBuilder filter(final Map<String, Object> filter) {
        this.filter = filter;
        return this;
    }

    public GitLabGroupIntegrationsMatrixPayload build() {
        return new GitLabGroupIntegrationsMatrixPayload(hostname, token, room, notifyOnlyBrokenPipelines, notifyOnlyWhenPipelineStatusChanges, branchesToBeNotified, pushEvents, issuesEvents, confidentialIssuesEvents, mergeRequestsEvents, noteEvents, confidentialNoteEvents, tagPushEvents, pipelineEvents, wikiPageEvents, incidentEvents, workItemEvents, confidentialWorkItemEvents, vulnerabilityEvents, useInheritedSettings, filter);
    }
}
