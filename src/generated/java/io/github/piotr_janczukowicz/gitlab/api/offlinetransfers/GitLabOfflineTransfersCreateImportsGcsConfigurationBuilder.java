package io.github.piotr_janczukowicz.gitlab.api.offlinetransfers;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabOfflineTransfersCreateImportsGcsConfigurationBuilder {

    private String googleProject;
    private String googleJsonKeyString;

    private GitLabOfflineTransfersCreateImportsGcsConfigurationBuilder() {}

    public static GitLabOfflineTransfersCreateImportsGcsConfigurationBuilder builder() {
        return new GitLabOfflineTransfersCreateImportsGcsConfigurationBuilder();
    }

    public static GitLabOfflineTransfersCreateImportsGcsConfigurationBuilder builder(final GitLabOfflineTransfersCreateImportsGcsConfiguration from) {
        return new GitLabOfflineTransfersCreateImportsGcsConfigurationBuilder()
                .googleProject(from.googleProject())
                .googleJsonKeyString(from.googleJsonKeyString());
    }

    public GitLabOfflineTransfersCreateImportsGcsConfigurationBuilder googleProject(final String googleProject) {
        this.googleProject = googleProject;
        return this;
    }

    public GitLabOfflineTransfersCreateImportsGcsConfigurationBuilder googleJsonKeyString(final String googleJsonKeyString) {
        this.googleJsonKeyString = googleJsonKeyString;
        return this;
    }

    public GitLabOfflineTransfersCreateImportsGcsConfiguration build() {
        return new GitLabOfflineTransfersCreateImportsGcsConfiguration(googleProject, googleJsonKeyString);
    }
}
