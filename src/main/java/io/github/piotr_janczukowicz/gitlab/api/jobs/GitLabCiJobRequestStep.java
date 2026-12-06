package io.github.piotr_janczukowicz.gitlab.api.jobs;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabCiJobRequestStep(
        @Nullable String name,
        @Nullable List<String> script,
        @Nullable Integer timeout,
        @Nullable String when,
        @Nullable Boolean allowFailure) {}
