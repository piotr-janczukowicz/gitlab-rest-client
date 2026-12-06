package io.github.piotr_janczukowicz.gitlab.api.runnercontrollers;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabCiRunnerControllerRunnerLevelScoping(
        @Nullable Long runnerId,
        @Nullable Instant createdAt,
        @Nullable Instant updatedAt) {}
