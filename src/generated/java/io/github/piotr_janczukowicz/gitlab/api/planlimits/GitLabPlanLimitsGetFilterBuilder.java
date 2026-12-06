package io.github.piotr_janczukowicz.gitlab.api.planlimits;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabPlanLimitsGetFilterBuilder {

    private GitLabPlanLimitsGetPlanName planName;

    private GitLabPlanLimitsGetFilterBuilder() {}

    public static GitLabPlanLimitsGetFilterBuilder builder() {
        return new GitLabPlanLimitsGetFilterBuilder();
    }

    public static GitLabPlanLimitsGetFilterBuilder builder(final GitLabPlanLimitsGetFilter from) {
        return new GitLabPlanLimitsGetFilterBuilder()
                .planName(from.planName());
    }

    public GitLabPlanLimitsGetFilterBuilder planName(final GitLabPlanLimitsGetPlanName planName) {
        this.planName = planName;
        return this;
    }

    public GitLabPlanLimitsGetFilter build() {
        return new GitLabPlanLimitsGetFilter(planName);
    }
}
