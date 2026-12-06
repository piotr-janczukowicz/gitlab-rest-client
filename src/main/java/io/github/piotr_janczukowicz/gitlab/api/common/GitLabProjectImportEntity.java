package io.github.piotr_janczukowicz.gitlab.api.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectImportEntity(
        @Nullable Long id,
        @Nullable String name,
        @Nullable String fullPath,
        @Nullable String fullName,
        @Nullable String refsUrl,
        @Nullable Boolean forked,
        @Nullable String importSource,
        @Nullable GitLabProjectImportEntityImportStatus importStatus,
        @Nullable String humanImportStatusName,
        @Nullable String providerLink,
        @Nullable String importError,
        @Nullable String importWarning,
        @Nullable String relationType) {}
