package io.github.piotr_janczukowicz.gitlab.api.draftnotes;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabDraftNote(
        @Nullable Long id,
        @Nullable Long authorId,
        @Nullable Long mergeRequestId,
        @Nullable Boolean resolveDiscussion,
        @Nullable String discussionId,
        @Nullable String note,
        @Nullable String commitId,
        @Nullable String lineCode,

        @Nullable Map<String, Object> position) {}
