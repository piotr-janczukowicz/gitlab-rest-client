package io.github.piotr_janczukowicz.gitlab.api.advancedsearchrollout;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabAdvancedSearchRolloutUpdateRollbackPayloadBuilder {

    private int percentage;
    private GitLabAdvancedSearchRolloutUpdateRollbackPlan plan;

    private GitLabAdvancedSearchRolloutUpdateRollbackPayloadBuilder() {}

    public static GitLabAdvancedSearchRolloutUpdateRollbackPayloadBuilder builder() {
        return new GitLabAdvancedSearchRolloutUpdateRollbackPayloadBuilder();
    }

    public static GitLabAdvancedSearchRolloutUpdateRollbackPayloadBuilder builder(final GitLabAdvancedSearchRolloutUpdateRollbackPayload from) {
        return new GitLabAdvancedSearchRolloutUpdateRollbackPayloadBuilder()
                .percentage(from.percentage())
                .plan(from.plan());
    }

    public GitLabAdvancedSearchRolloutUpdateRollbackPayloadBuilder percentage(final int percentage) {
        this.percentage = percentage;
        return this;
    }

    public GitLabAdvancedSearchRolloutUpdateRollbackPayloadBuilder plan(final GitLabAdvancedSearchRolloutUpdateRollbackPlan plan) {
        this.plan = plan;
        return this;
    }

    public GitLabAdvancedSearchRolloutUpdateRollbackPayload build() {
        return new GitLabAdvancedSearchRolloutUpdateRollbackPayload(percentage, plan);
    }
}
