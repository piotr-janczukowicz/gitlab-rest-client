package io.github.piotr_janczukowicz.gitlab.api.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabNamespaceBasic(
        @Nullable Long id,
        @Nullable String name,
        @Nullable String path,
        @Nullable String kind,
        @Nullable String fullPath,
        @Nullable Long parentId,
        @Nullable String avatarUrl,
        @Nullable String webUrl) {}
