package io.github.piotr_janczukowicz.gitlab.api.systemhooks;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;
import java.util.Map;

@Generated
public final class GitLabSystemHookBuilder {

    private Long id;
    private String url;
    private String name;
    private String description;
    private Instant createdAt;
    private Boolean pushEvents;
    private Boolean tagPushEvents;
    private Boolean mergeRequestsEvents;
    private Boolean repositoryUpdateEvents;
    private Boolean enableSslVerification;
    private Long organizationId;
    private String alertStatus;
    private Instant disabledUntil;
    private List<Map<String, Object>> urlVariables;
    private String pushEventsBranchFilter;
    private String branchFilterStrategy;
    private String customWebhookTemplate;
    private List<Map<String, Object>> customHeaders;
    private Boolean tokenPresent;
    private Boolean signingTokenPresent;
    private Boolean logSuccessfulDeliveries;
    private Boolean logFailedDeliveries;

    private GitLabSystemHookBuilder() {}

    public static GitLabSystemHookBuilder builder() {
        return new GitLabSystemHookBuilder();
    }

    public static GitLabSystemHookBuilder builder(final GitLabSystemHook from) {
        return new GitLabSystemHookBuilder()
                .id(from.id())
                .url(from.url())
                .name(from.name())
                .description(from.description())
                .createdAt(from.createdAt())
                .pushEvents(from.pushEvents())
                .tagPushEvents(from.tagPushEvents())
                .mergeRequestsEvents(from.mergeRequestsEvents())
                .repositoryUpdateEvents(from.repositoryUpdateEvents())
                .enableSslVerification(from.enableSslVerification())
                .organizationId(from.organizationId())
                .alertStatus(from.alertStatus())
                .disabledUntil(from.disabledUntil())
                .urlVariables(from.urlVariables())
                .pushEventsBranchFilter(from.pushEventsBranchFilter())
                .branchFilterStrategy(from.branchFilterStrategy())
                .customWebhookTemplate(from.customWebhookTemplate())
                .customHeaders(from.customHeaders())
                .tokenPresent(from.tokenPresent())
                .signingTokenPresent(from.signingTokenPresent())
                .logSuccessfulDeliveries(from.logSuccessfulDeliveries())
                .logFailedDeliveries(from.logFailedDeliveries());
    }

    public GitLabSystemHookBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabSystemHookBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitLabSystemHookBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabSystemHookBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabSystemHookBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabSystemHookBuilder pushEvents(final Boolean pushEvents) {
        this.pushEvents = pushEvents;
        return this;
    }

    public GitLabSystemHookBuilder tagPushEvents(final Boolean tagPushEvents) {
        this.tagPushEvents = tagPushEvents;
        return this;
    }

    public GitLabSystemHookBuilder mergeRequestsEvents(final Boolean mergeRequestsEvents) {
        this.mergeRequestsEvents = mergeRequestsEvents;
        return this;
    }

    public GitLabSystemHookBuilder repositoryUpdateEvents(final Boolean repositoryUpdateEvents) {
        this.repositoryUpdateEvents = repositoryUpdateEvents;
        return this;
    }

    public GitLabSystemHookBuilder enableSslVerification(final Boolean enableSslVerification) {
        this.enableSslVerification = enableSslVerification;
        return this;
    }

    public GitLabSystemHookBuilder organizationId(final Long organizationId) {
        this.organizationId = organizationId;
        return this;
    }

    public GitLabSystemHookBuilder alertStatus(final String alertStatus) {
        this.alertStatus = alertStatus;
        return this;
    }

    public GitLabSystemHookBuilder disabledUntil(final Instant disabledUntil) {
        this.disabledUntil = disabledUntil;
        return this;
    }

    public GitLabSystemHookBuilder urlVariables(final List<Map<String, Object>> urlVariables) {
        this.urlVariables = urlVariables;
        return this;
    }

    public GitLabSystemHookBuilder pushEventsBranchFilter(final String pushEventsBranchFilter) {
        this.pushEventsBranchFilter = pushEventsBranchFilter;
        return this;
    }

    public GitLabSystemHookBuilder branchFilterStrategy(final String branchFilterStrategy) {
        this.branchFilterStrategy = branchFilterStrategy;
        return this;
    }

    public GitLabSystemHookBuilder customWebhookTemplate(final String customWebhookTemplate) {
        this.customWebhookTemplate = customWebhookTemplate;
        return this;
    }

    public GitLabSystemHookBuilder customHeaders(final List<Map<String, Object>> customHeaders) {
        this.customHeaders = customHeaders;
        return this;
    }

    public GitLabSystemHookBuilder tokenPresent(final Boolean tokenPresent) {
        this.tokenPresent = tokenPresent;
        return this;
    }

    public GitLabSystemHookBuilder signingTokenPresent(final Boolean signingTokenPresent) {
        this.signingTokenPresent = signingTokenPresent;
        return this;
    }

    public GitLabSystemHookBuilder logSuccessfulDeliveries(final Boolean logSuccessfulDeliveries) {
        this.logSuccessfulDeliveries = logSuccessfulDeliveries;
        return this;
    }

    public GitLabSystemHookBuilder logFailedDeliveries(final Boolean logFailedDeliveries) {
        this.logFailedDeliveries = logFailedDeliveries;
        return this;
    }

    public GitLabSystemHook build() {
        return new GitLabSystemHook(id, url, name, description, createdAt, pushEvents, tagPushEvents, mergeRequestsEvents, repositoryUpdateEvents, enableSslVerification, organizationId, alertStatus, disabledUntil, urlVariables, pushEventsBranchFilter, branchFilterStrategy, customWebhookTemplate, customHeaders, tokenPresent, signingTokenPresent, logSuccessfulDeliveries, logFailedDeliveries);
    }
}
