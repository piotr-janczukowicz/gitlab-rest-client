package io.github.piotr_janczukowicz.gitlab.api.runners;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabInstanceRunnersUpdatePayload(
        @Nullable String description,
        @Deprecated @Nullable Boolean active,
        @Nullable Boolean paused,
        @Nullable List<String> tagList,
        @Nullable Boolean runUntagged,
        @Nullable Boolean locked,
        @Nullable GitLabInstanceRunnersUpdateAccessLevel accessLevel,
        @Nullable Integer maximumTimeout,
        @Nullable String maintenanceNote) {
    public GitLabInstanceRunnersUpdatePayload {
        tagList = ListUtils.copy(tagList);
        if (description == null
                && active == null
                && paused == null
                && tagList == null
                && runUntagged == null
                && locked == null
                && accessLevel == null
                && maximumTimeout == null
                && maintenanceNote == null) {
            throw new IllegalArgumentException(
                    "at least one of description, active, paused, tagList, runUntagged, locked, accessLevel, maximumTimeout or maintenanceNote is required");
        }
        if (active != null && paused != null) {
            throw new IllegalArgumentException("active and paused must not both be given");
        }
    }
}
