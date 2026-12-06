package io.github.piotr_janczukowicz.gitlab.api.organizations;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabOrganizationsUpdateUserPayload(GitLabOrganizationsUpdateUserAccessLevel accessLevel) {
    public GitLabOrganizationsUpdateUserPayload {
        requireNonNull(accessLevel, "accessLevel");
    }
}
