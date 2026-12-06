package io.github.piotr_janczukowicz.gitlab.api.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabWikiPageBasic(
        @Nullable GitLabWikiFormat format,
        @Nullable String slug,
        @Nullable String title,
        @Nullable Long wikiPageMetaId) {}
