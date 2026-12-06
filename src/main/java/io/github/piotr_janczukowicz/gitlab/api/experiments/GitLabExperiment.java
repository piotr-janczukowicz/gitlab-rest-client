package io.github.piotr_janczukowicz.gitlab.api.experiments;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabFeatureDefinition;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabExperiment(
        @Nullable String key,
        @Nullable List<String> context,
        @Nullable GitLabFeatureDefinition definition,
        @Nullable GitLabExperimentCurrentStatus currentStatus) {}
