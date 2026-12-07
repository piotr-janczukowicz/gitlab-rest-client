package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesAssigneesBuilder {

    private List<Long> assigneeIds;

    private GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesAssigneesBuilder() {}

    public static GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesAssigneesBuilder builder() {
        return new GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesAssigneesBuilder();
    }

    public static GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesAssigneesBuilder builder(final GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesAssignees from) {
        return new GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesAssigneesBuilder()
                .assigneeIds(from.assigneeIds());
    }

    public GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesAssigneesBuilder assigneeIds(final List<Long> assigneeIds) {
        this.assigneeIds = assigneeIds;
        return this;
    }

    public GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesAssignees build() {
        return new GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesAssignees(assigneeIds);
    }
}
