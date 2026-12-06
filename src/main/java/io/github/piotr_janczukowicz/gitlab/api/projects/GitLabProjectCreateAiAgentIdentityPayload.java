package io.github.piotr_janczukowicz.gitlab.api.projects;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMaxLength;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMinLength;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectCreateAiAgentIdentityPayload(
        GitLabProjectCreateAiAgentIdentityAgentType agentType, String machineFingerprint) {
    private static final String PARAM_MACHINE_FINGERPRINT = "machineFingerprint";

    public GitLabProjectCreateAiAgentIdentityPayload {
        requireNonNull(agentType, "agentType");
        requireNonNull(machineFingerprint, PARAM_MACHINE_FINGERPRINT);
        requireMaxLength(
                requireMinLength(machineFingerprint, 1, PARAM_MACHINE_FINGERPRINT), 64, PARAM_MACHINE_FINGERPRINT);
    }
}
