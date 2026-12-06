package io.github.piotr_janczukowicz.gitlab.api.integrations;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectIntegrationsAppleAppStoreServicePayload(
        String appStoreIssuerId,
        String appStoreKeyId,
        String appStorePrivateKeyFileName,
        String appStorePrivateKey,
        @Nullable Boolean appStoreProtectedRefs,
        @Nullable Boolean useInheritedSettings) {
    public GitLabProjectIntegrationsAppleAppStoreServicePayload {
        requireNonNull(appStoreIssuerId, "appStoreIssuerId");
        requireNonNull(appStoreKeyId, "appStoreKeyId");
        requireNonNull(appStorePrivateKeyFileName, "appStorePrivateKeyFileName");
        requireNonNull(appStorePrivateKey, "appStorePrivateKey");
    }

    /**
     * Describes this record without its secret.
     *
     * @return text with {@code appStorePrivateKey} redacted
     */
    @Override
    public String toString() {
        return "GitLabProjectIntegrationsAppleAppStoreServicePayload[appStoreIssuerId=" + appStoreIssuerId
                + ", appStoreKeyId=" + appStoreKeyId + ", appStorePrivateKeyFileName=" + appStorePrivateKeyFileName
                + ", appStorePrivateKey=<redacted>, appStoreProtectedRefs=" + appStoreProtectedRefs
                + ", useInheritedSettings=" + useInheritedSettings + "]";
    }
}
