package io.github.piotr_janczukowicz.gitlab.api.workitems;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesVerificationStatus(
        GitLabVerificationStatusVerificationStatus verificationStatus) {
    public GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesVerificationStatus {
        requireNonNull(verificationStatus, "verificationStatus");
    }
}
