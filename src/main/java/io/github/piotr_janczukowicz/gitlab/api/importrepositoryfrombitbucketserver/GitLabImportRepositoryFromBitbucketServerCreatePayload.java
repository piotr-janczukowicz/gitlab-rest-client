package io.github.piotr_janczukowicz.gitlab.api.importrepositoryfrombitbucketserver;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabImportRepositoryFromBitbucketServerCreatePayload(
        String bitbucketServerUrl,
        String bitbucketServerUsername,
        String personalAccessToken,
        String bitbucketServerProject,
        String bitbucketServerRepo,
        @Nullable String newName,
        @Nullable String newNamespace,
        @Nullable GitLabImportRepositoryFromBitbucketServerCreateTimeoutStrategy timeoutStrategy) {
    public GitLabImportRepositoryFromBitbucketServerCreatePayload {
        requireNonNull(bitbucketServerUrl, "bitbucketServerUrl");
        requireNonNull(bitbucketServerUsername, "bitbucketServerUsername");
        requireNonNull(personalAccessToken, "personalAccessToken");
        requireNonNull(bitbucketServerProject, "bitbucketServerProject");
        requireNonNull(bitbucketServerRepo, "bitbucketServerRepo");
    }

    /**
     * Describes this record without its secret.
     *
     * @return text with {@code personalAccessToken} redacted
     */
    @Override
    public String toString() {
        return "GitLabImportRepositoryFromBitbucketServerCreatePayload[bitbucketServerUrl=" + bitbucketServerUrl
                + ", bitbucketServerUsername=" + bitbucketServerUsername
                + ", personalAccessToken=<redacted>, bitbucketServerProject=" + bitbucketServerProject
                + ", bitbucketServerRepo=" + bitbucketServerRepo + ", newName=" + newName + ", newNamespace="
                + newNamespace + ", timeoutStrategy=" + timeoutStrategy + "]";
    }
}
