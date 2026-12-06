package io.github.piotr_janczukowicz.gitlab.api.gitlabduochatcompletions;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMaxLength;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMinLength;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabDuoChatCompletionsCreatePayload(
        String content,
        @Nullable GitLabDuoChatCompletionsCreateResourceType resourceType,
        @Nullable GitLabDuoChatCompletionsCreateResourceId resourceId,
        @Nullable String refererUrl,
        @Nullable String clientSubscriptionId,
        @Nullable Boolean withCleanHistory,
        @Nullable Long projectId,
        @Nullable GitLabDuoChatCompletionsCreateCurrentFile currentFile,
        @Nullable List<GitLabDuoChatCompletionsCreateAdditionalContext> additionalContext) {
    private static final String PARAM_CONTENT = "content";

    public GitLabDuoChatCompletionsCreatePayload {
        requireNonNull(content, PARAM_CONTENT);
        requireMaxLength(requireMinLength(content, 1, PARAM_CONTENT), 1000, PARAM_CONTENT);
        requireMaxLength(refererUrl, 1000, "refererUrl");
        requireMaxLength(clientSubscriptionId, 500, "clientSubscriptionId");
        additionalContext = ListUtils.copy(additionalContext);
        if (resourceType == GitLabDuoChatCompletionsCreateResourceType.COMMIT && projectId == null) {
            throw new IllegalArgumentException("projectId is required when resourceType is commit");
        }
    }
}
