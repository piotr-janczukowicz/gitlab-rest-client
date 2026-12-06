package io.github.piotr_janczukowicz.gitlab.api.offlinetransfers;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabOfflineTransfersCreateImportsGcsHmacConfigurationBuilder {

    private String googleStorageAccessKeyId;
    private String googleStorageSecretAccessKey;
    private String region;
    private Boolean pathStyle;

    private GitLabOfflineTransfersCreateImportsGcsHmacConfigurationBuilder() {}

    public static GitLabOfflineTransfersCreateImportsGcsHmacConfigurationBuilder builder() {
        return new GitLabOfflineTransfersCreateImportsGcsHmacConfigurationBuilder();
    }

    public static GitLabOfflineTransfersCreateImportsGcsHmacConfigurationBuilder builder(final GitLabOfflineTransfersCreateImportsGcsHmacConfiguration from) {
        return new GitLabOfflineTransfersCreateImportsGcsHmacConfigurationBuilder()
                .googleStorageAccessKeyId(from.googleStorageAccessKeyId())
                .googleStorageSecretAccessKey(from.googleStorageSecretAccessKey())
                .region(from.region())
                .pathStyle(from.pathStyle());
    }

    public GitLabOfflineTransfersCreateImportsGcsHmacConfigurationBuilder googleStorageAccessKeyId(final String googleStorageAccessKeyId) {
        this.googleStorageAccessKeyId = googleStorageAccessKeyId;
        return this;
    }

    public GitLabOfflineTransfersCreateImportsGcsHmacConfigurationBuilder googleStorageSecretAccessKey(final String googleStorageSecretAccessKey) {
        this.googleStorageSecretAccessKey = googleStorageSecretAccessKey;
        return this;
    }

    public GitLabOfflineTransfersCreateImportsGcsHmacConfigurationBuilder region(final String region) {
        this.region = region;
        return this;
    }

    public GitLabOfflineTransfersCreateImportsGcsHmacConfigurationBuilder pathStyle(final Boolean pathStyle) {
        this.pathStyle = pathStyle;
        return this;
    }

    public GitLabOfflineTransfersCreateImportsGcsHmacConfiguration build() {
        return new GitLabOfflineTransfersCreateImportsGcsHmacConfiguration(googleStorageAccessKeyId, googleStorageSecretAccessKey, region, pathStyle);
    }
}
