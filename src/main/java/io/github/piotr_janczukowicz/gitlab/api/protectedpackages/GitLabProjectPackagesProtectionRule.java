package io.github.piotr_janczukowicz.gitlab.api.protectedpackages;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectPackagesProtectionRule(
        @Nullable Long id,
        @Nullable Long projectId,
        @Nullable String packageNamePattern,
        @Nullable String packageType,
        @Nullable String minimumAccessLevelForDelete,
        @Nullable String minimumAccessLevelForPush) {}
