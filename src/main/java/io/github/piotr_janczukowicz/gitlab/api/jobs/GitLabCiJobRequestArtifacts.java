package io.github.piotr_janczukowicz.gitlab.api.jobs;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabCiJobRequestArtifacts(
        @Nullable String name,
        @Nullable Boolean untracked,
        @Nullable List<String> paths,
        @Nullable List<String> exclude,
        @Nullable String when,
        @Nullable String expireIn,
        @Nullable String artifactType,
        @Nullable String artifactFormat) {}
