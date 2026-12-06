package io.github.piotr_janczukowicz.gitlab.api.gitlabduochatcompletions;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabDuoChatCompletionsCreatePayloadBuilder {

    private String content;
    private GitLabDuoChatCompletionsCreateResourceType resourceType;
    private GitLabDuoChatCompletionsCreateResourceId resourceId;
    private String refererUrl;
    private String clientSubscriptionId;
    private Boolean withCleanHistory;
    private Long projectId;
    private GitLabDuoChatCompletionsCreateCurrentFile currentFile;
    private List<GitLabDuoChatCompletionsCreateAdditionalContext> additionalContext;

    private GitLabDuoChatCompletionsCreatePayloadBuilder() {}

    public static GitLabDuoChatCompletionsCreatePayloadBuilder builder() {
        return new GitLabDuoChatCompletionsCreatePayloadBuilder();
    }

    public static GitLabDuoChatCompletionsCreatePayloadBuilder builder(final GitLabDuoChatCompletionsCreatePayload from) {
        return new GitLabDuoChatCompletionsCreatePayloadBuilder()
                .content(from.content())
                .resourceType(from.resourceType())
                .resourceId(from.resourceId())
                .refererUrl(from.refererUrl())
                .clientSubscriptionId(from.clientSubscriptionId())
                .withCleanHistory(from.withCleanHistory())
                .projectId(from.projectId())
                .currentFile(from.currentFile())
                .additionalContext(from.additionalContext());
    }

    public GitLabDuoChatCompletionsCreatePayloadBuilder content(final String content) {
        this.content = content;
        return this;
    }

    public GitLabDuoChatCompletionsCreatePayloadBuilder resourceType(final GitLabDuoChatCompletionsCreateResourceType resourceType) {
        this.resourceType = resourceType;
        return this;
    }

    public GitLabDuoChatCompletionsCreatePayloadBuilder resourceId(final GitLabDuoChatCompletionsCreateResourceId resourceId) {
        this.resourceId = resourceId;
        return this;
    }

    public GitLabDuoChatCompletionsCreatePayloadBuilder refererUrl(final String refererUrl) {
        this.refererUrl = refererUrl;
        return this;
    }

    public GitLabDuoChatCompletionsCreatePayloadBuilder clientSubscriptionId(final String clientSubscriptionId) {
        this.clientSubscriptionId = clientSubscriptionId;
        return this;
    }

    public GitLabDuoChatCompletionsCreatePayloadBuilder withCleanHistory(final Boolean withCleanHistory) {
        this.withCleanHistory = withCleanHistory;
        return this;
    }

    public GitLabDuoChatCompletionsCreatePayloadBuilder projectId(final Long projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitLabDuoChatCompletionsCreatePayloadBuilder currentFile(final GitLabDuoChatCompletionsCreateCurrentFile currentFile) {
        this.currentFile = currentFile;
        return this;
    }

    public GitLabDuoChatCompletionsCreatePayloadBuilder additionalContext(final List<GitLabDuoChatCompletionsCreateAdditionalContext> additionalContext) {
        this.additionalContext = additionalContext;
        return this;
    }

    public GitLabDuoChatCompletionsCreatePayload build() {
        return new GitLabDuoChatCompletionsCreatePayload(content, resourceType, resourceId, refererUrl, clientSubscriptionId, withCleanHistory, projectId, currentFile, additionalContext);
    }
}
