package io.github.piotr_janczukowicz.gitlab.api.pipelineschedules;

import io.github.piotr_janczukowicz.gitlab.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabPipelineStatus;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabVariableType;
import java.time.Instant;
import java.util.List;

public final class PipelineSchedulesCatalogFixtures {

    private PipelineSchedulesCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabCiInput ciInput() {
        return GitLabCiInputBuilder.builder()
                .name("name")
                .value(GitLabCiInputValue.of("text"))
                .build();
    }

    public static GitLabCiPipelineSchedule ciPipelineSchedule() {
        return GitLabCiPipelineScheduleBuilder.builder()
                .id(3_000_000_000L)
                .description("Test schedule pipeline")
                .ref("develop")
                .cron("* * * * *")
                .cronTimezone("Asia/Tokyo")
                .nextRunAt(Instant.parse("2026-01-01T00:00:00Z"))
                .active(true)
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .owner(CommonCatalogFixtures.userBasic())
                .inputs(List.of(ciInput()))
                .build();
    }

    public static GitLabCiPipelineScheduleDetails ciPipelineScheduleDetails() {
        return GitLabCiPipelineScheduleDetailsBuilder.builder()
                .id(3_000_000_000L)
                .description("Test schedule pipeline")
                .ref("develop")
                .cron("* * * * *")
                .cronTimezone("Asia/Tokyo")
                .nextRunAt(Instant.parse("2026-01-01T00:00:00Z"))
                .active(true)
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .owner(CommonCatalogFixtures.userBasic())
                .inputs(List.of(ciInput()))
                .lastPipeline(CommonCatalogFixtures.ciPipelineBasic())
                .variables(List.of(CommonCatalogFixtures.ciVariable()))
                .build();
    }

    public static GitLabProjectPipelineSchedulesCreateInput projectPipelineSchedulesCreateInput() {
        return GitLabProjectPipelineSchedulesCreateInputBuilder.builder()
                .name("deploy_strategy")
                .value(GitLabProjectPipelineSchedulesCreateInputValue.of("text"))
                .build();
    }

    public static GitLabProjectPipelineSchedulesCreatePayload projectPipelineSchedulesCreatePayload() {
        return GitLabProjectPipelineSchedulesCreatePayloadBuilder.builder()
                .description("Test schedule pipeline")
                .ref("develop")
                .cron("* * * * *")
                .cronTimezone("Asia/Tokyo")
                .active(true)
                .inputs(List.of(projectPipelineSchedulesCreateInput()))
                .build();
    }

    public static GitLabProjectPipelineSchedulesCreateVariablePayload projectPipelineSchedulesCreateVariablePayload() {
        return GitLabProjectPipelineSchedulesCreateVariablePayloadBuilder.builder()
                .key("NEW_VARIABLE")
                .value("new value")
                .variableType(GitLabVariableType.ENV_VAR)
                .build();
    }

    public static GitLabProjectPipelineSchedulesListFilter projectPipelineSchedulesListFilter() {
        return GitLabProjectPipelineSchedulesListFilterBuilder.builder()
                .scope(GitLabProjectPipelineSchedulesListScope.ACTIVE)
                .build();
    }

    public static GitLabProjectPipelineSchedulesListPipelinesFilter projectPipelineSchedulesListPipelinesFilter() {
        return GitLabProjectPipelineSchedulesListPipelinesFilterBuilder.builder()
                .scope(GitLabProjectPipelineSchedulesListPipelinesScope.RUNNING)
                .status(GitLabPipelineStatus.CREATED)
                .updatedBefore(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAfter(Instant.parse("2026-01-01T00:00:00Z"))
                .createdBefore(Instant.parse("2026-01-01T00:00:00Z"))
                .createdAfter(Instant.parse("2026-01-01T00:00:00Z"))
                .sort(GitLabProjectPipelineSchedulesListPipelinesSort.ASC)
                .build();
    }

    public static GitLabProjectPipelineSchedulesUpdateInput projectPipelineSchedulesUpdateInput() {
        return GitLabProjectPipelineSchedulesUpdateInputBuilder.builder()
                .name("deploy_strategy")
                .destroy(true)
                .value(GitLabProjectPipelineSchedulesUpdateInputValue.of("text"))
                .build();
    }

    public static GitLabProjectPipelineSchedulesUpdatePayload projectPipelineSchedulesUpdatePayload() {
        return GitLabProjectPipelineSchedulesUpdatePayloadBuilder.builder()
                .description("Test schedule pipeline")
                .ref("develop")
                .cron("* * * * *")
                .cronTimezone("Asia/Tokyo")
                .active(true)
                .inputs(List.of(projectPipelineSchedulesUpdateInput()))
                .build();
    }

    public static GitLabProjectPipelineSchedulesUpdateVariablePayload projectPipelineSchedulesUpdateVariablePayload() {
        return GitLabProjectPipelineSchedulesUpdateVariablePayloadBuilder.builder()
                .value("new value")
                .variableType(GitLabVariableType.ENV_VAR)
                .build();
    }
}
