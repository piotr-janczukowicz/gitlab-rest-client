package io.github.piotr_janczukowicz.gitlab.api.importrepositoryfromgithub;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireBetween;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMinLength;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.MapUtils;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabImportRepositoryFromGitHubCreatePayload(
        String personalAccessToken,
        long repoId,
        @Nullable String newName,
        String targetNamespace,
        @Nullable String githubHostname,

        @Nullable Map<String, Object> optionalStages,
        @Nullable GitLabImportRepositoryFromGitHubCreateTimeoutStrategy timeoutStrategy,
        @Nullable Integer paginationLimit) {
    public GitLabImportRepositoryFromGitHubCreatePayload {
        requireNonNull(personalAccessToken, "personalAccessToken");
        requireNonNull(targetNamespace, "targetNamespace");
        requireMinLength(targetNamespace, 1, "targetNamespace");
        optionalStages = MapUtils.deepCopy(optionalStages);
        requireBetween(paginationLimit, 1, 100, "paginationLimit");
    }

    /**
     * Describes this record without its secret.
     *
     * @return text with {@code personalAccessToken} redacted
     */
    @Override
    public String toString() {
        return "GitLabImportRepositoryFromGitHubCreatePayload[personalAccessToken=<redacted>, repoId=" + repoId
                + ", newName=" + newName + ", targetNamespace=" + targetNamespace + ", githubHostname=" + githubHostname
                + ", optionalStages=" + optionalStages + ", timeoutStrategy=" + timeoutStrategy + ", paginationLimit="
                + paginationLimit + "]";
    }
}
