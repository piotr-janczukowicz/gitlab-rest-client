package io.github.piotr_janczukowicz.gitlab.api.projectsnippets;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMinLength;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabVisibility;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectSnippetsUpdatePayload(
        @Deprecated @Nullable String content,
        @Nullable String description,
        @Deprecated @Nullable String fileName,
        @Nullable String title,
        @Nullable GitLabVisibility visibility,
        @Nullable List<GitLabProjectSnippetsUpdateFile> files) {
    public GitLabProjectSnippetsUpdatePayload {
        requireMinLength(content, 1, "content");
        requireMinLength(title, 1, "title");
        files = ListUtils.copy(files);
        if (content == null
                && description == null
                && fileName == null
                && title == null
                && visibility == null
                && files == null) {
            throw new IllegalArgumentException(
                    "at least one of content, description, fileName, title, visibility or files is required");
        }
        if (content != null && files != null) {
            throw new IllegalArgumentException("content and files must not both be given");
        }
        if (fileName != null && files != null) {
            throw new IllegalArgumentException("fileName and files must not both be given");
        }
    }
}
