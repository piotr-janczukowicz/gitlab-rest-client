package io.github.piotr_janczukowicz.gitlab.api.analytics;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabAnalyticsGroupActivityNewMembersCountBuilder {

    private Integer newMembersCount;
    private Boolean tooLarge;

    private GitLabAnalyticsGroupActivityNewMembersCountBuilder() {}

    public static GitLabAnalyticsGroupActivityNewMembersCountBuilder builder() {
        return new GitLabAnalyticsGroupActivityNewMembersCountBuilder();
    }

    public static GitLabAnalyticsGroupActivityNewMembersCountBuilder builder(final GitLabAnalyticsGroupActivityNewMembersCount from) {
        return new GitLabAnalyticsGroupActivityNewMembersCountBuilder()
                .newMembersCount(from.newMembersCount())
                .tooLarge(from.tooLarge());
    }

    public GitLabAnalyticsGroupActivityNewMembersCountBuilder newMembersCount(final Integer newMembersCount) {
        this.newMembersCount = newMembersCount;
        return this;
    }

    public GitLabAnalyticsGroupActivityNewMembersCountBuilder tooLarge(final Boolean tooLarge) {
        this.tooLarge = tooLarge;
        return this;
    }

    public GitLabAnalyticsGroupActivityNewMembersCount build() {
        return new GitLabAnalyticsGroupActivityNewMembersCount(newMembersCount, tooLarge);
    }
}
