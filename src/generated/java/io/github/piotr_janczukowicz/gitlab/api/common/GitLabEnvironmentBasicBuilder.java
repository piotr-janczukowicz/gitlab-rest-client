package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabEnvironmentBasicBuilder {

    private Long id;
    private String name;
    private String slug;
    private String externalUrl;
    private Instant createdAt;
    private Instant updatedAt;

    private GitLabEnvironmentBasicBuilder() {}

    public static GitLabEnvironmentBasicBuilder builder() {
        return new GitLabEnvironmentBasicBuilder();
    }

    public static GitLabEnvironmentBasicBuilder builder(final GitLabEnvironmentBasic from) {
        return new GitLabEnvironmentBasicBuilder()
                .id(from.id())
                .name(from.name())
                .slug(from.slug())
                .externalUrl(from.externalUrl())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt());
    }

    public GitLabEnvironmentBasicBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabEnvironmentBasicBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabEnvironmentBasicBuilder slug(final String slug) {
        this.slug = slug;
        return this;
    }

    public GitLabEnvironmentBasicBuilder externalUrl(final String externalUrl) {
        this.externalUrl = externalUrl;
        return this;
    }

    public GitLabEnvironmentBasicBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabEnvironmentBasicBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitLabEnvironmentBasic build() {
        return new GitLabEnvironmentBasic(id, name, slug, externalUrl, createdAt, updatedAt);
    }
}
