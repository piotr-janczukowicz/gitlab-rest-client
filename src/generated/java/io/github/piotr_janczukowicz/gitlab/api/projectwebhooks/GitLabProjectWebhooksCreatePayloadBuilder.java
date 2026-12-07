package io.github.piotr_janczukowicz.gitlab.api.projectwebhooks;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabProjectWebhooksCreatePayloadBuilder {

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
    private GitLabProjectWebhooksCreateBranchFilterStrategy branchFilterStrategy;
    private Boolean vulnerabilityEvents;
    private Boolean duoFlowCallbackEnabled;
    private List<GitLabProjectWebhooksCreateUrlVariable> urlVariables;
    private List<GitLabProjectWebhooksCreateCustomHeader> customHeaders;

    private GitLabProjectWebhooksCreatePayloadBuilder() {}

    public static GitLabProjectWebhooksCreatePayloadBuilder builder() {
        return new GitLabProjectWebhooksCreatePayloadBuilder();
    }

    public static GitLabProjectWebhooksCreatePayloadBuilder builder(final GitLabProjectWebhooksCreatePayload from) {
        return new GitLabProjectWebhooksCreatePayloadBuilder()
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

    public GitLabProjectWebhooksCreatePayloadBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitLabProjectWebhooksCreatePayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabProjectWebhooksCreatePayloadBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabProjectWebhooksCreatePayloadBuilder pushEvents(final Boolean pushEvents) {
        this.pushEvents = pushEvents;
        return this;
    }

    public GitLabProjectWebhooksCreatePayloadBuilder issuesEvents(final Boolean issuesEvents) {
        this.issuesEvents = issuesEvents;
        return this;
    }

    public GitLabProjectWebhooksCreatePayloadBuilder confidentialIssuesEvents(final Boolean confidentialIssuesEvents) {
        this.confidentialIssuesEvents = confidentialIssuesEvents;
        return this;
    }

    public GitLabProjectWebhooksCreatePayloadBuilder mergeRequestsEvents(final Boolean mergeRequestsEvents) {
        this.mergeRequestsEvents = mergeRequestsEvents;
        return this;
    }

    public GitLabProjectWebhooksCreatePayloadBuilder tagPushEvents(final Boolean tagPushEvents) {
        this.tagPushEvents = tagPushEvents;
        return this;
    }

    public GitLabProjectWebhooksCreatePayloadBuilder noteEvents(final Boolean noteEvents) {
        this.noteEvents = noteEvents;
        return this;
    }

    public GitLabProjectWebhooksCreatePayloadBuilder confidentialNoteEvents(final Boolean confidentialNoteEvents) {
        this.confidentialNoteEvents = confidentialNoteEvents;
        return this;
    }

    public GitLabProjectWebhooksCreatePayloadBuilder jobEvents(final Boolean jobEvents) {
        this.jobEvents = jobEvents;
        return this;
    }

    public GitLabProjectWebhooksCreatePayloadBuilder pipelineEvents(final Boolean pipelineEvents) {
        this.pipelineEvents = pipelineEvents;
        return this;
    }

    public GitLabProjectWebhooksCreatePayloadBuilder wikiPageEvents(final Boolean wikiPageEvents) {
        this.wikiPageEvents = wikiPageEvents;
        return this;
    }

    public GitLabProjectWebhooksCreatePayloadBuilder deploymentEvents(final Boolean deploymentEvents) {
        this.deploymentEvents = deploymentEvents;
        return this;
    }

    public GitLabProjectWebhooksCreatePayloadBuilder featureFlagEvents(final Boolean featureFlagEvents) {
        this.featureFlagEvents = featureFlagEvents;
        return this;
    }

    public GitLabProjectWebhooksCreatePayloadBuilder releasesEvents(final Boolean releasesEvents) {
        this.releasesEvents = releasesEvents;
        return this;
    }

    public GitLabProjectWebhooksCreatePayloadBuilder milestoneEvents(final Boolean milestoneEvents) {
        this.milestoneEvents = milestoneEvents;
        return this;
    }

    public GitLabProjectWebhooksCreatePayloadBuilder emojiEvents(final Boolean emojiEvents) {
        this.emojiEvents = emojiEvents;
        return this;
    }

    public GitLabProjectWebhooksCreatePayloadBuilder resourceAccessTokenEvents(final Boolean resourceAccessTokenEvents) {
        this.resourceAccessTokenEvents = resourceAccessTokenEvents;
        return this;
    }

    public GitLabProjectWebhooksCreatePayloadBuilder resourceDeployTokenEvents(final Boolean resourceDeployTokenEvents) {
        this.resourceDeployTokenEvents = resourceDeployTokenEvents;
        return this;
    }

    public GitLabProjectWebhooksCreatePayloadBuilder enableSslVerification(final Boolean enableSslVerification) {
        this.enableSslVerification = enableSslVerification;
        return this;
    }

    public GitLabProjectWebhooksCreatePayloadBuilder logSuccessfulDeliveries(final Boolean logSuccessfulDeliveries) {
        this.logSuccessfulDeliveries = logSuccessfulDeliveries;
        return this;
    }

    public GitLabProjectWebhooksCreatePayloadBuilder logFailedDeliveries(final Boolean logFailedDeliveries) {
        this.logFailedDeliveries = logFailedDeliveries;
        return this;
    }

    public GitLabProjectWebhooksCreatePayloadBuilder token(final String token) {
        this.token = token;
        return this;
    }

    public GitLabProjectWebhooksCreatePayloadBuilder signingToken(final String signingToken) {
        this.signingToken = signingToken;
        return this;
    }

    public GitLabProjectWebhooksCreatePayloadBuilder pushEventsBranchFilter(final String pushEventsBranchFilter) {
        this.pushEventsBranchFilter = pushEventsBranchFilter;
        return this;
    }

    public GitLabProjectWebhooksCreatePayloadBuilder customWebhookTemplate(final String customWebhookTemplate) {
        this.customWebhookTemplate = customWebhookTemplate;
        return this;
    }

    public GitLabProjectWebhooksCreatePayloadBuilder branchFilterStrategy(final GitLabProjectWebhooksCreateBranchFilterStrategy branchFilterStrategy) {
        this.branchFilterStrategy = branchFilterStrategy;
        return this;
    }

    public GitLabProjectWebhooksCreatePayloadBuilder vulnerabilityEvents(final Boolean vulnerabilityEvents) {
        this.vulnerabilityEvents = vulnerabilityEvents;
        return this;
    }

    public GitLabProjectWebhooksCreatePayloadBuilder duoFlowCallbackEnabled(final Boolean duoFlowCallbackEnabled) {
        this.duoFlowCallbackEnabled = duoFlowCallbackEnabled;
        return this;
    }

    public GitLabProjectWebhooksCreatePayloadBuilder urlVariables(final List<GitLabProjectWebhooksCreateUrlVariable> urlVariables) {
        this.urlVariables = urlVariables;
        return this;
    }

    public GitLabProjectWebhooksCreatePayloadBuilder customHeaders(final List<GitLabProjectWebhooksCreateCustomHeader> customHeaders) {
        this.customHeaders = customHeaders;
        return this;
    }

    public GitLabProjectWebhooksCreatePayload build() {
        return new GitLabProjectWebhooksCreatePayload(url, name, description, pushEvents, issuesEvents, confidentialIssuesEvents, mergeRequestsEvents, tagPushEvents, noteEvents, confidentialNoteEvents, jobEvents, pipelineEvents, wikiPageEvents, deploymentEvents, featureFlagEvents, releasesEvents, milestoneEvents, emojiEvents, resourceAccessTokenEvents, resourceDeployTokenEvents, enableSslVerification, logSuccessfulDeliveries, logFailedDeliveries, token, signingToken, pushEventsBranchFilter, customWebhookTemplate, branchFilterStrategy, vulnerabilityEvents, duoFlowCallbackEnabled, urlVariables, customHeaders);
    }
}
