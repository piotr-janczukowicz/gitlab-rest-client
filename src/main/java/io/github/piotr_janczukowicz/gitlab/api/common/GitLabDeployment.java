package io.github.piotr_janczukowicz.gitlab.api.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabDeployment(
        @Nullable Long id,
        @Nullable Long iid,
        @Nullable String ref,
        @Nullable String sha,
        @Nullable Instant createdAt,
        @Nullable Instant updatedAt,
        @Nullable GitLabUserBasic user,
        @Nullable GitLabEnvironmentBasic environment,
        @Nullable GitLabCiJob deployable,
        @Nullable GitLabDeploymentStatus status) {}
