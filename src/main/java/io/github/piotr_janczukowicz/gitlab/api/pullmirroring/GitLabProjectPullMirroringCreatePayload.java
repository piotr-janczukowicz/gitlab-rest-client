package io.github.piotr_janczukowicz.gitlab.api.pullmirroring;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectPullMirroringCreatePayload(
        @Nullable String action,
        @JsonProperty("pull_request.number") @Nullable Integer pullRequestNumber,
        @JsonProperty("pull_request.head.ref") @Nullable String pullRequestHeadRef,
        @JsonProperty("pull_request.head.sha") @Nullable String pullRequestHeadSha,

        @JsonProperty("pull_request.head.repo.full_name") @Nullable String pullRequestHeadRepoFullName,

        @JsonProperty("pull_request.base.ref") @Nullable String pullRequestBaseRef,
        @JsonProperty("pull_request.base.sha") @Nullable String pullRequestBaseSha,

        @JsonProperty("pull_request.base.repo.full_name") @Nullable String pullRequestBaseRepoFullName,

        @Nullable Boolean force) {}
