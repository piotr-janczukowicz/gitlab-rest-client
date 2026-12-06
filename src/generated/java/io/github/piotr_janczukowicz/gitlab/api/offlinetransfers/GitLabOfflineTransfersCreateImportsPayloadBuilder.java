package io.github.piotr_janczukowicz.gitlab.api.offlinetransfers;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabOfflineTransfersCreateImportsPayloadBuilder {

    private String bucket;
    private GitLabOfflineTransfersCreateImportsAwsS3Configuration awsS3Configuration;
    private GitLabOfflineTransfersCreateImportsS3CompatibleConfiguration s3CompatibleConfiguration;
    private GitLabOfflineTransfersCreateImportsGcsConfiguration gcsConfiguration;
    private GitLabOfflineTransfersCreateImportsGcsHmacConfiguration gcsHmacConfiguration;
    private GitLabOfflineTransfersCreateImportsGcsAdcConfiguration gcsAdcConfiguration;
    private String exportPrefix;
    private List<GitLabOfflineTransfersCreateImportsEntity> entities;
    private GitLabOfflineTransfersCreateImportAll importAll;

    private GitLabOfflineTransfersCreateImportsPayloadBuilder() {}

    public static GitLabOfflineTransfersCreateImportsPayloadBuilder builder() {
        return new GitLabOfflineTransfersCreateImportsPayloadBuilder();
    }

    public static GitLabOfflineTransfersCreateImportsPayloadBuilder builder(final GitLabOfflineTransfersCreateImportsPayload from) {
        return new GitLabOfflineTransfersCreateImportsPayloadBuilder()
                .bucket(from.bucket())
                .awsS3Configuration(from.awsS3Configuration())
                .s3CompatibleConfiguration(from.s3CompatibleConfiguration())
                .gcsConfiguration(from.gcsConfiguration())
                .gcsHmacConfiguration(from.gcsHmacConfiguration())
                .gcsAdcConfiguration(from.gcsAdcConfiguration())
                .exportPrefix(from.exportPrefix())
                .entities(from.entities())
                .importAll(from.importAll());
    }

    public GitLabOfflineTransfersCreateImportsPayloadBuilder bucket(final String bucket) {
        this.bucket = bucket;
        return this;
    }

    public GitLabOfflineTransfersCreateImportsPayloadBuilder awsS3Configuration(final GitLabOfflineTransfersCreateImportsAwsS3Configuration awsS3Configuration) {
        this.awsS3Configuration = awsS3Configuration;
        return this;
    }

    public GitLabOfflineTransfersCreateImportsPayloadBuilder s3CompatibleConfiguration(final GitLabOfflineTransfersCreateImportsS3CompatibleConfiguration s3CompatibleConfiguration) {
        this.s3CompatibleConfiguration = s3CompatibleConfiguration;
        return this;
    }

    public GitLabOfflineTransfersCreateImportsPayloadBuilder gcsConfiguration(final GitLabOfflineTransfersCreateImportsGcsConfiguration gcsConfiguration) {
        this.gcsConfiguration = gcsConfiguration;
        return this;
    }

    public GitLabOfflineTransfersCreateImportsPayloadBuilder gcsHmacConfiguration(final GitLabOfflineTransfersCreateImportsGcsHmacConfiguration gcsHmacConfiguration) {
        this.gcsHmacConfiguration = gcsHmacConfiguration;
        return this;
    }

    public GitLabOfflineTransfersCreateImportsPayloadBuilder gcsAdcConfiguration(final GitLabOfflineTransfersCreateImportsGcsAdcConfiguration gcsAdcConfiguration) {
        this.gcsAdcConfiguration = gcsAdcConfiguration;
        return this;
    }

    public GitLabOfflineTransfersCreateImportsPayloadBuilder exportPrefix(final String exportPrefix) {
        this.exportPrefix = exportPrefix;
        return this;
    }

    public GitLabOfflineTransfersCreateImportsPayloadBuilder entities(final List<GitLabOfflineTransfersCreateImportsEntity> entities) {
        this.entities = entities;
        return this;
    }

    public GitLabOfflineTransfersCreateImportsPayloadBuilder importAll(final GitLabOfflineTransfersCreateImportAll importAll) {
        this.importAll = importAll;
        return this;
    }

    public GitLabOfflineTransfersCreateImportsPayload build() {
        return new GitLabOfflineTransfersCreateImportsPayload(bucket, awsS3Configuration, s3CompatibleConfiguration, gcsConfiguration, gcsHmacConfiguration, gcsAdcConfiguration, exportPrefix, entities, importAll);
    }
}
