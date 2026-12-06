package io.github.piotr_janczukowicz.gitlab.api.terraformmodules;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabTerraformModuleVersion(
        @Nullable String name,
        @Nullable String provider,
        @Nullable List<String> providers,

        @Nullable Map<String, Object> root,
        @Nullable String source,
        @Nullable List<String> submodules,
        @Nullable String version,
        @Nullable List<String> versions) {}
