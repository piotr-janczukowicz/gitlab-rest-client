package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabNugetSearchResultVersionBuilder {

    private String atId;
    private String version;
    private Integer downloads;

    private GitLabNugetSearchResultVersionBuilder() {}

    public static GitLabNugetSearchResultVersionBuilder builder() {
        return new GitLabNugetSearchResultVersionBuilder();
    }

    public static GitLabNugetSearchResultVersionBuilder builder(final GitLabNugetSearchResultVersion from) {
        return new GitLabNugetSearchResultVersionBuilder()
                .atId(from.atId())
                .version(from.version())
                .downloads(from.downloads());
    }

    public GitLabNugetSearchResultVersionBuilder atId(final String atId) {
        this.atId = atId;
        return this;
    }

    public GitLabNugetSearchResultVersionBuilder version(final String version) {
        this.version = version;
        return this;
    }

    public GitLabNugetSearchResultVersionBuilder downloads(final Integer downloads) {
        this.downloads = downloads;
        return this;
    }

    public GitLabNugetSearchResultVersion build() {
        return new GitLabNugetSearchResultVersion(atId, version, downloads);
    }
}
