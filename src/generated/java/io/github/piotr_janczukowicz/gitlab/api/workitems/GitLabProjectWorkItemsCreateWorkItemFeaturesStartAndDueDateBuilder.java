package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.LocalDate;

@Generated
public final class GitLabProjectWorkItemsCreateWorkItemFeaturesStartAndDueDateBuilder {

    private LocalDate startDate;
    private LocalDate dueDate;

    private GitLabProjectWorkItemsCreateWorkItemFeaturesStartAndDueDateBuilder() {}

    public static GitLabProjectWorkItemsCreateWorkItemFeaturesStartAndDueDateBuilder builder() {
        return new GitLabProjectWorkItemsCreateWorkItemFeaturesStartAndDueDateBuilder();
    }

    public static GitLabProjectWorkItemsCreateWorkItemFeaturesStartAndDueDateBuilder builder(final GitLabProjectWorkItemsCreateWorkItemFeaturesStartAndDueDate from) {
        return new GitLabProjectWorkItemsCreateWorkItemFeaturesStartAndDueDateBuilder()
                .startDate(from.startDate())
                .dueDate(from.dueDate());
    }

    public GitLabProjectWorkItemsCreateWorkItemFeaturesStartAndDueDateBuilder startDate(final LocalDate startDate) {
        this.startDate = startDate;
        return this;
    }

    public GitLabProjectWorkItemsCreateWorkItemFeaturesStartAndDueDateBuilder dueDate(final LocalDate dueDate) {
        this.dueDate = dueDate;
        return this;
    }

    public GitLabProjectWorkItemsCreateWorkItemFeaturesStartAndDueDate build() {
        return new GitLabProjectWorkItemsCreateWorkItemFeaturesStartAndDueDate(startDate, dueDate);
    }
}
