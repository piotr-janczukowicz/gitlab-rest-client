package io.github.piotr_janczukowicz.gitlab.api.projectwebhooks;

import java.time.Instant;
import java.util.List;
import java.util.Map;

public final class ProjectWebhooksCatalogFixtures {

    private ProjectWebhooksCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabProjectHook projectHook() {
        return GitLabProjectHookBuilder.builder()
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
                .projectId(3_000_000_000L)
                .issuesEvents(true)
                .confidentialIssuesEvents(true)
                .noteEvents(true)
                .confidentialNoteEvents(true)
                .pipelineEvents(true)
                .wikiPageEvents(true)
                .deploymentEvents(true)
                .featureFlagEvents(true)
                .jobEvents(true)
                .releasesEvents(true)
                .milestoneEvents(true)
                .emojiEvents(true)
                .resourceAccessTokenEvents(true)
                .resourceDeployTokenEvents(true)
                .vulnerabilityEvents(true)
                .duoFlowCallbackEnabled(true)
                .logSuccessfulDeliveries(true)
                .logFailedDeliveries(true)
                .build();
    }

    public static GitLabProjectWebhooksCreateCustomHeader projectWebhooksCreateCustomHeader() {
        return GitLabProjectWebhooksCreateCustomHeaderBuilder.builder()
                .key("X-Custom-Header")
                .value("value")
                .build();
    }

    public static GitLabProjectWebhooksCreatePayload projectWebhooksCreatePayload() {
        return GitLabProjectWebhooksCreatePayloadBuilder.builder()
                .url("http://example.com/hook")
                .name("name")
                .description("description")
                .pushEvents(true)
                .issuesEvents(true)
                .confidentialIssuesEvents(true)
                .mergeRequestsEvents(true)
                .tagPushEvents(true)
                .noteEvents(true)
                .confidentialNoteEvents(true)
                .jobEvents(true)
                .pipelineEvents(true)
                .wikiPageEvents(true)
                .deploymentEvents(true)
                .featureFlagEvents(true)
                .releasesEvents(true)
                .milestoneEvents(true)
                .emojiEvents(true)
                .resourceAccessTokenEvents(true)
                .resourceDeployTokenEvents(true)
                .enableSslVerification(true)
                .logSuccessfulDeliveries(true)
                .logFailedDeliveries(true)
                .token("token")
                .signingToken("signing_token")
                .pushEventsBranchFilter("push_events_branch_filter")
                .customWebhookTemplate("custom_webhook_template")
                .branchFilterStrategy(GitLabProjectWebhooksCreateBranchFilterStrategy.WILDCARD)
                .vulnerabilityEvents(true)
                .duoFlowCallbackEnabled(true)
                .urlVariables(List.of(projectWebhooksCreateUrlVariable()))
                .customHeaders(List.of(projectWebhooksCreateCustomHeader()))
                .build();
    }

    public static GitLabProjectWebhooksCreateUrlVariable projectWebhooksCreateUrlVariable() {
        return GitLabProjectWebhooksCreateUrlVariableBuilder.builder()
                .key("token")
                .value("123")
                .build();
    }

    public static GitLabProjectWebhooksListEventsFilter projectWebhooksListEventsFilter() {
        return GitLabProjectWebhooksListEventsFilterBuilder.builder()
                .status(List.of(GitLabProjectWebhooksListEventsStatus.N_100))
                .build();
    }

    public static GitLabProjectWebhooksUpdateCustomHeader projectWebhooksUpdateCustomHeader() {
        return GitLabProjectWebhooksUpdateCustomHeaderBuilder.builder()
                .key("X-Custom-Header")
                .value("value")
                .build();
    }

    public static GitLabProjectWebhooksUpdateCustomHeaderPayload projectWebhooksUpdateCustomHeaderPayload() {
        return GitLabProjectWebhooksUpdateCustomHeaderPayloadBuilder.builder()
                .value("value")
                .build();
    }

    public static GitLabProjectWebhooksUpdatePayload projectWebhooksUpdatePayload() {
        return GitLabProjectWebhooksUpdatePayloadBuilder.builder()
                .url("url")
                .name("name")
                .description("description")
                .pushEvents(true)
                .issuesEvents(true)
                .confidentialIssuesEvents(true)
                .mergeRequestsEvents(true)
                .tagPushEvents(true)
                .noteEvents(true)
                .confidentialNoteEvents(true)
                .jobEvents(true)
                .pipelineEvents(true)
                .wikiPageEvents(true)
                .deploymentEvents(true)
                .featureFlagEvents(true)
                .releasesEvents(true)
                .milestoneEvents(true)
                .emojiEvents(true)
                .resourceAccessTokenEvents(true)
                .resourceDeployTokenEvents(true)
                .enableSslVerification(true)
                .logSuccessfulDeliveries(true)
                .logFailedDeliveries(true)
                .token("token")
                .signingToken("signing_token")
                .pushEventsBranchFilter("push_events_branch_filter")
                .customWebhookTemplate("custom_webhook_template")
                .branchFilterStrategy(GitLabProjectWebhooksUpdateBranchFilterStrategy.WILDCARD)
                .vulnerabilityEvents(true)
                .duoFlowCallbackEnabled(true)
                .urlVariables(List.of(projectWebhooksUpdateUrlVariable()))
                .customHeaders(List.of(projectWebhooksUpdateCustomHeader()))
                .build();
    }

    public static GitLabProjectWebhooksUpdateUrlVariable projectWebhooksUpdateUrlVariable() {
        return GitLabProjectWebhooksUpdateUrlVariableBuilder.builder()
                .key("token")
                .value("123")
                .build();
    }

    public static GitLabProjectWebhooksUpdateUrlVariablePayload projectWebhooksUpdateUrlVariablePayload() {
        return GitLabProjectWebhooksUpdateUrlVariablePayloadBuilder.builder()
                .value("value")
                .build();
    }
}
