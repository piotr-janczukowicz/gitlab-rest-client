package io.github.piotr_janczukowicz.gitlab.api.offlinetransfers;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabOfflineTransfersCreateExportsAwsS3ConfigurationBuilder {

    private String awsAccessKeyId;
    private String awsSecretAccessKey;
    private String region;
    private Boolean pathStyle;

    private GitLabOfflineTransfersCreateExportsAwsS3ConfigurationBuilder() {}

    public static GitLabOfflineTransfersCreateExportsAwsS3ConfigurationBuilder builder() {
        return new GitLabOfflineTransfersCreateExportsAwsS3ConfigurationBuilder();
    }

    public static GitLabOfflineTransfersCreateExportsAwsS3ConfigurationBuilder builder(final GitLabOfflineTransfersCreateExportsAwsS3Configuration from) {
        return new GitLabOfflineTransfersCreateExportsAwsS3ConfigurationBuilder()
                .awsAccessKeyId(from.awsAccessKeyId())
                .awsSecretAccessKey(from.awsSecretAccessKey())
                .region(from.region())
                .pathStyle(from.pathStyle());
    }

    public GitLabOfflineTransfersCreateExportsAwsS3ConfigurationBuilder awsAccessKeyId(final String awsAccessKeyId) {
        this.awsAccessKeyId = awsAccessKeyId;
        return this;
    }

    public GitLabOfflineTransfersCreateExportsAwsS3ConfigurationBuilder awsSecretAccessKey(final String awsSecretAccessKey) {
        this.awsSecretAccessKey = awsSecretAccessKey;
        return this;
    }

    public GitLabOfflineTransfersCreateExportsAwsS3ConfigurationBuilder region(final String region) {
        this.region = region;
        return this;
    }

    public GitLabOfflineTransfersCreateExportsAwsS3ConfigurationBuilder pathStyle(final Boolean pathStyle) {
        this.pathStyle = pathStyle;
        return this;
    }

    public GitLabOfflineTransfersCreateExportsAwsS3Configuration build() {
        return new GitLabOfflineTransfersCreateExportsAwsS3Configuration(awsAccessKeyId, awsSecretAccessKey, region, pathStyle);
    }
}
