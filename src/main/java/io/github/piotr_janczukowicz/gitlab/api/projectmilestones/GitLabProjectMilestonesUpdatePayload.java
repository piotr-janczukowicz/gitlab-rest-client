package io.github.piotr_janczukowicz.gitlab.api.projectmilestones;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.time.LocalDate;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectMilestonesUpdatePayload(
        @Nullable String title,
        @Nullable GitLabProjectMilestonesUpdateStateEvent stateEvent,
        @Nullable String description,

        @Nullable LocalDate dueDate,
        @Nullable LocalDate startDate) {
    public GitLabProjectMilestonesUpdatePayload {
        if (title == null && stateEvent == null && description == null && dueDate == null && startDate == null) {
            throw new IllegalArgumentException(
                    "at least one of title, stateEvent, description, dueDate or startDate is required");
        }
    }
}
