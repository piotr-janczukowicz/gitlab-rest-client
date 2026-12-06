package io.github.piotr_janczukowicz.gitlab.api.jobs;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectJobsGetArtifactsDownloadFilter(
        String job,
        @Nullable String jobToken,
        @Nullable Boolean searchRecentSuccessfulPipelines,
        @Nullable GitLabProjectJobsGetArtifactsDownloadMode downloadMode) {
    public GitLabProjectJobsGetArtifactsDownloadFilter {
        requireNotBlank(job, "job");
    }

    /**
     * Describes this record without its secret.
     *
     * @return text with {@code jobToken} redacted
     */
    @Override
    public String toString() {
        return "GitLabProjectJobsGetArtifactsDownloadFilter[job=" + job
                + ", jobToken=<redacted>, searchRecentSuccessfulPipelines=" + searchRecentSuccessfulPipelines
                + ", downloadMode=" + downloadMode + "]";
    }

    public static GitLabProjectJobsGetArtifactsDownloadFilter of(final String job) {
        return GitLabProjectJobsGetArtifactsDownloadFilterBuilder.builder()
                .job(job)
                .build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .text("job", job)
                .text("job_token", jobToken)
                .value("search_recent_successful_pipelines", searchRecentSuccessfulPipelines)
                .value("download_mode", downloadMode, GitLabProjectJobsGetArtifactsDownloadMode::value)
                .build();
    }
}
