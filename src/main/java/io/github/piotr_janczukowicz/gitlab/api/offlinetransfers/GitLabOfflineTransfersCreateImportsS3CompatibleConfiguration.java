package io.github.piotr_janczukowicz.gitlab.api.offlinetransfers;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabOfflineTransfersCreateImportsS3CompatibleConfiguration(
        String awsAccessKeyId,
        String awsSecretAccessKey,
        String region,
        String endpoint,
        @Nullable Boolean pathStyle) {
    public GitLabOfflineTransfersCreateImportsS3CompatibleConfiguration {
        requireNonNull(awsAccessKeyId, "awsAccessKeyId");
        requireNonNull(awsSecretAccessKey, "awsSecretAccessKey");
        requireNonNull(region, "region");
        requireNonNull(endpoint, "endpoint");
    }

    /**
     * Describes this record without its secret.
     *
     * @return text with {@code awsSecretAccessKey} redacted
     */
    @Override
    public String toString() {
        return "GitLabOfflineTransfersCreateImportsS3CompatibleConfiguration[awsAccessKeyId=" + awsAccessKeyId
                + ", awsSecretAccessKey=<redacted>, region=" + region + ", endpoint=" + endpoint + ", pathStyle="
                + pathStyle + "]";
    }
}
