package io.github.piotr_janczukowicz.gitlab.api.offlinetransfers;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabOfflineTransfersCreateImportsPayload(
        String bucket,
        @Nullable GitLabOfflineTransfersCreateImportsAwsS3Configuration awsS3Configuration,
        @Nullable GitLabOfflineTransfersCreateImportsS3CompatibleConfiguration s3CompatibleConfiguration,
        @Nullable GitLabOfflineTransfersCreateImportsGcsConfiguration gcsConfiguration,
        @Nullable GitLabOfflineTransfersCreateImportsGcsHmacConfiguration gcsHmacConfiguration,
        @Nullable GitLabOfflineTransfersCreateImportsGcsAdcConfiguration gcsAdcConfiguration,
        String exportPrefix,
        @Nullable List<GitLabOfflineTransfersCreateImportsEntity> entities,
        @Nullable GitLabOfflineTransfersCreateImportAll importAll) {
    public GitLabOfflineTransfersCreateImportsPayload {
        requireNonNull(bucket, "bucket");
        requireNonNull(exportPrefix, "exportPrefix");
        entities = ListUtils.copy(entities);
        if ((awsS3Configuration == null
                        && s3CompatibleConfiguration == null
                        && gcsConfiguration == null
                        && gcsHmacConfiguration == null
                        && gcsAdcConfiguration == null)
                || (awsS3Configuration != null && s3CompatibleConfiguration != null)
                || (awsS3Configuration != null && gcsConfiguration != null)
                || (awsS3Configuration != null && gcsHmacConfiguration != null)
                || (awsS3Configuration != null && gcsAdcConfiguration != null)
                || (s3CompatibleConfiguration != null && gcsConfiguration != null)
                || (s3CompatibleConfiguration != null && gcsHmacConfiguration != null)
                || (s3CompatibleConfiguration != null && gcsAdcConfiguration != null)
                || (gcsConfiguration != null && gcsHmacConfiguration != null)
                || (gcsConfiguration != null && gcsAdcConfiguration != null)
                || (gcsHmacConfiguration != null && gcsAdcConfiguration != null)) {
            throw new IllegalArgumentException(
                    "exactly one of awsS3Configuration, s3CompatibleConfiguration, gcsConfiguration, gcsHmacConfiguration or gcsAdcConfiguration is required");
        }
        if ((entities == null && importAll == null) || (entities != null && importAll != null)) {
            throw new IllegalArgumentException("exactly one of entities or importAll is required");
        }
    }
}
