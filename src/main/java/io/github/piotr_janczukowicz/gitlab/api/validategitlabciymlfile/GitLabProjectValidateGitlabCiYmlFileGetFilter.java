package io.github.piotr_janczukowicz.gitlab.api.validategitlabciymlfile;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectValidateGitlabCiYmlFileGetFilter(
        @Deprecated @Nullable String sha,
        @Nullable String contentRef,
        @Nullable Boolean dryRun,
        @Nullable Boolean includeJobs,
        @Deprecated @Nullable String ref,
        @Nullable String dryRunRef) {
    public static GitLabProjectValidateGitlabCiYmlFileGetFilter empty() {
        return GitLabProjectValidateGitlabCiYmlFileGetFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .text("sha", sha)
                .text("content_ref", contentRef)
                .value("dry_run", dryRun)
                .value("include_jobs", includeJobs)
                .text("ref", ref)
                .text("dry_run_ref", dryRunRef)
                .build();
    }
}
