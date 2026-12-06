package io.github.piotr_janczukowicz.gitlab.api.errortracking;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabErrorTrackingProjectSetting(
        @Nullable Boolean active,
        @Nullable String projectName,
        @Nullable String sentryExternalUrl,
        @Nullable String apiUrl,
        @Nullable Boolean integrated) {}
