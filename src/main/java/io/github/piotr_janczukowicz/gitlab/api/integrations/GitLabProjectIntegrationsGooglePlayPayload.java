package io.github.piotr_janczukowicz.gitlab.api.integrations;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectIntegrationsGooglePlayPayload(
        String packageName,
        String serviceAccountKeyFileName,
        String serviceAccountKey,
        @Nullable Boolean googlePlayProtectedRefs,
        @Nullable Boolean useInheritedSettings) {
    public GitLabProjectIntegrationsGooglePlayPayload {
        requireNonNull(packageName, "packageName");
        requireNonNull(serviceAccountKeyFileName, "serviceAccountKeyFileName");
        requireNonNull(serviceAccountKey, "serviceAccountKey");
    }

    /**
     * Describes this record without its secret.
     *
     * @return text with {@code serviceAccountKey} redacted
     */
    @Override
    public String toString() {
        return "GitLabProjectIntegrationsGooglePlayPayload[packageName=" + packageName + ", serviceAccountKeyFileName="
                + serviceAccountKeyFileName + ", serviceAccountKey=<redacted>, googlePlayProtectedRefs="
                + googlePlayProtectedRefs + ", useInheritedSettings=" + useInheritedSettings + "]";
    }
}
