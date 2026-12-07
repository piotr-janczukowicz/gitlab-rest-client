package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabProjectWorkItemsCreateWorkItemFeaturesAssigneesBuilder {

    private List<Long> assigneeIds;

    private GitLabProjectWorkItemsCreateWorkItemFeaturesAssigneesBuilder() {}

    public static GitLabProjectWorkItemsCreateWorkItemFeaturesAssigneesBuilder builder() {
        return new GitLabProjectWorkItemsCreateWorkItemFeaturesAssigneesBuilder();
    }

    public static GitLabProjectWorkItemsCreateWorkItemFeaturesAssigneesBuilder builder(final GitLabProjectWorkItemsCreateWorkItemFeaturesAssignees from) {
        return new GitLabProjectWorkItemsCreateWorkItemFeaturesAssigneesBuilder()
                .assigneeIds(from.assigneeIds());
    }

    public GitLabProjectWorkItemsCreateWorkItemFeaturesAssigneesBuilder assigneeIds(final List<Long> assigneeIds) {
        this.assigneeIds = assigneeIds;
        return this;
    }

    public GitLabProjectWorkItemsCreateWorkItemFeaturesAssignees build() {
        return new GitLabProjectWorkItemsCreateWorkItemFeaturesAssignees(assigneeIds);
    }
}
