package io.github.piotr_janczukowicz.gitlab.api.namespaces;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabSubscriptionUsageBuilder {

    private Integer seatsInSubscription;
    private Integer seatsInUse;
    private Integer maxSeatsUsed;
    private Integer seatsOwed;

    private GitLabSubscriptionUsageBuilder() {}

    public static GitLabSubscriptionUsageBuilder builder() {
        return new GitLabSubscriptionUsageBuilder();
    }

    public static GitLabSubscriptionUsageBuilder builder(final GitLabSubscriptionUsage from) {
        return new GitLabSubscriptionUsageBuilder()
                .seatsInSubscription(from.seatsInSubscription())
                .seatsInUse(from.seatsInUse())
                .maxSeatsUsed(from.maxSeatsUsed())
                .seatsOwed(from.seatsOwed());
    }

    public GitLabSubscriptionUsageBuilder seatsInSubscription(final Integer seatsInSubscription) {
        this.seatsInSubscription = seatsInSubscription;
        return this;
    }

    public GitLabSubscriptionUsageBuilder seatsInUse(final Integer seatsInUse) {
        this.seatsInUse = seatsInUse;
        return this;
    }

    public GitLabSubscriptionUsageBuilder maxSeatsUsed(final Integer maxSeatsUsed) {
        this.maxSeatsUsed = maxSeatsUsed;
        return this;
    }

    public GitLabSubscriptionUsageBuilder seatsOwed(final Integer seatsOwed) {
        this.seatsOwed = seatsOwed;
        return this;
    }

    public GitLabSubscriptionUsage build() {
        return new GitLabSubscriptionUsage(seatsInSubscription, seatsInUse, maxSeatsUsed, seatsOwed);
    }
}
