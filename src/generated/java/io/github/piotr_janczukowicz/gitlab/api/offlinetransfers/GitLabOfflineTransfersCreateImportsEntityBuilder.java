package io.github.piotr_janczukowicz.gitlab.api.offlinetransfers;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabOfflineTransfersCreateImportsEntityBuilder {

    private GitLabOfflineTransfersCreateImportsEntitySourceType sourceType;
    private String sourceFullPath;
    private String destinationNamespace;
    private String destinationSlug;

    private GitLabOfflineTransfersCreateImportsEntityBuilder() {}

    public static GitLabOfflineTransfersCreateImportsEntityBuilder builder() {
        return new GitLabOfflineTransfersCreateImportsEntityBuilder();
    }

    public static GitLabOfflineTransfersCreateImportsEntityBuilder builder(final GitLabOfflineTransfersCreateImportsEntity from) {
        return new GitLabOfflineTransfersCreateImportsEntityBuilder()
                .sourceType(from.sourceType())
                .sourceFullPath(from.sourceFullPath())
                .destinationNamespace(from.destinationNamespace())
                .destinationSlug(from.destinationSlug());
    }

    public GitLabOfflineTransfersCreateImportsEntityBuilder sourceType(final GitLabOfflineTransfersCreateImportsEntitySourceType sourceType) {
        this.sourceType = sourceType;
        return this;
    }

    public GitLabOfflineTransfersCreateImportsEntityBuilder sourceFullPath(final String sourceFullPath) {
        this.sourceFullPath = sourceFullPath;
        return this;
    }

    public GitLabOfflineTransfersCreateImportsEntityBuilder destinationNamespace(final String destinationNamespace) {
        this.destinationNamespace = destinationNamespace;
        return this;
    }

    public GitLabOfflineTransfersCreateImportsEntityBuilder destinationSlug(final String destinationSlug) {
        this.destinationSlug = destinationSlug;
        return this;
    }

    public GitLabOfflineTransfersCreateImportsEntity build() {
        return new GitLabOfflineTransfersCreateImportsEntity(sourceType, sourceFullPath, destinationNamespace, destinationSlug);
    }
}
