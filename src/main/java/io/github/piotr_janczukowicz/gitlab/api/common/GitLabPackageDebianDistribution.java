package io.github.piotr_janczukowicz.gitlab.api.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabPackageDebianDistribution(
        @Nullable Long id,
        @Nullable String codename,
        @Nullable String suite,
        @Nullable String origin,
        @Nullable String label,
        @Nullable String version,
        @Nullable String description,
        @Nullable Integer validTimeDurationSeconds,
        @Nullable List<String> components,
        @Nullable List<String> architectures) {}
