package io.github.piotr_janczukowicz.gitlab.api.offlinetransfers;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabOfflineTransfersCreateImportAllBuilder {

    private String destinationNamespace;

    private GitLabOfflineTransfersCreateImportAllBuilder() {}

    public static GitLabOfflineTransfersCreateImportAllBuilder builder() {
        return new GitLabOfflineTransfersCreateImportAllBuilder();
    }

    public static GitLabOfflineTransfersCreateImportAllBuilder builder(final GitLabOfflineTransfersCreateImportAll from) {
        return new GitLabOfflineTransfersCreateImportAllBuilder()
                .destinationNamespace(from.destinationNamespace());
    }

    public GitLabOfflineTransfersCreateImportAllBuilder destinationNamespace(final String destinationNamespace) {
        this.destinationNamespace = destinationNamespace;
        return this;
    }

    public GitLabOfflineTransfersCreateImportAll build() {
        return new GitLabOfflineTransfersCreateImportAll(destinationNamespace);
    }
}
