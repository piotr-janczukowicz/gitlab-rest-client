package io.github.piotr_janczukowicz.gitlab.api.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabCiJobArtifact(
        @Nullable GitLabCiJobArtifactFileType fileType,
        @Nullable Long size,
        @Nullable String filename,
        @Nullable GitLabCiJobArtifactFileFormat fileFormat) {}
