package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabGroupWorkItemsCreateWorkItemFeaturesAssigneesBuilder {

    private List<Long> assigneeIds;

    private GitLabGroupWorkItemsCreateWorkItemFeaturesAssigneesBuilder() {}

    public static GitLabGroupWorkItemsCreateWorkItemFeaturesAssigneesBuilder builder() {
        return new GitLabGroupWorkItemsCreateWorkItemFeaturesAssigneesBuilder();
    }

    public static GitLabGroupWorkItemsCreateWorkItemFeaturesAssigneesBuilder builder(final GitLabGroupWorkItemsCreateWorkItemFeaturesAssignees from) {
        return new GitLabGroupWorkItemsCreateWorkItemFeaturesAssigneesBuilder()
                .assigneeIds(from.assigneeIds());
    }

    public GitLabGroupWorkItemsCreateWorkItemFeaturesAssigneesBuilder assigneeIds(final List<Long> assigneeIds) {
        this.assigneeIds = assigneeIds;
        return this;
    }

    public GitLabGroupWorkItemsCreateWorkItemFeaturesAssignees build() {
        return new GitLabGroupWorkItemsCreateWorkItemFeaturesAssignees(assigneeIds);
    }
}
