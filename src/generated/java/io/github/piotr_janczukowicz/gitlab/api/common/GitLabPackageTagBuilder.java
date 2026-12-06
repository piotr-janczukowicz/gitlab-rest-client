package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabPackageTagBuilder {

    private Long id;
    private Long packageId;
    private String name;
    private Instant createdAt;
    private Instant updatedAt;
    private Long projectId;

    private GitLabPackageTagBuilder() {}

    public static GitLabPackageTagBuilder builder() {
        return new GitLabPackageTagBuilder();
    }

    public static GitLabPackageTagBuilder builder(final GitLabPackageTag from) {
        return new GitLabPackageTagBuilder()
                .id(from.id())
                .packageId(from.packageId())
                .name(from.name())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt())
                .projectId(from.projectId());
    }

    public GitLabPackageTagBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabPackageTagBuilder packageId(final Long packageId) {
        this.packageId = packageId;
        return this;
    }

    public GitLabPackageTagBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabPackageTagBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabPackageTagBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitLabPackageTagBuilder projectId(final Long projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitLabPackageTag build() {
        return new GitLabPackageTag(id, packageId, name, createdAt, updatedAt, projectId);
    }
}
