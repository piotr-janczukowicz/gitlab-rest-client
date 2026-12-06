package io.github.piotr_janczukowicz.gitlab.api.jobsartifacts;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectJobsArtifactsGetFilter(
        @Nullable GitLabProjectJobsArtifactsGetFileType fileType,
        @Nullable String jobToken,
        @Nullable GitLabProjectJobsArtifactsGetDownloadMode downloadMode) {
    /**
     * Describes this record without its secret.
     *
     * @return text with {@code jobToken} redacted
     */
    @Override
    public String toString() {
        return "GitLabProjectJobsArtifactsGetFilter[fileType=" + fileType + ", jobToken=<redacted>, downloadMode="
                + downloadMode + "]";
    }

    public static GitLabProjectJobsArtifactsGetFilter empty() {
        return GitLabProjectJobsArtifactsGetFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .value("file_type", fileType, GitLabProjectJobsArtifactsGetFileType::value)
                .text("job_token", jobToken)
                .value("download_mode", downloadMode, GitLabProjectJobsArtifactsGetDownloadMode::value)
                .build();
    }
}
