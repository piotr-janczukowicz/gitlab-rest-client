package io.github.piotr_janczukowicz.gitlab.api.workitems;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabMilestone;
import java.time.LocalDate;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabWorkItemsFeaturesStartAndDueDate(
        @Nullable LocalDate startDate,
        @Nullable LocalDate dueDate,
        @Nullable Boolean rollUp,
        @Nullable Boolean isFixed,
        @Nullable GitLabWorkItemsFeaturesWorkItemReference startDateSourcingWorkItem,
        @Nullable GitLabMilestone startDateSourcingMilestone,
        @Nullable GitLabWorkItemsFeaturesWorkItemReference dueDateSourcingWorkItem,
        @Nullable GitLabMilestone dueDateSourcingMilestone) {}
