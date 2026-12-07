package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectWorkItemsUpdateWorkItemFeaturesMilestoneBuilder {

    private Long milestoneId;

    private GitLabProjectWorkItemsUpdateWorkItemFeaturesMilestoneBuilder() {}

    public static GitLabProjectWorkItemsUpdateWorkItemFeaturesMilestoneBuilder builder() {
        return new GitLabProjectWorkItemsUpdateWorkItemFeaturesMilestoneBuilder();
    }

    public static GitLabProjectWorkItemsUpdateWorkItemFeaturesMilestoneBuilder builder(final GitLabProjectWorkItemsUpdateWorkItemFeaturesMilestone from) {
        return new GitLabProjectWorkItemsUpdateWorkItemFeaturesMilestoneBuilder()
                .milestoneId(from.milestoneId());
    }

    public GitLabProjectWorkItemsUpdateWorkItemFeaturesMilestoneBuilder milestoneId(final Long milestoneId) {
        this.milestoneId = milestoneId;
        return this;
    }

    public GitLabProjectWorkItemsUpdateWorkItemFeaturesMilestone build() {
        return new GitLabProjectWorkItemsUpdateWorkItemFeaturesMilestone(milestoneId);
    }
}
