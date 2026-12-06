package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectEntityBuilder {

    private Long id;
    private String name;
    private String fullPath;
    private String fullName;
    private String refsUrl;
    private Boolean forked;

    private GitLabProjectEntityBuilder() {}

    public static GitLabProjectEntityBuilder builder() {
        return new GitLabProjectEntityBuilder();
    }

    public static GitLabProjectEntityBuilder builder(final GitLabProjectEntity from) {
        return new GitLabProjectEntityBuilder()
                .id(from.id())
                .name(from.name())
                .fullPath(from.fullPath())
                .fullName(from.fullName())
                .refsUrl(from.refsUrl())
                .forked(from.forked());
    }

    public GitLabProjectEntityBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabProjectEntityBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabProjectEntityBuilder fullPath(final String fullPath) {
        this.fullPath = fullPath;
        return this;
    }

    public GitLabProjectEntityBuilder fullName(final String fullName) {
        this.fullName = fullName;
        return this;
    }

    public GitLabProjectEntityBuilder refsUrl(final String refsUrl) {
        this.refsUrl = refsUrl;
        return this;
    }

    public GitLabProjectEntityBuilder forked(final Boolean forked) {
        this.forked = forked;
        return this;
    }

    public GitLabProjectEntity build() {
        return new GitLabProjectEntity(id, name, fullPath, fullName, refsUrl, forked);
    }
}
