package io.github.piotr_janczukowicz.gitlab.api.offlinetransfers;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabOfflineTransfersCreateExportsGcsAdcConfigurationBuilder {

    private String googleProject;

    private GitLabOfflineTransfersCreateExportsGcsAdcConfigurationBuilder() {}

    public static GitLabOfflineTransfersCreateExportsGcsAdcConfigurationBuilder builder() {
        return new GitLabOfflineTransfersCreateExportsGcsAdcConfigurationBuilder();
    }

    public static GitLabOfflineTransfersCreateExportsGcsAdcConfigurationBuilder builder(final GitLabOfflineTransfersCreateExportsGcsAdcConfiguration from) {
        return new GitLabOfflineTransfersCreateExportsGcsAdcConfigurationBuilder()
                .googleProject(from.googleProject());
    }

    public GitLabOfflineTransfersCreateExportsGcsAdcConfigurationBuilder googleProject(final String googleProject) {
        this.googleProject = googleProject;
        return this;
    }

    public GitLabOfflineTransfersCreateExportsGcsAdcConfiguration build() {
        return new GitLabOfflineTransfersCreateExportsGcsAdcConfiguration(googleProject);
    }
}
