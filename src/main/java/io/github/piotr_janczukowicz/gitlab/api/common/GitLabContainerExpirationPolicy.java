package io.github.piotr_janczukowicz.gitlab.api.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabContainerExpirationPolicy(
        @Nullable String cadence,
        @Nullable Boolean enabled,
        @Nullable Integer keepN,
        @Nullable String olderThan,
        @Nullable String nameRegex,
        @Nullable String nameRegexKeep,
        @Nullable Instant nextRunAt) {}
