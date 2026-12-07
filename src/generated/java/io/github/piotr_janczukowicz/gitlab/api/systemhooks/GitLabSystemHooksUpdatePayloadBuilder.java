package io.github.piotr_janczukowicz.gitlab.api.systemhooks;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabSystemHooksUpdatePayloadBuilder {

    private String url;
    private String name;
    private String description;
    private String token;
    private String signingToken;
    private Boolean pushEvents;
    private Boolean tagPushEvents;
    private Boolean mergeRequestsEvents;
    private Boolean repositoryUpdateEvents;
    private Boolean enableSslVerification;
    private Boolean logSuccessfulDeliveries;
    private Boolean logFailedDeliveries;
    private String pushEventsBranchFilter;
    private GitLabSystemHooksUpdateBranchFilterStrategy branchFilterStrategy;
    private String customWebhookTemplate;
    private List<GitLabSystemHooksUpdateUrlVariable> urlVariables;
    private List<GitLabSystemHooksUpdateCustomHeader> customHeaders;

    private GitLabSystemHooksUpdatePayloadBuilder() {}

    public static GitLabSystemHooksUpdatePayloadBuilder builder() {
        return new GitLabSystemHooksUpdatePayloadBuilder();
    }

    public static GitLabSystemHooksUpdatePayloadBuilder builder(final GitLabSystemHooksUpdatePayload from) {
        return new GitLabSystemHooksUpdatePayloadBuilder()
                .url(from.url())
                .name(from.name())
                .description(from.description())
                .token(from.token())
                .signingToken(from.signingToken())
                .pushEvents(from.pushEvents())
                .tagPushEvents(from.tagPushEvents())
                .mergeRequestsEvents(from.mergeRequestsEvents())
                .repositoryUpdateEvents(from.repositoryUpdateEvents())
                .enableSslVerification(from.enableSslVerification())
                .logSuccessfulDeliveries(from.logSuccessfulDeliveries())
                .logFailedDeliveries(from.logFailedDeliveries())
                .pushEventsBranchFilter(from.pushEventsBranchFilter())
                .branchFilterStrategy(from.branchFilterStrategy())
                .customWebhookTemplate(from.customWebhookTemplate())
                .urlVariables(from.urlVariables())
                .customHeaders(from.customHeaders());
    }

    public GitLabSystemHooksUpdatePayloadBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitLabSystemHooksUpdatePayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabSystemHooksUpdatePayloadBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabSystemHooksUpdatePayloadBuilder token(final String token) {
        this.token = token;
        return this;
    }

    public GitLabSystemHooksUpdatePayloadBuilder signingToken(final String signingToken) {
        this.signingToken = signingToken;
        return this;
    }

    public GitLabSystemHooksUpdatePayloadBuilder pushEvents(final Boolean pushEvents) {
        this.pushEvents = pushEvents;
        return this;
    }

    public GitLabSystemHooksUpdatePayloadBuilder tagPushEvents(final Boolean tagPushEvents) {
        this.tagPushEvents = tagPushEvents;
        return this;
    }

    public GitLabSystemHooksUpdatePayloadBuilder mergeRequestsEvents(final Boolean mergeRequestsEvents) {
        this.mergeRequestsEvents = mergeRequestsEvents;
        return this;
    }

    public GitLabSystemHooksUpdatePayloadBuilder repositoryUpdateEvents(final Boolean repositoryUpdateEvents) {
        this.repositoryUpdateEvents = repositoryUpdateEvents;
        return this;
    }

    public GitLabSystemHooksUpdatePayloadBuilder enableSslVerification(final Boolean enableSslVerification) {
        this.enableSslVerification = enableSslVerification;
        return this;
    }

    public GitLabSystemHooksUpdatePayloadBuilder logSuccessfulDeliveries(final Boolean logSuccessfulDeliveries) {
        this.logSuccessfulDeliveries = logSuccessfulDeliveries;
        return this;
    }

    public GitLabSystemHooksUpdatePayloadBuilder logFailedDeliveries(final Boolean logFailedDeliveries) {
        this.logFailedDeliveries = logFailedDeliveries;
        return this;
    }

    public GitLabSystemHooksUpdatePayloadBuilder pushEventsBranchFilter(final String pushEventsBranchFilter) {
        this.pushEventsBranchFilter = pushEventsBranchFilter;
        return this;
    }

    public GitLabSystemHooksUpdatePayloadBuilder branchFilterStrategy(final GitLabSystemHooksUpdateBranchFilterStrategy branchFilterStrategy) {
        this.branchFilterStrategy = branchFilterStrategy;
        return this;
    }

    public GitLabSystemHooksUpdatePayloadBuilder customWebhookTemplate(final String customWebhookTemplate) {
        this.customWebhookTemplate = customWebhookTemplate;
        return this;
    }

    public GitLabSystemHooksUpdatePayloadBuilder urlVariables(final List<GitLabSystemHooksUpdateUrlVariable> urlVariables) {
        this.urlVariables = urlVariables;
        return this;
    }

    public GitLabSystemHooksUpdatePayloadBuilder customHeaders(final List<GitLabSystemHooksUpdateCustomHeader> customHeaders) {
        this.customHeaders = customHeaders;
        return this;
    }

    public GitLabSystemHooksUpdatePayload build() {
        return new GitLabSystemHooksUpdatePayload(url, name, description, token, signingToken, pushEvents, tagPushEvents, mergeRequestsEvents, repositoryUpdateEvents, enableSslVerification, logSuccessfulDeliveries, logFailedDeliveries, pushEventsBranchFilter, branchFilterStrategy, customWebhookTemplate, urlVariables, customHeaders);
    }
}
