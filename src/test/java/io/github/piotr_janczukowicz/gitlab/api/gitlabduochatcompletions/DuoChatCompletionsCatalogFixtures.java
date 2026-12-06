package io.github.piotr_janczukowicz.gitlab.api.gitlabduochatcompletions;

import java.util.List;
import java.util.Map;

public final class DuoChatCompletionsCatalogFixtures {

    private DuoChatCompletionsCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabDuoChatCompletionsCreateAdditionalContext duoChatCompletionsCreateAdditionalContext() {
        return GitLabDuoChatCompletionsCreateAdditionalContextBuilder.builder()
                .category(GitLabDuoChatCompletionsCreateAdditionalContextCategory.FILE)
                .id("id")
                .content("content")
                .metadata(Map.of("key", "value"))
                .build();
    }

    public static GitLabDuoChatCompletionsCreateCurrentFile duoChatCompletionsCreateCurrentFile() {
        return GitLabDuoChatCompletionsCreateCurrentFileBuilder.builder()
                .fileName("file_name")
                .contentAboveCursor("content_above_cursor")
                .contentBelowCursor("content_below_cursor")
                .selectedText("selected_text")
                .build();
    }

    public static GitLabDuoChatCompletionsCreatePayload duoChatCompletionsCreatePayload() {
        return GitLabDuoChatCompletionsCreatePayloadBuilder.builder()
                .content("content")
                .resourceType(GitLabDuoChatCompletionsCreateResourceType.ISSUE)
                .resourceId(GitLabDuoChatCompletionsCreateResourceId.of("text"))
                .refererUrl("referer_url")
                .clientSubscriptionId("client_subscription_id")
                .withCleanHistory(true)
                .projectId(3_000_000_000L)
                .currentFile(duoChatCompletionsCreateCurrentFile())
                .additionalContext(List.of(duoChatCompletionsCreateAdditionalContext()))
                .build();
    }
}
