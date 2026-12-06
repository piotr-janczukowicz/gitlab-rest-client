package io.github.piotr_janczukowicz.gitlab.api.groupsecuritysettings;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGroupSecuritySettingsUpdatePayload(
        boolean secretPushProtectionEnabled, @Nullable List<Long> projectsToExclude) {
    public GitLabGroupSecuritySettingsUpdatePayload {
        projectsToExclude = ListUtils.copy(projectsToExclude);
    }
}
