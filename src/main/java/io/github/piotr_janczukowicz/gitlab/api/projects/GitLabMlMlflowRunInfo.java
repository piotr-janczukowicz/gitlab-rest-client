package io.github.piotr_janczukowicz.gitlab.api.projects;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.json.EpochInstant;
import io.github.piotr_janczukowicz.json.EpochUnit;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabMlMlflowRunInfo(
        @Nullable String runId,
        @Nullable String runUuid,
        @Nullable String experimentId,

        @EpochInstant(EpochUnit.MILLIS) @Nullable Instant startTime,
        @EpochInstant(EpochUnit.MILLIS) @Nullable Instant endTime,
        @Nullable String runName,
        @Nullable String status,
        @Nullable String artifactUri,
        @Nullable String lifecycleStage,
        @Nullable String userId) {}
