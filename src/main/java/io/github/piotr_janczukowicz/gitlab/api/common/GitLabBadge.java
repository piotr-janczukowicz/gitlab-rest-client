package io.github.piotr_janczukowicz.gitlab.api.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabBadge(
        @Nullable String name,
        @Nullable String linkUrl,
        @Nullable String imageUrl,
        @Nullable String renderedLinkUrl,
        @Nullable String renderedImageUrl,
        @Nullable Long id,
        @Nullable String kind) {}
