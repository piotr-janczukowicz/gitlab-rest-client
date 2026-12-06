package io.github.piotr_janczukowicz.gitlab.api.repositories;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMaxLength;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectRepositoriesListTreeFilter(
        @Nullable String ref,
        @Nullable String path,
        @Nullable Boolean recursive,
        @Nullable Boolean withLastCommit,
        @Nullable String pageToken) {
    public GitLabProjectRepositoriesListTreeFilter {
        requireMaxLength(ref, 1024, "ref");
        requireMaxLength(path, 1024, "path");
    }

    /**
     * Describes this record without its secret.
     *
     * @return text with {@code pageToken} redacted
     */
    @Override
    public String toString() {
        return "GitLabProjectRepositoriesListTreeFilter[ref=" + ref + ", path=" + path + ", recursive=" + recursive
                + ", withLastCommit=" + withLastCommit + ", pageToken=<redacted>]";
    }

    public static GitLabProjectRepositoriesListTreeFilter empty() {
        return GitLabProjectRepositoriesListTreeFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .text("ref", ref)
                .text("path", path)
                .value("recursive", recursive)
                .value("with_last_commit", withLastCommit)
                .text("page_token", pageToken)
                .build();
    }
}
