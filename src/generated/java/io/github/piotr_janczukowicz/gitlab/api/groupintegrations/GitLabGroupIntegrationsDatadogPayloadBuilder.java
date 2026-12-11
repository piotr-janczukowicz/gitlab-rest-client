package io.github.piotr_janczukowicz.gitlab.api.groupintegrations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupIntegrationsDatadogPayloadBuilder {

    private String datadogSite;
    private String apiUrl;
    private String apiKey;
    private Boolean datadogCiVisibility;
    private Boolean archiveTraceEvents;
    private Boolean datadogExcludePipelineVariables;
    private String datadogService;
    private String datadogEnv;
    private String datadogTags;
    private Boolean pipelineEvents;
    private Boolean buildEvents;
    private Boolean pushEvents;
    private Boolean mergeRequestsEvents;
    private Boolean noteEvents;
    private Boolean tagPushEvents;
    private Boolean subgroupEvents;
    private Boolean projectEvents;
    private Boolean useInheritedSettings;

    private GitLabGroupIntegrationsDatadogPayloadBuilder() {}

    public static GitLabGroupIntegrationsDatadogPayloadBuilder builder() {
        return new GitLabGroupIntegrationsDatadogPayloadBuilder();
    }

    public static GitLabGroupIntegrationsDatadogPayloadBuilder builder(final GitLabGroupIntegrationsDatadogPayload from) {
        return new GitLabGroupIntegrationsDatadogPayloadBuilder()
                .datadogSite(from.datadogSite())
                .apiUrl(from.apiUrl())
                .apiKey(from.apiKey())
                .datadogCiVisibility(from.datadogCiVisibility())
                .archiveTraceEvents(from.archiveTraceEvents())
                .datadogExcludePipelineVariables(from.datadogExcludePipelineVariables())
                .datadogService(from.datadogService())
                .datadogEnv(from.datadogEnv())
                .datadogTags(from.datadogTags())
                .pipelineEvents(from.pipelineEvents())
                .buildEvents(from.buildEvents())
                .pushEvents(from.pushEvents())
                .mergeRequestsEvents(from.mergeRequestsEvents())
                .noteEvents(from.noteEvents())
                .tagPushEvents(from.tagPushEvents())
                .subgroupEvents(from.subgroupEvents())
                .projectEvents(from.projectEvents())
                .useInheritedSettings(from.useInheritedSettings());
    }

    public GitLabGroupIntegrationsDatadogPayloadBuilder datadogSite(final String datadogSite) {
        this.datadogSite = datadogSite;
        return this;
    }

    public GitLabGroupIntegrationsDatadogPayloadBuilder apiUrl(final String apiUrl) {
        this.apiUrl = apiUrl;
        return this;
    }

    public GitLabGroupIntegrationsDatadogPayloadBuilder apiKey(final String apiKey) {
        this.apiKey = apiKey;
        return this;
    }

    public GitLabGroupIntegrationsDatadogPayloadBuilder datadogCiVisibility(final Boolean datadogCiVisibility) {
        this.datadogCiVisibility = datadogCiVisibility;
        return this;
    }

    public GitLabGroupIntegrationsDatadogPayloadBuilder archiveTraceEvents(final Boolean archiveTraceEvents) {
        this.archiveTraceEvents = archiveTraceEvents;
        return this;
    }

    public GitLabGroupIntegrationsDatadogPayloadBuilder datadogExcludePipelineVariables(final Boolean datadogExcludePipelineVariables) {
        this.datadogExcludePipelineVariables = datadogExcludePipelineVariables;
        return this;
    }

    public GitLabGroupIntegrationsDatadogPayloadBuilder datadogService(final String datadogService) {
        this.datadogService = datadogService;
        return this;
    }

    public GitLabGroupIntegrationsDatadogPayloadBuilder datadogEnv(final String datadogEnv) {
        this.datadogEnv = datadogEnv;
        return this;
    }

    public GitLabGroupIntegrationsDatadogPayloadBuilder datadogTags(final String datadogTags) {
        this.datadogTags = datadogTags;
        return this;
    }

    public GitLabGroupIntegrationsDatadogPayloadBuilder pipelineEvents(final Boolean pipelineEvents) {
        this.pipelineEvents = pipelineEvents;
        return this;
    }

    public GitLabGroupIntegrationsDatadogPayloadBuilder buildEvents(final Boolean buildEvents) {
        this.buildEvents = buildEvents;
        return this;
    }

    public GitLabGroupIntegrationsDatadogPayloadBuilder pushEvents(final Boolean pushEvents) {
        this.pushEvents = pushEvents;
        return this;
    }

    public GitLabGroupIntegrationsDatadogPayloadBuilder mergeRequestsEvents(final Boolean mergeRequestsEvents) {
        this.mergeRequestsEvents = mergeRequestsEvents;
        return this;
    }

    public GitLabGroupIntegrationsDatadogPayloadBuilder noteEvents(final Boolean noteEvents) {
        this.noteEvents = noteEvents;
        return this;
    }

    public GitLabGroupIntegrationsDatadogPayloadBuilder tagPushEvents(final Boolean tagPushEvents) {
        this.tagPushEvents = tagPushEvents;
        return this;
    }

    public GitLabGroupIntegrationsDatadogPayloadBuilder subgroupEvents(final Boolean subgroupEvents) {
        this.subgroupEvents = subgroupEvents;
        return this;
    }

    public GitLabGroupIntegrationsDatadogPayloadBuilder projectEvents(final Boolean projectEvents) {
        this.projectEvents = projectEvents;
        return this;
    }

    public GitLabGroupIntegrationsDatadogPayloadBuilder useInheritedSettings(final Boolean useInheritedSettings) {
        this.useInheritedSettings = useInheritedSettings;
        return this;
    }

    public GitLabGroupIntegrationsDatadogPayload build() {
        return new GitLabGroupIntegrationsDatadogPayload(datadogSite, apiUrl, apiKey, datadogCiVisibility, archiveTraceEvents, datadogExcludePipelineVariables, datadogService, datadogEnv, datadogTags, pipelineEvents, buildEvents, pushEvents, mergeRequestsEvents, noteEvents, tagPushEvents, subgroupEvents, projectEvents, useInheritedSettings);
    }
}
