package io.github.piotr_janczukowicz.gitlab.api.devopsresearchandassessmentdorametrics;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.time.LocalDate;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabDoraMetric(
        @Nullable LocalDate date, @Nullable Double value) {}
