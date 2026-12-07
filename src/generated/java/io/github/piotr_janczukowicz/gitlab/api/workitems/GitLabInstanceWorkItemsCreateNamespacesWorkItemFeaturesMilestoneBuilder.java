package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesMilestoneBuilder {

    private Long milestoneId;

    private GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesMilestoneBuilder() {}

    public static GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesMilestoneBuilder builder() {
        return new GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesMilestoneBuilder();
    }

    public static GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesMilestoneBuilder builder(final GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesMilestone from) {
        return new GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesMilestoneBuilder()
                .milestoneId(from.milestoneId());
    }

    public GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesMilestoneBuilder milestoneId(final Long milestoneId) {
        this.milestoneId = milestoneId;
        return this;
    }

    public GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesMilestone build() {
        return new GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesMilestone(milestoneId);
    }
}
