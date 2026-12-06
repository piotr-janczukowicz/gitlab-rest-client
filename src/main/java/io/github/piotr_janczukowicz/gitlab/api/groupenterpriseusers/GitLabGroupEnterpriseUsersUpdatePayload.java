package io.github.piotr_janczukowicz.gitlab.api.groupenterpriseusers;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireAtLeast;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGroupEnterpriseUsersUpdatePayload(
        @Nullable String name,
        @Nullable String email,
        @Nullable Integer projectsLimit,
        @Nullable Boolean canCreateGroup) {
    public GitLabGroupEnterpriseUsersUpdatePayload {
        requireAtLeast(projectsLimit, 0, "projectsLimit");
    }
}
