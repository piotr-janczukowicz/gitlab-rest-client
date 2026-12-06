package io.github.piotr_janczukowicz.gitlab.api.analytics;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabAnalyticsGroupActivityIssuesCountBuilder {

    private Integer issuesCount;
    private Boolean tooLarge;

    private GitLabAnalyticsGroupActivityIssuesCountBuilder() {}

    public static GitLabAnalyticsGroupActivityIssuesCountBuilder builder() {
        return new GitLabAnalyticsGroupActivityIssuesCountBuilder();
    }

    public static GitLabAnalyticsGroupActivityIssuesCountBuilder builder(final GitLabAnalyticsGroupActivityIssuesCount from) {
        return new GitLabAnalyticsGroupActivityIssuesCountBuilder()
                .issuesCount(from.issuesCount())
                .tooLarge(from.tooLarge());
    }

    public GitLabAnalyticsGroupActivityIssuesCountBuilder issuesCount(final Integer issuesCount) {
        this.issuesCount = issuesCount;
        return this;
    }

    public GitLabAnalyticsGroupActivityIssuesCountBuilder tooLarge(final Boolean tooLarge) {
        this.tooLarge = tooLarge;
        return this;
    }

    public GitLabAnalyticsGroupActivityIssuesCount build() {
        return new GitLabAnalyticsGroupActivityIssuesCount(issuesCount, tooLarge);
    }
}
