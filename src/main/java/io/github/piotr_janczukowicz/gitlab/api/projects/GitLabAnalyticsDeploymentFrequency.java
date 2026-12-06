package io.github.piotr_janczukowicz.gitlab.api.projects;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.time.LocalDate;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabAnalyticsDeploymentFrequency(
        @Nullable Integer value,
        @Nullable LocalDate from,
        @Nullable LocalDate to) {}
