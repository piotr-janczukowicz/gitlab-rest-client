package io.github.piotr_janczukowicz.gitlab.api.runnercontrollers;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabRunnerControllersUpdatePayload(
        @Nullable String description, @Nullable GitLabRunnerControllersUpdateState state) {}
