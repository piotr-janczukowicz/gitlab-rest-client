package io.github.piotr_janczukowicz.gitlab.api.codesnippets;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMinLength;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabVisibility;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabCodeSnippetsCreatePayload(
        String title,
        @Nullable String description,
        @Nullable GitLabVisibility visibility,
        @Nullable List<GitLabCodeSnippetsCreateFile> files,
        @Deprecated @Nullable String content,
        @Deprecated @Nullable String fileName) {
    public GitLabCodeSnippetsCreatePayload {
        requireNonNull(title, "title");
        requireMinLength(title, 1, "title");
        files = ListUtils.copy(files);
        requireMinLength(content, 1, "content");
        if ((files == null && content == null) || (files != null && content != null)) {
            throw new IllegalArgumentException("exactly one of files or content is required");
        }
        if (content != null && fileName == null) {
            throw new IllegalArgumentException("fileName is required when content is given");
        }
    }
}
