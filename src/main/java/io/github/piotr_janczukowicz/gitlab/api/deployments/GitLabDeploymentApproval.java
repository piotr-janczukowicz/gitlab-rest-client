package io.github.piotr_janczukowicz.gitlab.api.deployments;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabUserBasic;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabDeploymentApproval(
        @Nullable GitLabUserBasic user,
        @Nullable String status,
        @Nullable Instant createdAt,
        @Nullable String comment) {}
