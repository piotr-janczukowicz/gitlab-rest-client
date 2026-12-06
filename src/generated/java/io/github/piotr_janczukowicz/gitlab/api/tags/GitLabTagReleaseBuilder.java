package io.github.piotr_janczukowicz.gitlab.api.tags;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabTagReleaseBuilder {

    private String tagName;
    private String description;

    private GitLabTagReleaseBuilder() {}

    public static GitLabTagReleaseBuilder builder() {
        return new GitLabTagReleaseBuilder();
    }

    public static GitLabTagReleaseBuilder builder(final GitLabTagRelease from) {
        return new GitLabTagReleaseBuilder()
                .tagName(from.tagName())
                .description(from.description());
    }

    public GitLabTagReleaseBuilder tagName(final String tagName) {
        this.tagName = tagName;
        return this;
    }

    public GitLabTagReleaseBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabTagRelease build() {
        return new GitLabTagRelease(tagName, description);
    }
}
