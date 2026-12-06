package io.github.piotr_janczukowicz.gitlab.api.epics;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.time.Instant;
import java.time.LocalDate;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGroupEpicsCreatePayload(
        String title,
        @Nullable String description,
        @Nullable String color,
        @Nullable Boolean confidential,
        @Nullable Instant createdAt,

        @Deprecated @Nullable LocalDate startDate,
        @Nullable LocalDate startDateFixed,
        @Nullable Boolean startDateIsFixed,

        @Deprecated @Nullable LocalDate endDate,
        @Nullable LocalDate dueDateFixed,
        @Nullable Boolean dueDateIsFixed,
        @Nullable List<String> labels,
        @Nullable Long parentId) {
    public GitLabGroupEpicsCreatePayload {
        requireNonNull(title, "title");
        labels = ListUtils.copy(labels);
    }
}
