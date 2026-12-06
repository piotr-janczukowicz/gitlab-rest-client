package io.github.piotr_janczukowicz.gitlab.api.integrations;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectServiceGoogleCloudWorkloadIdentityFederationPayload(
        String workloadIdentityFederationProjectId,
        String workloadIdentityFederationProjectNumber,
        String workloadIdentityPoolId,
        String workloadIdentityPoolProviderId,
        @Nullable Boolean useInheritedSettings) {
    public GitLabProjectServiceGoogleCloudWorkloadIdentityFederationPayload {
        requireNonNull(workloadIdentityFederationProjectId, "workloadIdentityFederationProjectId");
        requireNonNull(workloadIdentityFederationProjectNumber, "workloadIdentityFederationProjectNumber");
        requireNonNull(workloadIdentityPoolId, "workloadIdentityPoolId");
        requireNonNull(workloadIdentityPoolProviderId, "workloadIdentityPoolProviderId");
    }
}
