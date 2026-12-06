package io.github.piotr_janczukowicz.gitlab.api.pipelines;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabTestSuiteEntityBuilder {

    private String name;
    private Double totalTime;
    private Integer totalCount;
    private Integer successCount;
    private Integer failedCount;
    private Integer skippedCount;
    private Integer errorCount;
    private String suiteError;
    private List<GitLabTestCaseEntity> testCases;

    private GitLabTestSuiteEntityBuilder() {}

    public static GitLabTestSuiteEntityBuilder builder() {
        return new GitLabTestSuiteEntityBuilder();
    }

    public static GitLabTestSuiteEntityBuilder builder(final GitLabTestSuiteEntity from) {
        return new GitLabTestSuiteEntityBuilder()
                .name(from.name())
                .totalTime(from.totalTime())
                .totalCount(from.totalCount())
                .successCount(from.successCount())
                .failedCount(from.failedCount())
                .skippedCount(from.skippedCount())
                .errorCount(from.errorCount())
                .suiteError(from.suiteError())
                .testCases(from.testCases());
    }

    public GitLabTestSuiteEntityBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabTestSuiteEntityBuilder totalTime(final Double totalTime) {
        this.totalTime = totalTime;
        return this;
    }

    public GitLabTestSuiteEntityBuilder totalCount(final Integer totalCount) {
        this.totalCount = totalCount;
        return this;
    }

    public GitLabTestSuiteEntityBuilder successCount(final Integer successCount) {
        this.successCount = successCount;
        return this;
    }

    public GitLabTestSuiteEntityBuilder failedCount(final Integer failedCount) {
        this.failedCount = failedCount;
        return this;
    }

    public GitLabTestSuiteEntityBuilder skippedCount(final Integer skippedCount) {
        this.skippedCount = skippedCount;
        return this;
    }

    public GitLabTestSuiteEntityBuilder errorCount(final Integer errorCount) {
        this.errorCount = errorCount;
        return this;
    }

    public GitLabTestSuiteEntityBuilder suiteError(final String suiteError) {
        this.suiteError = suiteError;
        return this;
    }

    public GitLabTestSuiteEntityBuilder testCases(final List<GitLabTestCaseEntity> testCases) {
        this.testCases = testCases;
        return this;
    }

    public GitLabTestSuiteEntity build() {
        return new GitLabTestSuiteEntity(name, totalTime, totalCount, successCount, failedCount, skippedCount, errorCount, suiteError, testCases);
    }
}
