package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabGroupWorkItemsUpdateWorkItemFeaturesAssigneesBuilder {

    private List<Long> assigneeIds;

    private GitLabGroupWorkItemsUpdateWorkItemFeaturesAssigneesBuilder() {}

    public static GitLabGroupWorkItemsUpdateWorkItemFeaturesAssigneesBuilder builder() {
        return new GitLabGroupWorkItemsUpdateWorkItemFeaturesAssigneesBuilder();
    }

    public static GitLabGroupWorkItemsUpdateWorkItemFeaturesAssigneesBuilder builder(final GitLabGroupWorkItemsUpdateWorkItemFeaturesAssignees from) {
        return new GitLabGroupWorkItemsUpdateWorkItemFeaturesAssigneesBuilder()
                .assigneeIds(from.assigneeIds());
    }

    public GitLabGroupWorkItemsUpdateWorkItemFeaturesAssigneesBuilder assigneeIds(final List<Long> assigneeIds) {
        this.assigneeIds = assigneeIds;
        return this;
    }

    public GitLabGroupWorkItemsUpdateWorkItemFeaturesAssignees build() {
        return new GitLabGroupWorkItemsUpdateWorkItemFeaturesAssignees(assigneeIds);
    }
}
