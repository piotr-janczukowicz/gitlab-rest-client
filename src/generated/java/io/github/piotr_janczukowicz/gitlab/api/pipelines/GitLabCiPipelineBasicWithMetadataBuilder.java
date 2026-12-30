package io.github.piotr_janczukowicz.gitlab.api.pipelines;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabCiPipelineBasicWithMetadataBuilder {

    private Long id;
    private Long iid;
    private Long projectId;
    private String sha;
    private String ref;
    private String status;
    private String source;
    private Instant createdAt;
    private Instant updatedAt;
    private String webUrl;
    private String name;

    private GitLabCiPipelineBasicWithMetadataBuilder() {}

    public static GitLabCiPipelineBasicWithMetadataBuilder builder() {
        return new GitLabCiPipelineBasicWithMetadataBuilder();
    }

    public static GitLabCiPipelineBasicWithMetadataBuilder builder(final GitLabCiPipelineBasicWithMetadata from) {
        return new GitLabCiPipelineBasicWithMetadataBuilder()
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
                .name(from.name());
    }

    public GitLabCiPipelineBasicWithMetadataBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabCiPipelineBasicWithMetadataBuilder iid(final Long iid) {
        this.iid = iid;
        return this;
    }

    public GitLabCiPipelineBasicWithMetadataBuilder projectId(final Long projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitLabCiPipelineBasicWithMetadataBuilder sha(final String sha) {
        this.sha = sha;
        return this;
    }

    public GitLabCiPipelineBasicWithMetadataBuilder ref(final String ref) {
        this.ref = ref;
        return this;
    }

    public GitLabCiPipelineBasicWithMetadataBuilder status(final String status) {
        this.status = status;
        return this;
    }

    public GitLabCiPipelineBasicWithMetadataBuilder source(final String source) {
        this.source = source;
        return this;
    }

    public GitLabCiPipelineBasicWithMetadataBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabCiPipelineBasicWithMetadataBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitLabCiPipelineBasicWithMetadataBuilder webUrl(final String webUrl) {
        this.webUrl = webUrl;
        return this;
    }

    public GitLabCiPipelineBasicWithMetadataBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabCiPipelineBasicWithMetadata build() {
        return new GitLabCiPipelineBasicWithMetadata(id, iid, projectId, sha, ref, status, source, createdAt, updatedAt, webUrl, name);
    }
}
