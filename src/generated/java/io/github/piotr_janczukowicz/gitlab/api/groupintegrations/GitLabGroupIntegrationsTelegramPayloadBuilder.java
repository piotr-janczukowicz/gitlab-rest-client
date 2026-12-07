package io.github.piotr_janczukowicz.gitlab.api.groupintegrations;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class GitLabGroupIntegrationsTelegramPayloadBuilder {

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

    private GitLabGroupIntegrationsTelegramPayloadBuilder() {}

    public static GitLabGroupIntegrationsTelegramPayloadBuilder builder() {
        return new GitLabGroupIntegrationsTelegramPayloadBuilder();
    }

    public static GitLabGroupIntegrationsTelegramPayloadBuilder builder(final GitLabGroupIntegrationsTelegramPayload from) {
        return new GitLabGroupIntegrationsTelegramPayloadBuilder()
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

    public GitLabGroupIntegrationsTelegramPayloadBuilder hostname(final String hostname) {
        this.hostname = hostname;
        return this;
    }

    public GitLabGroupIntegrationsTelegramPayloadBuilder token(final String token) {
        this.token = token;
        return this;
    }

    public GitLabGroupIntegrationsTelegramPayloadBuilder room(final String room) {
        this.room = room;
        return this;
    }

    public GitLabGroupIntegrationsTelegramPayloadBuilder thread(final String thread) {
        this.thread = thread;
        return this;
    }

    public GitLabGroupIntegrationsTelegramPayloadBuilder notifyOnlyBrokenPipelines(final Boolean notifyOnlyBrokenPipelines) {
        this.notifyOnlyBrokenPipelines = notifyOnlyBrokenPipelines;
        return this;
    }

    public GitLabGroupIntegrationsTelegramPayloadBuilder notifyOnlyWhenPipelineStatusChanges(final Boolean notifyOnlyWhenPipelineStatusChanges) {
        this.notifyOnlyWhenPipelineStatusChanges = notifyOnlyWhenPipelineStatusChanges;
        return this;
    }

    public GitLabGroupIntegrationsTelegramPayloadBuilder branchesToBeNotified(final String branchesToBeNotified) {
        this.branchesToBeNotified = branchesToBeNotified;
        return this;
    }

    public GitLabGroupIntegrationsTelegramPayloadBuilder disableLinkPreviews(final Boolean disableLinkPreviews) {
        this.disableLinkPreviews = disableLinkPreviews;
        return this;
    }

    public GitLabGroupIntegrationsTelegramPayloadBuilder pushEvents(final Boolean pushEvents) {
        this.pushEvents = pushEvents;
        return this;
    }

    public GitLabGroupIntegrationsTelegramPayloadBuilder issuesEvents(final Boolean issuesEvents) {
        this.issuesEvents = issuesEvents;
        return this;
    }

    public GitLabGroupIntegrationsTelegramPayloadBuilder confidentialIssuesEvents(final Boolean confidentialIssuesEvents) {
        this.confidentialIssuesEvents = confidentialIssuesEvents;
        return this;
    }

    public GitLabGroupIntegrationsTelegramPayloadBuilder mergeRequestsEvents(final Boolean mergeRequestsEvents) {
        this.mergeRequestsEvents = mergeRequestsEvents;
        return this;
    }

    public GitLabGroupIntegrationsTelegramPayloadBuilder noteEvents(final Boolean noteEvents) {
        this.noteEvents = noteEvents;
        return this;
    }

    public GitLabGroupIntegrationsTelegramPayloadBuilder confidentialNoteEvents(final Boolean confidentialNoteEvents) {
        this.confidentialNoteEvents = confidentialNoteEvents;
        return this;
    }

    public GitLabGroupIntegrationsTelegramPayloadBuilder tagPushEvents(final Boolean tagPushEvents) {
        this.tagPushEvents = tagPushEvents;
        return this;
    }

    public GitLabGroupIntegrationsTelegramPayloadBuilder pipelineEvents(final Boolean pipelineEvents) {
        this.pipelineEvents = pipelineEvents;
        return this;
    }

    public GitLabGroupIntegrationsTelegramPayloadBuilder wikiPageEvents(final Boolean wikiPageEvents) {
        this.wikiPageEvents = wikiPageEvents;
        return this;
    }

    public GitLabGroupIntegrationsTelegramPayloadBuilder incidentEvents(final Boolean incidentEvents) {
        this.incidentEvents = incidentEvents;
        return this;
    }

    public GitLabGroupIntegrationsTelegramPayloadBuilder workItemEvents(final Boolean workItemEvents) {
        this.workItemEvents = workItemEvents;
        return this;
    }

    public GitLabGroupIntegrationsTelegramPayloadBuilder confidentialWorkItemEvents(final Boolean confidentialWorkItemEvents) {
        this.confidentialWorkItemEvents = confidentialWorkItemEvents;
        return this;
    }

    public GitLabGroupIntegrationsTelegramPayloadBuilder vulnerabilityEvents(final Boolean vulnerabilityEvents) {
        this.vulnerabilityEvents = vulnerabilityEvents;
        return this;
    }

    public GitLabGroupIntegrationsTelegramPayloadBuilder useInheritedSettings(final Boolean useInheritedSettings) {
        this.useInheritedSettings = useInheritedSettings;
        return this;
    }

    public GitLabGroupIntegrationsTelegramPayloadBuilder filter(final Map<String, Object> filter) {
        this.filter = filter;
        return this;
    }

    public GitLabGroupIntegrationsTelegramPayload build() {
        return new GitLabGroupIntegrationsTelegramPayload(hostname, token, room, thread, notifyOnlyBrokenPipelines, notifyOnlyWhenPipelineStatusChanges, branchesToBeNotified, disableLinkPreviews, pushEvents, issuesEvents, confidentialIssuesEvents, mergeRequestsEvents, noteEvents, confidentialNoteEvents, tagPushEvents, pipelineEvents, wikiPageEvents, incidentEvents, workItemEvents, confidentialWorkItemEvents, vulnerabilityEvents, useInheritedSettings, filter);
    }
}
