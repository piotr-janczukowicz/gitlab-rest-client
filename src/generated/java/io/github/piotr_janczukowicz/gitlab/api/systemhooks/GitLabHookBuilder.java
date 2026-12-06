package io.github.piotr_janczukowicz.gitlab.api.systemhooks;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;
import java.util.Map;

@Generated
public final class GitLabHookBuilder {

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

    private GitLabHookBuilder() {}

    public static GitLabHookBuilder builder() {
        return new GitLabHookBuilder();
    }

    public static GitLabHookBuilder builder(final GitLabHook from) {
        return new GitLabHookBuilder()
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
                .signingTokenPresent(from.signingTokenPresent());
    }

    public GitLabHookBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabHookBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitLabHookBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabHookBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabHookBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabHookBuilder pushEvents(final Boolean pushEvents) {
        this.pushEvents = pushEvents;
        return this;
    }

    public GitLabHookBuilder tagPushEvents(final Boolean tagPushEvents) {
        this.tagPushEvents = tagPushEvents;
        return this;
    }

    public GitLabHookBuilder mergeRequestsEvents(final Boolean mergeRequestsEvents) {
        this.mergeRequestsEvents = mergeRequestsEvents;
        return this;
    }

    public GitLabHookBuilder repositoryUpdateEvents(final Boolean repositoryUpdateEvents) {
        this.repositoryUpdateEvents = repositoryUpdateEvents;
        return this;
    }

    public GitLabHookBuilder enableSslVerification(final Boolean enableSslVerification) {
        this.enableSslVerification = enableSslVerification;
        return this;
    }

    public GitLabHookBuilder organizationId(final Long organizationId) {
        this.organizationId = organizationId;
        return this;
    }

    public GitLabHookBuilder alertStatus(final String alertStatus) {
        this.alertStatus = alertStatus;
        return this;
    }

    public GitLabHookBuilder disabledUntil(final Instant disabledUntil) {
        this.disabledUntil = disabledUntil;
        return this;
    }

    public GitLabHookBuilder urlVariables(final List<Map<String, Object>> urlVariables) {
        this.urlVariables = urlVariables;
        return this;
    }

    public GitLabHookBuilder pushEventsBranchFilter(final String pushEventsBranchFilter) {
        this.pushEventsBranchFilter = pushEventsBranchFilter;
        return this;
    }

    public GitLabHookBuilder branchFilterStrategy(final String branchFilterStrategy) {
        this.branchFilterStrategy = branchFilterStrategy;
        return this;
    }

    public GitLabHookBuilder customWebhookTemplate(final String customWebhookTemplate) {
        this.customWebhookTemplate = customWebhookTemplate;
        return this;
    }

    public GitLabHookBuilder customHeaders(final List<Map<String, Object>> customHeaders) {
        this.customHeaders = customHeaders;
        return this;
    }

    public GitLabHookBuilder tokenPresent(final Boolean tokenPresent) {
        this.tokenPresent = tokenPresent;
        return this;
    }

    public GitLabHookBuilder signingTokenPresent(final Boolean signingTokenPresent) {
        this.signingTokenPresent = signingTokenPresent;
        return this;
    }

    public GitLabHook build() {
        return new GitLabHook(id, url, name, description, createdAt, pushEvents, tagPushEvents, mergeRequestsEvents, repositoryUpdateEvents, enableSslVerification, organizationId, alertStatus, disabledUntil, urlVariables, pushEventsBranchFilter, branchFilterStrategy, customWebhookTemplate, customHeaders, tokenPresent, signingTokenPresent);
    }
}
