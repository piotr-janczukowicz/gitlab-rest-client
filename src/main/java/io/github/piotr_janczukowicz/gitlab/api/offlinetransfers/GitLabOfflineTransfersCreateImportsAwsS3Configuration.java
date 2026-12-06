package io.github.piotr_janczukowicz.gitlab.api.offlinetransfers;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabOfflineTransfersCreateImportsAwsS3Configuration(
        String awsAccessKeyId,
        String awsSecretAccessKey,
        String region,
        @Nullable Boolean pathStyle) {
    public GitLabOfflineTransfersCreateImportsAwsS3Configuration {
        requireNonNull(awsAccessKeyId, "awsAccessKeyId");
        requireNonNull(awsSecretAccessKey, "awsSecretAccessKey");
        requireNonNull(region, "region");
    }

    /**
     * Describes this record without its secret.
     *
     * @return text with {@code awsSecretAccessKey} redacted
     */
    @Override
    public String toString() {
        return "GitLabOfflineTransfersCreateImportsAwsS3Configuration[awsAccessKeyId=" + awsAccessKeyId
                + ", awsSecretAccessKey=<redacted>, region=" + region + ", pathStyle=" + pathStyle + "]";
    }
}
