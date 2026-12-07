package io.github.piotr_janczukowicz.gitlab.api.notes;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabSuggestion;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabUserBasic;
import java.time.Instant;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabIssueNoteWithCommandSummary(
        @Nullable Long id,
        @Nullable String type,
        @Nullable String body,
        @Nullable GitLabUserBasic author,
        @Nullable Instant createdAt,
        @Nullable Instant updatedAt,
        @Nullable Boolean system,
        @Nullable Long noteableId,
        @Nullable String noteableType,
        @Nullable Long projectId,
        @Nullable String commitId,

        @Nullable Map<String, Object> position,
        @Nullable Boolean resolvable,
        @Nullable Boolean resolved,
        @Nullable GitLabUserBasic resolvedBy,
        @Nullable Instant resolvedAt,
        @Nullable List<GitLabSuggestion> suggestions,
        @Nullable Boolean confidential,
        @Nullable Boolean internal,
        @Nullable Boolean imported,
        @Nullable String importedFrom,
        @Nullable Long noteableIid,

        @Nullable Map<String, Object> commandsChanges,
        @Nullable List<String> summary) {}
