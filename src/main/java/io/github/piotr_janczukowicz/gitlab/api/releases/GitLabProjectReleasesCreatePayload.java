package io.github.piotr_janczukowicz.gitlab.api.releases;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectReleasesCreatePayload(
        String tagName,
        @Nullable String tagMessage,
        @Nullable String name,
        @Nullable String description,
        @Nullable String ref,
        @Nullable GitLabProjectReleasesCreateAssets assets,
        @Nullable List<String> milestones,
        @Nullable GitLabProjectReleasesCreateMilestoneIds milestoneIds,
        @Nullable Instant releasedAt,
        @Nullable Boolean legacyCatalogPublish) {
    public GitLabProjectReleasesCreatePayload {
        requireNonNull(tagName, "tagName");
        milestones = ListUtils.copy(milestones);
        if (milestones != null && milestoneIds != null) {
            throw new IllegalArgumentException("milestones and milestoneIds must not both be given");
        }
    }
}
