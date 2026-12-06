package io.github.piotr_janczukowicz.gitlab.api.users;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabRunnerType;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabUsersCreateRunnerPayload(
        GitLabRunnerType runnerType,
        @Nullable Long groupId,
        @Nullable Long projectId,
        @Nullable String description,
        @Nullable String maintenanceNote,
        @Nullable Boolean paused,
        @Nullable Boolean locked,
        @Nullable GitLabUsersCreateRunnerAccessLevel accessLevel,
        @Nullable Boolean runUntagged,
        @Nullable List<String> tagList,
        @Nullable Integer maximumTimeout,
        @Nullable Instant tokenExpiresAt,
        @Nullable Instant tokenRotationDeadline) {
    public GitLabUsersCreateRunnerPayload {
        requireNonNull(runnerType, "runnerType");
        tagList = ListUtils.copy(tagList);
        if (runnerType == GitLabRunnerType.GROUP_TYPE && groupId == null) {
            throw new IllegalArgumentException("groupId is required when runnerType is group_type");
        }
        if (runnerType == GitLabRunnerType.PROJECT_TYPE && projectId == null) {
            throw new IllegalArgumentException("projectId is required when runnerType is project_type");
        }
    }
}
