package io.github.piotr_janczukowicz.gitlab.api.codereviewanalytics;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabCodeReviewAnalyticsListFilterBuilder {

    private long projectId;
    private List<String> labelName;
    private String milestoneTitle;
    private List<String> notLabelName;
    private String notMilestoneTitle;

    private GitLabCodeReviewAnalyticsListFilterBuilder() {}

    public static GitLabCodeReviewAnalyticsListFilterBuilder builder() {
        return new GitLabCodeReviewAnalyticsListFilterBuilder();
    }

    public static GitLabCodeReviewAnalyticsListFilterBuilder builder(final GitLabCodeReviewAnalyticsListFilter from) {
        return new GitLabCodeReviewAnalyticsListFilterBuilder()
                .projectId(from.projectId())
                .labelName(from.labelName())
                .milestoneTitle(from.milestoneTitle())
                .notLabelName(from.notLabelName())
                .notMilestoneTitle(from.notMilestoneTitle());
    }

    public GitLabCodeReviewAnalyticsListFilterBuilder projectId(final long projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitLabCodeReviewAnalyticsListFilterBuilder labelName(final List<String> labelName) {
        this.labelName = labelName;
        return this;
    }

    public GitLabCodeReviewAnalyticsListFilterBuilder milestoneTitle(final String milestoneTitle) {
        this.milestoneTitle = milestoneTitle;
        return this;
    }

    public GitLabCodeReviewAnalyticsListFilterBuilder notLabelName(final List<String> notLabelName) {
        this.notLabelName = notLabelName;
        return this;
    }

    public GitLabCodeReviewAnalyticsListFilterBuilder notMilestoneTitle(final String notMilestoneTitle) {
        this.notMilestoneTitle = notMilestoneTitle;
        return this;
    }

    public GitLabCodeReviewAnalyticsListFilter build() {
        return new GitLabCodeReviewAnalyticsListFilter(projectId, labelName, milestoneTitle, notLabelName, notMilestoneTitle);
    }
}
