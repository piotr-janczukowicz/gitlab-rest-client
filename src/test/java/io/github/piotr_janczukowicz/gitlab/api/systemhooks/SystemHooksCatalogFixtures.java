package io.github.piotr_janczukowicz.gitlab.api.systemhooks;

import java.time.Instant;
import java.util.List;
import java.util.Map;

public final class SystemHooksCatalogFixtures {

    private SystemHooksCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabSystemHook systemHook() {
        return GitLabSystemHookBuilder.builder()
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
                .logSuccessfulDeliveries(true)
                .logFailedDeliveries(true)
                .build();
    }

    public static GitLabSystemHooksCreateCustomHeader systemHooksCreateCustomHeader() {
        return GitLabSystemHooksCreateCustomHeaderBuilder.builder()
                .key("X-Custom-Header")
                .value("value")
                .build();
    }

    public static GitLabSystemHooksCreatePayload systemHooksCreatePayload() {
        return GitLabSystemHooksCreatePayloadBuilder.builder()
                .url("http://example.com/hook")
                .name("name")
                .description("description")
                .token("token")
                .signingToken("signing_token")
                .pushEvents(true)
                .tagPushEvents(true)
                .mergeRequestsEvents(true)
                .repositoryUpdateEvents(true)
                .enableSslVerification(true)
                .logSuccessfulDeliveries(true)
                .logFailedDeliveries(true)
                .pushEventsBranchFilter("push_events_branch_filter")
                .branchFilterStrategy(GitLabSystemHooksCreateBranchFilterStrategy.WILDCARD)
                .customWebhookTemplate("custom_webhook_template")
                .urlVariables(List.of(systemHooksCreateUrlVariable()))
                .customHeaders(List.of(systemHooksCreateCustomHeader()))
                .build();
    }

    public static GitLabSystemHooksCreateUrlVariable systemHooksCreateUrlVariable() {
        return GitLabSystemHooksCreateUrlVariableBuilder.builder()
                .key("token")
                .value("123")
                .build();
    }

    public static GitLabSystemHooksUpdateCustomHeader systemHooksUpdateCustomHeader() {
        return GitLabSystemHooksUpdateCustomHeaderBuilder.builder()
                .key("X-Custom-Header")
                .value("value")
                .build();
    }

    public static GitLabSystemHooksUpdateCustomHeaderPayload systemHooksUpdateCustomHeaderPayload() {
        return GitLabSystemHooksUpdateCustomHeaderPayloadBuilder.builder()
                .value("value")
                .build();
    }

    public static GitLabSystemHooksUpdatePayload systemHooksUpdatePayload() {
        return GitLabSystemHooksUpdatePayloadBuilder.builder()
                .url("url")
                .name("name")
                .description("description")
                .token("token")
                .signingToken("signing_token")
                .pushEvents(true)
                .tagPushEvents(true)
                .mergeRequestsEvents(true)
                .repositoryUpdateEvents(true)
                .enableSslVerification(true)
                .logSuccessfulDeliveries(true)
                .logFailedDeliveries(true)
                .pushEventsBranchFilter("push_events_branch_filter")
                .branchFilterStrategy(GitLabSystemHooksUpdateBranchFilterStrategy.WILDCARD)
                .customWebhookTemplate("custom_webhook_template")
                .urlVariables(List.of(systemHooksUpdateUrlVariable()))
                .customHeaders(List.of(systemHooksUpdateCustomHeader()))
                .build();
    }

    public static GitLabSystemHooksUpdateUrlVariable systemHooksUpdateUrlVariable() {
        return GitLabSystemHooksUpdateUrlVariableBuilder.builder()
                .key("token")
                .value("123")
                .build();
    }

    public static GitLabSystemHooksUpdateUrlVariablePayload systemHooksUpdateUrlVariablePayload() {
        return GitLabSystemHooksUpdateUrlVariablePayloadBuilder.builder()
                .value("value")
                .build();
    }
}
