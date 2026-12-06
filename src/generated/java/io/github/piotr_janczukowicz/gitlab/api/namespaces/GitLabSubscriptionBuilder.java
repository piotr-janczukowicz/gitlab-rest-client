package io.github.piotr_janczukowicz.gitlab.api.namespaces;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabSubscriptionBuilder {

    private GitLabSubscriptionPlan plan;
    private GitLabSubscriptionUsage usage;
    private GitLabSubscriptionBilling billing;

    private GitLabSubscriptionBuilder() {}

    public static GitLabSubscriptionBuilder builder() {
        return new GitLabSubscriptionBuilder();
    }

    public static GitLabSubscriptionBuilder builder(final GitLabSubscription from) {
        return new GitLabSubscriptionBuilder()
                .plan(from.plan())
                .usage(from.usage())
                .billing(from.billing());
    }

    public GitLabSubscriptionBuilder plan(final GitLabSubscriptionPlan plan) {
        this.plan = plan;
        return this;
    }

    public GitLabSubscriptionBuilder usage(final GitLabSubscriptionUsage usage) {
        this.usage = usage;
        return this;
    }

    public GitLabSubscriptionBuilder billing(final GitLabSubscriptionBilling billing) {
        this.billing = billing;
        return this;
    }

    public GitLabSubscription build() {
        return new GitLabSubscription(plan, usage, billing);
    }
}
