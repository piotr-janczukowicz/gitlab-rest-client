package io.github.piotr_janczukowicz.gitlab.api.topics;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectTopicBuilder {

    private Long id;
    private String name;
    private String title;
    private String description;
    private Integer totalProjectsCount;
    private Long organizationId;
    private String avatarUrl;

    private GitLabProjectTopicBuilder() {}

    public static GitLabProjectTopicBuilder builder() {
        return new GitLabProjectTopicBuilder();
    }

    public static GitLabProjectTopicBuilder builder(final GitLabProjectTopic from) {
        return new GitLabProjectTopicBuilder()
                .id(from.id())
                .name(from.name())
                .title(from.title())
                .description(from.description())
                .totalProjectsCount(from.totalProjectsCount())
                .organizationId(from.organizationId())
                .avatarUrl(from.avatarUrl());
    }

    public GitLabProjectTopicBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabProjectTopicBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabProjectTopicBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitLabProjectTopicBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabProjectTopicBuilder totalProjectsCount(final Integer totalProjectsCount) {
        this.totalProjectsCount = totalProjectsCount;
        return this;
    }

    public GitLabProjectTopicBuilder organizationId(final Long organizationId) {
        this.organizationId = organizationId;
        return this;
    }

    public GitLabProjectTopicBuilder avatarUrl(final String avatarUrl) {
        this.avatarUrl = avatarUrl;
        return this;
    }

    public GitLabProjectTopic build() {
        return new GitLabProjectTopic(id, name, title, description, totalProjectsCount, organizationId, avatarUrl);
    }
}
