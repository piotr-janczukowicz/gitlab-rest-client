package io.github.piotr_janczukowicz.gitlab.api.namespaces;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabSubscriptionPlanBuilder {

    private String code;
    private String name;
    private Boolean trial;
    private Boolean autoRenew;
    private Boolean upgradable;
    private Boolean excludeGuests;

    private GitLabSubscriptionPlanBuilder() {}

    public static GitLabSubscriptionPlanBuilder builder() {
        return new GitLabSubscriptionPlanBuilder();
    }

    public static GitLabSubscriptionPlanBuilder builder(final GitLabSubscriptionPlan from) {
        return new GitLabSubscriptionPlanBuilder()
                .code(from.code())
                .name(from.name())
                .trial(from.trial())
                .autoRenew(from.autoRenew())
                .upgradable(from.upgradable())
                .excludeGuests(from.excludeGuests());
    }

    public GitLabSubscriptionPlanBuilder code(final String code) {
        this.code = code;
        return this;
    }

    public GitLabSubscriptionPlanBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabSubscriptionPlanBuilder trial(final Boolean trial) {
        this.trial = trial;
        return this;
    }

    public GitLabSubscriptionPlanBuilder autoRenew(final Boolean autoRenew) {
        this.autoRenew = autoRenew;
        return this;
    }

    public GitLabSubscriptionPlanBuilder upgradable(final Boolean upgradable) {
        this.upgradable = upgradable;
        return this;
    }

    public GitLabSubscriptionPlanBuilder excludeGuests(final Boolean excludeGuests) {
        this.excludeGuests = excludeGuests;
        return this;
    }

    public GitLabSubscriptionPlan build() {
        return new GitLabSubscriptionPlan(code, name, trial, autoRenew, upgradable, excludeGuests);
    }
}
