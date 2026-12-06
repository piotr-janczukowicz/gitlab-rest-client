package io.github.piotr_janczukowicz.gitlab.api.projectmilestones;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.time.LocalDate;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectMilestonesCreatePayload(
        String title,
        @Nullable String description,

        @Nullable LocalDate dueDate,
        @Nullable LocalDate startDate) {
    public GitLabProjectMilestonesCreatePayload {
        requireNonNull(title, "title");
    }
}
