package io.github.piotr_janczukowicz.gitlab.api.dependencymanagement;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabDependencyVulnerabilities(
        @Nullable Long occurrenceId,
        @Nullable Long id,
        @Nullable String name,
        @Nullable String url,
        @Nullable String severity) {}
