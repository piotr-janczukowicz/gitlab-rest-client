package io.github.piotr_janczukowicz.gitlab.api.discussions;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectDiscussionsCreateRequestsDiscussionsPositionLineRangeStart(
        @Nullable String lineCode,
        @Nullable String type,
        @Nullable Integer oldLine,
        @Nullable Integer newLine) {}
