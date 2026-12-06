package io.github.piotr_janczukowicz.gitlab.api.codesnippets;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMinLength;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabCodeSnippetsUpdateFile(
        GitLabCodeSnippetsUpdateFileAction action,
        @Nullable String content,
        @Nullable String filePath,
        @Nullable String previousPath) {
    public GitLabCodeSnippetsUpdateFile {
        requireNonNull(action, "action");
        requireMinLength(content, 1, "content");
    }
}
