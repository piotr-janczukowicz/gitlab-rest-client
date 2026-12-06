package io.github.piotr_janczukowicz.gitlab.api.terraformstate;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMaxLength;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectTerraformStateRuleCreatePayload(
        String stateName,
        GitLabProjectTerraformStateRuleCreateMinimumAccessLevelForWrite minimumAccessLevelForWrite,
        @Nullable GitLabProjectTerraformStateRuleCreateAllowedFrom allowedFrom) {
    public GitLabProjectTerraformStateRuleCreatePayload {
        requireNonNull(stateName, "stateName");
        requireMaxLength(stateName, 255, "stateName");
        requireNonNull(minimumAccessLevelForWrite, "minimumAccessLevelForWrite");
    }
}
