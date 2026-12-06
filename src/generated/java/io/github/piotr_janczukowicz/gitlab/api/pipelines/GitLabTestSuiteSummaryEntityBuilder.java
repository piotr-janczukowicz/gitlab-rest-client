package io.github.piotr_janczukowicz.gitlab.api.pipelines;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabTestSuiteSummaryEntityBuilder {

    private String name;
    private Double totalTime;
    private Integer totalCount;
    private Integer successCount;
    private Integer failedCount;
    private Integer skippedCount;
    private Integer errorCount;
    private String suiteError;
    private List<GitLabTestCaseEntity> testCases;
    private List<Long> buildIds;

    private GitLabTestSuiteSummaryEntityBuilder() {}

    public static GitLabTestSuiteSummaryEntityBuilder builder() {
        return new GitLabTestSuiteSummaryEntityBuilder();
    }

    public static GitLabTestSuiteSummaryEntityBuilder builder(final GitLabTestSuiteSummaryEntity from) {
        return new GitLabTestSuiteSummaryEntityBuilder()
                .name(from.name())
                .totalTime(from.totalTime())
                .totalCount(from.totalCount())
                .successCount(from.successCount())
                .failedCount(from.failedCount())
                .skippedCount(from.skippedCount())
                .errorCount(from.errorCount())
                .suiteError(from.suiteError())
                .testCases(from.testCases())
                .buildIds(from.buildIds());
    }

    public GitLabTestSuiteSummaryEntityBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabTestSuiteSummaryEntityBuilder totalTime(final Double totalTime) {
        this.totalTime = totalTime;
        return this;
    }

    public GitLabTestSuiteSummaryEntityBuilder totalCount(final Integer totalCount) {
        this.totalCount = totalCount;
        return this;
    }

    public GitLabTestSuiteSummaryEntityBuilder successCount(final Integer successCount) {
        this.successCount = successCount;
        return this;
    }

    public GitLabTestSuiteSummaryEntityBuilder failedCount(final Integer failedCount) {
        this.failedCount = failedCount;
        return this;
    }

    public GitLabTestSuiteSummaryEntityBuilder skippedCount(final Integer skippedCount) {
        this.skippedCount = skippedCount;
        return this;
    }

    public GitLabTestSuiteSummaryEntityBuilder errorCount(final Integer errorCount) {
        this.errorCount = errorCount;
        return this;
    }

    public GitLabTestSuiteSummaryEntityBuilder suiteError(final String suiteError) {
        this.suiteError = suiteError;
        return this;
    }

    public GitLabTestSuiteSummaryEntityBuilder testCases(final List<GitLabTestCaseEntity> testCases) {
        this.testCases = testCases;
        return this;
    }

    public GitLabTestSuiteSummaryEntityBuilder buildIds(final List<Long> buildIds) {
        this.buildIds = buildIds;
        return this;
    }

    public GitLabTestSuiteSummaryEntity build() {
        return new GitLabTestSuiteSummaryEntity(name, totalTime, totalCount, successCount, failedCount, skippedCount, errorCount, suiteError, testCases, buildIds);
    }
}
