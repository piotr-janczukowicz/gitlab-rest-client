package io.github.piotr_janczukowicz.gitlab.api.projectwikis;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabWikiFormat;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectWikisCreatePayload(
        String title,
        @Nullable GitLabProjectWikisCreateFrontMatter frontMatter,
        String content,
        @Nullable GitLabWikiFormat format) {
    public GitLabProjectWikisCreatePayload {
        requireNonNull(title, "title");
        requireNonNull(content, "content");
    }
}
