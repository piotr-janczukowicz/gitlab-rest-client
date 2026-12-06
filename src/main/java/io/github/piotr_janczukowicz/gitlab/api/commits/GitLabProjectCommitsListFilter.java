package io.github.piotr_janczukowicz.gitlab.api.commits;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.time.Instant;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectCommitsListFilter(
        @Nullable String refName,
        @Nullable Instant since,
        @Nullable Instant until,
        @Nullable String path,
        @Nullable Boolean follow,
        @Nullable String author,
        @Nullable Boolean all,
        @Nullable Boolean withStats,
        @Nullable Boolean firstParent,
        @Nullable GitLabProjectCommitsListOrder order,
        @Nullable Boolean trailers,
        @Nullable String pageToken) {
    /**
     * Describes this record without its secret.
     *
     * @return text with {@code pageToken} redacted
     */
    @Override
    public String toString() {
        return "GitLabProjectCommitsListFilter[refName=" + refName + ", since=" + since + ", until=" + until + ", path="
                + path + ", follow=" + follow + ", author=" + author + ", all=" + all + ", withStats=" + withStats
                + ", firstParent=" + firstParent + ", order=" + order + ", trailers=" + trailers
                + ", pageToken=<redacted>]";
    }

    public static GitLabProjectCommitsListFilter empty() {
        return GitLabProjectCommitsListFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .text("ref_name", refName)
                .value("since", since)
                .value("until", until)
                .text("path", path)
                .value("follow", follow)
                .text("author", author)
                .value("all", all)
                .value("with_stats", withStats)
                .value("first_parent", firstParent)
                .value("order", order, GitLabProjectCommitsListOrder::value)
                .value("trailers", trailers)
                .text("page_token", pageToken)
                .build();
    }
}
