package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabProjectWorkItemsUpdateWorkItemFeaturesAssigneesBuilder {

    private List<Long> assigneeIds;

    private GitLabProjectWorkItemsUpdateWorkItemFeaturesAssigneesBuilder() {}

    public static GitLabProjectWorkItemsUpdateWorkItemFeaturesAssigneesBuilder builder() {
        return new GitLabProjectWorkItemsUpdateWorkItemFeaturesAssigneesBuilder();
    }

    public static GitLabProjectWorkItemsUpdateWorkItemFeaturesAssigneesBuilder builder(final GitLabProjectWorkItemsUpdateWorkItemFeaturesAssignees from) {
        return new GitLabProjectWorkItemsUpdateWorkItemFeaturesAssigneesBuilder()
                .assigneeIds(from.assigneeIds());
    }

    public GitLabProjectWorkItemsUpdateWorkItemFeaturesAssigneesBuilder assigneeIds(final List<Long> assigneeIds) {
        this.assigneeIds = assigneeIds;
        return this;
    }

    public GitLabProjectWorkItemsUpdateWorkItemFeaturesAssignees build() {
        return new GitLabProjectWorkItemsUpdateWorkItemFeaturesAssignees(assigneeIds);
    }
}
