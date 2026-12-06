package io.github.piotr_janczukowicz.gitlab.api.pipelines;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabDetailedStatusEntity;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabPipelineStatus;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabUserBasic;
import java.time.Instant;

@Generated
public final class GitLabCiPipelineWithMetadataBuilder {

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
    private String coverage;
    private GitLabDetailedStatusEntity detailedStatus;
    private Boolean archived;
    private String name;

    private GitLabCiPipelineWithMetadataBuilder() {}

    public static GitLabCiPipelineWithMetadataBuilder builder() {
        return new GitLabCiPipelineWithMetadataBuilder();
    }

    public static GitLabCiPipelineWithMetadataBuilder builder(final GitLabCiPipelineWithMetadata from) {
        return new GitLabCiPipelineWithMetadataBuilder()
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
                .archived(from.archived())
                .name(from.name());
    }

    public GitLabCiPipelineWithMetadataBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabCiPipelineWithMetadataBuilder iid(final Long iid) {
        this.iid = iid;
        return this;
    }

    public GitLabCiPipelineWithMetadataBuilder projectId(final Long projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitLabCiPipelineWithMetadataBuilder sha(final String sha) {
        this.sha = sha;
        return this;
    }

    public GitLabCiPipelineWithMetadataBuilder ref(final String ref) {
        this.ref = ref;
        return this;
    }

    public GitLabCiPipelineWithMetadataBuilder status(final GitLabPipelineStatus status) {
        this.status = status;
        return this;
    }

    public GitLabCiPipelineWithMetadataBuilder source(final String source) {
        this.source = source;
        return this;
    }

    public GitLabCiPipelineWithMetadataBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabCiPipelineWithMetadataBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitLabCiPipelineWithMetadataBuilder webUrl(final String webUrl) {
        this.webUrl = webUrl;
        return this;
    }

    public GitLabCiPipelineWithMetadataBuilder beforeSha(final String beforeSha) {
        this.beforeSha = beforeSha;
        return this;
    }

    public GitLabCiPipelineWithMetadataBuilder tag(final Boolean tag) {
        this.tag = tag;
        return this;
    }

    public GitLabCiPipelineWithMetadataBuilder yamlErrors(final String yamlErrors) {
        this.yamlErrors = yamlErrors;
        return this;
    }

    public GitLabCiPipelineWithMetadataBuilder user(final GitLabUserBasic user) {
        this.user = user;
        return this;
    }

    public GitLabCiPipelineWithMetadataBuilder startedAt(final Instant startedAt) {
        this.startedAt = startedAt;
        return this;
    }

    public GitLabCiPipelineWithMetadataBuilder finishedAt(final Instant finishedAt) {
        this.finishedAt = finishedAt;
        return this;
    }

    public GitLabCiPipelineWithMetadataBuilder committedAt(final Instant committedAt) {
        this.committedAt = committedAt;
        return this;
    }

    public GitLabCiPipelineWithMetadataBuilder duration(final Integer duration) {
        this.duration = duration;
        return this;
    }

    public GitLabCiPipelineWithMetadataBuilder queuedDuration(final Integer queuedDuration) {
        this.queuedDuration = queuedDuration;
        return this;
    }

    public GitLabCiPipelineWithMetadataBuilder coverage(final String coverage) {
        this.coverage = coverage;
        return this;
    }

    public GitLabCiPipelineWithMetadataBuilder detailedStatus(final GitLabDetailedStatusEntity detailedStatus) {
        this.detailedStatus = detailedStatus;
        return this;
    }

    public GitLabCiPipelineWithMetadataBuilder archived(final Boolean archived) {
        this.archived = archived;
        return this;
    }

    public GitLabCiPipelineWithMetadataBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabCiPipelineWithMetadata build() {
        return new GitLabCiPipelineWithMetadata(id, iid, projectId, sha, ref, status, source, createdAt, updatedAt, webUrl, beforeSha, tag, yamlErrors, user, startedAt, finishedAt, committedAt, duration, queuedDuration, coverage, detailedStatus, archived, name);
    }
}
