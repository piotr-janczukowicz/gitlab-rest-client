package io.github.piotr_janczukowicz.gitlab.api.workitems;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabWorkItemsPermissions(
        @Nullable Boolean readWorkItem,
        @Nullable Boolean updateWorkItem,
        @Nullable Boolean deleteWorkItem,
        @Nullable Boolean adminWorkItem,
        @Nullable Boolean updateWorkItemHierarchy,
        @Nullable Boolean setWorkItemMetadata,
        @Nullable Boolean createNote,
        @Nullable Boolean adminWorkItemLink,
        @Nullable Boolean markNoteAsInternal,
        @Nullable Boolean reportSpam,
        @Nullable Boolean moveWorkItem,
        @Nullable Boolean cloneWorkItem,
        @Nullable Boolean summarizeComments) {}
