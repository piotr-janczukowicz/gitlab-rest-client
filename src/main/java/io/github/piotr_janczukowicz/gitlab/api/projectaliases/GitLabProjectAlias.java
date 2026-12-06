package io.github.piotr_janczukowicz.gitlab.api.projectaliases;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectAlias(
        @Nullable Long id,
        @Nullable Long projectId,
        @Nullable String name) {}
