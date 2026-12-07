package io.github.piotr_janczukowicz.gitlab.api.projectwebhooks;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;
import java.util.Map;

@Generated
public final class GitLabProjectHookBuilder {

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
    private Long projectId;
    private Boolean issuesEvents;
    private Boolean confidentialIssuesEvents;
    private Boolean noteEvents;
    private Boolean confidentialNoteEvents;
    private Boolean pipelineEvents;
    private Boolean wikiPageEvents;
    private Boolean deploymentEvents;
    private Boolean featureFlagEvents;
    private Boolean jobEvents;
    private Boolean releasesEvents;
    private Boolean milestoneEvents;
    private Boolean emojiEvents;
    private Boolean resourceAccessTokenEvents;
    private Boolean resourceDeployTokenEvents;
    private Boolean vulnerabilityEvents;
    private Boolean duoFlowCallbackEnabled;
    private Boolean logSuccessfulDeliveries;
    private Boolean logFailedDeliveries;

    private GitLabProjectHookBuilder() {}

    public static GitLabProjectHookBuilder builder() {
        return new GitLabProjectHookBuilder();
    }

    public static GitLabProjectHookBuilder builder(final GitLabProjectHook from) {
        return new GitLabProjectHookBuilder()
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
                .projectId(from.projectId())
                .issuesEvents(from.issuesEvents())
                .confidentialIssuesEvents(from.confidentialIssuesEvents())
                .noteEvents(from.noteEvents())
                .confidentialNoteEvents(from.confidentialNoteEvents())
                .pipelineEvents(from.pipelineEvents())
                .wikiPageEvents(from.wikiPageEvents())
                .deploymentEvents(from.deploymentEvents())
                .featureFlagEvents(from.featureFlagEvents())
                .jobEvents(from.jobEvents())
                .releasesEvents(from.releasesEvents())
                .milestoneEvents(from.milestoneEvents())
                .emojiEvents(from.emojiEvents())
                .resourceAccessTokenEvents(from.resourceAccessTokenEvents())
                .resourceDeployTokenEvents(from.resourceDeployTokenEvents())
                .vulnerabilityEvents(from.vulnerabilityEvents())
                .duoFlowCallbackEnabled(from.duoFlowCallbackEnabled())
                .logSuccessfulDeliveries(from.logSuccessfulDeliveries())
                .logFailedDeliveries(from.logFailedDeliveries());
    }

    public GitLabProjectHookBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabProjectHookBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitLabProjectHookBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabProjectHookBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabProjectHookBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabProjectHookBuilder pushEvents(final Boolean pushEvents) {
        this.pushEvents = pushEvents;
        return this;
    }

    public GitLabProjectHookBuilder tagPushEvents(final Boolean tagPushEvents) {
        this.tagPushEvents = tagPushEvents;
        return this;
    }

    public GitLabProjectHookBuilder mergeRequestsEvents(final Boolean mergeRequestsEvents) {
        this.mergeRequestsEvents = mergeRequestsEvents;
        return this;
    }

    public GitLabProjectHookBuilder repositoryUpdateEvents(final Boolean repositoryUpdateEvents) {
        this.repositoryUpdateEvents = repositoryUpdateEvents;
        return this;
    }

    public GitLabProjectHookBuilder enableSslVerification(final Boolean enableSslVerification) {
        this.enableSslVerification = enableSslVerification;
        return this;
    }

    public GitLabProjectHookBuilder organizationId(final Long organizationId) {
        this.organizationId = organizationId;
        return this;
    }

    public GitLabProjectHookBuilder alertStatus(final String alertStatus) {
        this.alertStatus = alertStatus;
        return this;
    }

    public GitLabProjectHookBuilder disabledUntil(final Instant disabledUntil) {
        this.disabledUntil = disabledUntil;
        return this;
    }

    public GitLabProjectHookBuilder urlVariables(final List<Map<String, Object>> urlVariables) {
        this.urlVariables = urlVariables;
        return this;
    }

    public GitLabProjectHookBuilder pushEventsBranchFilter(final String pushEventsBranchFilter) {
        this.pushEventsBranchFilter = pushEventsBranchFilter;
        return this;
    }

    public GitLabProjectHookBuilder branchFilterStrategy(final String branchFilterStrategy) {
        this.branchFilterStrategy = branchFilterStrategy;
        return this;
    }

    public GitLabProjectHookBuilder customWebhookTemplate(final String customWebhookTemplate) {
        this.customWebhookTemplate = customWebhookTemplate;
        return this;
    }

    public GitLabProjectHookBuilder customHeaders(final List<Map<String, Object>> customHeaders) {
        this.customHeaders = customHeaders;
        return this;
    }

