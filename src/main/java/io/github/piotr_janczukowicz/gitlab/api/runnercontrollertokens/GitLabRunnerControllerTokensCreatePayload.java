package io.github.piotr_janczukowicz.gitlab.api.runnercontrollertokens;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabRunnerControllerTokensCreatePayload(
        @Nullable String description) {}
