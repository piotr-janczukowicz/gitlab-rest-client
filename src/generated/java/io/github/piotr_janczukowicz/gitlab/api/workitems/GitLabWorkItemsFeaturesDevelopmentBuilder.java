package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabWorkItemsFeaturesDevelopmentBuilder {

    private Integer closingMergeRequestsCount;
    private Boolean willAutoCloseByMergeRequest;

    private GitLabWorkItemsFeaturesDevelopmentBuilder() {}

    public static GitLabWorkItemsFeaturesDevelopmentBuilder builder() {
        return new GitLabWorkItemsFeaturesDevelopmentBuilder();
    }

    public static GitLabWorkItemsFeaturesDevelopmentBuilder builder(final GitLabWorkItemsFeaturesDevelopment from) {
        return new GitLabWorkItemsFeaturesDevelopmentBuilder()
                .closingMergeRequestsCount(from.closingMergeRequestsCount())
                .willAutoCloseByMergeRequest(from.willAutoCloseByMergeRequest());
    }

    public GitLabWorkItemsFeaturesDevelopmentBuilder closingMergeRequestsCount(final Integer closingMergeRequestsCount) {
        this.closingMergeRequestsCount = closingMergeRequestsCount;
        return this;
    }

    public GitLabWorkItemsFeaturesDevelopmentBuilder willAutoCloseByMergeRequest(final Boolean willAutoCloseByMergeRequest) {
        this.willAutoCloseByMergeRequest = willAutoCloseByMergeRequest;
        return this;
    }

    public GitLabWorkItemsFeaturesDevelopment build() {
        return new GitLabWorkItemsFeaturesDevelopment(closingMergeRequestsCount, willAutoCloseByMergeRequest);
    }
}
