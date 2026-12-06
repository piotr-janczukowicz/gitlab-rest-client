package io.github.piotr_janczukowicz.gitlab.api.pipelines;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;
import java.util.Map;

@Generated
public final class GitLabTestReportSummaryEntityBuilder {

    private Map<String, Object> total;
    private List<GitLabTestSuiteSummaryEntity> testSuites;

    private GitLabTestReportSummaryEntityBuilder() {}

    public static GitLabTestReportSummaryEntityBuilder builder() {
        return new GitLabTestReportSummaryEntityBuilder();
    }

    public static GitLabTestReportSummaryEntityBuilder builder(final GitLabTestReportSummaryEntity from) {
        return new GitLabTestReportSummaryEntityBuilder()
                .total(from.total())
                .testSuites(from.testSuites());
    }

    public GitLabTestReportSummaryEntityBuilder total(final Map<String, Object> total) {
        this.total = total;
        return this;
    }

    public GitLabTestReportSummaryEntityBuilder testSuites(final List<GitLabTestSuiteSummaryEntity> testSuites) {
        this.testSuites = testSuites;
        return this;
    }

    public GitLabTestReportSummaryEntity build() {
        return new GitLabTestReportSummaryEntity(total, testSuites);
    }
}
