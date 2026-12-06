package io.github.piotr_janczukowicz.gitlab.api.projectstatistics;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.time.LocalDate;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectDailyFetches(
        @Nullable Integer count, @Nullable LocalDate date) {}
