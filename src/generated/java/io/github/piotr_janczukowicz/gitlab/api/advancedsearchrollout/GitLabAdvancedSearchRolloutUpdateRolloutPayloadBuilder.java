package io.github.piotr_janczukowicz.gitlab.api.advancedsearchrollout;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabAdvancedSearchRolloutUpdateRolloutPayloadBuilder {

    private int percentage;
    private GitLabAdvancedSearchRolloutUpdateRolloutPlan plan;

    private GitLabAdvancedSearchRolloutUpdateRolloutPayloadBuilder() {}

    public static GitLabAdvancedSearchRolloutUpdateRolloutPayloadBuilder builder() {
        return new GitLabAdvancedSearchRolloutUpdateRolloutPayloadBuilder();
    }

    public static GitLabAdvancedSearchRolloutUpdateRolloutPayloadBuilder builder(final GitLabAdvancedSearchRolloutUpdateRolloutPayload from) {
        return new GitLabAdvancedSearchRolloutUpdateRolloutPayloadBuilder()
                .percentage(from.percentage())
                .plan(from.plan());
    }

    public GitLabAdvancedSearchRolloutUpdateRolloutPayloadBuilder percentage(final int percentage) {
        this.percentage = percentage;
        return this;
    }

    public GitLabAdvancedSearchRolloutUpdateRolloutPayloadBuilder plan(final GitLabAdvancedSearchRolloutUpdateRolloutPlan plan) {
        this.plan = plan;
        return this;
    }

    public GitLabAdvancedSearchRolloutUpdateRolloutPayload build() {
        return new GitLabAdvancedSearchRolloutUpdateRolloutPayload(percentage, plan);
    }
}
