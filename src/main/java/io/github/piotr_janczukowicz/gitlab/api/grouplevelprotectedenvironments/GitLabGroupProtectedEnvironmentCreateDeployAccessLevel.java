package io.github.piotr_janczukowicz.gitlab.api.grouplevelprotectedenvironments;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGroupProtectedEnvironmentCreateDeployAccessLevel(
        @Nullable Long userId,
        @Nullable Long groupId,
        @Nullable GitLabGroupProtectedEnvironmentCreateDeployAccessLevelGroupInheritanceType groupInheritanceType,
        @Nullable GitLabGroupProtectedEnvironmentCreateDeployAccessLevelAccessLevel accessLevel) {}
