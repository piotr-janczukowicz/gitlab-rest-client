package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectWorkItemsCreateWorkItemFeaturesMilestoneBuilder {

    private Long milestoneId;

    private GitLabProjectWorkItemsCreateWorkItemFeaturesMilestoneBuilder() {}

    public static GitLabProjectWorkItemsCreateWorkItemFeaturesMilestoneBuilder builder() {
        return new GitLabProjectWorkItemsCreateWorkItemFeaturesMilestoneBuilder();
    }

    public static GitLabProjectWorkItemsCreateWorkItemFeaturesMilestoneBuilder builder(final GitLabProjectWorkItemsCreateWorkItemFeaturesMilestone from) {
        return new GitLabProjectWorkItemsCreateWorkItemFeaturesMilestoneBuilder()
                .milestoneId(from.milestoneId());
    }

    public GitLabProjectWorkItemsCreateWorkItemFeaturesMilestoneBuilder milestoneId(final Long milestoneId) {
        this.milestoneId = milestoneId;
        return this;
    }

    public GitLabProjectWorkItemsCreateWorkItemFeaturesMilestone build() {
        return new GitLabProjectWorkItemsCreateWorkItemFeaturesMilestone(milestoneId);
    }
}
