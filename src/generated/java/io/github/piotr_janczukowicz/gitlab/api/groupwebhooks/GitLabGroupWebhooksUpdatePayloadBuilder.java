package io.github.piotr_janczukowicz.gitlab.api.groupwebhooks;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabGroupWebhooksUpdatePayloadBuilder {

    private String url;
    private String name;
    private String description;
    private Boolean pushEvents;
    private String pushEventsBranchFilter;
    private Boolean issuesEvents;
    private Boolean confidentialIssuesEvents;
    private Boolean mergeRequestsEvents;
    private Boolean tagPushEvents;
    private Boolean noteEvents;
    private Boolean confidentialNoteEvents;
    private Boolean jobEvents;
    private Boolean pipelineEvents;
    private Boolean projectEvents;
    private Boolean wikiPageEvents;
    private Boolean deploymentEvents;
    private Boolean featureFlagEvents;
    private Boolean releasesEvents;
    private Boolean milestoneEvents;
    private Boolean subgroupEvents;
    private Boolean emojiEvents;
    private Boolean resourceAccessTokenEvents;
    private Boolean memberEvents;
    private Boolean vulnerabilityEvents;
    private Boolean enableSslVerification;
    private Boolean logSuccessfulDeliveries;
    private Boolean logFailedDeliveries;
    private String token;
    private String signingToken;
    private String customWebhookTemplate;
    private GitLabGroupWebhooksUpdateBranchFilterStrategy branchFilterStrategy;
    private Boolean duoFlowCallbackEnabled;
    private List<GitLabGroupWebhooksUpdateUrlVariable> urlVariables;
    private List<GitLabGroupWebhooksUpdateCustomHeader> customHeaders;

    private GitLabGroupWebhooksUpdatePayloadBuilder() {}

    public static GitLabGroupWebhooksUpdatePayloadBuilder builder() {
        return new GitLabGroupWebhooksUpdatePayloadBuilder();
    }

    public static GitLabGroupWebhooksUpdatePayloadBuilder builder(final GitLabGroupWebhooksUpdatePayload from) {
        return new GitLabGroupWebhooksUpdatePayloadBuilder()
                .url(from.url())
                .name(from.name())
                .description(from.description())
                .pushEvents(from.pushEvents())
                .pushEventsBranchFilter(from.pushEventsBranchFilter())
                .issuesEvents(from.issuesEvents())
                .confidentialIssuesEvents(from.confidentialIssuesEvents())
                .mergeRequestsEvents(from.mergeRequestsEvents())
                .tagPushEvents(from.tagPushEvents())
                .noteEvents(from.noteEvents())
                .confidentialNoteEvents(from.confidentialNoteEvents())
                .jobEvents(from.jobEvents())
                .pipelineEvents(from.pipelineEvents())
                .projectEvents(from.projectEvents())
                .wikiPageEvents(from.wikiPageEvents())
                .deploymentEvents(from.deploymentEvents())
                .featureFlagEvents(from.featureFlagEvents())
                .releasesEvents(from.releasesEvents())
                .milestoneEvents(from.milestoneEvents())
                .subgroupEvents(from.subgroupEvents())
                .emojiEvents(from.emojiEvents())
                .resourceAccessTokenEvents(from.resourceAccessTokenEvents())
                .memberEvents(from.memberEvents())
                .vulnerabilityEvents(from.vulnerabilityEvents())
                .enableSslVerification(from.enableSslVerification())
                .logSuccessfulDeliveries(from.logSuccessfulDeliveries())
                .logFailedDeliveries(from.logFailedDeliveries())
                .token(from.token())
                .signingToken(from.signingToken())
                .customWebhookTemplate(from.customWebhookTemplate())
                .branchFilterStrategy(from.branchFilterStrategy())
                .duoFlowCallbackEnabled(from.duoFlowCallbackEnabled())
                .urlVariables(from.urlVariables())
                .customHeaders(from.customHeaders());
    }

    public GitLabGroupWebhooksUpdatePayloadBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitLabGroupWebhooksUpdatePayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabGroupWebhooksUpdatePayloadBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabGroupWebhooksUpdatePayloadBuilder pushEvents(final Boolean pushEvents) {
        this.pushEvents = pushEvents;
        return this;
    }

    public GitLabGroupWebhooksUpdatePayloadBuilder pushEventsBranchFilter(final String pushEventsBranchFilter) {
        this.pushEventsBranchFilter = pushEventsBranchFilter;
        return this;
    }

    public GitLabGroupWebhooksUpdatePayloadBuilder issuesEvents(final Boolean issuesEvents) {
        this.issuesEvents = issuesEvents;
        return this;
    }

    public GitLabGroupWebhooksUpdatePayloadBuilder confidentialIssuesEvents(final Boolean confidentialIssuesEvents) {
        this.confidentialIssuesEvents = confidentialIssuesEvents;
        return this;
    }

    public GitLabGroupWebhooksUpdatePayloadBuilder mergeRequestsEvents(final Boolean mergeRequestsEvents) {
        this.mergeRequestsEvents = mergeRequestsEvents;
        return this;
    }

    public GitLabGroupWebhooksUpdatePayloadBuilder tagPushEvents(final Boolean tagPushEvents) {
        this.tagPushEvents = tagPushEvents;
        return this;
    }

    public GitLabGroupWebhooksUpdatePayloadBuilder noteEvents(final Boolean noteEvents) {
        this.noteEvents = noteEvents;
        return this;
    }

    public GitLabGroupWebhooksUpdatePayloadBuilder confidentialNoteEvents(final Boolean confidentialNoteEvents) {
        this.confidentialNoteEvents = confidentialNoteEvents;
        return this;
    }

    public GitLabGroupWebhooksUpdatePayloadBuilder jobEvents(final Boolean jobEvents) {
        this.jobEvents = jobEvents;
        return this;
    }

    public GitLabGroupWebhooksUpdatePayloadBuilder pipelineEvents(final Boolean pipelineEvents) {
        this.pipelineEvents = pipelineEvents;
        return this;
    }

    public GitLabGroupWebhooksUpdatePayloadBuilder projectEvents(final Boolean projectEvents) {
        this.projectEvents = projectEvents;
        return this;
    }

    public GitLabGroupWebhooksUpdatePayloadBuilder wikiPageEvents(final Boolean wikiPageEvents) {
        this.wikiPageEvents = wikiPageEvents;
        return this;
    }

    public GitLabGroupWebhooksUpdatePayloadBuilder deploymentEvents(final Boolean deploymentEvents) {
        this.deploymentEvents = deploymentEvents;
        return this;
    }

    public GitLabGroupWebhooksUpdatePayloadBuilder featureFlagEvents(final Boolean featureFlagEvents) {
        this.featureFlagEvents = featureFlagEvents;
        return this;
    }

    public GitLabGroupWebhooksUpdatePayloadBuilder releasesEvents(final Boolean releasesEvents) {
        this.releasesEvents = releasesEvents;
        return this;
    }

    public GitLabGroupWebhooksUpdatePayloadBuilder milestoneEvents(final Boolean milestoneEvents) {
        this.milestoneEvents = milestoneEvents;
        return this;
    }

    public GitLabGroupWebhooksUpdatePayloadBuilder subgroupEvents(final Boolean subgroupEvents) {
        this.subgroupEvents = subgroupEvents;
        return this;
    }

    public GitLabGroupWebhooksUpdatePayloadBuilder emojiEvents(final Boolean emojiEvents) {
        this.emojiEvents = emojiEvents;
        return this;
    }

    public GitLabGroupWebhooksUpdatePayloadBuilder resourceAccessTokenEvents(final Boolean resourceAccessTokenEvents) {
        this.resourceAccessTokenEvents = resourceAccessTokenEvents;
        return this;
    }

    public GitLabGroupWebhooksUpdatePayloadBuilder memberEvents(final Boolean memberEvents) {
        this.memberEvents = memberEvents;
        return this;
    }

    public GitLabGroupWebhooksUpdatePayloadBuilder vulnerabilityEvents(final Boolean vulnerabilityEvents) {
        this.vulnerabilityEvents = vulnerabilityEvents;
        return this;
    }

    public GitLabGroupWebhooksUpdatePayloadBuilder enableSslVerification(final Boolean enableSslVerification) {
        this.enableSslVerification = enableSslVerification;
        return this;
    }

    public GitLabGroupWebhooksUpdatePayloadBuilder logSuccessfulDeliveries(final Boolean logSuccessfulDeliveries) {
        this.logSuccessfulDeliveries = logSuccessfulDeliveries;
        return this;
    }

    public GitLabGroupWebhooksUpdatePayloadBuilder logFailedDeliveries(final Boolean logFailedDeliveries) {
        this.logFailedDeliveries = logFailedDeliveries;
        return this;
    }

    public GitLabGroupWebhooksUpdatePayloadBuilder token(final String token) {
        this.token = token;
        return this;
    }

    public GitLabGroupWebhooksUpdatePayloadBuilder signingToken(final String signingToken) {
        this.signingToken = signingToken;
        return this;
    }

    public GitLabGroupWebhooksUpdatePayloadBuilder customWebhookTemplate(final String customWebhookTemplate) {
        this.customWebhookTemplate = customWebhookTemplate;
        return this;
    }

    public GitLabGroupWebhooksUpdatePayloadBuilder branchFilterStrategy(final GitLabGroupWebhooksUpdateBranchFilterStrategy branchFilterStrategy) {
        this.branchFilterStrategy = branchFilterStrategy;
        return this;
    }

    public GitLabGroupWebhooksUpdatePayloadBuilder duoFlowCallbackEnabled(final Boolean duoFlowCallbackEnabled) {
        this.duoFlowCallbackEnabled = duoFlowCallbackEnabled;
        return this;
    }

    public GitLabGroupWebhooksUpdatePayloadBuilder urlVariables(final List<GitLabGroupWebhooksUpdateUrlVariable> urlVariables) {
        this.urlVariables = urlVariables;
        return this;
    }

    public GitLabGroupWebhooksUpdatePayloadBuilder customHeaders(final List<GitLabGroupWebhooksUpdateCustomHeader> customHeaders) {
        this.customHeaders = customHeaders;
        return this;
    }

    public GitLabGroupWebhooksUpdatePayload build() {
        return new GitLabGroupWebhooksUpdatePayload(url, name, description, pushEvents, pushEventsBranchFilter, issuesEvents, confidentialIssuesEvents, mergeRequestsEvents, tagPushEvents, noteEvents, confidentialNoteEvents, jobEvents, pipelineEvents, projectEvents, wikiPageEvents, deploymentEvents, featureFlagEvents, releasesEvents, milestoneEvents, subgroupEvents, emojiEvents, resourceAccessTokenEvents, memberEvents, vulnerabilityEvents, enableSslVerification, logSuccessfulDeliveries, logFailedDeliveries, token, signingToken, customWebhookTemplate, branchFilterStrategy, duoFlowCallbackEnabled, urlVariables, customHeaders);
    }
}
