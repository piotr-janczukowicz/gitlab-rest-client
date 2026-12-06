package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitLabPackageVersionBuilder {

    private Long id;
    private String version;
    private Instant createdAt;
    private List<GitLabPackageVersionTag> tags;
    private GitLabPackagePipeline pipeline;

    private GitLabPackageVersionBuilder() {}

    public static GitLabPackageVersionBuilder builder() {
        return new GitLabPackageVersionBuilder();
    }

    public static GitLabPackageVersionBuilder builder(final GitLabPackageVersion from) {
        return new GitLabPackageVersionBuilder()
                .id(from.id())
                .version(from.version())
                .createdAt(from.createdAt())
                .tags(from.tags())
                .pipeline(from.pipeline());
    }

    public GitLabPackageVersionBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabPackageVersionBuilder version(final String version) {
        this.version = version;
        return this;
    }

    public GitLabPackageVersionBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabPackageVersionBuilder tags(final List<GitLabPackageVersionTag> tags) {
        this.tags = tags;
        return this;
    }

    public GitLabPackageVersionBuilder pipeline(final GitLabPackagePipeline pipeline) {
        this.pipeline = pipeline;
        return this;
    }

    public GitLabPackageVersion build() {
        return new GitLabPackageVersion(id, version, createdAt, tags, pipeline);
    }
}
