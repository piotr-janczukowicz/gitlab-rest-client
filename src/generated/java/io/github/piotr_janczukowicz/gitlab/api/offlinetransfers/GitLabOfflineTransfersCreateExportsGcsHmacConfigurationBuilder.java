package io.github.piotr_janczukowicz.gitlab.api.offlinetransfers;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabOfflineTransfersCreateExportsGcsHmacConfigurationBuilder {

    private String googleStorageAccessKeyId;
    private String googleStorageSecretAccessKey;
    private String region;
    private Boolean pathStyle;

    private GitLabOfflineTransfersCreateExportsGcsHmacConfigurationBuilder() {}

    public static GitLabOfflineTransfersCreateExportsGcsHmacConfigurationBuilder builder() {
        return new GitLabOfflineTransfersCreateExportsGcsHmacConfigurationBuilder();
    }

    public static GitLabOfflineTransfersCreateExportsGcsHmacConfigurationBuilder builder(final GitLabOfflineTransfersCreateExportsGcsHmacConfiguration from) {
        return new GitLabOfflineTransfersCreateExportsGcsHmacConfigurationBuilder()
                .googleStorageAccessKeyId(from.googleStorageAccessKeyId())
                .googleStorageSecretAccessKey(from.googleStorageSecretAccessKey())
                .region(from.region())
                .pathStyle(from.pathStyle());
    }

    public GitLabOfflineTransfersCreateExportsGcsHmacConfigurationBuilder googleStorageAccessKeyId(final String googleStorageAccessKeyId) {
        this.googleStorageAccessKeyId = googleStorageAccessKeyId;
        return this;
    }

    public GitLabOfflineTransfersCreateExportsGcsHmacConfigurationBuilder googleStorageSecretAccessKey(final String googleStorageSecretAccessKey) {
        this.googleStorageSecretAccessKey = googleStorageSecretAccessKey;
        return this;
    }

    public GitLabOfflineTransfersCreateExportsGcsHmacConfigurationBuilder region(final String region) {
        this.region = region;
        return this;
    }

    public GitLabOfflineTransfersCreateExportsGcsHmacConfigurationBuilder pathStyle(final Boolean pathStyle) {
        this.pathStyle = pathStyle;
        return this;
    }

    public GitLabOfflineTransfersCreateExportsGcsHmacConfiguration build() {
        return new GitLabOfflineTransfersCreateExportsGcsHmacConfiguration(googleStorageAccessKeyId, googleStorageSecretAccessKey, region, pathStyle);
    }
}
