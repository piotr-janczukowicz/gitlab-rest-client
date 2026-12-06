package io.github.piotr_janczukowicz.gitlab.api.offlinetransfers;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabOfflineTransfersCreateImportsAwsS3ConfigurationBuilder {

    private String awsAccessKeyId;
    private String awsSecretAccessKey;
    private String region;
    private Boolean pathStyle;

    private GitLabOfflineTransfersCreateImportsAwsS3ConfigurationBuilder() {}

    public static GitLabOfflineTransfersCreateImportsAwsS3ConfigurationBuilder builder() {
        return new GitLabOfflineTransfersCreateImportsAwsS3ConfigurationBuilder();
    }

    public static GitLabOfflineTransfersCreateImportsAwsS3ConfigurationBuilder builder(final GitLabOfflineTransfersCreateImportsAwsS3Configuration from) {
        return new GitLabOfflineTransfersCreateImportsAwsS3ConfigurationBuilder()
                .awsAccessKeyId(from.awsAccessKeyId())
                .awsSecretAccessKey(from.awsSecretAccessKey())
                .region(from.region())
                .pathStyle(from.pathStyle());
    }

    public GitLabOfflineTransfersCreateImportsAwsS3ConfigurationBuilder awsAccessKeyId(final String awsAccessKeyId) {
        this.awsAccessKeyId = awsAccessKeyId;
        return this;
    }

    public GitLabOfflineTransfersCreateImportsAwsS3ConfigurationBuilder awsSecretAccessKey(final String awsSecretAccessKey) {
        this.awsSecretAccessKey = awsSecretAccessKey;
        return this;
    }

    public GitLabOfflineTransfersCreateImportsAwsS3ConfigurationBuilder region(final String region) {
        this.region = region;
        return this;
    }

    public GitLabOfflineTransfersCreateImportsAwsS3ConfigurationBuilder pathStyle(final Boolean pathStyle) {
        this.pathStyle = pathStyle;
        return this;
    }

    public GitLabOfflineTransfersCreateImportsAwsS3Configuration build() {
        return new GitLabOfflineTransfersCreateImportsAwsS3Configuration(awsAccessKeyId, awsSecretAccessKey, region, pathStyle);
    }
}
