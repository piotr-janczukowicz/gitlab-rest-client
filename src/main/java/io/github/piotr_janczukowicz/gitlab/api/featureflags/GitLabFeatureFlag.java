package io.github.piotr_janczukowicz.gitlab.api.featureflags;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabFeatureFlag(
        @Nullable String name,
        @Nullable String description,
        @Nullable Boolean active,
        @Nullable String version,
        @Nullable Instant createdAt,
        @Nullable Instant updatedAt,
        @Nullable List<GitLabFeatureFlagStrategy> strategies) {}
