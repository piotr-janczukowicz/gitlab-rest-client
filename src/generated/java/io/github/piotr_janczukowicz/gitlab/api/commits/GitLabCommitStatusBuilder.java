package io.github.piotr_janczukowicz.gitlab.api.commits;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabUserBasic;
import java.time.Instant;

@Generated
public final class GitLabCommitStatusBuilder {

    private Long id;
    private String sha;
    private String ref;
    private String status;
    private String name;
    private String targetUrl;
    private String description;
    private Instant createdAt;
    private Instant startedAt;
    private Instant finishedAt;
    private Boolean allowFailure;
    private Double coverage;
    private Long pipelineId;
    private GitLabUserBasic author;

    private GitLabCommitStatusBuilder() {}

    public static GitLabCommitStatusBuilder builder() {
        return new GitLabCommitStatusBuilder();
    }

    public static GitLabCommitStatusBuilder builder(final GitLabCommitStatus from) {
        return new GitLabCommitStatusBuilder()
                .id(from.id())
                .sha(from.sha())
                .ref(from.ref())
                .status(from.status())
                .name(from.name())
                .targetUrl(from.targetUrl())
                .description(from.description())
                .createdAt(from.createdAt())
                .startedAt(from.startedAt())
                .finishedAt(from.finishedAt())
                .allowFailure(from.allowFailure())
                .coverage(from.coverage())
                .pipelineId(from.pipelineId())
                .author(from.author());
    }

    public GitLabCommitStatusBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabCommitStatusBuilder sha(final String sha) {
        this.sha = sha;
        return this;
    }

    public GitLabCommitStatusBuilder ref(final String ref) {
        this.ref = ref;
        return this;
    }

    public GitLabCommitStatusBuilder status(final String status) {
        this.status = status;
        return this;
    }

    public GitLabCommitStatusBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabCommitStatusBuilder targetUrl(final String targetUrl) {
        this.targetUrl = targetUrl;
        return this;
    }

    public GitLabCommitStatusBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabCommitStatusBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabCommitStatusBuilder startedAt(final Instant startedAt) {
        this.startedAt = startedAt;
        return this;
    }

    public GitLabCommitStatusBuilder finishedAt(final Instant finishedAt) {
        this.finishedAt = finishedAt;
        return this;
    }

    public GitLabCommitStatusBuilder allowFailure(final Boolean allowFailure) {
        this.allowFailure = allowFailure;
        return this;
    }

    public GitLabCommitStatusBuilder coverage(final Double coverage) {
        this.coverage = coverage;
        return this;
    }

    public GitLabCommitStatusBuilder pipelineId(final Long pipelineId) {
        this.pipelineId = pipelineId;
        return this;
    }

    public GitLabCommitStatusBuilder author(final GitLabUserBasic author) {
        this.author = author;
        return this;
    }

    public GitLabCommitStatus build() {
        return new GitLabCommitStatus(id, sha, ref, status, name, targetUrl, description, createdAt, startedAt, finishedAt, allowFailure, coverage, pipelineId, author);
    }
}
