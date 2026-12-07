package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabMilestone;
import java.time.LocalDate;

@Generated
public final class GitLabWorkItemsFeaturesStartAndDueDateBuilder {

    private LocalDate startDate;
    private LocalDate dueDate;
    private Boolean rollUp;
    private Boolean isFixed;
    private GitLabWorkItemsFeaturesWorkItemReference startDateSourcingWorkItem;
    private GitLabMilestone startDateSourcingMilestone;
    private GitLabWorkItemsFeaturesWorkItemReference dueDateSourcingWorkItem;
    private GitLabMilestone dueDateSourcingMilestone;

    private GitLabWorkItemsFeaturesStartAndDueDateBuilder() {}

    public static GitLabWorkItemsFeaturesStartAndDueDateBuilder builder() {
        return new GitLabWorkItemsFeaturesStartAndDueDateBuilder();
    }

    public static GitLabWorkItemsFeaturesStartAndDueDateBuilder builder(final GitLabWorkItemsFeaturesStartAndDueDate from) {
        return new GitLabWorkItemsFeaturesStartAndDueDateBuilder()
                .startDate(from.startDate())
                .dueDate(from.dueDate())
                .rollUp(from.rollUp())
                .isFixed(from.isFixed())
                .startDateSourcingWorkItem(from.startDateSourcingWorkItem())
                .startDateSourcingMilestone(from.startDateSourcingMilestone())
                .dueDateSourcingWorkItem(from.dueDateSourcingWorkItem())
                .dueDateSourcingMilestone(from.dueDateSourcingMilestone());
    }

    public GitLabWorkItemsFeaturesStartAndDueDateBuilder startDate(final LocalDate startDate) {
        this.startDate = startDate;
        return this;
    }

    public GitLabWorkItemsFeaturesStartAndDueDateBuilder dueDate(final LocalDate dueDate) {
        this.dueDate = dueDate;
        return this;
    }

    public GitLabWorkItemsFeaturesStartAndDueDateBuilder rollUp(final Boolean rollUp) {
        this.rollUp = rollUp;
        return this;
    }

    public GitLabWorkItemsFeaturesStartAndDueDateBuilder isFixed(final Boolean isFixed) {
        this.isFixed = isFixed;
        return this;
    }

    public GitLabWorkItemsFeaturesStartAndDueDateBuilder startDateSourcingWorkItem(final GitLabWorkItemsFeaturesWorkItemReference startDateSourcingWorkItem) {
        this.startDateSourcingWorkItem = startDateSourcingWorkItem;
        return this;
    }

    public GitLabWorkItemsFeaturesStartAndDueDateBuilder startDateSourcingMilestone(final GitLabMilestone startDateSourcingMilestone) {
        this.startDateSourcingMilestone = startDateSourcingMilestone;
        return this;
    }

    public GitLabWorkItemsFeaturesStartAndDueDateBuilder dueDateSourcingWorkItem(final GitLabWorkItemsFeaturesWorkItemReference dueDateSourcingWorkItem) {
        this.dueDateSourcingWorkItem = dueDateSourcingWorkItem;
        return this;
    }

    public GitLabWorkItemsFeaturesStartAndDueDateBuilder dueDateSourcingMilestone(final GitLabMilestone dueDateSourcingMilestone) {
        this.dueDateSourcingMilestone = dueDateSourcingMilestone;
        return this;
    }

    public GitLabWorkItemsFeaturesStartAndDueDate build() {
        return new GitLabWorkItemsFeaturesStartAndDueDate(startDate, dueDate, rollUp, isFixed, startDateSourcingWorkItem, startDateSourcingMilestone, dueDateSourcingWorkItem, dueDateSourcingMilestone);
    }
}
