package io.github.piotr_janczukowicz.gitlab.api.jobs;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabInstanceJobsAuthorizeArtifactPayload(
        @Nullable String token,
        @Nullable Integer filesize,
        @Nullable GitLabInstanceJobsAuthorizeArtifactType artifactType) {
    /**
     * Describes this record without its secret.
     *
     * @return text with {@code token} redacted
     */
    @Override
    public String toString() {
        return "GitLabInstanceJobsAuthorizeArtifactPayload[token=<redacted>, filesize=" + filesize + ", artifactType="
                + artifactType + "]";
    }
}
