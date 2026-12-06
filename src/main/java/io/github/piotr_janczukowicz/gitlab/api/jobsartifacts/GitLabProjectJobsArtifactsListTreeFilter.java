package io.github.piotr_janczukowicz.gitlab.api.jobsartifacts;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectJobsArtifactsListTreeFilter(
        @Nullable String path,
        @Nullable Boolean recursive,
        @Nullable String jobToken) {
    /**
     * Describes this record without its secret.
     *
     * @return text with {@code jobToken} redacted
     */
    @Override
    public String toString() {
        return "GitLabProjectJobsArtifactsListTreeFilter[path=" + path + ", recursive=" + recursive
                + ", jobToken=<redacted>]";
    }

    public static GitLabProjectJobsArtifactsListTreeFilter empty() {
        return GitLabProjectJobsArtifactsListTreeFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .text("path", path)
                .value("recursive", recursive)
                .text("job_token", jobToken)
                .build();
    }
}
