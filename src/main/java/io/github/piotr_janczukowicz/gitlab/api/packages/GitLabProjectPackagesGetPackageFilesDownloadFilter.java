package io.github.piotr_janczukowicz.gitlab.api.packages;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectPackagesGetPackageFilesDownloadFilter(
        @Nullable GitLabProjectPackagesGetPackageFilesDownloadMode downloadMode) {
    public static GitLabProjectPackagesGetPackageFilesDownloadFilter empty() {
        return GitLabProjectPackagesGetPackageFilesDownloadFilterBuilder.builder()
                .build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .value("download_mode", downloadMode, GitLabProjectPackagesGetPackageFilesDownloadMode::value)
                .build();
    }
}