    public GitLabProjectHookBuilder tokenPresent(final Boolean tokenPresent) {
        this.tokenPresent = tokenPresent;
        return this;
    }

    public GitLabProjectHookBuilder signingTokenPresent(final Boolean signingTokenPresent) {
        this.signingTokenPresent = signingTokenPresent;
        return this;
    }

    public GitLabProjectHookBuilder projectId(final Long projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitLabProjectHookBuilder issuesEvents(final Boolean issuesEvents) {
        this.issuesEvents = issuesEvents;
        return this;
    }

    public GitLabProjectHookBuilder confidentialIssuesEvents(final Boolean confidentialIssuesEvents) {
        this.confidentialIssuesEvents = confidentialIssuesEvents;
        return this;
    }

    public GitLabProjectHookBuilder noteEvents(final Boolean noteEvents) {
        this.noteEvents = noteEvents;
        return this;
    }

    public GitLabProjectHookBuilder confidentialNoteEvents(final Boolean confidentialNoteEvents) {
        this.confidentialNoteEvents = confidentialNoteEvents;
        return this;
    }

    public GitLabProjectHookBuilder pipelineEvents(final Boolean pipelineEvents) {
        this.pipelineEvents = pipelineEvents;
        return this;
    }

    public GitLabProjectHookBuilder wikiPageEvents(final Boolean wikiPageEvents) {
        this.wikiPageEvents = wikiPageEvents;
        return this;
    }

    public GitLabProjectHookBuilder deploymentEvents(final Boolean deploymentEvents) {
        this.deploymentEvents = deploymentEvents;
        return this;
    }

    public GitLabProjectHookBuilder featureFlagEvents(final Boolean featureFlagEvents) {
        this.featureFlagEvents = featureFlagEvents;
        return this;
    }

    public GitLabProjectHookBuilder jobEvents(final Boolean jobEvents) {
        this.jobEvents = jobEvents;
        return this;
    }

    public GitLabProjectHookBuilder releasesEvents(final Boolean releasesEvents) {
        this.releasesEvents = releasesEvents;
        return this;
    }

    public GitLabProjectHookBuilder milestoneEvents(final Boolean milestoneEvents) {
        this.milestoneEvents = milestoneEvents;
        return this;
    }

    public GitLabProjectHookBuilder emojiEvents(final Boolean emojiEvents) {
        this.emojiEvents = emojiEvents;
        return this;
    }

    public GitLabProjectHookBuilder resourceAccessTokenEvents(final Boolean resourceAccessTokenEvents) {
        this.resourceAccessTokenEvents = resourceAccessTokenEvents;
        return this;
    }

    public GitLabProjectHookBuilder resourceDeployTokenEvents(final Boolean resourceDeployTokenEvents) {
        this.resourceDeployTokenEvents = resourceDeployTokenEvents;
        return this;
    }

    public GitLabProjectHookBuilder vulnerabilityEvents(final Boolean vulnerabilityEvents) {
        this.vulnerabilityEvents = vulnerabilityEvents;
        return this;
    }

    public GitLabProjectHookBuilder duoFlowCallbackEnabled(final Boolean duoFlowCallbackEnabled) {
        this.duoFlowCallbackEnabled = duoFlowCallbackEnabled;
        return this;
    }

    public GitLabProjectHookBuilder logSuccessfulDeliveries(final Boolean logSuccessfulDeliveries) {
        this.logSuccessfulDeliveries = logSuccessfulDeliveries;
        return this;
    }

    public GitLabProjectHookBuilder logFailedDeliveries(final Boolean logFailedDeliveries) {
        this.logFailedDeliveries = logFailedDeliveries;
        return this;
    }

    public GitLabProjectHook build() {
        return new GitLabProjectHook(id, url, name, description, createdAt, pushEvents, tagPushEvents, mergeRequestsEvents, repositoryUpdateEvents, enableSslVerification, organizationId, alertStatus, disabledUntil, urlVariables, pushEventsBranchFilter, branchFilterStrategy, customWebhookTemplate, customHeaders, tokenPresent, signingTokenPresent, projectId, issuesEvents, confidentialIssuesEvents, noteEvents, confidentialNoteEvents, pipelineEvents, wikiPageEvents, deploymentEvents, featureFlagEvents, jobEvents, releasesEvents, milestoneEvents, emojiEvents, resourceAccessTokenEvents, resourceDeployTokenEvents, vulnerabilityEvents, duoFlowCallbackEnabled, logSuccessfulDeliveries, logFailedDeliveries);
    }
}
