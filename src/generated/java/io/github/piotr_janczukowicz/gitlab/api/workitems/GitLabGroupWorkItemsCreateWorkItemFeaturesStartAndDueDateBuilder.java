package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.LocalDate;

@Generated
public final class GitLabGroupWorkItemsCreateWorkItemFeaturesStartAndDueDateBuilder {

    private LocalDate startDate;
    private LocalDate dueDate;

    private GitLabGroupWorkItemsCreateWorkItemFeaturesStartAndDueDateBuilder() {}

    public static GitLabGroupWorkItemsCreateWorkItemFeaturesStartAndDueDateBuilder builder() {
        return new GitLabGroupWorkItemsCreateWorkItemFeaturesStartAndDueDateBuilder();
    }

    public static GitLabGroupWorkItemsCreateWorkItemFeaturesStartAndDueDateBuilder builder(final GitLabGroupWorkItemsCreateWorkItemFeaturesStartAndDueDate from) {
        return new GitLabGroupWorkItemsCreateWorkItemFeaturesStartAndDueDateBuilder()
                .startDate(from.startDate())
                .dueDate(from.dueDate());
    }

    public GitLabGroupWorkItemsCreateWorkItemFeaturesStartAndDueDateBuilder startDate(final LocalDate startDate) {
        this.startDate = startDate;
        return this;
    }

    public GitLabGroupWorkItemsCreateWorkItemFeaturesStartAndDueDateBuilder dueDate(final LocalDate dueDate) {
        this.dueDate = dueDate;
        return this;
    }

    public GitLabGroupWorkItemsCreateWorkItemFeaturesStartAndDueDate build() {
        return new GitLabGroupWorkItemsCreateWorkItemFeaturesStartAndDueDate(startDate, dueDate);
    }
}
