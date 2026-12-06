package io.github.piotr_janczukowicz.gitlab.api.runners;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabInstanceRunnersCreatePayload(
        String token,
        @Nullable String description,
        @Deprecated @Nullable String maintainerNote,
        @Nullable String maintenanceNote,
        @Nullable GitLabInstanceRunnersCreateInfo info,
        @Deprecated @Nullable Boolean active,
        @Nullable Boolean paused,
        @Nullable Boolean locked,
        @Nullable GitLabInstanceRunnersCreateAccessLevel accessLevel,
        @Nullable Boolean runUntagged,
        @Nullable List<String> tagList,
        @Nullable Integer maximumTimeout) {
    public GitLabInstanceRunnersCreatePayload {
        requireNonNull(token, "token");
        tagList = ListUtils.copy(tagList);
        if (maintainerNote != null && maintenanceNote != null) {
            throw new IllegalArgumentException("maintainerNote and maintenanceNote must not both be given");
        }
        if (active != null && paused != null) {
            throw new IllegalArgumentException("active and paused must not both be given");
        }
    }

    /**
     * Describes this record without its secret.
     *
     * @return text with {@code token} redacted
     */
    @Override
    public String toString() {
        return "GitLabInstanceRunnersCreatePayload[token=<redacted>, description=" + description + ", maintainerNote="
                + maintainerNote + ", maintenanceNote=" + maintenanceNote + ", info=" + info + ", active=" + active
                + ", paused=" + paused + ", locked=" + locked + ", accessLevel=" + accessLevel + ", runUntagged="
                + runUntagged + ", tagList=" + tagList + ", maximumTimeout=" + maximumTimeout + "]";
    }
}
