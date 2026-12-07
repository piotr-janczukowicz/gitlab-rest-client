package io.github.piotr_janczukowicz.gitlab.api.cicatalog;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabCiCatalogBundledComponentContent(
        @Nullable String serverFqdn,
        @Nullable String fullPath,
        @Nullable String semver,
        @Nullable String name,
        @Nullable String fileSha256,

        @Nullable Map<String, Object> spec,
        @Nullable String content) {}
