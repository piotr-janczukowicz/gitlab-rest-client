package io.github.piotr_janczukowicz.gitlab.api.mergetrains;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabCiPipelineBasic;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabUserBasic;
import java.time.Instant;

@Generated
public final class GitLabMergeTrainsCarBuilder {

    private Long id;
    private GitLabMergeRequestSimple mergeRequest;
    private GitLabUserBasic user;
    private GitLabCiPipelineBasic pipeline;
    private Instant createdAt;
    private Instant updatedAt;
    private String targetBranch;
    private GitLabMergeTrainsCarStatus status;
    private Instant mergedAt;
    private Integer duration;

    private GitLabMergeTrainsCarBuilder() {}

    public static GitLabMergeTrainsCarBuilder builder() {
        return new GitLabMergeTrainsCarBuilder();
    }

    public static GitLabMergeTrainsCarBuilder builder(final GitLabMergeTrainsCar from) {
        return new GitLabMergeTrainsCarBuilder()
                .id(from.id())
                .mergeRequest(from.mergeRequest())
                .user(from.user())
                .pipeline(from.pipeline())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt())
                .targetBranch(from.targetBranch())
                .status(from.status())
                .mergedAt(from.mergedAt())
                .duration(from.duration());
    }

    public GitLabMergeTrainsCarBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabMergeTrainsCarBuilder mergeRequest(final GitLabMergeRequestSimple mergeRequest) {
        this.mergeRequest = mergeRequest;
        return this;
    }

    public GitLabMergeTrainsCarBuilder user(final GitLabUserBasic user) {
        this.user = user;
        return this;
    }

    public GitLabMergeTrainsCarBuilder pipeline(final GitLabCiPipelineBasic pipeline) {
        this.pipeline = pipeline;
        return this;
    }

    public GitLabMergeTrainsCarBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabMergeTrainsCarBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitLabMergeTrainsCarBuilder targetBranch(final String targetBranch) {
        this.targetBranch = targetBranch;
        return this;
    }

    public GitLabMergeTrainsCarBuilder status(final GitLabMergeTrainsCarStatus status) {
        this.status = status;
        return this;
    }

    public GitLabMergeTrainsCarBuilder mergedAt(final Instant mergedAt) {
        this.mergedAt = mergedAt;
        return this;
    }

    public GitLabMergeTrainsCarBuilder duration(final Integer duration) {
        this.duration = duration;
        return this;
    }

    public GitLabMergeTrainsCar build() {
        return new GitLabMergeTrainsCar(id, mergeRequest, user, pipeline, createdAt, updatedAt, targetBranch, status, mergedAt, duration);
    }
}
