package io.github.piotr_janczukowicz.gitlab.api.projectlevelsecurefiles;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.time.Instant;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabCiSecureFile(
        @Nullable Long id,
        @Nullable String name,
        @Nullable String checksum,
        @Nullable String checksumAlgorithm,
        @Nullable Instant createdAt,
        @Nullable Instant expiresAt,

        @Nullable Map<String, Object> metadata,
        @Nullable String fileExtension) {}
