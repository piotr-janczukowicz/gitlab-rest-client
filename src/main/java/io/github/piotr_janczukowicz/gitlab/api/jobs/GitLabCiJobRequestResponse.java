package io.github.piotr_janczukowicz.gitlab.api.jobs;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabCiJobRequestResponse(
        @Nullable String id,
        @Nullable String token,
        @Nullable String allowGitFetch,
        @Nullable GitLabCiJobRequestJobInfo jobInfo,
        @Nullable GitLabCiJobRequestGitInfo gitInfo,
        @Nullable GitLabCiJobRequestRunnerInfo runnerInfo,
        @Nullable String inputs,
        @Nullable String variables,
        @Nullable List<GitLabCiJobRequestStep> steps,
        @Nullable List<GitLabCiJobRequestHook> hooks,
        @Nullable GitLabCiJobRequestImage image,
        @Nullable List<GitLabCiJobRequestService> services,
        @Nullable List<GitLabCiJobRequestArtifacts> artifacts,
        @Nullable List<GitLabCiJobRequestCache> cache,
        @Nullable List<GitLabCiJobRequestCredentials> credentials,
        @Nullable String features,
        @Nullable List<GitLabCiJobRequestDependency> dependencies,
        @Nullable String run,
        @Nullable String suspendOptions,
        @Nullable String secrets,
        @Nullable String policyOptions) {
    /**
     * Describes this record without its secret.
     *
     * @return text with {@code token}, {@code secrets} redacted
     */
    @Override
    public String toString() {
        return "GitLabCiJobRequestResponse[id=" + id + ", token=<redacted>, allowGitFetch=" + allowGitFetch
                + ", jobInfo=" + jobInfo + ", gitInfo=" + gitInfo + ", runnerInfo=" + runnerInfo + ", inputs=" + inputs
                + ", variables=" + variables + ", steps=" + steps + ", hooks=" + hooks + ", image=" + image
                + ", services=" + services + ", artifacts=" + artifacts + ", cache=" + cache + ", credentials="
                + credentials + ", features=" + features + ", dependencies=" + dependencies + ", run=" + run
                + ", suspendOptions=" + suspendOptions + ", secrets=<redacted>, policyOptions=" + policyOptions + "]";
    }
}
