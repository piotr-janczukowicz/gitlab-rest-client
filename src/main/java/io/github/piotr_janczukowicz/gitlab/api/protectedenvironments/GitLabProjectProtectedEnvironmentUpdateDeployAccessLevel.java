package io.github.piotr_janczukowicz.gitlab.api.protectedenvironments;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectProtectedEnvironmentUpdateDeployAccessLevel(
        @Nullable Long userId,
        @Nullable Long groupId,
        @Nullable GitLabProjectProtectedEnvironmentUpdateDeployAccessLevelGroupInheritanceType groupInheritanceType,
        @Nullable Long id,
        @JsonProperty("_destroy") @Nullable Boolean destroy,
        @Nullable GitLabProjectProtectedEnvironmentUpdateDeployAccessLevelAccessLevel accessLevel) {}
