package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabBasicGroupDetailsBuilder {

    private Long id;
    private String webUrl;
    private String name;

    private GitLabBasicGroupDetailsBuilder() {}

    public static GitLabBasicGroupDetailsBuilder builder() {
        return new GitLabBasicGroupDetailsBuilder();
    }

    public static GitLabBasicGroupDetailsBuilder builder(final GitLabBasicGroupDetails from) {
        return new GitLabBasicGroupDetailsBuilder()
                .id(from.id())
                .webUrl(from.webUrl())
                .name(from.name());
    }

    public GitLabBasicGroupDetailsBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabBasicGroupDetailsBuilder webUrl(final String webUrl) {
        this.webUrl = webUrl;
        return this;
    }

    public GitLabBasicGroupDetailsBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabBasicGroupDetails build() {
        return new GitLabBasicGroupDetails(id, webUrl, name);
    }
}
