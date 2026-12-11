package io.github.piotr_janczukowicz.gitlab.api.integrations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectIntegrationsDatadogServicePayloadBuilder {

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

    private GitLabProjectIntegrationsDatadogServicePayloadBuilder() {}

    public static GitLabProjectIntegrationsDatadogServicePayloadBuilder builder() {
        return new GitLabProjectIntegrationsDatadogServicePayloadBuilder();
    }

    public static GitLabProjectIntegrationsDatadogServicePayloadBuilder builder(final GitLabProjectIntegrationsDatadogServicePayload from) {
        return new GitLabProjectIntegrationsDatadogServicePayloadBuilder()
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

    public GitLabProjectIntegrationsDatadogServicePayloadBuilder datadogSite(final String datadogSite) {
        this.datadogSite = datadogSite;
        return this;
    }

    public GitLabProjectIntegrationsDatadogServicePayloadBuilder apiUrl(final String apiUrl) {
        this.apiUrl = apiUrl;
        return this;
    }

    public GitLabProjectIntegrationsDatadogServicePayloadBuilder apiKey(final String apiKey) {
        this.apiKey = apiKey;
        return this;
    }

    public GitLabProjectIntegrationsDatadogServicePayloadBuilder datadogCiVisibility(final Boolean datadogCiVisibility) {
        this.datadogCiVisibility = datadogCiVisibility;
        return this;
    }

    public GitLabProjectIntegrationsDatadogServicePayloadBuilder archiveTraceEvents(final Boolean archiveTraceEvents) {
        this.archiveTraceEvents = archiveTraceEvents;
        return this;
    }

    public GitLabProjectIntegrationsDatadogServicePayloadBuilder datadogExcludePipelineVariables(final Boolean datadogExcludePipelineVariables) {
        this.datadogExcludePipelineVariables = datadogExcludePipelineVariables;
        return this;
    }

    public GitLabProjectIntegrationsDatadogServicePayloadBuilder datadogService(final String datadogService) {
        this.datadogService = datadogService;
        return this;
    }

    public GitLabProjectIntegrationsDatadogServicePayloadBuilder datadogEnv(final String datadogEnv) {
        this.datadogEnv = datadogEnv;
        return this;
    }

    public GitLabProjectIntegrationsDatadogServicePayloadBuilder datadogTags(final String datadogTags) {
        this.datadogTags = datadogTags;
        return this;
    }

    public GitLabProjectIntegrationsDatadogServicePayloadBuilder pipelineEvents(final Boolean pipelineEvents) {
        this.pipelineEvents = pipelineEvents;
        return this;
    }

    public GitLabProjectIntegrationsDatadogServicePayloadBuilder buildEvents(final Boolean buildEvents) {
        this.buildEvents = buildEvents;
        return this;
    }

    public GitLabProjectIntegrationsDatadogServicePayloadBuilder pushEvents(final Boolean pushEvents) {
        this.pushEvents = pushEvents;
        return this;
    }

    public GitLabProjectIntegrationsDatadogServicePayloadBuilder mergeRequestsEvents(final Boolean mergeRequestsEvents) {
        this.mergeRequestsEvents = mergeRequestsEvents;
        return this;
    }

    public GitLabProjectIntegrationsDatadogServicePayloadBuilder noteEvents(final Boolean noteEvents) {
        this.noteEvents = noteEvents;
        return this;
    }

    public GitLabProjectIntegrationsDatadogServicePayloadBuilder tagPushEvents(final Boolean tagPushEvents) {
        this.tagPushEvents = tagPushEvents;
        return this;
    }

    public GitLabProjectIntegrationsDatadogServicePayloadBuilder subgroupEvents(final Boolean subgroupEvents) {
        this.subgroupEvents = subgroupEvents;
        return this;
    }

    public GitLabProjectIntegrationsDatadogServicePayloadBuilder projectEvents(final Boolean projectEvents) {
        this.projectEvents = projectEvents;
        return this;
    }

    public GitLabProjectIntegrationsDatadogServicePayloadBuilder useInheritedSettings(final Boolean useInheritedSettings) {
        this.useInheritedSettings = useInheritedSettings;
        return this;
    }

    public GitLabProjectIntegrationsDatadogServicePayload build() {
        return new GitLabProjectIntegrationsDatadogServicePayload(datadogSite, apiUrl, apiKey, datadogCiVisibility, archiveTraceEvents, datadogExcludePipelineVariables, datadogService, datadogEnv, datadogTags, pipelineEvents, buildEvents, pushEvents, mergeRequestsEvents, noteEvents, tagPushEvents, subgroupEvents, projectEvents, useInheritedSettings);
    }
}
