package io.github.piotr_janczukowicz.gitlab.api.protectedcontainerregistry;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabContainerRegistryRuleUpdatePayload(
        @Nullable String repositoryPathPattern,
        @Nullable GitLabContainerRegistryRuleUpdateMinimumAccessLevelForPush minimumAccessLevelForPush,
        @Nullable GitLabContainerRegistryRuleUpdateMinimumAccessLevelForDelete minimumAccessLevelForDelete) {}
