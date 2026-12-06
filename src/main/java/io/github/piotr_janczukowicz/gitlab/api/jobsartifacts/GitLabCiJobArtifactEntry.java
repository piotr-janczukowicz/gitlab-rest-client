package io.github.piotr_janczukowicz.gitlab.api.jobsartifacts;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabCiJobArtifactEntry(
        @Nullable String name,
        @Nullable String path,
        @Nullable GitLabCiJobArtifactEntryType type,
        @Nullable Long size,
        @Nullable String mode) {}
