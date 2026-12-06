package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabPublicGroupDetailsBuilder {

    private Long id;
    private String webUrl;
    private String name;
    private String avatarUrl;
    private String fullName;
    private String fullPath;

    private GitLabPublicGroupDetailsBuilder() {}

    public static GitLabPublicGroupDetailsBuilder builder() {
        return new GitLabPublicGroupDetailsBuilder();
    }

    public static GitLabPublicGroupDetailsBuilder builder(final GitLabPublicGroupDetails from) {
        return new GitLabPublicGroupDetailsBuilder()
                .id(from.id())
                .webUrl(from.webUrl())
                .name(from.name())
                .avatarUrl(from.avatarUrl())
                .fullName(from.fullName())
                .fullPath(from.fullPath());
    }

    public GitLabPublicGroupDetailsBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabPublicGroupDetailsBuilder webUrl(final String webUrl) {
        this.webUrl = webUrl;
        return this;
    }

    public GitLabPublicGroupDetailsBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabPublicGroupDetailsBuilder avatarUrl(final String avatarUrl) {
        this.avatarUrl = avatarUrl;
        return this;
    }

    public GitLabPublicGroupDetailsBuilder fullName(final String fullName) {
        this.fullName = fullName;
        return this;
    }

    public GitLabPublicGroupDetailsBuilder fullPath(final String fullPath) {
        this.fullPath = fullPath;
        return this;
    }

    public GitLabPublicGroupDetails build() {
        return new GitLabPublicGroupDetails(id, webUrl, name, avatarUrl, fullName, fullPath);
    }
}
