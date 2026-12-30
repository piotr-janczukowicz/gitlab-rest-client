package io.github.piotr_janczukowicz.gitlab.api.organizations;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabOrganizationsCreatePayload(
        String name,
        String path,
        @Nullable String description,
        @Nullable GitLabOrganizationsCreateVisibility visibility) {
    public GitLabOrganizationsCreatePayload {
        requireNonNull(name, "name");
        requireNonNull(path, "path");
    }
}
