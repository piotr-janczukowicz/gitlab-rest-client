package io.github.piotr_janczukowicz.gitlab.api.pipelines;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabCiPipelineBasic;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabCommit;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabUser;
import java.time.Instant;

@Generated
public final class GitLabCiBridgeBuilder {

    private Long id;
    private String status;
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
    private GitLabCiBridgeProject project;
    private GitLabCiPipelineBasic downstreamPipeline;

    private GitLabCiBridgeBuilder() {}

    public static GitLabCiBridgeBuilder builder() {
        return new GitLabCiBridgeBuilder();
    }

    public static GitLabCiBridgeBuilder builder(final GitLabCiBridge from) {
        return new GitLabCiBridgeBuilder()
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
                .downstreamPipeline(from.downstreamPipeline());
    }

    public GitLabCiBridgeBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabCiBridgeBuilder status(final String status) {
        this.status = status;
        return this;
    }

    public GitLabCiBridgeBuilder stage(final String stage) {
        this.stage = stage;
        return this;
    }

    public GitLabCiBridgeBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabCiBridgeBuilder ref(final String ref) {
        this.ref = ref;
        return this;
    }

    public GitLabCiBridgeBuilder tag(final Boolean tag) {
        this.tag = tag;
        return this;
    }

    public GitLabCiBridgeBuilder coverage(final Double coverage) {
        this.coverage = coverage;
        return this;
    }

    public GitLabCiBridgeBuilder allowFailure(final Boolean allowFailure) {
        this.allowFailure = allowFailure;
        return this;
    }

    public GitLabCiBridgeBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabCiBridgeBuilder startedAt(final Instant startedAt) {
        this.startedAt = startedAt;
        return this;
    }

    public GitLabCiBridgeBuilder finishedAt(final Instant finishedAt) {
        this.finishedAt = finishedAt;
        return this;
    }

    public GitLabCiBridgeBuilder erasedAt(final Instant erasedAt) {
        this.erasedAt = erasedAt;
        return this;
    }

    public GitLabCiBridgeBuilder duration(final Double duration) {
        this.duration = duration;
        return this;
    }

    public GitLabCiBridgeBuilder queuedDuration(final Double queuedDuration) {
        this.queuedDuration = queuedDuration;
        return this;
    }

    public GitLabCiBridgeBuilder user(final GitLabUser user) {
        this.user = user;
        return this;
    }

    public GitLabCiBridgeBuilder commit(final GitLabCommit commit) {
        this.commit = commit;
        return this;
    }

    public GitLabCiBridgeBuilder pipeline(final GitLabCiPipelineBasic pipeline) {
        this.pipeline = pipeline;
        return this;
    }

    public GitLabCiBridgeBuilder failureReason(final String failureReason) {
        this.failureReason = failureReason;
        return this;
    }

    public GitLabCiBridgeBuilder webUrl(final String webUrl) {
        this.webUrl = webUrl;
        return this;
    }

    public GitLabCiBridgeBuilder project(final GitLabCiBridgeProject project) {
        this.project = project;
        return this;
    }

    public GitLabCiBridgeBuilder downstreamPipeline(final GitLabCiPipelineBasic downstreamPipeline) {
        this.downstreamPipeline = downstreamPipeline;
        return this;
    }

    public GitLabCiBridge build() {
        return new GitLabCiBridge(id, status, stage, name, ref, tag, coverage, allowFailure, createdAt, startedAt, finishedAt, erasedAt, duration, queuedDuration, user, commit, pipeline, failureReason, webUrl, project, downstreamPipeline);
    }
}
