package io.github.piotr_janczukowicz.gitlab.api.groupwikis;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabWikiFormat;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGroupWikisCreatePayload(
        String title,
        @Nullable GitLabGroupWikisCreateFrontMatter frontMatter,
        String content,
        @Nullable GitLabWikiFormat format) {
    public GitLabGroupWikisCreatePayload {
        requireNonNull(title, "title");
        requireNonNull(content, "content");
    }
}
