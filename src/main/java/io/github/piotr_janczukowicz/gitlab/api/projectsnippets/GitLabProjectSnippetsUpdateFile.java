package io.github.piotr_janczukowicz.gitlab.api.projectsnippets;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMinLength;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectSnippetsUpdateFile(
        GitLabProjectSnippetsUpdateFileAction action,
        @Nullable String content,
        @Nullable String filePath,
        @Nullable String previousPath) {
    public GitLabProjectSnippetsUpdateFile {
        requireNonNull(action, "action");
        requireMinLength(content, 1, "content");
    }
}
