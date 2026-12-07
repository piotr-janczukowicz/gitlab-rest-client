package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.LocalDate;

@Generated
public final class GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesStartAndDueDateBuilder {

    private LocalDate startDate;
    private LocalDate dueDate;

    private GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesStartAndDueDateBuilder() {}

    public static GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesStartAndDueDateBuilder builder() {
        return new GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesStartAndDueDateBuilder();
    }

    public static GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesStartAndDueDateBuilder builder(final GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesStartAndDueDate from) {
        return new GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesStartAndDueDateBuilder()
                .startDate(from.startDate())
                .dueDate(from.dueDate());
    }

    public GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesStartAndDueDateBuilder startDate(final LocalDate startDate) {
        this.startDate = startDate;
        return this;
    }

    public GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesStartAndDueDateBuilder dueDate(final LocalDate dueDate) {
        this.dueDate = dueDate;
        return this;
    }

    public GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesStartAndDueDate build() {
        return new GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesStartAndDueDate(startDate, dueDate);
    }
}
