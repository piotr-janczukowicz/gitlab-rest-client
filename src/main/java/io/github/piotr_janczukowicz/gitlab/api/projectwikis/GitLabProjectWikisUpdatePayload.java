package io.github.piotr_janczukowicz.gitlab.api.projectwikis;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabWikiFormat;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectWikisUpdatePayload(
        @Nullable String title,
        @Nullable GitLabProjectWikisUpdateFrontMatter frontMatter,
        @Nullable String content,
        @Nullable GitLabWikiFormat format) {
    public GitLabProjectWikisUpdatePayload {
        if (title == null && content == null && format == null) {
            throw new IllegalArgumentException("at least one of title, content or format is required");
        }
    }
}
