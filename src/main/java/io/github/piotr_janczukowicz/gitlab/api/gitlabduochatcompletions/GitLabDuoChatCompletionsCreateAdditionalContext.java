package io.github.piotr_janczukowicz.gitlab.api.gitlabduochatcompletions;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMaxLength;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMinLength;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.MapUtils;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabDuoChatCompletionsCreateAdditionalContext(
        GitLabDuoChatCompletionsCreateAdditionalContextCategory category,
        String id,
        String content,

        @Nullable Map<String, Object> metadata) {
    private static final String PARAM_ID = "id";
    private static final String PARAM_CONTENT = "content";

    public GitLabDuoChatCompletionsCreateAdditionalContext {
        requireNonNull(category, "category");
        requireNonNull(id, PARAM_ID);
        requireMaxLength(requireMinLength(id, 1, PARAM_ID), 255, PARAM_ID);
        requireNonNull(content, PARAM_CONTENT);
        requireMaxLength(requireMinLength(content, 1, PARAM_CONTENT), 600_000, PARAM_CONTENT);
        metadata = MapUtils.deepCopy(metadata);
    }
}
