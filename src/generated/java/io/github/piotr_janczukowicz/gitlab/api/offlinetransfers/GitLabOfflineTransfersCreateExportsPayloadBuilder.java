package io.github.piotr_janczukowicz.gitlab.api.offlinetransfers;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabOfflineTransfersCreateExportsPayloadBuilder {

    private String bucket;
    private GitLabOfflineTransfersCreateExportsAwsS3Configuration awsS3Configuration;
    private GitLabOfflineTransfersCreateExportsS3CompatibleConfiguration s3CompatibleConfiguration;
    private GitLabOfflineTransfersCreateExportsGcsConfiguration gcsConfiguration;
    private GitLabOfflineTransfersCreateExportsGcsHmacConfiguration gcsHmacConfiguration;
    private GitLabOfflineTransfersCreateExportsGcsAdcConfiguration gcsAdcConfiguration;
    private List<GitLabOfflineTransfersCreateExportsEntity> entities;

    private GitLabOfflineTransfersCreateExportsPayloadBuilder() {}

    public static GitLabOfflineTransfersCreateExportsPayloadBuilder builder() {
        return new GitLabOfflineTransfersCreateExportsPayloadBuilder();
    }

    public static GitLabOfflineTransfersCreateExportsPayloadBuilder builder(final GitLabOfflineTransfersCreateExportsPayload from) {
        return new GitLabOfflineTransfersCreateExportsPayloadBuilder()
                .bucket(from.bucket())
                .awsS3Configuration(from.awsS3Configuration())
                .s3CompatibleConfiguration(from.s3CompatibleConfiguration())
                .gcsConfiguration(from.gcsConfiguration())
                .gcsHmacConfiguration(from.gcsHmacConfiguration())
                .gcsAdcConfiguration(from.gcsAdcConfiguration())
                .entities(from.entities());
    }

    public GitLabOfflineTransfersCreateExportsPayloadBuilder bucket(final String bucket) {
        this.bucket = bucket;
        return this;
    }

    public GitLabOfflineTransfersCreateExportsPayloadBuilder awsS3Configuration(final GitLabOfflineTransfersCreateExportsAwsS3Configuration awsS3Configuration) {
        this.awsS3Configuration = awsS3Configuration;
        return this;
    }

    public GitLabOfflineTransfersCreateExportsPayloadBuilder s3CompatibleConfiguration(final GitLabOfflineTransfersCreateExportsS3CompatibleConfiguration s3CompatibleConfiguration) {
        this.s3CompatibleConfiguration = s3CompatibleConfiguration;
        return this;
    }

    public GitLabOfflineTransfersCreateExportsPayloadBuilder gcsConfiguration(final GitLabOfflineTransfersCreateExportsGcsConfiguration gcsConfiguration) {
        this.gcsConfiguration = gcsConfiguration;
        return this;
    }

    public GitLabOfflineTransfersCreateExportsPayloadBuilder gcsHmacConfiguration(final GitLabOfflineTransfersCreateExportsGcsHmacConfiguration gcsHmacConfiguration) {
        this.gcsHmacConfiguration = gcsHmacConfiguration;
        return this;
    }

    public GitLabOfflineTransfersCreateExportsPayloadBuilder gcsAdcConfiguration(final GitLabOfflineTransfersCreateExportsGcsAdcConfiguration gcsAdcConfiguration) {
        this.gcsAdcConfiguration = gcsAdcConfiguration;
        return this;
    }

    public GitLabOfflineTransfersCreateExportsPayloadBuilder entities(final List<GitLabOfflineTransfersCreateExportsEntity> entities) {
        this.entities = entities;
        return this;
    }

    public GitLabOfflineTransfersCreateExportsPayload build() {
        return new GitLabOfflineTransfersCreateExportsPayload(bucket, awsS3Configuration, s3CompatibleConfiguration, gcsConfiguration, gcsHmacConfiguration, gcsAdcConfiguration, entities);
    }
}
