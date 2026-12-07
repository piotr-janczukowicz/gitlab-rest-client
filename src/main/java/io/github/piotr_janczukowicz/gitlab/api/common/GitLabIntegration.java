package io.github.piotr_janczukowicz.gitlab.api.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.time.Instant;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabIntegration(
        @Nullable Long id,
        @Nullable String title,
        @Nullable String slug,
        @Nullable Instant createdAt,
        @Nullable Instant updatedAt,
        @Nullable Boolean active,
        @Nullable Boolean commitEvents,
        @Nullable Boolean pushEvents,
        @Nullable Boolean issuesEvents,
        @Nullable Boolean incidentEvents,
        @Nullable Boolean alertEvents,
        @Nullable Boolean confidentialIssuesEvents,
        @Nullable Boolean mergeRequestsEvents,
        @Nullable Boolean tagPushEvents,
        @Nullable Boolean deploymentEvents,
        @Nullable Boolean noteEvents,
        @Nullable Boolean confidentialNoteEvents,
        @Nullable Boolean pipelineEvents,
        @Nullable Boolean wikiPageEvents,
        @Nullable Boolean jobEvents,
        @Nullable Boolean commentOnEventEnabled,
        @Nullable Boolean inherited,
        @Nullable Boolean vulnerabilityEvents,

        @Nullable Map<String, Object> properties,
        @Nullable Map<String, Object> filter) {}
