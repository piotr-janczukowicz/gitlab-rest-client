package io.github.piotr_janczukowicz.gitlab.api.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProtectedEnvironmentsDeployAccessLevel(
        @Nullable Long id,
        @Nullable Integer accessLevel,
        @Nullable String accessLevelDescription,
        @Nullable Long deployKeyId,
        @Nullable Long userId,
        @Nullable Long groupId,
        @Nullable Long memberRoleId,
        @Nullable String memberRoleName,
        @Nullable Integer groupInheritanceType) {}
