package io.github.piotr_janczukowicz.gitlab.api.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabApplication(
        @Nullable Long id,
        @Nullable String applicationId,
        @Nullable String applicationName,
        @Nullable String callbackUrl,
        @Nullable Boolean confidential,
        @Nullable List<String> scopes,
        @Nullable List<GitLabGranularScope> granularScopes,
        @Nullable List<String> warnings) {}
