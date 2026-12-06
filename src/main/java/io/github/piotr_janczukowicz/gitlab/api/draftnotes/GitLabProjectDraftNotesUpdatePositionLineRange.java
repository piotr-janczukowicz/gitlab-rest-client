package io.github.piotr_janczukowicz.gitlab.api.draftnotes;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectDraftNotesUpdatePositionLineRange(
        @Nullable GitLabProjectDraftNotesUpdatePositionLineRangeStart start,
        @Nullable GitLabProjectDraftNotesUpdatePositionLineRangeEnd end) {}
