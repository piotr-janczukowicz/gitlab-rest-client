package io.github.piotr_janczukowicz.gitlab.api.projectwebhooks;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabProjectWebhooksUpdatePayloadBuilder {

    private String url;
    private String name;
    private String description;
    private Boolean pushEvents;
    private Boolean issuesEvents;
    private Boolean confidentialIssuesEvents;
    private Boolean mergeRequestsEvents;
    private Boolean tagPushEvents;
    private Boolean noteEvents;
    private Boolean confidentialNoteEvents;
    private Boolean jobEvents;
    private Boolean pipelineEvents;
    private Boolean wikiPageEvents;
    private Boolean deploymentEvents;
    private Boolean featureFlagEvents;
    private Boolean releasesEvents;
    private Boolean milestoneEvents;
    private Boolean emojiEvents;
    private Boolean resourceAccessTokenEvents;
    private Boolean resourceDeployTokenEvents;
    private Boolean enableSslVerification;
    private Boolean logSuccessfulDeliveries;
    private Boolean logFailedDeliveries;
    private String token;
    private String signingToken;
    private String pushEventsBranchFilter;
    private String customWebhookTemplate;
    private GitLabProjectWebhooksUpdateBranchFilterStrategy branchFilterStrategy;
    private Boolean vulnerabilityEvents;
    private Boolean duoFlowCallbackEnabled;
    private List<GitLabProjectWebhooksUpdateUrlVariable> urlVariables;
    private List<GitLabProjectWebhooksUpdateCustomHeader> customHeaders;

    private GitLabProjectWebhooksUpdatePayloadBuilder() {}

    public static GitLabProjectWebhooksUpdatePayloadBuilder builder() {
        return new GitLabProjectWebhooksUpdatePayloadBuilder();
    }

    public static GitLabProjectWebhooksUpdatePayloadBuilder builder(final GitLabProjectWebhooksUpdatePayload from) {
        return new GitLabProjectWebhooksUpdatePayloadBuilder()
                .url(from.url())
                .name(from.name())
                .description(from.description())
                .pushEvents(from.pushEvents())
                .issuesEvents(from.issuesEvents())
                .confidentialIssuesEvents(from.confidentialIssuesEvents())
                .mergeRequestsEvents(from.mergeRequestsEvents())
                .tagPushEvents(from.tagPushEvents())
                .noteEvents(from.noteEvents())
                .confidentialNoteEvents(from.confidentialNoteEvents())
                .jobEvents(from.jobEvents())
                .pipelineEvents(from.pipelineEvents())
                .wikiPageEvents(from.wikiPageEvents())
                .deploymentEvents(from.deploymentEvents())
                .featureFlagEvents(from.featureFlagEvents())
                .releasesEvents(from.releasesEvents())
                .milestoneEvents(from.milestoneEvents())
                .emojiEvents(from.emojiEvents())
                .resourceAccessTokenEvents(from.resourceAccessTokenEvents())
                .resourceDeployTokenEvents(from.resourceDeployTokenEvents())
                .enableSslVerification(from.enableSslVerification())
                .logSuccessfulDeliveries(from.logSuccessfulDeliveries())
                .logFailedDeliveries(from.logFailedDeliveries())
                .token(from.token())
                .signingToken(from.signingToken())
                .pushEventsBranchFilter(from.pushEventsBranchFilter())
                .customWebhookTemplate(from.customWebhookTemplate())
                .branchFilterStrategy(from.branchFilterStrategy())
                .vulnerabilityEvents(from.vulnerabilityEvents())
                .duoFlowCallbackEnabled(from.duoFlowCallbackEnabled())
                .urlVariables(from.urlVariables())
                .customHeaders(from.customHeaders());
    }

    public GitLabProjectWebhooksUpdatePayloadBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitLabProjectWebhooksUpdatePayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabProjectWebhooksUpdatePayloadBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabProjectWebhooksUpdatePayloadBuilder pushEvents(final Boolean pushEvents) {
        this.pushEvents = pushEvents;
        return this;
    }

    public GitLabProjectWebhooksUpdatePayloadBuilder issuesEvents(final Boolean issuesEvents) {
        this.issuesEvents = issuesEvents;
        return this;
    }

    public GitLabProjectWebhooksUpdatePayloadBuilder confidentialIssuesEvents(final Boolean confidentialIssuesEvents) {
        this.confidentialIssuesEvents = confidentialIssuesEvents;
        return this;
    }

    public GitLabProjectWebhooksUpdatePayloadBuilder mergeRequestsEvents(final Boolean mergeRequestsEvents) {
        this.mergeRequestsEvents = mergeRequestsEvents;
        return this;
    }

    public GitLabProjectWebhooksUpdatePayloadBuilder tagPushEvents(final Boolean tagPushEvents) {
        this.tagPushEvents = tagPushEvents;
        return this;
    }

    public GitLabProjectWebhooksUpdatePayloadBuilder noteEvents(final Boolean noteEvents) {
        this.noteEvents = noteEvents;
        return this;
    }

    public GitLabProjectWebhooksUpdatePayloadBuilder confidentialNoteEvents(final Boolean confidentialNoteEvents) {
        this.confidentialNoteEvents = confidentialNoteEvents;
        return this;
    }

    public GitLabProjectWebhooksUpdatePayloadBuilder jobEvents(final Boolean jobEvents) {
        this.jobEvents = jobEvents;
        return this;
    }

    public GitLabProjectWebhooksUpdatePayloadBuilder pipelineEvents(final Boolean pipelineEvents) {
        this.pipelineEvents = pipelineEvents;
        return this;
    }

    public GitLabProjectWebhooksUpdatePayloadBuilder wikiPageEvents(final Boolean wikiPageEvents) {
        this.wikiPageEvents = wikiPageEvents;
        return this;
    }

    public GitLabProjectWebhooksUpdatePayloadBuilder deploymentEvents(final Boolean deploymentEvents) {
        this.deploymentEvents = deploymentEvents;
        return this;
    }

    public GitLabProjectWebhooksUpdatePayloadBuilder featureFlagEvents(final Boolean featureFlagEvents) {
        this.featureFlagEvents = featureFlagEvents;
        return this;
    }

    public GitLabProjectWebhooksUpdatePayloadBuilder releasesEvents(final Boolean releasesEvents) {
        this.releasesEvents = releasesEvents;
        return this;
    }

    public GitLabProjectWebhooksUpdatePayloadBuilder milestoneEvents(final Boolean milestoneEvents) {
        this.milestoneEvents = milestoneEvents;
        return this;
    }

    public GitLabProjectWebhooksUpdatePayloadBuilder emojiEvents(final Boolean emojiEvents) {
        this.emojiEvents = emojiEvents;
        return this;
    }

    public GitLabProjectWebhooksUpdatePayloadBuilder resourceAccessTokenEvents(final Boolean resourceAccessTokenEvents) {
        this.resourceAccessTokenEvents = resourceAccessTokenEvents;
        return this;
    }

    public GitLabProjectWebhooksUpdatePayloadBuilder resourceDeployTokenEvents(final Boolean resourceDeployTokenEvents) {
        this.resourceDeployTokenEvents = resourceDeployTokenEvents;
        return this;
    }

    public GitLabProjectWebhooksUpdatePayloadBuilder enableSslVerification(final Boolean enableSslVerification) {
        this.enableSslVerification = enableSslVerification;
        return this;
    }

    public GitLabProjectWebhooksUpdatePayloadBuilder logSuccessfulDeliveries(final Boolean logSuccessfulDeliveries) {
        this.logSuccessfulDeliveries = logSuccessfulDeliveries;
        return this;
    }

    public GitLabProjectWebhooksUpdatePayloadBuilder logFailedDeliveries(final Boolean logFailedDeliveries) {
        this.logFailedDeliveries = logFailedDeliveries;
        return this;
    }

    public GitLabProjectWebhooksUpdatePayloadBuilder token(final String token) {
        this.token = token;
        return this;
    }

    public GitLabProjectWebhooksUpdatePayloadBuilder signingToken(final String signingToken) {
        this.signingToken = signingToken;
        return this;
    }

    public GitLabProjectWebhooksUpdatePayloadBuilder pushEventsBranchFilter(final String pushEventsBranchFilter) {
        this.pushEventsBranchFilter = pushEventsBranchFilter;
        return this;
    }

    public GitLabProjectWebhooksUpdatePayloadBuilder customWebhookTemplate(final String customWebhookTemplate) {
        this.customWebhookTemplate = customWebhookTemplate;
        return this;
    }

    public GitLabProjectWebhooksUpdatePayloadBuilder branchFilterStrategy(final GitLabProjectWebhooksUpdateBranchFilterStrategy branchFilterStrategy) {
        this.branchFilterStrategy = branchFilterStrategy;
        return this;
    }

    public GitLabProjectWebhooksUpdatePayloadBuilder vulnerabilityEvents(final Boolean vulnerabilityEvents) {
        this.vulnerabilityEvents = vulnerabilityEvents;
        return this;
    }

    public GitLabProjectWebhooksUpdatePayloadBuilder duoFlowCallbackEnabled(final Boolean duoFlowCallbackEnabled) {
        this.duoFlowCallbackEnabled = duoFlowCallbackEnabled;
        return this;
    }

    public GitLabProjectWebhooksUpdatePayloadBuilder urlVariables(final List<GitLabProjectWebhooksUpdateUrlVariable> urlVariables) {
        this.urlVariables = urlVariables;
        return this;
    }

    public GitLabProjectWebhooksUpdatePayloadBuilder customHeaders(final List<GitLabProjectWebhooksUpdateCustomHeader> customHeaders) {
        this.customHeaders = customHeaders;
        return this;
    }

    public GitLabProjectWebhooksUpdatePayload build() {
        return new GitLabProjectWebhooksUpdatePayload(url, name, description, pushEvents, issuesEvents, confidentialIssuesEvents, mergeRequestsEvents, tagPushEvents, noteEvents, confidentialNoteEvents, jobEvents, pipelineEvents, wikiPageEvents, deploymentEvents, featureFlagEvents, releasesEvents, milestoneEvents, emojiEvents, resourceAccessTokenEvents, resourceDeployTokenEvents, enableSslVerification, logSuccessfulDeliveries, logFailedDeliveries, token, signingToken, pushEventsBranchFilter, customWebhookTemplate, branchFilterStrategy, vulnerabilityEvents, duoFlowCallbackEnabled, urlVariables, customHeaders);
    }
}
