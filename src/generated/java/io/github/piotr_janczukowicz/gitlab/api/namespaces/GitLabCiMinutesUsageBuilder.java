package io.github.piotr_janczukowicz.gitlab.api.namespaces;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabCiMinutesUsageBuilder {

    private Integer totalMinutesUsed;
    private Integer monthlyMinutesUsed;
    private Integer purchasedMinutesUsed;

    private GitLabCiMinutesUsageBuilder() {}

    public static GitLabCiMinutesUsageBuilder builder() {
        return new GitLabCiMinutesUsageBuilder();
    }

    public static GitLabCiMinutesUsageBuilder builder(final GitLabCiMinutesUsage from) {
        return new GitLabCiMinutesUsageBuilder()
                .totalMinutesUsed(from.totalMinutesUsed())
                .monthlyMinutesUsed(from.monthlyMinutesUsed())
                .purchasedMinutesUsed(from.purchasedMinutesUsed());
    }

    public GitLabCiMinutesUsageBuilder totalMinutesUsed(final Integer totalMinutesUsed) {
        this.totalMinutesUsed = totalMinutesUsed;
        return this;
    }

    public GitLabCiMinutesUsageBuilder monthlyMinutesUsed(final Integer monthlyMinutesUsed) {
        this.monthlyMinutesUsed = monthlyMinutesUsed;
        return this;
    }

    public GitLabCiMinutesUsageBuilder purchasedMinutesUsed(final Integer purchasedMinutesUsed) {
        this.purchasedMinutesUsed = purchasedMinutesUsed;
        return this;
    }

    public GitLabCiMinutesUsage build() {
        return new GitLabCiMinutesUsage(totalMinutesUsed, monthlyMinutesUsed, purchasedMinutesUsed);
    }
}
