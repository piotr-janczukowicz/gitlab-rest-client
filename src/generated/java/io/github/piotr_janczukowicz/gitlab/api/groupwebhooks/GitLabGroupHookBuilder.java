package io.github.piotr_janczukowicz.gitlab.api.groupwebhooks;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;
import java.util.Map;

@Generated
public final class GitLabGroupHookBuilder {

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
    private Long groupId;
    private Boolean issuesEvents;
    private Boolean confidentialIssuesEvents;
    private Boolean noteEvents;
    private Boolean confidentialNoteEvents;
    private Boolean pipelineEvents;
    private Boolean wikiPageEvents;
    private Boolean jobEvents;
    private Boolean deploymentEvents;
    private Boolean featureFlagEvents;
    private Boolean releasesEvents;
    private Boolean milestoneEvents;
    private Boolean subgroupEvents;
    private Boolean emojiEvents;
    private Boolean resourceAccessTokenEvents;
    private Boolean memberEvents;
    private Boolean vulnerabilityEvents;
    private Boolean projectEvents;
    private Boolean duoFlowCallbackEnabled;
    private Boolean logSuccessfulDeliveries;
    private Boolean logFailedDeliveries;

    private GitLabGroupHookBuilder() {}

    public static GitLabGroupHookBuilder builder() {
        return new GitLabGroupHookBuilder();
    }

    public static GitLabGroupHookBuilder builder(final GitLabGroupHook from) {
        return new GitLabGroupHookBuilder()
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
                .groupId(from.groupId())
                .issuesEvents(from.issuesEvents())
                .confidentialIssuesEvents(from.confidentialIssuesEvents())
                .noteEvents(from.noteEvents())
                .confidentialNoteEvents(from.confidentialNoteEvents())
                .pipelineEvents(from.pipelineEvents())
                .wikiPageEvents(from.wikiPageEvents())
                .jobEvents(from.jobEvents())
                .deploymentEvents(from.deploymentEvents())
                .featureFlagEvents(from.featureFlagEvents())
                .releasesEvents(from.releasesEvents())
                .milestoneEvents(from.milestoneEvents())
                .subgroupEvents(from.subgroupEvents())
                .emojiEvents(from.emojiEvents())
                .resourceAccessTokenEvents(from.resourceAccessTokenEvents())
                .memberEvents(from.memberEvents())
                .vulnerabilityEvents(from.vulnerabilityEvents())
                .projectEvents(from.projectEvents())
                .duoFlowCallbackEnabled(from.duoFlowCallbackEnabled())
                .logSuccessfulDeliveries(from.logSuccessfulDeliveries())
                .logFailedDeliveries(from.logFailedDeliveries());
    }

    public GitLabGroupHookBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabGroupHookBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitLabGroupHookBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabGroupHookBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabGroupHookBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabGroupHookBuilder pushEvents(final Boolean pushEvents) {
        this.pushEvents = pushEvents;
        return this;
    }

    public GitLabGroupHookBuilder tagPushEvents(final Boolean tagPushEvents) {
        this.tagPushEvents = tagPushEvents;
        return this;
    }

    public GitLabGroupHookBuilder mergeRequestsEvents(final Boolean mergeRequestsEvents) {
        this.mergeRequestsEvents = mergeRequestsEvents;
        return this;
    }

    public GitLabGroupHookBuilder repositoryUpdateEvents(final Boolean repositoryUpdateEvents) {
        this.repositoryUpdateEvents = repositoryUpdateEvents;
        return this;
    }

    public GitLabGroupHookBuilder enableSslVerification(final Boolean enableSslVerification) {
        this.enableSslVerification = enableSslVerification;
        return this;
    }

    public GitLabGroupHookBuilder organizationId(final Long organizationId) {
        this.organizationId = organizationId;
        return this;
    }

    public GitLabGroupHookBuilder alertStatus(final String alertStatus) {
        this.alertStatus = alertStatus;
        return this;
    }

    public GitLabGroupHookBuilder disabledUntil(final Instant disabledUntil) {
        this.disabledUntil = disabledUntil;
        return this;
    }

    public GitLabGroupHookBuilder urlVariables(final List<Map<String, Object>> urlVariables) {
        this.urlVariables = urlVariables;
        return this;
    }

    public GitLabGroupHookBuilder pushEventsBranchFilter(final String pushEventsBranchFilter) {
        this.pushEventsBranchFilter = pushEventsBranchFilter;
        return this;
    }

    public GitLabGroupHookBuilder branchFilterStrategy(final String branchFilterStrategy) {
        this.branchFilterStrategy = branchFilterStrategy;
        return this;
    }

    public GitLabGroupHookBuilder customWebhookTemplate(final String customWebhookTemplate) {
        this.customWebhookTemplate = customWebhookTemplate;
        return this;
    }

    public GitLabGroupHookBuilder customHeaders(final List<Map<String, Object>> customHeaders) {
        this.customHeaders = customHeaders;
        return this;
    }

