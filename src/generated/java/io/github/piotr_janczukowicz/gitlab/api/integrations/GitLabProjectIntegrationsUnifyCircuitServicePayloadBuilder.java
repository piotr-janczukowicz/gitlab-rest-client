package io.github.piotr_janczukowicz.gitlab.api.integrations;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class GitLabProjectIntegrationsUnifyCircuitServicePayloadBuilder {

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

    private GitLabProjectIntegrationsUnifyCircuitServicePayloadBuilder() {}

    public static GitLabProjectIntegrationsUnifyCircuitServicePayloadBuilder builder() {
        return new GitLabProjectIntegrationsUnifyCircuitServicePayloadBuilder();
    }

    public static GitLabProjectIntegrationsUnifyCircuitServicePayloadBuilder builder(final GitLabProjectIntegrationsUnifyCircuitServicePayload from) {
        return new GitLabProjectIntegrationsUnifyCircuitServicePayloadBuilder()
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

    public GitLabProjectIntegrationsUnifyCircuitServicePayloadBuilder webhook(final String webhook) {
        this.webhook = webhook;
        return this;
    }

    public GitLabProjectIntegrationsUnifyCircuitServicePayloadBuilder notifyOnlyBrokenPipelines(final Boolean notifyOnlyBrokenPipelines) {
        this.notifyOnlyBrokenPipelines = notifyOnlyBrokenPipelines;
        return this;
    }

    public GitLabProjectIntegrationsUnifyCircuitServicePayloadBuilder notifyOnlyWhenPipelineStatusChanges(final Boolean notifyOnlyWhenPipelineStatusChanges) {
        this.notifyOnlyWhenPipelineStatusChanges = notifyOnlyWhenPipelineStatusChanges;
        return this;
    }

    public GitLabProjectIntegrationsUnifyCircuitServicePayloadBuilder branchesToBeNotified(final String branchesToBeNotified) {
        this.branchesToBeNotified = branchesToBeNotified;
        return this;
    }

    public GitLabProjectIntegrationsUnifyCircuitServicePayloadBuilder pushEvents(final Boolean pushEvents) {
        this.pushEvents = pushEvents;
        return this;
    }

    public GitLabProjectIntegrationsUnifyCircuitServicePayloadBuilder issuesEvents(final Boolean issuesEvents) {
        this.issuesEvents = issuesEvents;
        return this;
    }

    public GitLabProjectIntegrationsUnifyCircuitServicePayloadBuilder confidentialIssuesEvents(final Boolean confidentialIssuesEvents) {
        this.confidentialIssuesEvents = confidentialIssuesEvents;
        return this;
    }

    public GitLabProjectIntegrationsUnifyCircuitServicePayloadBuilder workItemEvents(final Boolean workItemEvents) {
        this.workItemEvents = workItemEvents;
        return this;
    }

    public GitLabProjectIntegrationsUnifyCircuitServicePayloadBuilder confidentialWorkItemEvents(final Boolean confidentialWorkItemEvents) {
        this.confidentialWorkItemEvents = confidentialWorkItemEvents;
        return this;
    }

    public GitLabProjectIntegrationsUnifyCircuitServicePayloadBuilder mergeRequestsEvents(final Boolean mergeRequestsEvents) {
        this.mergeRequestsEvents = mergeRequestsEvents;
        return this;
    }

    public GitLabProjectIntegrationsUnifyCircuitServicePayloadBuilder noteEvents(final Boolean noteEvents) {
        this.noteEvents = noteEvents;
        return this;
    }

    public GitLabProjectIntegrationsUnifyCircuitServicePayloadBuilder confidentialNoteEvents(final Boolean confidentialNoteEvents) {
        this.confidentialNoteEvents = confidentialNoteEvents;
        return this;
    }

    public GitLabProjectIntegrationsUnifyCircuitServicePayloadBuilder tagPushEvents(final Boolean tagPushEvents) {
        this.tagPushEvents = tagPushEvents;
        return this;
    }

    public GitLabProjectIntegrationsUnifyCircuitServicePayloadBuilder pipelineEvents(final Boolean pipelineEvents) {
        this.pipelineEvents = pipelineEvents;
        return this;
    }

    public GitLabProjectIntegrationsUnifyCircuitServicePayloadBuilder wikiPageEvents(final Boolean wikiPageEvents) {
        this.wikiPageEvents = wikiPageEvents;
        return this;
    }

    public GitLabProjectIntegrationsUnifyCircuitServicePayloadBuilder useInheritedSettings(final Boolean useInheritedSettings) {
        this.useInheritedSettings = useInheritedSettings;
        return this;
    }

    public GitLabProjectIntegrationsUnifyCircuitServicePayloadBuilder filter(final Map<String, Object> filter) {
        this.filter = filter;
        return this;
    }

    public GitLabProjectIntegrationsUnifyCircuitServicePayload build() {
        return new GitLabProjectIntegrationsUnifyCircuitServicePayload(webhook, notifyOnlyBrokenPipelines, notifyOnlyWhenPipelineStatusChanges, branchesToBeNotified, pushEvents, issuesEvents, confidentialIssuesEvents, workItemEvents, confidentialWorkItemEvents, mergeRequestsEvents, noteEvents, confidentialNoteEvents, tagPushEvents, pipelineEvents, wikiPageEvents, useInheritedSettings, filter);
    }
}
