package io.github.piotr_janczukowicz.gitlab.api.jobs;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabCiJobRequestJobInfo(
        @Nullable Long id,
        @Nullable String name,
        @Nullable String stage,
        @Nullable List<String> tagList,
        @Nullable GitLabCiJobRequestRetry retry,
        @Nullable Boolean interruptible,
        @Nullable Boolean allowFailure,
        @Nullable Long pipelineId,
        @Nullable Long projectId,
        @Nullable String projectName,
        @Nullable String projectFullPath,
        @Nullable Long namespaceId,
        @Nullable Long rootNamespaceId,
        @Nullable Long organizationId,
        @Nullable String instanceId,
        @Nullable String instanceUuid,
        @Nullable Long userId,
        @Nullable Long scopedUserId,
        @Nullable Integer timeInQueueSeconds,
        @Nullable String projectJobsRunningOnInstanceRunnersCount,
        @Nullable Long queueSize,
        @Nullable Integer queueDepth) {}
