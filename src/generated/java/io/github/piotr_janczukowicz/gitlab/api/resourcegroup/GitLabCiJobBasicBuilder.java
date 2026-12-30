package io.github.piotr_janczukowicz.gitlab.api.resourcegroup;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabCiPipelineBasic;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabCommit;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabJobStatus;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabUser;
import java.time.Instant;

@Generated
public final class GitLabCiJobBasicBuilder {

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
    private GitLabCiJobBasicProject project;

    private GitLabCiJobBasicBuilder() {}

    public static GitLabCiJobBasicBuilder builder() {
        return new GitLabCiJobBasicBuilder();
    }

    public static GitLabCiJobBasicBuilder builder(final GitLabCiJobBasic from) {
        return new GitLabCiJobBasicBuilder()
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

    public GitLabCiJobBasicBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabCiJobBasicBuilder status(final GitLabJobStatus status) {
        this.status = status;
        return this;
    }

    public GitLabCiJobBasicBuilder stage(final String stage) {
        this.stage = stage;
        return this;
    }

    public GitLabCiJobBasicBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabCiJobBasicBuilder ref(final String ref) {
        this.ref = ref;
        return this;
    }

    public GitLabCiJobBasicBuilder tag(final Boolean tag) {
        this.tag = tag;
        return this;
    }

    public GitLabCiJobBasicBuilder coverage(final Double coverage) {
        this.coverage = coverage;
        return this;
    }

    public GitLabCiJobBasicBuilder allowFailure(final Boolean allowFailure) {
        this.allowFailure = allowFailure;
        return this;
    }

    public GitLabCiJobBasicBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabCiJobBasicBuilder startedAt(final Instant startedAt) {
        this.startedAt = startedAt;
        return this;
    }

    public GitLabCiJobBasicBuilder finishedAt(final Instant finishedAt) {
        this.finishedAt = finishedAt;
        return this;
    }

    public GitLabCiJobBasicBuilder erasedAt(final Instant erasedAt) {
        this.erasedAt = erasedAt;
        return this;
    }

    public GitLabCiJobBasicBuilder duration(final Double duration) {
        this.duration = duration;
        return this;
    }

    public GitLabCiJobBasicBuilder queuedDuration(final Double queuedDuration) {
        this.queuedDuration = queuedDuration;
        return this;
    }

    public GitLabCiJobBasicBuilder user(final GitLabUser user) {
        this.user = user;
        return this;
    }

    public GitLabCiJobBasicBuilder commit(final GitLabCommit commit) {
        this.commit = commit;
        return this;
    }

    public GitLabCiJobBasicBuilder pipeline(final GitLabCiPipelineBasic pipeline) {
        this.pipeline = pipeline;
        return this;
    }

    public GitLabCiJobBasicBuilder failureReason(final String failureReason) {
        this.failureReason = failureReason;
        return this;
    }

    public GitLabCiJobBasicBuilder webUrl(final String webUrl) {
        this.webUrl = webUrl;
        return this;
    }

    public GitLabCiJobBasicBuilder project(final GitLabCiJobBasicProject project) {
        this.project = project;
        return this;
    }

    public GitLabCiJobBasic build() {
        return new GitLabCiJobBasic(id, status, stage, name, ref, tag, coverage, allowFailure, createdAt, startedAt, finishedAt, erasedAt, duration, queuedDuration, user, commit, pipeline, failureReason, webUrl, project);
    }
}
