package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabPackagePipelineBuilder {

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
    private GitLabUserBasic user;

    private GitLabPackagePipelineBuilder() {}

    public static GitLabPackagePipelineBuilder builder() {
        return new GitLabPackagePipelineBuilder();
    }

    public static GitLabPackagePipelineBuilder builder(final GitLabPackagePipeline from) {
        return new GitLabPackagePipelineBuilder()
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
                .user(from.user());
    }

    public GitLabPackagePipelineBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabPackagePipelineBuilder iid(final Long iid) {
        this.iid = iid;
        return this;
    }

    public GitLabPackagePipelineBuilder projectId(final Long projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitLabPackagePipelineBuilder sha(final String sha) {
        this.sha = sha;
        return this;
    }

    public GitLabPackagePipelineBuilder ref(final String ref) {
        this.ref = ref;
        return this;
    }

    public GitLabPackagePipelineBuilder status(final GitLabPipelineStatus status) {
        this.status = status;
        return this;
    }

    public GitLabPackagePipelineBuilder source(final String source) {
        this.source = source;
        return this;
    }

    public GitLabPackagePipelineBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabPackagePipelineBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitLabPackagePipelineBuilder webUrl(final String webUrl) {
        this.webUrl = webUrl;
        return this;
    }

    public GitLabPackagePipelineBuilder user(final GitLabUserBasic user) {
        this.user = user;
        return this;
    }

    public GitLabPackagePipeline build() {
        return new GitLabPackagePipeline(id, iid, projectId, sha, ref, status, source, createdAt, updatedAt, webUrl, user);
    }
}
