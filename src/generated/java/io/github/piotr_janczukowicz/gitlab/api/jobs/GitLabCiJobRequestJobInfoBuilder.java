package io.github.piotr_janczukowicz.gitlab.api.jobs;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabCiJobRequestJobInfoBuilder {

    private Long id;
    private String name;
    private String stage;
    private List<String> tagList;
    private GitLabCiJobRequestRetry retry;
    private Boolean interruptible;
    private Boolean allowFailure;
    private Long pipelineId;
    private Long projectId;
    private String projectName;
    private String projectFullPath;
    private Long namespaceId;
    private Long rootNamespaceId;
    private Long organizationId;
    private String instanceId;
    private String instanceUuid;
    private Long userId;
    private Long scopedUserId;
    private Integer timeInQueueSeconds;
    private String projectJobsRunningOnInstanceRunnersCount;
    private Long queueSize;
    private Integer queueDepth;

    private GitLabCiJobRequestJobInfoBuilder() {}

    public static GitLabCiJobRequestJobInfoBuilder builder() {
        return new GitLabCiJobRequestJobInfoBuilder();
    }

    public static GitLabCiJobRequestJobInfoBuilder builder(final GitLabCiJobRequestJobInfo from) {
        return new GitLabCiJobRequestJobInfoBuilder()
                .id(from.id())
                .name(from.name())
                .stage(from.stage())
                .tagList(from.tagList())
                .retry(from.retry())
                .interruptible(from.interruptible())
                .allowFailure(from.allowFailure())
                .pipelineId(from.pipelineId())
                .projectId(from.projectId())
                .projectName(from.projectName())
                .projectFullPath(from.projectFullPath())
                .namespaceId(from.namespaceId())
                .rootNamespaceId(from.rootNamespaceId())
                .organizationId(from.organizationId())
                .instanceId(from.instanceId())
                .instanceUuid(from.instanceUuid())
                .userId(from.userId())
                .scopedUserId(from.scopedUserId())
                .timeInQueueSeconds(from.timeInQueueSeconds())
                .projectJobsRunningOnInstanceRunnersCount(from.projectJobsRunningOnInstanceRunnersCount())
                .queueSize(from.queueSize())
                .queueDepth(from.queueDepth());
    }

    public GitLabCiJobRequestJobInfoBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabCiJobRequestJobInfoBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabCiJobRequestJobInfoBuilder stage(final String stage) {
        this.stage = stage;
        return this;
    }

    public GitLabCiJobRequestJobInfoBuilder tagList(final List<String> tagList) {
        this.tagList = tagList;
        return this;
    }

    public GitLabCiJobRequestJobInfoBuilder retry(final GitLabCiJobRequestRetry retry) {
        this.retry = retry;
        return this;
    }

    public GitLabCiJobRequestJobInfoBuilder interruptible(final Boolean interruptible) {
        this.interruptible = interruptible;
        return this;
    }

    public GitLabCiJobRequestJobInfoBuilder allowFailure(final Boolean allowFailure) {
        this.allowFailure = allowFailure;
        return this;
    }

    public GitLabCiJobRequestJobInfoBuilder pipelineId(final Long pipelineId) {
        this.pipelineId = pipelineId;
        return this;
    }

    public GitLabCiJobRequestJobInfoBuilder projectId(final Long projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitLabCiJobRequestJobInfoBuilder projectName(final String projectName) {
        this.projectName = projectName;
        return this;
    }

    public GitLabCiJobRequestJobInfoBuilder projectFullPath(final String projectFullPath) {
        this.projectFullPath = projectFullPath;
        return this;
    }

    public GitLabCiJobRequestJobInfoBuilder namespaceId(final Long namespaceId) {
        this.namespaceId = namespaceId;
        return this;
    }

    public GitLabCiJobRequestJobInfoBuilder rootNamespaceId(final Long rootNamespaceId) {
        this.rootNamespaceId = rootNamespaceId;
        return this;
    }

    public GitLabCiJobRequestJobInfoBuilder organizationId(final Long organizationId) {
        this.organizationId = organizationId;
        return this;
    }

    public GitLabCiJobRequestJobInfoBuilder instanceId(final String instanceId) {
        this.instanceId = instanceId;
        return this;
    }

    public GitLabCiJobRequestJobInfoBuilder instanceUuid(final String instanceUuid) {
        this.instanceUuid = instanceUuid;
        return this;
    }

    public GitLabCiJobRequestJobInfoBuilder userId(final Long userId) {
        this.userId = userId;
        return this;
    }

    public GitLabCiJobRequestJobInfoBuilder scopedUserId(final Long scopedUserId) {
        this.scopedUserId = scopedUserId;
        return this;
    }

    public GitLabCiJobRequestJobInfoBuilder timeInQueueSeconds(final Integer timeInQueueSeconds) {
        this.timeInQueueSeconds = timeInQueueSeconds;
        return this;
    }

    public GitLabCiJobRequestJobInfoBuilder projectJobsRunningOnInstanceRunnersCount(final String projectJobsRunningOnInstanceRunnersCount) {
        this.projectJobsRunningOnInstanceRunnersCount = projectJobsRunningOnInstanceRunnersCount;
        return this;
    }

    public GitLabCiJobRequestJobInfoBuilder queueSize(final Long queueSize) {
        this.queueSize = queueSize;
        return this;
    }

    public GitLabCiJobRequestJobInfoBuilder queueDepth(final Integer queueDepth) {
        this.queueDepth = queueDepth;
        return this;
    }

    public GitLabCiJobRequestJobInfo build() {
        return new GitLabCiJobRequestJobInfo(id, name, stage, tagList, retry, interruptible, allowFailure, pipelineId, projectId, projectName, projectFullPath, namespaceId, rootNamespaceId, organizationId, instanceId, instanceUuid, userId, scopedUserId, timeInQueueSeconds, projectJobsRunningOnInstanceRunnersCount, queueSize, queueDepth);
    }
}
