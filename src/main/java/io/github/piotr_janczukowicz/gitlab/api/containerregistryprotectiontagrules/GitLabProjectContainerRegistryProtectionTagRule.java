package io.github.piotr_janczukowicz.gitlab.api.containerregistryprotectiontagrules;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectContainerRegistryProtectionTagRule(
        @Nullable Long id,
        @Nullable Long projectId,
        @Nullable String tagNamePattern,
        @Nullable String minimumAccessLevelForPush,
        @Nullable String minimumAccessLevelForDelete) {}
