package io.github.piotr_janczukowicz.gitlab.api.jobs;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabCiJobRequestJobInfoBuilder {

    private String id;
    private String name;
    private String stage;
    private List<String> tagList;
    private String pipelineId;
    private String projectId;
    private String projectName;
    private String projectFullPath;
    private String namespaceId;
    private String rootNamespaceId;
    private String organizationId;
    private String instanceId;
    private String instanceUuid;
    private String userId;
    private String scopedUserId;
    private String timeInQueueSeconds;
    private String projectJobsRunningOnInstanceRunnersCount;
    private String queueSize;
    private String queueDepth;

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

    public GitLabCiJobRequestJobInfoBuilder id(final String id) {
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

    public GitLabCiJobRequestJobInfoBuilder pipelineId(final String pipelineId) {
        this.pipelineId = pipelineId;
        return this;
    }

    public GitLabCiJobRequestJobInfoBuilder projectId(final String projectId) {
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

    public GitLabCiJobRequestJobInfoBuilder namespaceId(final String namespaceId) {
        this.namespaceId = namespaceId;
        return this;
    }

    public GitLabCiJobRequestJobInfoBuilder rootNamespaceId(final String rootNamespaceId) {
        this.rootNamespaceId = rootNamespaceId;
        return this;
    }

    public GitLabCiJobRequestJobInfoBuilder organizationId(final String organizationId) {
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

    public GitLabCiJobRequestJobInfoBuilder userId(final String userId) {
        this.userId = userId;
        return this;
    }

    public GitLabCiJobRequestJobInfoBuilder scopedUserId(final String scopedUserId) {
        this.scopedUserId = scopedUserId;
        return this;
    }

    public GitLabCiJobRequestJobInfoBuilder timeInQueueSeconds(final String timeInQueueSeconds) {
        this.timeInQueueSeconds = timeInQueueSeconds;
        return this;
    }

    public GitLabCiJobRequestJobInfoBuilder projectJobsRunningOnInstanceRunnersCount(final String projectJobsRunningOnInstanceRunnersCount) {
        this.projectJobsRunningOnInstanceRunnersCount = projectJobsRunningOnInstanceRunnersCount;
        return this;
    }

    public GitLabCiJobRequestJobInfoBuilder queueSize(final String queueSize) {
        this.queueSize = queueSize;
        return this;
    }

    public GitLabCiJobRequestJobInfoBuilder queueDepth(final String queueDepth) {
        this.queueDepth = queueDepth;
        return this;
    }

    public GitLabCiJobRequestJobInfo build() {
        return new GitLabCiJobRequestJobInfo(id, name, stage, tagList, pipelineId, projectId, projectName, projectFullPath, namespaceId, rootNamespaceId, organizationId, instanceId, instanceUuid, userId, scopedUserId, timeInQueueSeconds, projectJobsRunningOnInstanceRunnersCount, queueSize, queueDepth);
    }
}
