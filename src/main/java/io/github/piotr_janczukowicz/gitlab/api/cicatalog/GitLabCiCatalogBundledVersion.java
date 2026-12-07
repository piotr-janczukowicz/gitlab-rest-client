package io.github.piotr_janczukowicz.gitlab.api.cicatalog;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabCiCatalogBundledVersion(
        @Nullable String serverFqdn,
        @Nullable String fullPath,
        @Nullable String name,
        @Nullable String description,
        @Nullable String semver,
        @Nullable Instant releasedAt,
        @Nullable String readme) {}
