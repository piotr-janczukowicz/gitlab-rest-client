package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.LocalDate;

@Generated
public final class GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesStartAndDueDateBuilder {

    private LocalDate startDate;
    private LocalDate dueDate;

    private GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesStartAndDueDateBuilder() {}

    public static GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesStartAndDueDateBuilder builder() {
        return new GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesStartAndDueDateBuilder();
    }

    public static GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesStartAndDueDateBuilder builder(final GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesStartAndDueDate from) {
        return new GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesStartAndDueDateBuilder()
                .startDate(from.startDate())
                .dueDate(from.dueDate());
    }

    public GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesStartAndDueDateBuilder startDate(final LocalDate startDate) {
        this.startDate = startDate;
        return this;
    }

    public GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesStartAndDueDateBuilder dueDate(final LocalDate dueDate) {
        this.dueDate = dueDate;
        return this;
    }

    public GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesStartAndDueDate build() {
        return new GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesStartAndDueDate(startDate, dueDate);
    }
}
