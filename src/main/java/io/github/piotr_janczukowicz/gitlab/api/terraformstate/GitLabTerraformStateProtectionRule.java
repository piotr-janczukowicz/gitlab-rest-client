package io.github.piotr_janczukowicz.gitlab.api.terraformstate;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabTerraformStateProtectionRule(
        @Nullable Long id,
        @Nullable Long projectId,
        @Nullable String stateName,
        @Nullable String minimumAccessLevelForWrite,
        @Nullable String allowedFrom) {}
