package io.github.piotr_janczukowicz.gitlab.api.featureflags;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabFeatureDefinition;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabFeatureGate;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabFeature(
        @Nullable String name,
        @Nullable String state,
        @Nullable List<GitLabFeatureGate> gates,
        @Nullable GitLabFeatureDefinition definition) {}
