package io.github.piotr_janczukowicz.gitlab.api.offlinetransfers;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabOfflineTransfersCreateExportsPayload(
        String bucket,
        @Nullable GitLabOfflineTransfersCreateExportsAwsS3Configuration awsS3Configuration,
        @Nullable GitLabOfflineTransfersCreateExportsS3CompatibleConfiguration s3CompatibleConfiguration,
        @Nullable GitLabOfflineTransfersCreateExportsGcsConfiguration gcsConfiguration,
        @Nullable GitLabOfflineTransfersCreateExportsGcsHmacConfiguration gcsHmacConfiguration,
        @Nullable GitLabOfflineTransfersCreateExportsGcsAdcConfiguration gcsAdcConfiguration,
        List<GitLabOfflineTransfersCreateExportsEntity> entities) {
    public GitLabOfflineTransfersCreateExportsPayload {
        requireNonNull(bucket, "bucket");
        entities = ListUtils.copyOf(entities, "entities");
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
    }
}
