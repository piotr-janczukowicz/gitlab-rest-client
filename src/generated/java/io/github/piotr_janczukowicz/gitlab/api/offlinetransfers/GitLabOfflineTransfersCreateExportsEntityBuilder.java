package io.github.piotr_janczukowicz.gitlab.api.offlinetransfers;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabOfflineTransfersCreateExportsEntityBuilder {

    private String fullPath;

    private GitLabOfflineTransfersCreateExportsEntityBuilder() {}

    public static GitLabOfflineTransfersCreateExportsEntityBuilder builder() {
        return new GitLabOfflineTransfersCreateExportsEntityBuilder();
    }

    public static GitLabOfflineTransfersCreateExportsEntityBuilder builder(final GitLabOfflineTransfersCreateExportsEntity from) {
        return new GitLabOfflineTransfersCreateExportsEntityBuilder()
                .fullPath(from.fullPath());
    }

    public GitLabOfflineTransfersCreateExportsEntityBuilder fullPath(final String fullPath) {
        this.fullPath = fullPath;
        return this;
    }

    public GitLabOfflineTransfersCreateExportsEntity build() {
        return new GitLabOfflineTransfersCreateExportsEntity(fullPath);
    }
}
