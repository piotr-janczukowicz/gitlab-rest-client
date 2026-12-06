package io.github.piotr_janczukowicz.gitlab.api.codesuggestions;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMaxLength;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMinLength;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabCodeSuggestionsCreateCompletionContext(
        GitLabCodeSuggestionsCreateCompletionContextType type, String name, String content) {
    private static final String PARAM_NAME = "name";
    private static final String PARAM_CONTENT = "content";

    public GitLabCodeSuggestionsCreateCompletionContext {
        requireNonNull(type, "type");
        requireNonNull(name, PARAM_NAME);
        requireMaxLength(requireMinLength(name, 1, PARAM_NAME), 255, PARAM_NAME);
        requireNonNull(content, PARAM_CONTENT);
        requireMaxLength(requireMinLength(content, 1, PARAM_CONTENT), 600_000, PARAM_CONTENT);
    }
}
