package io.github.piotr_janczukowicz.gitlab.api.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import java.time.OffsetDateTime;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonTypeInfo(use = JsonTypeInfo.Id.NONE)
public record GitLabCommitDetail(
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
        @Nullable GitLabCommitStats stats,
        @Nullable String status,
        @Nullable Long projectId,
        @Nullable GitLabCiPipelineBasic lastPipeline)
        implements GitLabProjectSearchListItem {}
