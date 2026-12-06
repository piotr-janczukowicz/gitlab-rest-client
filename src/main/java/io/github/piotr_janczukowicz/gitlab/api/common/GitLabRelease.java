package io.github.piotr_janczukowicz.gitlab.api.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabRelease(
        @Nullable String name,
        @Nullable String tagName,
        @Nullable String description,
        @Nullable Instant createdAt,
        @Nullable Instant releasedAt,
        @Nullable Boolean upcomingRelease,
        @Nullable String descriptionHtml,
        @Nullable GitLabUserBasic author,
        @Nullable GitLabCommit commit,
        @Nullable List<GitLabMilestoneWithStats> milestones,
        @Nullable String commitPath,
        @Nullable String tagPath,
        @Nullable GitLabReleaseAssets assets,
        @Nullable List<GitLabReleaseEvidence> evidences,
        @JsonProperty("_links") @Nullable GitLabReleaseLinks links,
        @Nullable List<String> warnings) {}
