package io.github.piotr_janczukowicz.gitlab.api.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabWikiPage(
        @Nullable GitLabWikiFormat format,
        @Nullable String slug,
        @Nullable String title,
        @Nullable Long wikiPageMetaId,
        @Nullable String content,
        @Nullable String encoding,

        @Nullable Map<String, Object> frontMatter) {}
