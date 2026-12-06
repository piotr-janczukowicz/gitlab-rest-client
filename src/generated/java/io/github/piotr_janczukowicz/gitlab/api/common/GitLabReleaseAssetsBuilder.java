package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabReleaseAssetsBuilder {

    private Integer count;
    private List<GitLabReleaseSource> sources;
    private List<GitLabReleaseLink> links;

    private GitLabReleaseAssetsBuilder() {}

    public static GitLabReleaseAssetsBuilder builder() {
        return new GitLabReleaseAssetsBuilder();
    }

    public static GitLabReleaseAssetsBuilder builder(final GitLabReleaseAssets from) {
        return new GitLabReleaseAssetsBuilder()
                .count(from.count())
                .sources(from.sources())
                .links(from.links());
    }

    public GitLabReleaseAssetsBuilder count(final Integer count) {
        this.count = count;
        return this;
    }

    public GitLabReleaseAssetsBuilder sources(final List<GitLabReleaseSource> sources) {
        this.sources = sources;
        return this;
    }

    public GitLabReleaseAssetsBuilder links(final List<GitLabReleaseLink> links) {
        this.links = links;
        return this;
    }

    public GitLabReleaseAssets build() {
        return new GitLabReleaseAssets(count, sources, links);
    }
}
