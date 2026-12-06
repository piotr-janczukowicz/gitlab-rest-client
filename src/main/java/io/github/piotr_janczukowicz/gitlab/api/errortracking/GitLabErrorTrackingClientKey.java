package io.github.piotr_janczukowicz.gitlab.api.errortracking;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabErrorTrackingClientKey(
        @Nullable Long id,
        @Nullable Boolean active,
        @Nullable String publicKey,
        @Nullable String sentryDsn) {}
