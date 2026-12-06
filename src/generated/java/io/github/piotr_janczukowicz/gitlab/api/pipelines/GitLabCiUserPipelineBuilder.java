package io.github.piotr_janczukowicz.gitlab.api.pipelines;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabDetailedStatusEntity;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabPipelineStatus;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabProjectIdentity;
import java.time.Instant;

@Generated
public final class GitLabCiUserPipelineBuilder {

    private Long id;
    private Long iid;
    private Long projectId;
    private String sha;
    private String ref;
    private GitLabPipelineStatus status;
    private String source;
    private Instant createdAt;
    private Instant updatedAt;
    private String webUrl;
    private String name;
    private GitLabProjectIdentity project;
    private Instant startedAt;
    private Instant finishedAt;
    private Integer duration;
    private Integer queuedDuration;
    private GitLabDetailedStatusEntity detailedStatus;
    private GitLabCiPipelineMergeRequest mergeRequest;

    private GitLabCiUserPipelineBuilder() {}

    public static GitLabCiUserPipelineBuilder builder() {
        return new GitLabCiUserPipelineBuilder();
    }

    public static GitLabCiUserPipelineBuilder builder(final GitLabCiUserPipeline from) {
        return new GitLabCiUserPipelineBuilder()
                .id(from.id())
                .iid(from.iid())
                .projectId(from.projectId())
                .sha(from.sha())
                .ref(from.ref())
                .status(from.status())
                .source(from.source())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt())
                .webUrl(from.webUrl())
                .name(from.name())
                .project(from.project())
                .startedAt(from.startedAt())
                .finishedAt(from.finishedAt())
                .duration(from.duration())
                .queuedDuration(from.queuedDuration())
                .detailedStatus(from.detailedStatus())
                .mergeRequest(from.mergeRequest());
    }

    public GitLabCiUserPipelineBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabCiUserPipelineBuilder iid(final Long iid) {
        this.iid = iid;
        return this;
    }

    public GitLabCiUserPipelineBuilder projectId(final Long projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitLabCiUserPipelineBuilder sha(final String sha) {
        this.sha = sha;
        return this;
    }

    public GitLabCiUserPipelineBuilder ref(final String ref) {
        this.ref = ref;
        return this;
    }

    public GitLabCiUserPipelineBuilder status(final GitLabPipelineStatus status) {
        this.status = status;
        return this;
    }

    public GitLabCiUserPipelineBuilder source(final String source) {
        this.source = source;
        return this;
    }

    public GitLabCiUserPipelineBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabCiUserPipelineBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitLabCiUserPipelineBuilder webUrl(final String webUrl) {
        this.webUrl = webUrl;
        return this;
    }

    public GitLabCiUserPipelineBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabCiUserPipelineBuilder project(final GitLabProjectIdentity project) {
        this.project = project;
        return this;
    }

    public GitLabCiUserPipelineBuilder startedAt(final Instant startedAt) {
        this.startedAt = startedAt;
        return this;
    }

    public GitLabCiUserPipelineBuilder finishedAt(final Instant finishedAt) {
        this.finishedAt = finishedAt;
        return this;
    }

    public GitLabCiUserPipelineBuilder duration(final Integer duration) {
        this.duration = duration;
        return this;
    }

    public GitLabCiUserPipelineBuilder queuedDuration(final Integer queuedDuration) {
        this.queuedDuration = queuedDuration;
        return this;
    }

    public GitLabCiUserPipelineBuilder detailedStatus(final GitLabDetailedStatusEntity detailedStatus) {
        this.detailedStatus = detailedStatus;
        return this;
    }

    public GitLabCiUserPipelineBuilder mergeRequest(final GitLabCiPipelineMergeRequest mergeRequest) {
        this.mergeRequest = mergeRequest;
        return this;
    }

    public GitLabCiUserPipeline build() {
        return new GitLabCiUserPipeline(id, iid, projectId, sha, ref, status, source, createdAt, updatedAt, webUrl, name, project, startedAt, finishedAt, duration, queuedDuration, detailedStatus, mergeRequest);
    }
}
