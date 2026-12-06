package io.github.piotr_janczukowicz.gitlab.api.runners;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabCiPipelineBasic;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabCommit;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabJobStatus;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabProjectIdentity;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabUser;
import java.time.Instant;

@Generated
public final class GitLabCiJobBasicWithProjectBuilder {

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
    private GitLabProjectIdentity project;

    private GitLabCiJobBasicWithProjectBuilder() {}

    public static GitLabCiJobBasicWithProjectBuilder builder() {
        return new GitLabCiJobBasicWithProjectBuilder();
    }

    public static GitLabCiJobBasicWithProjectBuilder builder(final GitLabCiJobBasicWithProject from) {
        return new GitLabCiJobBasicWithProjectBuilder()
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
                .project(from.project());
    }

    public GitLabCiJobBasicWithProjectBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabCiJobBasicWithProjectBuilder status(final GitLabJobStatus status) {
        this.status = status;
        return this;
    }

    public GitLabCiJobBasicWithProjectBuilder stage(final String stage) {
        this.stage = stage;
        return this;
    }

    public GitLabCiJobBasicWithProjectBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabCiJobBasicWithProjectBuilder ref(final String ref) {
        this.ref = ref;
        return this;
    }

    public GitLabCiJobBasicWithProjectBuilder tag(final Boolean tag) {
        this.tag = tag;
        return this;
    }

    public GitLabCiJobBasicWithProjectBuilder coverage(final Double coverage) {
        this.coverage = coverage;
        return this;
    }

    public GitLabCiJobBasicWithProjectBuilder allowFailure(final Boolean allowFailure) {
        this.allowFailure = allowFailure;
        return this;
    }

    public GitLabCiJobBasicWithProjectBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabCiJobBasicWithProjectBuilder startedAt(final Instant startedAt) {
        this.startedAt = startedAt;
        return this;
    }

    public GitLabCiJobBasicWithProjectBuilder finishedAt(final Instant finishedAt) {
        this.finishedAt = finishedAt;
        return this;
    }

    public GitLabCiJobBasicWithProjectBuilder erasedAt(final Instant erasedAt) {
        this.erasedAt = erasedAt;
        return this;
    }

    public GitLabCiJobBasicWithProjectBuilder duration(final Double duration) {
        this.duration = duration;
        return this;
    }

    public GitLabCiJobBasicWithProjectBuilder queuedDuration(final Double queuedDuration) {
        this.queuedDuration = queuedDuration;
        return this;
    }

    public GitLabCiJobBasicWithProjectBuilder user(final GitLabUser user) {
        this.user = user;
        return this;
    }

    public GitLabCiJobBasicWithProjectBuilder commit(final GitLabCommit commit) {
        this.commit = commit;
        return this;
    }

    public GitLabCiJobBasicWithProjectBuilder pipeline(final GitLabCiPipelineBasic pipeline) {
        this.pipeline = pipeline;
        return this;
    }

    public GitLabCiJobBasicWithProjectBuilder failureReason(final String failureReason) {
        this.failureReason = failureReason;
        return this;
    }

    public GitLabCiJobBasicWithProjectBuilder webUrl(final String webUrl) {
        this.webUrl = webUrl;
        return this;
    }

    public GitLabCiJobBasicWithProjectBuilder project(final GitLabProjectIdentity project) {
        this.project = project;
        return this;
    }

    public GitLabCiJobBasicWithProject build() {
        return new GitLabCiJobBasicWithProject(id, status, stage, name, ref, tag, coverage, allowFailure, createdAt, startedAt, finishedAt, erasedAt, duration, queuedDuration, user, commit, pipeline, failureReason, webUrl, project);
    }
}
