package io.github.piotr_janczukowicz.gitlab.api.dependencies;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabDependencyEntityLicenseEntity(
        @Nullable String spdxIdentifier,
        @Nullable String name,
        @Nullable String url) {}
