package io.github.piotr_janczukowicz.gitlab.api.projects;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectUpdateManagedLicensePayload(
        @Nullable String name, @Nullable GitLabProjectUpdateManagedLicenseApprovalStatus approvalStatus) {}
