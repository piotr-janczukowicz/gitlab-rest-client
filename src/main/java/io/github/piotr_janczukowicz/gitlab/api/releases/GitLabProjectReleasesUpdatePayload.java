package io.github.piotr_janczukowicz.gitlab.api.releases;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectReleasesUpdatePayload(
        @Nullable String name,
        @Nullable String description,
        @Nullable Instant releasedAt,
        @Nullable List<String> milestones,
        @Nullable GitLabProjectReleasesUpdateMilestoneIds milestoneIds) {
    public GitLabProjectReleasesUpdatePayload {
        milestones = ListUtils.copy(milestones);
        if (milestones != null && milestoneIds != null) {
            throw new IllegalArgumentException("milestones and milestoneIds must not both be given");
        }
    }
}
