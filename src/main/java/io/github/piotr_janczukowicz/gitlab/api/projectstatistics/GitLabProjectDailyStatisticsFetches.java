package io.github.piotr_janczukowicz.gitlab.api.projectstatistics;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectDailyStatisticsFetches(
        @Nullable Integer total, @Nullable List<GitLabProjectDailyFetches> days) {}
