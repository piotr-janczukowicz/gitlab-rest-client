package io.github.piotr_janczukowicz.gitlab.api.containerregistryprotectiontagrules;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabContainerTagRuleUpdatePayload(
        @Nullable String tagNamePattern,
        @Nullable GitLabContainerTagRuleUpdateMinimumAccessLevelForPush minimumAccessLevelForPush,
        @Nullable GitLabContainerTagRuleUpdateMinimumAccessLevelForDelete minimumAccessLevelForDelete) {}
