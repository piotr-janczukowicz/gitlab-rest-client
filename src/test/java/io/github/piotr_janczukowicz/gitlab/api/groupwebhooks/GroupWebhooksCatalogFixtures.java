package io.github.piotr_janczukowicz.gitlab.api.groupwebhooks;

import java.time.Instant;
import java.util.List;
import java.util.Map;

public final class GroupWebhooksCatalogFixtures {

    private GroupWebhooksCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabGroupHook groupHook() {
        return GitLabGroupHookBuilder.builder()
                .id(3_000_000_000L)
                .url("https://webhook.site")
                .name("Hook name")
                .description("Hook description")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .pushEvents(true)
                .tagPushEvents(true)
                .mergeRequestsEvents(true)
                .repositoryUpdateEvents(true)
                .enableSslVerification(true)
                .organizationId(3_000_000_000L)
                .alertStatus("executable")
                .disabledUntil(Instant.parse("2026-01-01T00:00:00Z"))
                .urlVariables(List.of(Map.of("key", "value")))
                .pushEventsBranchFilter("my-branch-*")
                .branchFilterStrategy("wildcard")
                .customWebhookTemplate("{\"event\":\"{{object_kind}}\"}")
                .customHeaders(List.of(Map.of("key", "value")))
                .tokenPresent(true)
                .signingTokenPresent(true)
                .groupId(3_000_000_000L)
                .issuesEvents(true)
                .confidentialIssuesEvents(true)
                .noteEvents(true)
                .confidentialNoteEvents(true)
                .pipelineEvents(true)
                .wikiPageEvents(true)
                .jobEvents(true)
                .deploymentEvents(true)
                .featureFlagEvents(true)
                .releasesEvents(true)
                .milestoneEvents(true)
                .subgroupEvents(true)
                .emojiEvents(true)
                .resourceAccessTokenEvents(true)
                .memberEvents(true)
                .vulnerabilityEvents(true)
                .projectEvents(true)
                .duoFlowCallbackEnabled(true)
                .logSuccessfulDeliveries(true)
                .logFailedDeliveries(true)
                .build();
    }

    public static GitLabGroupWebhooksCreateCustomHeader groupWebhooksCreateCustomHeader() {
        return GitLabGroupWebhooksCreateCustomHeaderBuilder.builder()
                .key("X-Custom-Header")
                .value("value")
                .build();
    }

    public static GitLabGroupWebhooksCreatePayload groupWebhooksCreatePayload() {
        return GitLabGroupWebhooksCreatePayloadBuilder.builder()
                .url("http://example.com/hook")
                .name("name")
                .description("description")
                .pushEvents(true)
                .pushEventsBranchFilter("push_events_branch_filter")
                .issuesEvents(true)
                .confidentialIssuesEvents(true)
                .mergeRequestsEvents(true)
                .tagPushEvents(true)
                .noteEvents(true)
                .confidentialNoteEvents(true)
                .jobEvents(true)
                .pipelineEvents(true)
                .projectEvents(true)
                .wikiPageEvents(true)
                .deploymentEvents(true)
                .featureFlagEvents(true)
                .releasesEvents(true)
                .milestoneEvents(true)
                .subgroupEvents(true)
                .emojiEvents(true)
                .resourceAccessTokenEvents(true)
                .memberEvents(true)
                .vulnerabilityEvents(true)
                .enableSslVerification(true)
                .logSuccessfulDeliveries(true)
                .logFailedDeliveries(true)
                .token("token")
                .signingToken("signing_token")
                .customWebhookTemplate("custom_webhook_template")
                .branchFilterStrategy(GitLabGroupWebhooksCreateBranchFilterStrategy.WILDCARD)
                .duoFlowCallbackEnabled(true)
                .urlVariables(List.of(groupWebhooksCreateUrlVariable()))
                .customHeaders(List.of(groupWebhooksCreateCustomHeader()))
                .build();
    }

    public static GitLabGroupWebhooksCreateUrlVariable groupWebhooksCreateUrlVariable() {
        return GitLabGroupWebhooksCreateUrlVariableBuilder.builder()
                .key("token")
                .value("123")
                .build();
    }

    public static GitLabGroupWebhooksListEventsFilter groupWebhooksListEventsFilter() {
        return GitLabGroupWebhooksListEventsFilterBuilder.builder()
                .status(List.of(GitLabGroupWebhooksListEventsStatus.N_100))
                .build();
    }

    public static GitLabGroupWebhooksUpdateCustomHeader groupWebhooksUpdateCustomHeader() {
        return GitLabGroupWebhooksUpdateCustomHeaderBuilder.builder()
                .key("X-Custom-Header")
                .value("value")
                .build();
    }

    public static GitLabGroupWebhooksUpdateCustomHeaderPayload groupWebhooksUpdateCustomHeaderPayload() {
        return GitLabGroupWebhooksUpdateCustomHeaderPayloadBuilder.builder()
                .value("value")
                .build();
    }

    public static GitLabGroupWebhooksUpdatePayload groupWebhooksUpdatePayload() {
        return GitLabGroupWebhooksUpdatePayloadBuilder.builder()
                .url("url")
                .name("name")
                .description("description")
                .pushEvents(true)
                .pushEventsBranchFilter("push_events_branch_filter")
                .issuesEvents(true)
                .confidentialIssuesEvents(true)
                .mergeRequestsEvents(true)
                .tagPushEvents(true)
                .noteEvents(true)
                .confidentialNoteEvents(true)
                .jobEvents(true)
                .pipelineEvents(true)
                .projectEvents(true)
                .wikiPageEvents(true)
                .deploymentEvents(true)
                .featureFlagEvents(true)
                .releasesEvents(true)
                .milestoneEvents(true)
                .subgroupEvents(true)
                .emojiEvents(true)
                .resourceAccessTokenEvents(true)
                .memberEvents(true)
                .vulnerabilityEvents(true)
                .enableSslVerification(true)
                .logSuccessfulDeliveries(true)
                .logFailedDeliveries(true)
                .token("token")
                .signingToken("signing_token")
                .customWebhookTemplate("custom_webhook_template")
                .branchFilterStrategy(GitLabGroupWebhooksUpdateBranchFilterStrategy.WILDCARD)
                .duoFlowCallbackEnabled(true)
                .urlVariables(List.of(groupWebhooksUpdateUrlVariable()))
                .customHeaders(List.of(groupWebhooksUpdateCustomHeader()))
                .build();
    }

    public static GitLabGroupWebhooksUpdateUrlVariable groupWebhooksUpdateUrlVariable() {
        return GitLabGroupWebhooksUpdateUrlVariableBuilder.builder()
                .key("token")
                .value("123")
                .build();
    }

    public static GitLabGroupWebhooksUpdateUrlVariablePayload groupWebhooksUpdateUrlVariablePayload() {
        return GitLabGroupWebhooksUpdateUrlVariablePayloadBuilder.builder()
                .value("value")
                .build();
    }
}
