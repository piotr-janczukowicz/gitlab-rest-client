package io.github.piotr_janczukowicz.gitlab.api.offlinetransfers;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabOfflineTransfersCreateExportsGcsConfigurationBuilder {

    private String googleProject;
    private String googleJsonKeyString;

    private GitLabOfflineTransfersCreateExportsGcsConfigurationBuilder() {}

    public static GitLabOfflineTransfersCreateExportsGcsConfigurationBuilder builder() {
        return new GitLabOfflineTransfersCreateExportsGcsConfigurationBuilder();
    }

    public static GitLabOfflineTransfersCreateExportsGcsConfigurationBuilder builder(final GitLabOfflineTransfersCreateExportsGcsConfiguration from) {
        return new GitLabOfflineTransfersCreateExportsGcsConfigurationBuilder()
                .googleProject(from.googleProject())
                .googleJsonKeyString(from.googleJsonKeyString());
    }

    public GitLabOfflineTransfersCreateExportsGcsConfigurationBuilder googleProject(final String googleProject) {
        this.googleProject = googleProject;
        return this;
    }

    public GitLabOfflineTransfersCreateExportsGcsConfigurationBuilder googleJsonKeyString(final String googleJsonKeyString) {
        this.googleJsonKeyString = googleJsonKeyString;
        return this;
    }

    public GitLabOfflineTransfersCreateExportsGcsConfiguration build() {
        return new GitLabOfflineTransfersCreateExportsGcsConfiguration(googleProject, googleJsonKeyString);
    }
}
