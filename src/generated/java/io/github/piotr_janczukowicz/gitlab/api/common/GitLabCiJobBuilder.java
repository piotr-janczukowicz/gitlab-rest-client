package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitLabCiJobBuilder {

    private Long id;
    private GitLabJobStatus status;
    private String stage;
    private String name;
    private String ref;
    private Boolean tag;
    private Double coverage;
    private Boolean allowFailure;
    private Instant createdAt;
    private Instant startedAt;
    private Instant finishedAt;
    private Instant erasedAt;
    private Double duration;
    private Double queuedDuration;
    private GitLabUser user;
    private GitLabCommit commit;
    private GitLabCiPipelineBasic pipeline;
    private String failureReason;
    private String webUrl;
    private GitLabCiJobProject project;
    private GitLabCiJobArtifactFile artifactsFile;
    private List<GitLabCiJobArtifact> artifacts;
    private GitLabCiRunner runner;
    private GitLabCiRunnerManager runnerManager;
    private Instant artifactsExpireAt;
    private Boolean archived;
    private List<String> tagList;

    private GitLabCiJobBuilder() {}

    public static GitLabCiJobBuilder builder() {
        return new GitLabCiJobBuilder();
    }

    public static GitLabCiJobBuilder builder(final GitLabCiJob from) {
        return new GitLabCiJobBuilder()
                .id(from.id())
                .status(from.status())
                .stage(from.stage())
                .name(from.name())
                .ref(from.ref())
                .tag(from.tag())
                .coverage(from.coverage())
                .allowFailure(from.allowFailure())
                .createdAt(from.createdAt())
                .startedAt(from.startedAt())
                .finishedAt(from.finishedAt())
                .erasedAt(from.erasedAt())
                .duration(from.duration())
                .queuedDuration(from.queuedDuration())
                .user(from.user())
                .commit(from.commit())
                .pipeline(from.pipeline())
                .failureReason(from.failureReason())
                .webUrl(from.webUrl())
                .project(from.project())
                .artifactsFile(from.artifactsFile())
                .artifacts(from.artifacts())
                .runner(from.runner())
                .runnerManager(from.runnerManager())
                .artifactsExpireAt(from.artifactsExpireAt())
                .archived(from.archived())
                .tagList(from.tagList());
    }

    public GitLabCiJobBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabCiJobBuilder status(final GitLabJobStatus status) {
        this.status = status;
        return this;
    }

    public GitLabCiJobBuilder stage(final String stage) {
        this.stage = stage;
        return this;
    }

    public GitLabCiJobBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabCiJobBuilder ref(final String ref) {
        this.ref = ref;
        return this;
    }

    public GitLabCiJobBuilder tag(final Boolean tag) {
        this.tag = tag;
        return this;
    }

    public GitLabCiJobBuilder coverage(final Double coverage) {
        this.coverage = coverage;
        return this;
    }

    public GitLabCiJobBuilder allowFailure(final Boolean allowFailure) {
        this.allowFailure = allowFailure;
        return this;
    }

    public GitLabCiJobBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabCiJobBuilder startedAt(final Instant startedAt) {
        this.startedAt = startedAt;
        return this;
    }

    public GitLabCiJobBuilder finishedAt(final Instant finishedAt) {
        this.finishedAt = finishedAt;
        return this;
    }

    public GitLabCiJobBuilder erasedAt(final Instant erasedAt) {
        this.erasedAt = erasedAt;
        return this;
    }

    public GitLabCiJobBuilder duration(final Double duration) {
        this.duration = duration;
        return this;
    }

    public GitLabCiJobBuilder queuedDuration(final Double queuedDuration) {
        this.queuedDuration = queuedDuration;
        return this;
    }

    public GitLabCiJobBuilder user(final GitLabUser user) {
        this.user = user;
        return this;
    }

    public GitLabCiJobBuilder commit(final GitLabCommit commit) {
        this.commit = commit;
        return this;
    }

    public GitLabCiJobBuilder pipeline(final GitLabCiPipelineBasic pipeline) {
        this.pipeline = pipeline;
        return this;
    }

    public GitLabCiJobBuilder failureReason(final String failureReason) {
        this.failureReason = failureReason;
        return this;
    }

    public GitLabCiJobBuilder webUrl(final String webUrl) {
        this.webUrl = webUrl;
        return this;
    }

    public GitLabCiJobBuilder project(final GitLabCiJobProject project) {
        this.project = project;
        return this;
    }

    public GitLabCiJobBuilder artifactsFile(final GitLabCiJobArtifactFile artifactsFile) {
        this.artifactsFile = artifactsFile;
        return this;
    }

    public GitLabCiJobBuilder artifacts(final List<GitLabCiJobArtifact> artifacts) {
        this.artifacts = artifacts;
        return this;
    }

    public GitLabCiJobBuilder runner(final GitLabCiRunner runner) {
        this.runner = runner;
        return this;
    }

    public GitLabCiJobBuilder runnerManager(final GitLabCiRunnerManager runnerManager) {
        this.runnerManager = runnerManager;
        return this;
    }

    public GitLabCiJobBuilder artifactsExpireAt(final Instant artifactsExpireAt) {
        this.artifactsExpireAt = artifactsExpireAt;
        return this;
    }

    public GitLabCiJobBuilder archived(final Boolean archived) {
        this.archived = archived;
        return this;
    }

    public GitLabCiJobBuilder tagList(final List<String> tagList) {
        this.tagList = tagList;
        return this;
    }

    public GitLabCiJob build() {
        return new GitLabCiJob(id, status, stage, name, ref, tag, coverage, allowFailure, createdAt, startedAt, finishedAt, erasedAt, duration, queuedDuration, user, commit, pipeline, failureReason, webUrl, project, artifactsFile, artifacts, runner, runnerManager, artifactsExpireAt, archived, tagList);
    }
}
