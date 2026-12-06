package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabCiPipelineBuilder {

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
    private String beforeSha;
    private Boolean tag;
    private String yamlErrors;
    private GitLabUserBasic user;
    private Instant startedAt;
    private Instant finishedAt;
    private Instant committedAt;
    private Integer duration;
    private Integer queuedDuration;
    private Double coverage;
    private GitLabDetailedStatusEntity detailedStatus;
    private Boolean archived;

    private GitLabCiPipelineBuilder() {}

    public static GitLabCiPipelineBuilder builder() {
        return new GitLabCiPipelineBuilder();
    }

    public static GitLabCiPipelineBuilder builder(final GitLabCiPipeline from) {
        return new GitLabCiPipelineBuilder()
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
                .beforeSha(from.beforeSha())
                .tag(from.tag())
                .yamlErrors(from.yamlErrors())
                .user(from.user())
                .startedAt(from.startedAt())
                .finishedAt(from.finishedAt())
                .committedAt(from.committedAt())
                .duration(from.duration())
                .queuedDuration(from.queuedDuration())
                .coverage(from.coverage())
                .detailedStatus(from.detailedStatus())
                .archived(from.archived());
    }

    public GitLabCiPipelineBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabCiPipelineBuilder iid(final Long iid) {
        this.iid = iid;
        return this;
    }

    public GitLabCiPipelineBuilder projectId(final Long projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitLabCiPipelineBuilder sha(final String sha) {
        this.sha = sha;
        return this;
    }

    public GitLabCiPipelineBuilder ref(final String ref) {
        this.ref = ref;
        return this;
    }

    public GitLabCiPipelineBuilder status(final GitLabPipelineStatus status) {
        this.status = status;
        return this;
    }

    public GitLabCiPipelineBuilder source(final String source) {
        this.source = source;
        return this;
    }

    public GitLabCiPipelineBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabCiPipelineBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitLabCiPipelineBuilder webUrl(final String webUrl) {
        this.webUrl = webUrl;
        return this;
    }

    public GitLabCiPipelineBuilder beforeSha(final String beforeSha) {
        this.beforeSha = beforeSha;
        return this;
    }

    public GitLabCiPipelineBuilder tag(final Boolean tag) {
        this.tag = tag;
        return this;
    }

    public GitLabCiPipelineBuilder yamlErrors(final String yamlErrors) {
        this.yamlErrors = yamlErrors;
        return this;
    }

    public GitLabCiPipelineBuilder user(final GitLabUserBasic user) {
        this.user = user;
        return this;
    }

    public GitLabCiPipelineBuilder startedAt(final Instant startedAt) {
        this.startedAt = startedAt;
        return this;
    }

    public GitLabCiPipelineBuilder finishedAt(final Instant finishedAt) {
        this.finishedAt = finishedAt;
        return this;
    }

    public GitLabCiPipelineBuilder committedAt(final Instant committedAt) {
        this.committedAt = committedAt;
        return this;
    }

    public GitLabCiPipelineBuilder duration(final Integer duration) {
        this.duration = duration;
        return this;
    }

    public GitLabCiPipelineBuilder queuedDuration(final Integer queuedDuration) {
        this.queuedDuration = queuedDuration;
        return this;
    }

    public GitLabCiPipelineBuilder coverage(final Double coverage) {
        this.coverage = coverage;
        return this;
    }

    public GitLabCiPipelineBuilder detailedStatus(final GitLabDetailedStatusEntity detailedStatus) {
        this.detailedStatus = detailedStatus;
        return this;
    }

    public GitLabCiPipelineBuilder archived(final Boolean archived) {
        this.archived = archived;
        return this;
    }

    public GitLabCiPipeline build() {
        return new GitLabCiPipeline(id, iid, projectId, sha, ref, status, source, createdAt, updatedAt, webUrl, beforeSha, tag, yamlErrors, user, startedAt, finishedAt, committedAt, duration, queuedDuration, coverage, detailedStatus, archived);
    }
}
