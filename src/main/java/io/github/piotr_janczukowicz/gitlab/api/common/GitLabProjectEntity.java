package io.github.piotr_janczukowicz.gitlab.api.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectEntity(
        @Nullable Long id,
        @Nullable String name,
        @Nullable String fullPath,
        @Nullable String fullName,
        @Nullable String refsUrl,
        @Nullable Boolean forked) {}
