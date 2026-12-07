package io.github.piotr_janczukowicz.gitlab.api.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabDependencyListExport(
        @Nullable Long id,
        @Nullable String status,
        @Nullable Boolean hasFinished,
        @Nullable String exportType,
        @Nullable Boolean sendEmail,
        @Nullable Instant expiresAt,
        @Nullable String self,
        @Nullable String download) {}
