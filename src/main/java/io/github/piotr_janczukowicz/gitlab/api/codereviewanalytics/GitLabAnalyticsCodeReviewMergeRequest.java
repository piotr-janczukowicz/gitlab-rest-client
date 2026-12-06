package io.github.piotr_janczukowicz.gitlab.api.codereviewanalytics;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabMilestone;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabUserBasic;
import java.time.Instant;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabAnalyticsCodeReviewMergeRequest(
        @Nullable Long id,
        @Nullable Long iid,
        @Nullable Long projectId,
        @Nullable String title,
        @Nullable String description,
        @Nullable String state,
        @Nullable Instant createdAt,
        @Nullable Instant updatedAt,
        @Nullable String webUrl,
        @Nullable GitLabMilestone milestone,
        @Nullable GitLabUserBasic author,
        @Nullable List<GitLabUserBasic> approvedBy,
        @Nullable Integer notesCount,
        @Nullable Integer reviewTime,

        @Nullable Map<String, Object> diffStats) {}
