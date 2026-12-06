package io.github.piotr_janczukowicz.gitlab.api.protectedcontainerregistry;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectContainerRegistryProtectionRule(
        @Nullable Long id,
        @Nullable Long projectId,
        @Nullable String repositoryPathPattern,
        @Nullable String minimumAccessLevelForPush,
        @Nullable String minimumAccessLevelForDelete) {}
