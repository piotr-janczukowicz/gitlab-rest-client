package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupWorkItemsCreateWorkItemFeaturesMilestoneBuilder {

    private Long milestoneId;

    private GitLabGroupWorkItemsCreateWorkItemFeaturesMilestoneBuilder() {}

    public static GitLabGroupWorkItemsCreateWorkItemFeaturesMilestoneBuilder builder() {
        return new GitLabGroupWorkItemsCreateWorkItemFeaturesMilestoneBuilder();
    }

    public static GitLabGroupWorkItemsCreateWorkItemFeaturesMilestoneBuilder builder(final GitLabGroupWorkItemsCreateWorkItemFeaturesMilestone from) {
        return new GitLabGroupWorkItemsCreateWorkItemFeaturesMilestoneBuilder()
                .milestoneId(from.milestoneId());
    }

    public GitLabGroupWorkItemsCreateWorkItemFeaturesMilestoneBuilder milestoneId(final Long milestoneId) {
        this.milestoneId = milestoneId;
        return this;
    }

    public GitLabGroupWorkItemsCreateWorkItemFeaturesMilestone build() {
        return new GitLabGroupWorkItemsCreateWorkItemFeaturesMilestone(milestoneId);
    }
}
