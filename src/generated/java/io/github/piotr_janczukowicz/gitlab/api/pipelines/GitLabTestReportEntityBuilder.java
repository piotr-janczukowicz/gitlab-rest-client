package io.github.piotr_janczukowicz.gitlab.api.pipelines;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabTestReportEntityBuilder {

    private Double totalTime;
    private Integer totalCount;
    private Integer successCount;
    private Integer failedCount;
    private Integer skippedCount;
    private Integer errorCount;
    private List<GitLabTestSuiteEntity> testSuites;

    private GitLabTestReportEntityBuilder() {}

    public static GitLabTestReportEntityBuilder builder() {
        return new GitLabTestReportEntityBuilder();
    }

    public static GitLabTestReportEntityBuilder builder(final GitLabTestReportEntity from) {
        return new GitLabTestReportEntityBuilder()
                .totalTime(from.totalTime())
                .totalCount(from.totalCount())
                .successCount(from.successCount())
                .failedCount(from.failedCount())
                .skippedCount(from.skippedCount())
                .errorCount(from.errorCount())
                .testSuites(from.testSuites());
    }

    public GitLabTestReportEntityBuilder totalTime(final Double totalTime) {
        this.totalTime = totalTime;
        return this;
    }

    public GitLabTestReportEntityBuilder totalCount(final Integer totalCount) {
        this.totalCount = totalCount;
        return this;
    }

    public GitLabTestReportEntityBuilder successCount(final Integer successCount) {
        this.successCount = successCount;
        return this;
    }

    public GitLabTestReportEntityBuilder failedCount(final Integer failedCount) {
        this.failedCount = failedCount;
        return this;
    }

    public GitLabTestReportEntityBuilder skippedCount(final Integer skippedCount) {
        this.skippedCount = skippedCount;
        return this;
    }

    public GitLabTestReportEntityBuilder errorCount(final Integer errorCount) {
        this.errorCount = errorCount;
        return this;
    }

    public GitLabTestReportEntityBuilder testSuites(final List<GitLabTestSuiteEntity> testSuites) {
        this.testSuites = testSuites;
        return this;
    }

    public GitLabTestReportEntity build() {
        return new GitLabTestReportEntity(totalTime, totalCount, successCount, failedCount, skippedCount, errorCount, testSuites);
    }
}
