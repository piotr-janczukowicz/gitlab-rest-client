package io.github.piotr_janczukowicz.gitlab.api.jobs;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectJobsCallArtifactsRawFilter(
        String job, @Nullable String jobToken, @Nullable Boolean searchRecentSuccessfulPipelines) {
    public GitLabProjectJobsCallArtifactsRawFilter {
        requireNotBlank(job, "job");
    }

    /**
     * Describes this record without its secret.
     *
     * @return text with {@code jobToken} redacted
     */
    @Override
    public String toString() {
        return "GitLabProjectJobsCallArtifactsRawFilter[job=" + job
                + ", jobToken=<redacted>, searchRecentSuccessfulPipelines=" + searchRecentSuccessfulPipelines + "]";
    }

    public static GitLabProjectJobsCallArtifactsRawFilter of(final String job) {
        return GitLabProjectJobsCallArtifactsRawFilterBuilder.builder().job(job).build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .text("job", job)
                .text("job_token", jobToken)
                .value("search_recent_successful_pipelines", searchRecentSuccessfulPipelines)
                .build();
    }
}
