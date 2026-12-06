package io.github.piotr_janczukowicz.gitlab.api.offlinetransfers;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabOfflineTransfersCreateExportsS3CompatibleConfigurationBuilder {

    private String awsAccessKeyId;
    private String awsSecretAccessKey;
    private String region;
    private String endpoint;
    private Boolean pathStyle;

    private GitLabOfflineTransfersCreateExportsS3CompatibleConfigurationBuilder() {}

    public static GitLabOfflineTransfersCreateExportsS3CompatibleConfigurationBuilder builder() {
        return new GitLabOfflineTransfersCreateExportsS3CompatibleConfigurationBuilder();
    }

    public static GitLabOfflineTransfersCreateExportsS3CompatibleConfigurationBuilder builder(final GitLabOfflineTransfersCreateExportsS3CompatibleConfiguration from) {
        return new GitLabOfflineTransfersCreateExportsS3CompatibleConfigurationBuilder()
                .awsAccessKeyId(from.awsAccessKeyId())
                .awsSecretAccessKey(from.awsSecretAccessKey())
                .region(from.region())
                .endpoint(from.endpoint())
                .pathStyle(from.pathStyle());
    }

    public GitLabOfflineTransfersCreateExportsS3CompatibleConfigurationBuilder awsAccessKeyId(final String awsAccessKeyId) {
        this.awsAccessKeyId = awsAccessKeyId;
        return this;
    }

    public GitLabOfflineTransfersCreateExportsS3CompatibleConfigurationBuilder awsSecretAccessKey(final String awsSecretAccessKey) {
        this.awsSecretAccessKey = awsSecretAccessKey;
        return this;
    }

    public GitLabOfflineTransfersCreateExportsS3CompatibleConfigurationBuilder region(final String region) {
        this.region = region;
        return this;
    }

    public GitLabOfflineTransfersCreateExportsS3CompatibleConfigurationBuilder endpoint(final String endpoint) {
        this.endpoint = endpoint;
        return this;
    }

    public GitLabOfflineTransfersCreateExportsS3CompatibleConfigurationBuilder pathStyle(final Boolean pathStyle) {
        this.pathStyle = pathStyle;
        return this;
    }

    public GitLabOfflineTransfersCreateExportsS3CompatibleConfiguration build() {
        return new GitLabOfflineTransfersCreateExportsS3CompatibleConfiguration(awsAccessKeyId, awsSecretAccessKey, region, endpoint, pathStyle);
    }
}
