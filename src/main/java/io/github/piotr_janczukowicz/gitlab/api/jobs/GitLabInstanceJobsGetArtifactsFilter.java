package io.github.piotr_janczukowicz.gitlab.api.jobs;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabInstanceJobsGetArtifactsFilter(
        @Nullable String token,
        @Nullable Boolean directDownload,
        @Nullable GitLabInstanceJobsGetArtifactsDownloadMode downloadMode) {
    /**
     * Describes this record without its secret.
     *
     * @return text with {@code token} redacted
     */
    @Override
    public String toString() {
        return "GitLabInstanceJobsGetArtifactsFilter[token=<redacted>, directDownload=" + directDownload
                + ", downloadMode=" + downloadMode + "]";
    }

    public static GitLabInstanceJobsGetArtifactsFilter empty() {
        return GitLabInstanceJobsGetArtifactsFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .text("token", token)
                .value("direct_download", directDownload)
                .value("download_mode", downloadMode, GitLabInstanceJobsGetArtifactsDownloadMode::value)
                .build();
    }
}
