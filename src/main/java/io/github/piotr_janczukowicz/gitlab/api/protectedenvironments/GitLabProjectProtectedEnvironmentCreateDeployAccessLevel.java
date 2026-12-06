package io.github.piotr_janczukowicz.gitlab.api.protectedenvironments;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectProtectedEnvironmentCreateDeployAccessLevel(
        @Nullable Long userId,
        @Nullable Long groupId,
        @Nullable GitLabProjectProtectedEnvironmentCreateDeployAccessLevelGroupInheritanceType groupInheritanceType,
        @Nullable GitLabProjectProtectedEnvironmentCreateDeployAccessLevelAccessLevel accessLevel) {}
