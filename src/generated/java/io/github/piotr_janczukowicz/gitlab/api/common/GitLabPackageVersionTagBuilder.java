package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabPackageVersionTagBuilder {

    private Long id;
    private Long packageId;
    private String name;
    private Instant createdAt;
    private Instant updatedAt;
    private Long projectId;

    private GitLabPackageVersionTagBuilder() {}

    public static GitLabPackageVersionTagBuilder builder() {
        return new GitLabPackageVersionTagBuilder();
    }

    public static GitLabPackageVersionTagBuilder builder(final GitLabPackageVersionTag from) {
        return new GitLabPackageVersionTagBuilder()
                .id(from.id())
                .packageId(from.packageId())
                .name(from.name())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt())
                .projectId(from.projectId());
    }

    public GitLabPackageVersionTagBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabPackageVersionTagBuilder packageId(final Long packageId) {
        this.packageId = packageId;
        return this;
    }

    public GitLabPackageVersionTagBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabPackageVersionTagBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabPackageVersionTagBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitLabPackageVersionTagBuilder projectId(final Long projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitLabPackageVersionTag build() {
        return new GitLabPackageVersionTag(id, packageId, name, createdAt, updatedAt, projectId);
    }
}
