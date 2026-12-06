package io.github.piotr_janczukowicz.gitlab.api.pipelineschedules;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabCiPipelineBasic;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabCiVariable;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabUserBasic;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabCiPipelineScheduleDetails(
        @Nullable Long id,
        @Nullable String description,
        @Nullable String ref,
        @Nullable String cron,
        @Nullable String cronTimezone,
        @Nullable Instant nextRunAt,
        @Nullable Boolean active,
        @Nullable Instant createdAt,
        @Nullable Instant updatedAt,
        @Nullable GitLabUserBasic owner,
        @Nullable List<GitLabCiInput> inputs,
        @Nullable GitLabCiPipelineBasic lastPipeline,
        @Nullable List<GitLabCiVariable> variables) {}
