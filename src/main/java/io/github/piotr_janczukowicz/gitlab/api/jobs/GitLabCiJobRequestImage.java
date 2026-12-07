package io.github.piotr_janczukowicz.gitlab.api.jobs;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabCiJobRequestImage(
        @Nullable String name,
        @Nullable List<String> entrypoint,
        @Nullable List<GitLabCiJobRequestPort> ports,
        @Nullable String executorOpts,
        @Nullable List<String> pullPolicy) {}
