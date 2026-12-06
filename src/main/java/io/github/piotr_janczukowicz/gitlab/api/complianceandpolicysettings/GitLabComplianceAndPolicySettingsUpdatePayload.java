package io.github.piotr_janczukowicz.gitlab.api.complianceandpolicysettings;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.json.OptionalNull;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabComplianceAndPolicySettingsUpdatePayload(OptionalNull<Long> cspNamespaceId) {
    public GitLabComplianceAndPolicySettingsUpdatePayload {
        requireNonNull(cspNamespaceId, "cspNamespaceId");
    }
}
