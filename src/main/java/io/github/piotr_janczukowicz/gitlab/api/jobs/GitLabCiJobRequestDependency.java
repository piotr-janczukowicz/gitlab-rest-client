package io.github.piotr_janczukowicz.gitlab.api.jobs;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabCiJobArtifactFile;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabCiJobRequestDependency(
        @Nullable Long id,
        @Nullable String name,
        @Nullable String token,
        @Nullable GitLabCiJobArtifactFile artifactsFile) {
    /**
     * Describes this record without its secret.
     *
     * @return text with {@code token} redacted
     */
    @Override
    public String toString() {
        return "GitLabCiJobRequestDependency[id=" + id + ", name=" + name + ", token=<redacted>, artifactsFile="
                + artifactsFile + "]";
    }
}
