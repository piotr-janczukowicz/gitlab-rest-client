package io.github.piotr_janczukowicz.gitlab.api.workitems;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabWorkItemsFeaturesFeatureFlag(
        @Nullable Long id,
        @Nullable String name,
        @Nullable Boolean active,
        @Nullable String path,
        @Nullable String reference) {}
