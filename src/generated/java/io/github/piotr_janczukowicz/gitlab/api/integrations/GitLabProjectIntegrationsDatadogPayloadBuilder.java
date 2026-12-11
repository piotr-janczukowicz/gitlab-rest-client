package io.github.piotr_janczukowicz.gitlab.api.integrations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectIntegrationsDatadogPayloadBuilder {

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

    private GitLabProjectIntegrationsDatadogPayloadBuilder() {}

    public static GitLabProjectIntegrationsDatadogPayloadBuilder builder() {
        return new GitLabProjectIntegrationsDatadogPayloadBuilder();
    }

    public static GitLabProjectIntegrationsDatadogPayloadBuilder builder(final GitLabProjectIntegrationsDatadogPayload from) {
        return new GitLabProjectIntegrationsDatadogPayloadBuilder()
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

    public GitLabProjectIntegrationsDatadogPayloadBuilder datadogSite(final String datadogSite) {
        this.datadogSite = datadogSite;
        return this;
    }

    public GitLabProjectIntegrationsDatadogPayloadBuilder apiUrl(final String apiUrl) {
        this.apiUrl = apiUrl;
        return this;
    }

    public GitLabProjectIntegrationsDatadogPayloadBuilder apiKey(final String apiKey) {
        this.apiKey = apiKey;
        return this;
    }

    public GitLabProjectIntegrationsDatadogPayloadBuilder datadogCiVisibility(final Boolean datadogCiVisibility) {
        this.datadogCiVisibility = datadogCiVisibility;
        return this;
    }

    public GitLabProjectIntegrationsDatadogPayloadBuilder archiveTraceEvents(final Boolean archiveTraceEvents) {
        this.archiveTraceEvents = archiveTraceEvents;
        return this;
    }

    public GitLabProjectIntegrationsDatadogPayloadBuilder datadogExcludePipelineVariables(final Boolean datadogExcludePipelineVariables) {
        this.datadogExcludePipelineVariables = datadogExcludePipelineVariables;
        return this;
    }

    public GitLabProjectIntegrationsDatadogPayloadBuilder datadogService(final String datadogService) {
        this.datadogService = datadogService;
        return this;
    }

    public GitLabProjectIntegrationsDatadogPayloadBuilder datadogEnv(final String datadogEnv) {
        this.datadogEnv = datadogEnv;
        return this;
    }

    public GitLabProjectIntegrationsDatadogPayloadBuilder datadogTags(final String datadogTags) {
        this.datadogTags = datadogTags;
        return this;
    }

    public GitLabProjectIntegrationsDatadogPayloadBuilder pipelineEvents(final Boolean pipelineEvents) {
        this.pipelineEvents = pipelineEvents;
        return this;
    }

    public GitLabProjectIntegrationsDatadogPayloadBuilder buildEvents(final Boolean buildEvents) {
        this.buildEvents = buildEvents;
        return this;
    }

    public GitLabProjectIntegrationsDatadogPayloadBuilder pushEvents(final Boolean pushEvents) {
        this.pushEvents = pushEvents;
        return this;
    }

    public GitLabProjectIntegrationsDatadogPayloadBuilder mergeRequestsEvents(final Boolean mergeRequestsEvents) {
        this.mergeRequestsEvents = mergeRequestsEvents;
        return this;
    }

    public GitLabProjectIntegrationsDatadogPayloadBuilder noteEvents(final Boolean noteEvents) {
        this.noteEvents = noteEvents;
        return this;
    }

    public GitLabProjectIntegrationsDatadogPayloadBuilder tagPushEvents(final Boolean tagPushEvents) {
        this.tagPushEvents = tagPushEvents;
        return this;
    }

    public GitLabProjectIntegrationsDatadogPayloadBuilder subgroupEvents(final Boolean subgroupEvents) {
        this.subgroupEvents = subgroupEvents;
        return this;
    }

    public GitLabProjectIntegrationsDatadogPayloadBuilder projectEvents(final Boolean projectEvents) {
        this.projectEvents = projectEvents;
        return this;
    }

    public GitLabProjectIntegrationsDatadogPayloadBuilder useInheritedSettings(final Boolean useInheritedSettings) {
        this.useInheritedSettings = useInheritedSettings;
        return this;
    }

    public GitLabProjectIntegrationsDatadogPayload build() {
        return new GitLabProjectIntegrationsDatadogPayload(datadogSite, apiUrl, apiKey, datadogCiVisibility, archiveTraceEvents, datadogExcludePipelineVariables, datadogService, datadogEnv, datadogTags, pipelineEvents, buildEvents, pushEvents, mergeRequestsEvents, noteEvents, tagPushEvents, subgroupEvents, projectEvents, useInheritedSettings);
    }
}
