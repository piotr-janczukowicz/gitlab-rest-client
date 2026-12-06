package io.github.piotr_janczukowicz.gitlab.api.repositories;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabDiffStat(
        @Nullable String path,
        @Nullable String oldPath,
        @Nullable Integer additions,
        @Nullable Integer deletions) {}
