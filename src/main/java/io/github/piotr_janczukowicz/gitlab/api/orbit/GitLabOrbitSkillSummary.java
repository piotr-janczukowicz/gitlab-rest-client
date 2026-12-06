package io.github.piotr_janczukowicz.gitlab.api.orbit;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabOrbitSkillSummary(
        @Nullable String name,
        @Nullable String version,
        @Nullable String compatibility,
        @Nullable String description) {}
