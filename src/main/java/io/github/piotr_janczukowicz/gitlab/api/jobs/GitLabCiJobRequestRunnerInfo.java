package io.github.piotr_janczukowicz.gitlab.api.jobs;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabCiJobRequestRunnerInfo(
        @Nullable String uuid,
        @Nullable String timeout,
        @Nullable String runnerSessionUrl) {}
