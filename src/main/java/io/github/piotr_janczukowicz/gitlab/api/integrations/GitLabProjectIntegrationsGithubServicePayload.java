package io.github.piotr_janczukowicz.gitlab.api.integrations;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectIntegrationsGithubServicePayload(
        String token,
        String repositoryUrl,
        @Nullable Boolean staticContext,
        @Nullable Boolean pipelineEvents,
        @Nullable Boolean useInheritedSettings) {
    public GitLabProjectIntegrationsGithubServicePayload {
        requireNonNull(token, "token");
        requireNonNull(repositoryUrl, "repositoryUrl");
    }

    /**
     * Describes this record without its secret.
     *
     * @return text with {@code token} redacted
     */
    @Override
    public String toString() {
        return "GitLabProjectIntegrationsGithubServicePayload[token=<redacted>, repositoryUrl=" + repositoryUrl
                + ", staticContext=" + staticContext + ", pipelineEvents=" + pipelineEvents + ", useInheritedSettings="
                + useInheritedSettings + "]";
    }
}
