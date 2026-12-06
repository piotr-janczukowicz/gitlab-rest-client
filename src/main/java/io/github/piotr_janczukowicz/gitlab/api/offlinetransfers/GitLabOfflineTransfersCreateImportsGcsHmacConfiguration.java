package io.github.piotr_janczukowicz.gitlab.api.offlinetransfers;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabOfflineTransfersCreateImportsGcsHmacConfiguration(
        String googleStorageAccessKeyId,
        String googleStorageSecretAccessKey,
        String region,
        @Nullable Boolean pathStyle) {
    public GitLabOfflineTransfersCreateImportsGcsHmacConfiguration {
        requireNonNull(googleStorageAccessKeyId, "googleStorageAccessKeyId");
        requireNonNull(googleStorageSecretAccessKey, "googleStorageSecretAccessKey");
        requireNonNull(region, "region");
    }

    /**
     * Describes this record without its secret.
     *
     * @return text with {@code googleStorageSecretAccessKey} redacted
     */
    @Override
    public String toString() {
        return "GitLabOfflineTransfersCreateImportsGcsHmacConfiguration[googleStorageAccessKeyId="
                + googleStorageAccessKeyId + ", googleStorageSecretAccessKey=<redacted>, region=" + region
                + ", pathStyle=" + pathStyle + "]";
    }
}
