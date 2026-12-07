package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.LocalDate;

@Generated
public final class GitLabProjectWorkItemsUpdateWorkItemFeaturesStartAndDueDateBuilder {

    private LocalDate startDate;
    private LocalDate dueDate;

    private GitLabProjectWorkItemsUpdateWorkItemFeaturesStartAndDueDateBuilder() {}

    public static GitLabProjectWorkItemsUpdateWorkItemFeaturesStartAndDueDateBuilder builder() {
        return new GitLabProjectWorkItemsUpdateWorkItemFeaturesStartAndDueDateBuilder();
    }

    public static GitLabProjectWorkItemsUpdateWorkItemFeaturesStartAndDueDateBuilder builder(final GitLabProjectWorkItemsUpdateWorkItemFeaturesStartAndDueDate from) {
        return new GitLabProjectWorkItemsUpdateWorkItemFeaturesStartAndDueDateBuilder()
                .startDate(from.startDate())
                .dueDate(from.dueDate());
    }

    public GitLabProjectWorkItemsUpdateWorkItemFeaturesStartAndDueDateBuilder startDate(final LocalDate startDate) {
        this.startDate = startDate;
        return this;
    }

    public GitLabProjectWorkItemsUpdateWorkItemFeaturesStartAndDueDateBuilder dueDate(final LocalDate dueDate) {
        this.dueDate = dueDate;
        return this;
    }

    public GitLabProjectWorkItemsUpdateWorkItemFeaturesStartAndDueDate build() {
        return new GitLabProjectWorkItemsUpdateWorkItemFeaturesStartAndDueDate(startDate, dueDate);
    }
}
