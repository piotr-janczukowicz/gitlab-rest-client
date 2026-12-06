package io.github.piotr_janczukowicz.gitlab.api.codesnippets;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMinLength;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabCodeSnippetsCreateFile(String filePath, String content) {
    public GitLabCodeSnippetsCreateFile {
        requireNonNull(filePath, "filePath");
        requireMinLength(filePath, 1, "filePath");
        requireNonNull(content, "content");
        requireMinLength(content, 1, "content");
    }
}
