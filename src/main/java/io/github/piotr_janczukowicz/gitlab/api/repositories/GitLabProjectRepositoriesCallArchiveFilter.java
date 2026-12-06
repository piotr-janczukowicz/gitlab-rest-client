package io.github.piotr_janczukowicz.gitlab.api.repositories;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectRepositoriesCallArchiveFilter(
        @Nullable String sha,
        @Nullable GitLabProjectRepositoriesCallArchiveRefType refType,
        @Nullable String format,
        @Nullable String path,
        @Nullable Boolean includeLfsBlobs,
        @Nullable List<String> excludePaths) {
    public GitLabProjectRepositoriesCallArchiveFilter {
        excludePaths = ListUtils.copy(excludePaths);
    }

    public static GitLabProjectRepositoriesCallArchiveFilter empty() {
        return GitLabProjectRepositoriesCallArchiveFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .text("sha", sha)
                .value("ref_type", refType, GitLabProjectRepositoriesCallArchiveRefType::value)
                .text("format", format)
                .text("path", path)
                .value("include_lfs_blobs", includeLfsBlobs)
                .list("exclude_paths", excludePaths)
                .build();
    }
}
