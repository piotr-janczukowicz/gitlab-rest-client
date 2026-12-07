package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesMilestoneBuilder {

    private Long milestoneId;

    private GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesMilestoneBuilder() {}

    public static GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesMilestoneBuilder builder() {
        return new GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesMilestoneBuilder();
    }

    public static GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesMilestoneBuilder builder(final GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesMilestone from) {
        return new GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesMilestoneBuilder()
                .milestoneId(from.milestoneId());
    }

    public GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesMilestoneBuilder milestoneId(final Long milestoneId) {
        this.milestoneId = milestoneId;
        return this;
    }

    public GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesMilestone build() {
        return new GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesMilestone(milestoneId);
    }
}
