package io.github.piotr_janczukowicz.gitlab.api.codesuggestions;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMaxLength;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabCodeSuggestionsCreateCompletionPayload(
        GitLabCodeSuggestionsCreateCompletionCurrentFile currentFile,
        @Nullable GitLabCodeSuggestionsCreateCompletionIntent intent,
        @Nullable GitLabCodeSuggestionsCreateCompletionGenerationType generationType,
        @Nullable Boolean stream,
        @Nullable String projectPath,
        @Nullable String userInstruction,
        @Nullable List<GitLabCodeSuggestionsCreateCompletionContext> context) {
    public GitLabCodeSuggestionsCreateCompletionPayload {
        requireNonNull(currentFile, "currentFile");
        requireMaxLength(userInstruction, 600_000, "userInstruction");
        context = ListUtils.copy(context);
    }
}
