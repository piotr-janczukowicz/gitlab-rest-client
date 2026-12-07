package io.github.piotr_janczukowicz.gitlab.api.systemhooks;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabSystemHooksCreatePayloadBuilder {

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
    private GitLabSystemHooksCreateBranchFilterStrategy branchFilterStrategy;
    private String customWebhookTemplate;
    private List<GitLabSystemHooksCreateUrlVariable> urlVariables;
    private List<GitLabSystemHooksCreateCustomHeader> customHeaders;

    private GitLabSystemHooksCreatePayloadBuilder() {}

    public static GitLabSystemHooksCreatePayloadBuilder builder() {
        return new GitLabSystemHooksCreatePayloadBuilder();
    }

    public static GitLabSystemHooksCreatePayloadBuilder builder(final GitLabSystemHooksCreatePayload from) {
        return new GitLabSystemHooksCreatePayloadBuilder()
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

    public GitLabSystemHooksCreatePayloadBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitLabSystemHooksCreatePayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabSystemHooksCreatePayloadBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabSystemHooksCreatePayloadBuilder token(final String token) {
        this.token = token;
        return this;
    }

    public GitLabSystemHooksCreatePayloadBuilder signingToken(final String signingToken) {
        this.signingToken = signingToken;
        return this;
    }

    public GitLabSystemHooksCreatePayloadBuilder pushEvents(final Boolean pushEvents) {
        this.pushEvents = pushEvents;
        return this;
    }

    public GitLabSystemHooksCreatePayloadBuilder tagPushEvents(final Boolean tagPushEvents) {
        this.tagPushEvents = tagPushEvents;
        return this;
    }

    public GitLabSystemHooksCreatePayloadBuilder mergeRequestsEvents(final Boolean mergeRequestsEvents) {
        this.mergeRequestsEvents = mergeRequestsEvents;
        return this;
    }

    public GitLabSystemHooksCreatePayloadBuilder repositoryUpdateEvents(final Boolean repositoryUpdateEvents) {
        this.repositoryUpdateEvents = repositoryUpdateEvents;
        return this;
    }

    public GitLabSystemHooksCreatePayloadBuilder enableSslVerification(final Boolean enableSslVerification) {
        this.enableSslVerification = enableSslVerification;
        return this;
    }

    public GitLabSystemHooksCreatePayloadBuilder logSuccessfulDeliveries(final Boolean logSuccessfulDeliveries) {
        this.logSuccessfulDeliveries = logSuccessfulDeliveries;
        return this;
    }

    public GitLabSystemHooksCreatePayloadBuilder logFailedDeliveries(final Boolean logFailedDeliveries) {
        this.logFailedDeliveries = logFailedDeliveries;
        return this;
    }

    public GitLabSystemHooksCreatePayloadBuilder pushEventsBranchFilter(final String pushEventsBranchFilter) {
        this.pushEventsBranchFilter = pushEventsBranchFilter;
        return this;
    }

    public GitLabSystemHooksCreatePayloadBuilder branchFilterStrategy(final GitLabSystemHooksCreateBranchFilterStrategy branchFilterStrategy) {
        this.branchFilterStrategy = branchFilterStrategy;
        return this;
    }

    public GitLabSystemHooksCreatePayloadBuilder customWebhookTemplate(final String customWebhookTemplate) {
        this.customWebhookTemplate = customWebhookTemplate;
        return this;
    }

    public GitLabSystemHooksCreatePayloadBuilder urlVariables(final List<GitLabSystemHooksCreateUrlVariable> urlVariables) {
        this.urlVariables = urlVariables;
        return this;
    }

    public GitLabSystemHooksCreatePayloadBuilder customHeaders(final List<GitLabSystemHooksCreateCustomHeader> customHeaders) {
        this.customHeaders = customHeaders;
        return this;
    }

    public GitLabSystemHooksCreatePayload build() {
        return new GitLabSystemHooksCreatePayload(url, name, description, token, signingToken, pushEvents, tagPushEvents, mergeRequestsEvents, repositoryUpdateEvents, enableSslVerification, logSuccessfulDeliveries, logFailedDeliveries, pushEventsBranchFilter, branchFilterStrategy, customWebhookTemplate, urlVariables, customHeaders);
    }
}
