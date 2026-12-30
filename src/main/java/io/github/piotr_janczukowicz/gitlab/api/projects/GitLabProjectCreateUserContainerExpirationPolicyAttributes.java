package io.github.piotr_janczukowicz.gitlab.api.projects;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectCreateUserContainerExpirationPolicyAttributes(
        @Nullable String cadence,
        @Nullable Integer keepN,
        @Nullable String olderThan,
        @Nullable String nameRegex,
        @Nullable String nameRegexKeep,
        @Nullable Boolean enabled) {}
