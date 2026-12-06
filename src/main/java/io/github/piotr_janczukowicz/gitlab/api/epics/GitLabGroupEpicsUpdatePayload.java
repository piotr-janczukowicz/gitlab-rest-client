package io.github.piotr_janczukowicz.gitlab.api.epics;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.time.Instant;
import java.time.LocalDate;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGroupEpicsUpdatePayload(
        @Nullable String title,
        @Nullable String color,
        @Nullable String description,
        @Nullable Boolean confidential,
        @Nullable Instant updatedAt,

        @Deprecated @Nullable LocalDate startDate,
        @Nullable LocalDate startDateFixed,
        @Nullable Boolean startDateIsFixed,

        @Deprecated @Nullable LocalDate endDate,
        @Nullable LocalDate dueDateFixed,
        @Nullable Boolean dueDateIsFixed,
        @Nullable List<String> labels,
        @Nullable List<String> addLabels,
        @Nullable List<String> removeLabels,
        @Nullable GitLabGroupEpicsUpdateStateEvent stateEvent,
        @Nullable Long parentId) {
    public GitLabGroupEpicsUpdatePayload {
        labels = ListUtils.copy(labels);
        addLabels = ListUtils.copy(addLabels);
        removeLabels = ListUtils.copy(removeLabels);
        if (title == null
                && color == null
                && description == null
                && confidential == null
                && startDate == null
                && startDateFixed == null
                && startDateIsFixed == null
                && endDate == null
                && dueDateFixed == null
                && dueDateIsFixed == null
                && labels == null
                && addLabels == null
                && removeLabels == null
                && stateEvent == null
                && parentId == null) {
            throw new IllegalArgumentException(
                    "at least one of title, color, description, confidential, startDate, startDateFixed, startDateIsFixed, endDate, dueDateFixed, dueDateIsFixed, labels, addLabels, removeLabels, stateEvent or parentId is required");
        }
    }
}
