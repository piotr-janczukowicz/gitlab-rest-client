package io.github.piotr_janczukowicz.gitlab.api.codesuggestions;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMaxLength;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabCodeSuggestionsCreateCompletionCurrentFile(
        String fileName,
        String contentAboveCursor,
        @Nullable String contentBelowCursor) {
    public GitLabCodeSuggestionsCreateCompletionCurrentFile {
        requireNonNull(fileName, "fileName");
        requireMaxLength(fileName, 255, "fileName");
        requireNonNull(contentAboveCursor, "contentAboveCursor");
        requireMaxLength(contentAboveCursor, 400_000, "contentAboveCursor");
        requireMaxLength(contentBelowCursor, 400_000, "contentBelowCursor");
    }
}
