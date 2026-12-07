package io.github.piotr_janczukowicz.gitlab.api.groupwebhooks;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabGroupWebhooksCreatePayloadBuilder {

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
    private GitLabGroupWebhooksCreateBranchFilterStrategy branchFilterStrategy;
    private Boolean duoFlowCallbackEnabled;
    private List<GitLabGroupWebhooksCreateUrlVariable> urlVariables;
    private List<GitLabGroupWebhooksCreateCustomHeader> customHeaders;

    private GitLabGroupWebhooksCreatePayloadBuilder() {}

    public static GitLabGroupWebhooksCreatePayloadBuilder builder() {
        return new GitLabGroupWebhooksCreatePayloadBuilder();
    }

    public static GitLabGroupWebhooksCreatePayloadBuilder builder(final GitLabGroupWebhooksCreatePayload from) {
        return new GitLabGroupWebhooksCreatePayloadBuilder()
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

    public GitLabGroupWebhooksCreatePayloadBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitLabGroupWebhooksCreatePayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabGroupWebhooksCreatePayloadBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabGroupWebhooksCreatePayloadBuilder pushEvents(final Boolean pushEvents) {
        this.pushEvents = pushEvents;
        return this;
    }

    public GitLabGroupWebhooksCreatePayloadBuilder pushEventsBranchFilter(final String pushEventsBranchFilter) {
        this.pushEventsBranchFilter = pushEventsBranchFilter;
        return this;
    }

    public GitLabGroupWebhooksCreatePayloadBuilder issuesEvents(final Boolean issuesEvents) {
        this.issuesEvents = issuesEvents;
        return this;
    }

    public GitLabGroupWebhooksCreatePayloadBuilder confidentialIssuesEvents(final Boolean confidentialIssuesEvents) {
        this.confidentialIssuesEvents = confidentialIssuesEvents;
        return this;
    }

    public GitLabGroupWebhooksCreatePayloadBuilder mergeRequestsEvents(final Boolean mergeRequestsEvents) {
        this.mergeRequestsEvents = mergeRequestsEvents;
        return this;
    }

    public GitLabGroupWebhooksCreatePayloadBuilder tagPushEvents(final Boolean tagPushEvents) {
        this.tagPushEvents = tagPushEvents;
        return this;
    }

    public GitLabGroupWebhooksCreatePayloadBuilder noteEvents(final Boolean noteEvents) {
        this.noteEvents = noteEvents;
        return this;
    }

    public GitLabGroupWebhooksCreatePayloadBuilder confidentialNoteEvents(final Boolean confidentialNoteEvents) {
        this.confidentialNoteEvents = confidentialNoteEvents;
        return this;
    }

    public GitLabGroupWebhooksCreatePayloadBuilder jobEvents(final Boolean jobEvents) {
        this.jobEvents = jobEvents;
        return this;
    }

    public GitLabGroupWebhooksCreatePayloadBuilder pipelineEvents(final Boolean pipelineEvents) {
        this.pipelineEvents = pipelineEvents;
        return this;
    }

    public GitLabGroupWebhooksCreatePayloadBuilder projectEvents(final Boolean projectEvents) {
        this.projectEvents = projectEvents;
        return this;
    }

    public GitLabGroupWebhooksCreatePayloadBuilder wikiPageEvents(final Boolean wikiPageEvents) {
        this.wikiPageEvents = wikiPageEvents;
        return this;
    }

    public GitLabGroupWebhooksCreatePayloadBuilder deploymentEvents(final Boolean deploymentEvents) {
        this.deploymentEvents = deploymentEvents;
        return this;
    }

    public GitLabGroupWebhooksCreatePayloadBuilder featureFlagEvents(final Boolean featureFlagEvents) {
        this.featureFlagEvents = featureFlagEvents;
        return this;
    }

    public GitLabGroupWebhooksCreatePayloadBuilder releasesEvents(final Boolean releasesEvents) {
        this.releasesEvents = releasesEvents;
        return this;
    }

    public GitLabGroupWebhooksCreatePayloadBuilder milestoneEvents(final Boolean milestoneEvents) {
        this.milestoneEvents = milestoneEvents;
        return this;
    }

    public GitLabGroupWebhooksCreatePayloadBuilder subgroupEvents(final Boolean subgroupEvents) {
        this.subgroupEvents = subgroupEvents;
        return this;
    }

    public GitLabGroupWebhooksCreatePayloadBuilder emojiEvents(final Boolean emojiEvents) {
        this.emojiEvents = emojiEvents;
        return this;
    }

    public GitLabGroupWebhooksCreatePayloadBuilder resourceAccessTokenEvents(final Boolean resourceAccessTokenEvents) {
        this.resourceAccessTokenEvents = resourceAccessTokenEvents;
        return this;
    }

    public GitLabGroupWebhooksCreatePayloadBuilder memberEvents(final Boolean memberEvents) {
        this.memberEvents = memberEvents;
        return this;
    }

    public GitLabGroupWebhooksCreatePayloadBuilder vulnerabilityEvents(final Boolean vulnerabilityEvents) {
        this.vulnerabilityEvents = vulnerabilityEvents;
        return this;
    }

    public GitLabGroupWebhooksCreatePayloadBuilder enableSslVerification(final Boolean enableSslVerification) {
        this.enableSslVerification = enableSslVerification;
        return this;
    }

    public GitLabGroupWebhooksCreatePayloadBuilder logSuccessfulDeliveries(final Boolean logSuccessfulDeliveries) {
        this.logSuccessfulDeliveries = logSuccessfulDeliveries;
        return this;
    }

    public GitLabGroupWebhooksCreatePayloadBuilder logFailedDeliveries(final Boolean logFailedDeliveries) {
        this.logFailedDeliveries = logFailedDeliveries;
        return this;
    }

    public GitLabGroupWebhooksCreatePayloadBuilder token(final String token) {
        this.token = token;
        return this;
    }

    public GitLabGroupWebhooksCreatePayloadBuilder signingToken(final String signingToken) {
        this.signingToken = signingToken;
        return this;
    }

    public GitLabGroupWebhooksCreatePayloadBuilder customWebhookTemplate(final String customWebhookTemplate) {
        this.customWebhookTemplate = customWebhookTemplate;
        return this;
    }

    public GitLabGroupWebhooksCreatePayloadBuilder branchFilterStrategy(final GitLabGroupWebhooksCreateBranchFilterStrategy branchFilterStrategy) {
        this.branchFilterStrategy = branchFilterStrategy;
        return this;
    }

    public GitLabGroupWebhooksCreatePayloadBuilder duoFlowCallbackEnabled(final Boolean duoFlowCallbackEnabled) {
        this.duoFlowCallbackEnabled = duoFlowCallbackEnabled;
        return this;
    }

    public GitLabGroupWebhooksCreatePayloadBuilder urlVariables(final List<GitLabGroupWebhooksCreateUrlVariable> urlVariables) {
        this.urlVariables = urlVariables;
        return this;
    }

    public GitLabGroupWebhooksCreatePayloadBuilder customHeaders(final List<GitLabGroupWebhooksCreateCustomHeader> customHeaders) {
        this.customHeaders = customHeaders;
        return this;
    }

    public GitLabGroupWebhooksCreatePayload build() {
        return new GitLabGroupWebhooksCreatePayload(url, name, description, pushEvents, pushEventsBranchFilter, issuesEvents, confidentialIssuesEvents, mergeRequestsEvents, tagPushEvents, noteEvents, confidentialNoteEvents, jobEvents, pipelineEvents, projectEvents, wikiPageEvents, deploymentEvents, featureFlagEvents, releasesEvents, milestoneEvents, subgroupEvents, emojiEvents, resourceAccessTokenEvents, memberEvents, vulnerabilityEvents, enableSslVerification, logSuccessfulDeliveries, logFailedDeliveries, token, signingToken, customWebhookTemplate, branchFilterStrategy, duoFlowCallbackEnabled, urlVariables, customHeaders);
    }
}
