package io.github.piotr_janczukowicz.gitlab.api.namespaces;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.LocalDate;

@Generated
public final class GitLabSubscriptionBillingBuilder {

    private LocalDate subscriptionStartDate;
    private LocalDate subscriptionEndDate;
    private LocalDate trialEndsOn;

    private GitLabSubscriptionBillingBuilder() {}

    public static GitLabSubscriptionBillingBuilder builder() {
        return new GitLabSubscriptionBillingBuilder();
    }

    public static GitLabSubscriptionBillingBuilder builder(final GitLabSubscriptionBilling from) {
        return new GitLabSubscriptionBillingBuilder()
                .subscriptionStartDate(from.subscriptionStartDate())
                .subscriptionEndDate(from.subscriptionEndDate())
                .trialEndsOn(from.trialEndsOn());
    }

    public GitLabSubscriptionBillingBuilder subscriptionStartDate(final LocalDate subscriptionStartDate) {
        this.subscriptionStartDate = subscriptionStartDate;
        return this;
    }

    public GitLabSubscriptionBillingBuilder subscriptionEndDate(final LocalDate subscriptionEndDate) {
        this.subscriptionEndDate = subscriptionEndDate;
        return this;
    }

    public GitLabSubscriptionBillingBuilder trialEndsOn(final LocalDate trialEndsOn) {
        this.trialEndsOn = trialEndsOn;
        return this;
    }

    public GitLabSubscriptionBilling build() {
        return new GitLabSubscriptionBilling(subscriptionStartDate, subscriptionEndDate, trialEndsOn);
    }
}
