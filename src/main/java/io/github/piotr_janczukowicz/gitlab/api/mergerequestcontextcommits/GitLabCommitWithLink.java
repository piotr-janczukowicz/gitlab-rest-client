package io.github.piotr_janczukowicz.gitlab.api.mergerequestcontextcommits;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.time.OffsetDateTime;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabCommitWithLink(
        @Nullable String id,
        @Nullable String shortId,

        @Nullable OffsetDateTime createdAt,
        @Nullable List<String> parentIds,
        @Nullable String title,
        @Nullable String message,
        @Nullable String authorName,
        @Nullable String authorEmail,

        @Nullable OffsetDateTime authoredDate,
        @Nullable String committerName,
        @Nullable String committerEmail,

        @Nullable OffsetDateTime committedDate,
        @Nullable Map<String, Object> trailers,
        @Nullable Map<String, Object> extendedTrailers,
        @Nullable String webUrl,
        @Nullable GitLabUserPath author,
        @Nullable String authorGravatarUrl,
        @Nullable String commitUrl,
        @Nullable String commitPath,
        @Nullable String descriptionHtml,
        @Nullable String titleHtml,
        @Nullable String signatureHtml,
        @Nullable String prevCommitId,
        @Nullable String nextCommitId,
        @Nullable String pipelineStatusPath) {}
