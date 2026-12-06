package io.github.piotr_janczukowicz.gitlab.api.jobs;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabCiJobRequestService(
        @Nullable String name,
        @Nullable String entrypoint,
        @Nullable List<GitLabCiJobRequestPort> ports,
        @Nullable String executorOpts,
        @Nullable String pullPolicy,
        @Nullable String alias,
        @Nullable String command,

        @Nullable List<Map<String, Object>> variables) {}
