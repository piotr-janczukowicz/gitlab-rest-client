package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabNugetPackagesMetadataItemBuilder {

    private String atId;
    private String lower;
    private String upper;
    private Integer count;
    private List<GitLabNugetPackageMetadata> items;

    private GitLabNugetPackagesMetadataItemBuilder() {}

    public static GitLabNugetPackagesMetadataItemBuilder builder() {
        return new GitLabNugetPackagesMetadataItemBuilder();
    }

    public static GitLabNugetPackagesMetadataItemBuilder builder(final GitLabNugetPackagesMetadataItem from) {
        return new GitLabNugetPackagesMetadataItemBuilder()
                .atId(from.atId())
                .lower(from.lower())
                .upper(from.upper())
                .count(from.count())
                .items(from.items());
    }

    public GitLabNugetPackagesMetadataItemBuilder atId(final String atId) {
        this.atId = atId;
        return this;
    }

    public GitLabNugetPackagesMetadataItemBuilder lower(final String lower) {
        this.lower = lower;
        return this;
    }

    public GitLabNugetPackagesMetadataItemBuilder upper(final String upper) {
        this.upper = upper;
        return this;
    }

    public GitLabNugetPackagesMetadataItemBuilder count(final Integer count) {
        this.count = count;
        return this;
    }

    public GitLabNugetPackagesMetadataItemBuilder items(final List<GitLabNugetPackageMetadata> items) {
        this.items = items;
        return this;
    }

    public GitLabNugetPackagesMetadataItem build() {
        return new GitLabNugetPackagesMetadataItem(atId, lower, upper, count, items);
    }
}
