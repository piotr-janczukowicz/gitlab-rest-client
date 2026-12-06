package io.github.piotr_janczukowicz.gitlab.api.projectimport;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectImportCreatePayload(
        String bitbucketEmail,
        String bitbucketApiToken,
        String repoPath,
        String targetNamespace,
        @Nullable String newName) {
    public GitLabProjectImportCreatePayload {
        requireNonNull(bitbucketEmail, "bitbucketEmail");
        requireNonNull(bitbucketApiToken, "bitbucketApiToken");
        requireNonNull(repoPath, "repoPath");
        requireNonNull(targetNamespace, "targetNamespace");
    }

    /**
     * Describes this record without its secret.
     *
     * @return text with {@code bitbucketApiToken} redacted
     */
    @Override
    public String toString() {
        return "GitLabProjectImportCreatePayload[bitbucketEmail=" + bitbucketEmail
                + ", bitbucketApiToken=<redacted>, repoPath=" + repoPath + ", targetNamespace=" + targetNamespace
                + ", newName=" + newName + "]";
    }
}
