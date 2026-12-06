package io.github.piotr_janczukowicz.gitlab.api.analytics;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabAnalyticsGroupActivityMergeRequestsCountBuilder {

    private Integer mergeRequestsCount;
    private Boolean tooLarge;

    private GitLabAnalyticsGroupActivityMergeRequestsCountBuilder() {}

    public static GitLabAnalyticsGroupActivityMergeRequestsCountBuilder builder() {
        return new GitLabAnalyticsGroupActivityMergeRequestsCountBuilder();
    }

    public static GitLabAnalyticsGroupActivityMergeRequestsCountBuilder builder(final GitLabAnalyticsGroupActivityMergeRequestsCount from) {
        return new GitLabAnalyticsGroupActivityMergeRequestsCountBuilder()
                .mergeRequestsCount(from.mergeRequestsCount())
                .tooLarge(from.tooLarge());
    }

    public GitLabAnalyticsGroupActivityMergeRequestsCountBuilder mergeRequestsCount(final Integer mergeRequestsCount) {
        this.mergeRequestsCount = mergeRequestsCount;
        return this;
    }

    public GitLabAnalyticsGroupActivityMergeRequestsCountBuilder tooLarge(final Boolean tooLarge) {
        this.tooLarge = tooLarge;
        return this;
    }

    public GitLabAnalyticsGroupActivityMergeRequestsCount build() {
        return new GitLabAnalyticsGroupActivityMergeRequestsCount(mergeRequestsCount, tooLarge);
    }
}
