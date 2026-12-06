package io.github.piotr_janczukowicz.gitlab.api.pipelines;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabTestReportSummaryEntity(
        @Nullable Map<String, Object> total, @Nullable List<GitLabTestSuiteSummaryEntity> testSuites) {}
