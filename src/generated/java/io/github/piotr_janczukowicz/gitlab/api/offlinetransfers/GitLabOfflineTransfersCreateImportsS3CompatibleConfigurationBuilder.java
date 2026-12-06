package io.github.piotr_janczukowicz.gitlab.api.offlinetransfers;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabOfflineTransfersCreateImportsS3CompatibleConfigurationBuilder {

    private String awsAccessKeyId;
    private String awsSecretAccessKey;
    private String region;
    private String endpoint;
    private Boolean pathStyle;

    private GitLabOfflineTransfersCreateImportsS3CompatibleConfigurationBuilder() {}

    public static GitLabOfflineTransfersCreateImportsS3CompatibleConfigurationBuilder builder() {
        return new GitLabOfflineTransfersCreateImportsS3CompatibleConfigurationBuilder();
    }

    public static GitLabOfflineTransfersCreateImportsS3CompatibleConfigurationBuilder builder(final GitLabOfflineTransfersCreateImportsS3CompatibleConfiguration from) {
        return new GitLabOfflineTransfersCreateImportsS3CompatibleConfigurationBuilder()
                .awsAccessKeyId(from.awsAccessKeyId())
                .awsSecretAccessKey(from.awsSecretAccessKey())
                .region(from.region())
                .endpoint(from.endpoint())
                .pathStyle(from.pathStyle());
    }

    public GitLabOfflineTransfersCreateImportsS3CompatibleConfigurationBuilder awsAccessKeyId(final String awsAccessKeyId) {
        this.awsAccessKeyId = awsAccessKeyId;
        return this;
    }

    public GitLabOfflineTransfersCreateImportsS3CompatibleConfigurationBuilder awsSecretAccessKey(final String awsSecretAccessKey) {
        this.awsSecretAccessKey = awsSecretAccessKey;
        return this;
    }

    public GitLabOfflineTransfersCreateImportsS3CompatibleConfigurationBuilder region(final String region) {
        this.region = region;
        return this;
    }

    public GitLabOfflineTransfersCreateImportsS3CompatibleConfigurationBuilder endpoint(final String endpoint) {
        this.endpoint = endpoint;
        return this;
    }

    public GitLabOfflineTransfersCreateImportsS3CompatibleConfigurationBuilder pathStyle(final Boolean pathStyle) {
        this.pathStyle = pathStyle;
        return this;
    }

    public GitLabOfflineTransfersCreateImportsS3CompatibleConfiguration build() {
        return new GitLabOfflineTransfersCreateImportsS3CompatibleConfiguration(awsAccessKeyId, awsSecretAccessKey, region, endpoint, pathStyle);
    }
}