    public GitLabGroupHookBuilder tokenPresent(final Boolean tokenPresent) {
        this.tokenPresent = tokenPresent;
        return this;
    }

    public GitLabGroupHookBuilder signingTokenPresent(final Boolean signingTokenPresent) {
        this.signingTokenPresent = signingTokenPresent;
        return this;
    }

    public GitLabGroupHookBuilder groupId(final Long groupId) {
        this.groupId = groupId;
        return this;
    }

    public GitLabGroupHookBuilder issuesEvents(final Boolean issuesEvents) {
        this.issuesEvents = issuesEvents;
        return this;
    }

    public GitLabGroupHookBuilder confidentialIssuesEvents(final Boolean confidentialIssuesEvents) {
        this.confidentialIssuesEvents = confidentialIssuesEvents;
        return this;
    }

    public GitLabGroupHookBuilder noteEvents(final Boolean noteEvents) {
        this.noteEvents = noteEvents;
        return this;
    }

    public GitLabGroupHookBuilder confidentialNoteEvents(final Boolean confidentialNoteEvents) {
        this.confidentialNoteEvents = confidentialNoteEvents;
        return this;
    }

    public GitLabGroupHookBuilder pipelineEvents(final Boolean pipelineEvents) {
        this.pipelineEvents = pipelineEvents;
        return this;
    }

    public GitLabGroupHookBuilder wikiPageEvents(final Boolean wikiPageEvents) {
        this.wikiPageEvents = wikiPageEvents;
        return this;
    }

    public GitLabGroupHookBuilder jobEvents(final Boolean jobEvents) {
        this.jobEvents = jobEvents;
        return this;
    }

    public GitLabGroupHookBuilder deploymentEvents(final Boolean deploymentEvents) {
        this.deploymentEvents = deploymentEvents;
        return this;
    }

    public GitLabGroupHookBuilder featureFlagEvents(final Boolean featureFlagEvents) {
        this.featureFlagEvents = featureFlagEvents;
        return this;
    }

    public GitLabGroupHookBuilder releasesEvents(final Boolean releasesEvents) {
        this.releasesEvents = releasesEvents;
        return this;
    }

    public GitLabGroupHookBuilder milestoneEvents(final Boolean milestoneEvents) {
        this.milestoneEvents = milestoneEvents;
        return this;
    }

    public GitLabGroupHookBuilder subgroupEvents(final Boolean subgroupEvents) {
        this.subgroupEvents = subgroupEvents;
        return this;
    }

    public GitLabGroupHookBuilder emojiEvents(final Boolean emojiEvents) {
        this.emojiEvents = emojiEvents;
        return this;
    }

    public GitLabGroupHookBuilder resourceAccessTokenEvents(final Boolean resourceAccessTokenEvents) {
        this.resourceAccessTokenEvents = resourceAccessTokenEvents;
        return this;
    }

    public GitLabGroupHookBuilder memberEvents(final Boolean memberEvents) {
        this.memberEvents = memberEvents;
        return this;
    }

    public GitLabGroupHookBuilder vulnerabilityEvents(final Boolean vulnerabilityEvents) {
        this.vulnerabilityEvents = vulnerabilityEvents;
        return this;
    }

    public GitLabGroupHookBuilder projectEvents(final Boolean projectEvents) {
        this.projectEvents = projectEvents;
        return this;
    }

    public GitLabGroupHookBuilder duoFlowCallbackEnabled(final Boolean duoFlowCallbackEnabled) {
        this.duoFlowCallbackEnabled = duoFlowCallbackEnabled;
        return this;
    }

    public GitLabGroupHookBuilder logSuccessfulDeliveries(final Boolean logSuccessfulDeliveries) {
        this.logSuccessfulDeliveries = logSuccessfulDeliveries;
        return this;
    }

    public GitLabGroupHookBuilder logFailedDeliveries(final Boolean logFailedDeliveries) {
        this.logFailedDeliveries = logFailedDeliveries;
        return this;
    }

    public GitLabGroupHook build() {
        return new GitLabGroupHook(id, url, name, description, createdAt, pushEvents, tagPushEvents, mergeRequestsEvents, repositoryUpdateEvents, enableSslVerification, organizationId, alertStatus, disabledUntil, urlVariables, pushEventsBranchFilter, branchFilterStrategy, customWebhookTemplate, customHeaders, tokenPresent, signingTokenPresent, groupId, issuesEvents, confidentialIssuesEvents, noteEvents, confidentialNoteEvents, pipelineEvents, wikiPageEvents, jobEvents, deploymentEvents, featureFlagEvents, releasesEvents, milestoneEvents, subgroupEvents, emojiEvents, resourceAccessTokenEvents, memberEvents, vulnerabilityEvents, projectEvents, duoFlowCallbackEnabled, logSuccessfulDeliveries, logFailedDeliveries);
    }
}
