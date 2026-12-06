package io.github.piotr_janczukowicz.gitlab.api.terraformstate;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectTerraformStateRuleUpdatePayload(
        @Nullable String stateName,
        @Nullable GitLabProjectTerraformStateRuleUpdateMinimumAccessLevelForWrite minimumAccessLevelForWrite,
        @Nullable GitLabProjectTerraformStateRuleUpdateAllowedFrom allowedFrom) {}
