package io.github.piotr_janczukowicz.gitlab.api.groupintegrations;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGroupIntegrationsGooglePlayPayload(
        String packageName,
        String serviceAccountKeyFileName,
        String serviceAccountKey,
        @Nullable Boolean googlePlayProtectedRefs,
        @Nullable Boolean useInheritedSettings) {
    public GitLabGroupIntegrationsGooglePlayPayload {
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
        return "GitLabGroupIntegrationsGooglePlayPayload[packageName=" + packageName + ", serviceAccountKeyFileName="
                + serviceAccountKeyFileName + ", serviceAccountKey=<redacted>, googlePlayProtectedRefs="
                + googlePlayProtectedRefs + ", useInheritedSettings=" + useInheritedSettings + "]";
    }
}
