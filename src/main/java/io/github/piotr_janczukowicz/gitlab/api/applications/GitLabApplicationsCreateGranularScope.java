package io.github.piotr_janczukowicz.gitlab.api.applications;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabApplicationsCreateGranularScope(
        GitLabApplicationsCreateGranularScopeAccess access,
        List<String> permissions,
        @Nullable List<Long> projectIds,
        @Nullable List<Long> groupIds) {
    public GitLabApplicationsCreateGranularScope {
        requireNonNull(access, "access");
        permissions = ListUtils.copyOf(permissions, "permissions");
        projectIds = ListUtils.copy(projectIds);
        groupIds = ListUtils.copy(groupIds);
    }
}
