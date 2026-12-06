package io.github.piotr_janczukowicz.gitlab.api.pipelines;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabTestSuiteSummaryEntity(
        @Nullable String name,
        @Nullable Double totalTime,
        @Nullable Integer totalCount,
        @Nullable Integer successCount,
        @Nullable Integer failedCount,
        @Nullable Integer skippedCount,
        @Nullable Integer errorCount,
        @Nullable String suiteError,
        @Nullable List<GitLabTestCaseEntity> testCases,
        @Nullable List<Long> buildIds) {}
