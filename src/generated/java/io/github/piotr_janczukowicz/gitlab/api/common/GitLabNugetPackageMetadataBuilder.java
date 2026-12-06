package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabNugetPackageMetadataBuilder {

    private String atId;
    private String packageContent;
    private GitLabNugetPackageMetadataCatalogEntry catalogEntry;

    private GitLabNugetPackageMetadataBuilder() {}

    public static GitLabNugetPackageMetadataBuilder builder() {
        return new GitLabNugetPackageMetadataBuilder();
    }

    public static GitLabNugetPackageMetadataBuilder builder(final GitLabNugetPackageMetadata from) {
        return new GitLabNugetPackageMetadataBuilder()
                .atId(from.atId())
                .packageContent(from.packageContent())
                .catalogEntry(from.catalogEntry());
    }

    public GitLabNugetPackageMetadataBuilder atId(final String atId) {
        this.atId = atId;
        return this;
    }

    public GitLabNugetPackageMetadataBuilder packageContent(final String packageContent) {
        this.packageContent = packageContent;
        return this;
    }

    public GitLabNugetPackageMetadataBuilder catalogEntry(final GitLabNugetPackageMetadataCatalogEntry catalogEntry) {
        this.catalogEntry = catalogEntry;
        return this;
    }

    public GitLabNugetPackageMetadata build() {
        return new GitLabNugetPackageMetadata(atId, packageContent, catalogEntry);
    }
}
