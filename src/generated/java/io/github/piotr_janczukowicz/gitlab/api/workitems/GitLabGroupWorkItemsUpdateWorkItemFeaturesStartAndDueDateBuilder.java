package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.LocalDate;

@Generated
public final class GitLabGroupWorkItemsUpdateWorkItemFeaturesStartAndDueDateBuilder {

    private LocalDate startDate;
    private LocalDate dueDate;

    private GitLabGroupWorkItemsUpdateWorkItemFeaturesStartAndDueDateBuilder() {}

    public static GitLabGroupWorkItemsUpdateWorkItemFeaturesStartAndDueDateBuilder builder() {
        return new GitLabGroupWorkItemsUpdateWorkItemFeaturesStartAndDueDateBuilder();
    }

    public static GitLabGroupWorkItemsUpdateWorkItemFeaturesStartAndDueDateBuilder builder(final GitLabGroupWorkItemsUpdateWorkItemFeaturesStartAndDueDate from) {
        return new GitLabGroupWorkItemsUpdateWorkItemFeaturesStartAndDueDateBuilder()
                .startDate(from.startDate())
                .dueDate(from.dueDate());
    }

    public GitLabGroupWorkItemsUpdateWorkItemFeaturesStartAndDueDateBuilder startDate(final LocalDate startDate) {
        this.startDate = startDate;
        return this;
    }

    public GitLabGroupWorkItemsUpdateWorkItemFeaturesStartAndDueDateBuilder dueDate(final LocalDate dueDate) {
        this.dueDate = dueDate;
        return this;
    }

    public GitLabGroupWorkItemsUpdateWorkItemFeaturesStartAndDueDate build() {
        return new GitLabGroupWorkItemsUpdateWorkItemFeaturesStartAndDueDate(startDate, dueDate);
    }
}
