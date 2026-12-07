package io.github.piotr_janczukowicz.gitlab.api.integrations;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class GitLabProjectIntegrationsTelegramServicePayloadBuilder {

    private String hostname;
    private String token;
    private String room;
    private String thread;
    private Boolean notifyOnlyBrokenPipelines;
    private Boolean notifyOnlyWhenPipelineStatusChanges;
    private String branchesToBeNotified;
    private Boolean disableLinkPreviews;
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

    private GitLabProjectIntegrationsTelegramServicePayloadBuilder() {}

    public static GitLabProjectIntegrationsTelegramServicePayloadBuilder builder() {
        return new GitLabProjectIntegrationsTelegramServicePayloadBuilder();
    }

    public static GitLabProjectIntegrationsTelegramServicePayloadBuilder builder(final GitLabProjectIntegrationsTelegramServicePayload from) {
        return new GitLabProjectIntegrationsTelegramServicePayloadBuilder()
                .hostname(from.hostname())
                .token(from.token())
                .room(from.room())
                .thread(from.thread())
                .notifyOnlyBrokenPipelines(from.notifyOnlyBrokenPipelines())
                .notifyOnlyWhenPipelineStatusChanges(from.notifyOnlyWhenPipelineStatusChanges())
                .branchesToBeNotified(from.branchesToBeNotified())
                .disableLinkPreviews(from.disableLinkPreviews())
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

    public GitLabProjectIntegrationsTelegramServicePayloadBuilder hostname(final String hostname) {
        this.hostname = hostname;
        return this;
    }

    public GitLabProjectIntegrationsTelegramServicePayloadBuilder token(final String token) {
        this.token = token;
        return this;
    }

    public GitLabProjectIntegrationsTelegramServicePayloadBuilder room(final String room) {
        this.room = room;
        return this;
    }

    public GitLabProjectIntegrationsTelegramServicePayloadBuilder thread(final String thread) {
        this.thread = thread;
        return this;
    }

    public GitLabProjectIntegrationsTelegramServicePayloadBuilder notifyOnlyBrokenPipelines(final Boolean notifyOnlyBrokenPipelines) {
        this.notifyOnlyBrokenPipelines = notifyOnlyBrokenPipelines;
        return this;
    }

    public GitLabProjectIntegrationsTelegramServicePayloadBuilder notifyOnlyWhenPipelineStatusChanges(final Boolean notifyOnlyWhenPipelineStatusChanges) {
        this.notifyOnlyWhenPipelineStatusChanges = notifyOnlyWhenPipelineStatusChanges;
        return this;
    }

    public GitLabProjectIntegrationsTelegramServicePayloadBuilder branchesToBeNotified(final String branchesToBeNotified) {
        this.branchesToBeNotified = branchesToBeNotified;
        return this;
    }

    public GitLabProjectIntegrationsTelegramServicePayloadBuilder disableLinkPreviews(final Boolean disableLinkPreviews) {
        this.disableLinkPreviews = disableLinkPreviews;
        return this;
    }

    public GitLabProjectIntegrationsTelegramServicePayloadBuilder pushEvents(final Boolean pushEvents) {
        this.pushEvents = pushEvents;
        return this;
    }

    public GitLabProjectIntegrationsTelegramServicePayloadBuilder issuesEvents(final Boolean issuesEvents) {
        this.issuesEvents = issuesEvents;
        return this;
    }

    public GitLabProjectIntegrationsTelegramServicePayloadBuilder confidentialIssuesEvents(final Boolean confidentialIssuesEvents) {
        this.confidentialIssuesEvents = confidentialIssuesEvents;
        return this;
    }

    public GitLabProjectIntegrationsTelegramServicePayloadBuilder mergeRequestsEvents(final Boolean mergeRequestsEvents) {
        this.mergeRequestsEvents = mergeRequestsEvents;
        return this;
    }

    public GitLabProjectIntegrationsTelegramServicePayloadBuilder noteEvents(final Boolean noteEvents) {
        this.noteEvents = noteEvents;
        return this;
    }

    public GitLabProjectIntegrationsTelegramServicePayloadBuilder confidentialNoteEvents(final Boolean confidentialNoteEvents) {
        this.confidentialNoteEvents = confidentialNoteEvents;
        return this;
    }

    public GitLabProjectIntegrationsTelegramServicePayloadBuilder tagPushEvents(final Boolean tagPushEvents) {
        this.tagPushEvents = tagPushEvents;
        return this;
    }

    public GitLabProjectIntegrationsTelegramServicePayloadBuilder pipelineEvents(final Boolean pipelineEvents) {
        this.pipelineEvents = pipelineEvents;
        return this;
    }

    public GitLabProjectIntegrationsTelegramServicePayloadBuilder wikiPageEvents(final Boolean wikiPageEvents) {
        this.wikiPageEvents = wikiPageEvents;
        return this;
    }

    public GitLabProjectIntegrationsTelegramServicePayloadBuilder incidentEvents(final Boolean incidentEvents) {
        this.incidentEvents = incidentEvents;
        return this;
    }

    public GitLabProjectIntegrationsTelegramServicePayloadBuilder workItemEvents(final Boolean workItemEvents) {
        this.workItemEvents = workItemEvents;
        return this;
    }

    public GitLabProjectIntegrationsTelegramServicePayloadBuilder confidentialWorkItemEvents(final Boolean confidentialWorkItemEvents) {
        this.confidentialWorkItemEvents = confidentialWorkItemEvents;
        return this;
    }

    public GitLabProjectIntegrationsTelegramServicePayloadBuilder vulnerabilityEvents(final Boolean vulnerabilityEvents) {
        this.vulnerabilityEvents = vulnerabilityEvents;
        return this;
    }

    public GitLabProjectIntegrationsTelegramServicePayloadBuilder useInheritedSettings(final Boolean useInheritedSettings) {
        this.useInheritedSettings = useInheritedSettings;
        return this;
    }

    public GitLabProjectIntegrationsTelegramServicePayloadBuilder filter(final Map<String, Object> filter) {
        this.filter = filter;
        return this;
    }

    public GitLabProjectIntegrationsTelegramServicePayload build() {
        return new GitLabProjectIntegrationsTelegramServicePayload(hostname, token, room, thread, notifyOnlyBrokenPipelines, notifyOnlyWhenPipelineStatusChanges, branchesToBeNotified, disableLinkPreviews, pushEvents, issuesEvents, confidentialIssuesEvents, mergeRequestsEvents, noteEvents, confidentialNoteEvents, tagPushEvents, pipelineEvents, wikiPageEvents, incidentEvents, workItemEvents, confidentialWorkItemEvents, vulnerabilityEvents, useInheritedSettings, filter);
    }
}
