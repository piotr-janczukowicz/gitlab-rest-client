package io.github.piotr_janczukowicz.gitlab.api.jobs;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabCiJobRequestCache(
        @Nullable String key,
        @Nullable Boolean untracked,
        @Nullable List<String> paths,
        @Nullable String policy,
        @Nullable String when,
        @Nullable List<String> fallbackKeys) {}
