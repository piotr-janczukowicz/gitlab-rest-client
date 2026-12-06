package io.github.piotr_janczukowicz.gitlab.api.repositories;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabCommit;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabTreeObject(
        @Nullable String id,
        @Nullable String name,
        @Nullable String type,
        @Nullable String path,
        @Nullable String mode,
        @Nullable GitLabCommit lastCommit) {}
