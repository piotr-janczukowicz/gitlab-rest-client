package io.github.piotr_janczukowicz.gitlab.api.organizations;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabOrganizationBuilder {

    private Long id;
    private String uuid;
    private String name;
    private String path;
    private String description;
    private String visibility;
    private Instant createdAt;
    private Instant updatedAt;
    private String webUrl;
    private String avatarUrl;

    private GitLabOrganizationBuilder() {}

    public static GitLabOrganizationBuilder builder() {
        return new GitLabOrganizationBuilder();
    }

    public static GitLabOrganizationBuilder builder(final GitLabOrganization from) {
        return new GitLabOrganizationBuilder()
                .id(from.id())
                .uuid(from.uuid())
                .name(from.name())
                .path(from.path())
                .description(from.description())
                .visibility(from.visibility())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt())
                .webUrl(from.webUrl())
                .avatarUrl(from.avatarUrl());
    }

    public GitLabOrganizationBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabOrganizationBuilder uuid(final String uuid) {
        this.uuid = uuid;
        return this;
    }

    public GitLabOrganizationBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabOrganizationBuilder path(final String path) {
        this.path = path;
        return this;
    }

    public GitLabOrganizationBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabOrganizationBuilder visibility(final String visibility) {
        this.visibility = visibility;
        return this;
    }

    public GitLabOrganizationBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabOrganizationBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitLabOrganizationBuilder webUrl(final String webUrl) {
        this.webUrl = webUrl;
        return this;
    }

    public GitLabOrganizationBuilder avatarUrl(final String avatarUrl) {
        this.avatarUrl = avatarUrl;
        return this;
    }

    public GitLabOrganization build() {
        return new GitLabOrganization(id, uuid, name, path, description, visibility, createdAt, updatedAt, webUrl, avatarUrl);
    }
}
