package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesAssigneesBuilder {

    private List<Long> assigneeIds;

    private GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesAssigneesBuilder() {}

    public static GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesAssigneesBuilder builder() {
        return new GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesAssigneesBuilder();
    }

    public static GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesAssigneesBuilder builder(final GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesAssignees from) {
        return new GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesAssigneesBuilder()
                .assigneeIds(from.assigneeIds());
    }

    public GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesAssigneesBuilder assigneeIds(final List<Long> assigneeIds) {
        this.assigneeIds = assigneeIds;
        return this;
    }

    public GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesAssignees build() {
        return new GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesAssignees(assigneeIds);
    }
}
