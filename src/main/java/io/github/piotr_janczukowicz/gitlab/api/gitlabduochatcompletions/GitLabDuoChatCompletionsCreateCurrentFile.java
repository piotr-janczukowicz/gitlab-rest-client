package io.github.piotr_janczukowicz.gitlab.api.gitlabduochatcompletions;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMaxLength;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabDuoChatCompletionsCreateCurrentFile(
        @Nullable String fileName,
        @Nullable String contentAboveCursor,
        @Nullable String contentBelowCursor,
        @Nullable String selectedText) {
    public GitLabDuoChatCompletionsCreateCurrentFile {
        requireMaxLength(fileName, 1000, "fileName");
        requireMaxLength(contentAboveCursor, 400_000, "contentAboveCursor");
        requireMaxLength(contentBelowCursor, 400_000, "contentBelowCursor");
        requireMaxLength(selectedText, 400_000, "selectedText");
    }
}
