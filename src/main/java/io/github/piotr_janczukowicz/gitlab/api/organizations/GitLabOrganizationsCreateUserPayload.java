package io.github.piotr_janczukowicz.gitlab.api.organizations;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabOrganizationsCreateUserPayload(
        @Nullable Long userId,
        @Nullable String username,
        @Nullable GitLabOrganizationsCreateUserAccessLevel accessLevel) {
    public GitLabOrganizationsCreateUserPayload {
        if ((userId == null && username == null) || (userId != null && username != null)) {
            throw new IllegalArgumentException("exactly one of userId or username is required");
        }
    }
}
