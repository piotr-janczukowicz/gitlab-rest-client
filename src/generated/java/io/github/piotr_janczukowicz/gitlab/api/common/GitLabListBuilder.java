package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabListBuilder {

    private Long id;
    private GitLabLabelBasic label;
    private Integer position;
    private GitLabMilestone milestone;
    private GitLabIteration iteration;
    private GitLabUserSafe assignee;
    private GitLabWorkItemsStatus status;
    private Integer maxIssueCount;
    private Integer maxIssueWeight;
    private String limitMetric;

    private GitLabListBuilder() {}

    public static GitLabListBuilder builder() {
        return new GitLabListBuilder();
    }

    public static GitLabListBuilder builder(final GitLabList from) {
        return new GitLabListBuilder()
                .id(from.id())
                .label(from.label())
                .position(from.position())
                .milestone(from.milestone())
                .iteration(from.iteration())
                .assignee(from.assignee())
                .status(from.status())
                .maxIssueCount(from.maxIssueCount())
                .maxIssueWeight(from.maxIssueWeight())
                .limitMetric(from.limitMetric());
    }

    public GitLabListBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabListBuilder label(final GitLabLabelBasic label) {
        this.label = label;
        return this;
    }

    public GitLabListBuilder position(final Integer position) {
        this.position = position;
        return this;
    }

    public GitLabListBuilder milestone(final GitLabMilestone milestone) {
        this.milestone = milestone;
        return this;
    }

    public GitLabListBuilder iteration(final GitLabIteration iteration) {
        this.iteration = iteration;
        return this;
    }

    public GitLabListBuilder assignee(final GitLabUserSafe assignee) {
        this.assignee = assignee;
        return this;
    }

    public GitLabListBuilder status(final GitLabWorkItemsStatus status) {
        this.status = status;
        return this;
    }

    public GitLabListBuilder maxIssueCount(final Integer maxIssueCount) {
        this.maxIssueCount = maxIssueCount;
        return this;
    }

    public GitLabListBuilder maxIssueWeight(final Integer maxIssueWeight) {
        this.maxIssueWeight = maxIssueWeight;
        return this;
    }

    public GitLabListBuilder limitMetric(final String limitMetric) {
        this.limitMetric = limitMetric;
        return this;
    }

    public GitLabList build() {
        return new GitLabList(id, label, position, milestone, iteration, assignee, status, maxIssueCount, maxIssueWeight, limitMetric);
    }
}
