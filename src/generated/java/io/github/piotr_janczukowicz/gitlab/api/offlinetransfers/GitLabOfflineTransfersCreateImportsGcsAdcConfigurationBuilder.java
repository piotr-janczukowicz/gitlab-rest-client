package io.github.piotr_janczukowicz.gitlab.api.offlinetransfers;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabOfflineTransfersCreateImportsGcsAdcConfigurationBuilder {

    private String googleProject;

    private GitLabOfflineTransfersCreateImportsGcsAdcConfigurationBuilder() {}

    public static GitLabOfflineTransfersCreateImportsGcsAdcConfigurationBuilder builder() {
        return new GitLabOfflineTransfersCreateImportsGcsAdcConfigurationBuilder();
    }

    public static GitLabOfflineTransfersCreateImportsGcsAdcConfigurationBuilder builder(final GitLabOfflineTransfersCreateImportsGcsAdcConfiguration from) {
        return new GitLabOfflineTransfersCreateImportsGcsAdcConfigurationBuilder()
                .googleProject(from.googleProject());
    }

    public GitLabOfflineTransfersCreateImportsGcsAdcConfigurationBuilder googleProject(final String googleProject) {
        this.googleProject = googleProject;
        return this;
    }

    public GitLabOfflineTransfersCreateImportsGcsAdcConfiguration build() {
        return new GitLabOfflineTransfersCreateImportsGcsAdcConfiguration(googleProject);
    }
}
