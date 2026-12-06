package io.github.piotr_janczukowicz.gitlab.api.projects;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.json.EpochInstant;
import io.github.piotr_janczukowicz.json.EpochUnit;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabMlMlflowMetric(
        @Nullable String key,
        @Nullable Double value,

        @EpochInstant(EpochUnit.MILLIS) @Nullable Instant timestamp,
        @Nullable Integer step) {}
