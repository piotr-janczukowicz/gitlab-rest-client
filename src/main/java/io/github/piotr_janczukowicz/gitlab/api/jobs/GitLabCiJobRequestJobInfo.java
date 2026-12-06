package io.github.piotr_janczukowicz.gitlab.api.jobs;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabCiJobRequestJobInfo(
        @Nullable String id,
        @Nullable String name,
        @Nullable String stage,
        @Nullable List<String> tagList,
        @Nullable String pipelineId,
        @Nullable String projectId,
        @Nullable String projectName,
        @Nullable String projectFullPath,
        @Nullable String namespaceId,
        @Nullable String rootNamespaceId,
        @Nullable String organizationId,
        @Nullable String instanceId,
        @Nullable String instanceUuid,
        @Nullable String userId,
        @Nullable String scopedUserId,
        @Nullable String timeInQueueSeconds,
        @Nullable String projectJobsRunningOnInstanceRunnersCount,
        @Nullable String queueSize,
        @Nullable String queueDepth) {}
