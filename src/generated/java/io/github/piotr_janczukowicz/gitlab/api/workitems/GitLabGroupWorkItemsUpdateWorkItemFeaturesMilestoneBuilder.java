package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupWorkItemsUpdateWorkItemFeaturesMilestoneBuilder {

    private Long milestoneId;

    private GitLabGroupWorkItemsUpdateWorkItemFeaturesMilestoneBuilder() {}

    public static GitLabGroupWorkItemsUpdateWorkItemFeaturesMilestoneBuilder builder() {
        return new GitLabGroupWorkItemsUpdateWorkItemFeaturesMilestoneBuilder();
    }

    public static GitLabGroupWorkItemsUpdateWorkItemFeaturesMilestoneBuilder builder(final GitLabGroupWorkItemsUpdateWorkItemFeaturesMilestone from) {
        return new GitLabGroupWorkItemsUpdateWorkItemFeaturesMilestoneBuilder()
                .milestoneId(from.milestoneId());
    }

    public GitLabGroupWorkItemsUpdateWorkItemFeaturesMilestoneBuilder milestoneId(final Long milestoneId) {
        this.milestoneId = milestoneId;
        return this;
    }

    public GitLabGroupWorkItemsUpdateWorkItemFeaturesMilestone build() {
        return new GitLabGroupWorkItemsUpdateWorkItemFeaturesMilestone(milestoneId);
    }
}
