package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabNugetPackagesMetadataBuilder {

    private Integer count;
    private List<GitLabNugetPackagesMetadataItem> items;

    private GitLabNugetPackagesMetadataBuilder() {}

    public static GitLabNugetPackagesMetadataBuilder builder() {
        return new GitLabNugetPackagesMetadataBuilder();
    }

    public static GitLabNugetPackagesMetadataBuilder builder(final GitLabNugetPackagesMetadata from) {
        return new GitLabNugetPackagesMetadataBuilder()
                .count(from.count())
                .items(from.items());
    }

    public GitLabNugetPackagesMetadataBuilder count(final Integer count) {
        this.count = count;
        return this;
    }

    public GitLabNugetPackagesMetadataBuilder items(final List<GitLabNugetPackagesMetadataItem> items) {
        this.items = items;
        return this;
    }

    public GitLabNugetPackagesMetadata build() {
        return new GitLabNugetPackagesMetadata(count, items);
    }
}
