package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabCiPipelineBasicBuilder {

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

    private GitLabCiPipelineBasicBuilder() {}

    public static GitLabCiPipelineBasicBuilder builder() {
        return new GitLabCiPipelineBasicBuilder();
    }

    public static GitLabCiPipelineBasicBuilder builder(final GitLabCiPipelineBasic from) {
        return new GitLabCiPipelineBasicBuilder()
                .id(from.id())
                .iid(from.iid())
                .projectId(from.projectId())
                .sha(from.sha())
                .ref(from.ref())
                .status(from.status())
                .source(from.source())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt())
                .webUrl(from.webUrl());
    }

    public GitLabCiPipelineBasicBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabCiPipelineBasicBuilder iid(final Long iid) {
        this.iid = iid;
        return this;
    }

    public GitLabCiPipelineBasicBuilder projectId(final Long projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitLabCiPipelineBasicBuilder sha(final String sha) {
        this.sha = sha;
        return this;
    }

    public GitLabCiPipelineBasicBuilder ref(final String ref) {
        this.ref = ref;
        return this;
    }

    public GitLabCiPipelineBasicBuilder status(final GitLabPipelineStatus status) {
        this.status = status;
        return this;
    }

    public GitLabCiPipelineBasicBuilder source(final String source) {
        this.source = source;
        return this;
    }

    public GitLabCiPipelineBasicBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabCiPipelineBasicBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitLabCiPipelineBasicBuilder webUrl(final String webUrl) {
        this.webUrl = webUrl;
        return this;
    }

    public GitLabCiPipelineBasic build() {
        return new GitLabCiPipelineBasic(id, iid, projectId, sha, ref, status, source, createdAt, updatedAt, webUrl);
    }
}
