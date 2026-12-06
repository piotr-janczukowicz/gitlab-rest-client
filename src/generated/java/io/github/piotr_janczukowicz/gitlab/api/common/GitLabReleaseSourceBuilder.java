package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabReleaseSourceBuilder {

    private String format;
    private String url;

    private GitLabReleaseSourceBuilder() {}

    public static GitLabReleaseSourceBuilder builder() {
        return new GitLabReleaseSourceBuilder();
    }

    public static GitLabReleaseSourceBuilder builder(final GitLabReleaseSource from) {
        return new GitLabReleaseSourceBuilder()
                .format(from.format())
                .url(from.url());
    }

    public GitLabReleaseSourceBuilder format(final String format) {
        this.format = format;
        return this;
    }

    public GitLabReleaseSourceBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitLabReleaseSource build() {
        return new GitLabReleaseSource(format, url);
    }
}
