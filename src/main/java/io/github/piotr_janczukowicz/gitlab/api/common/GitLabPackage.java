package io.github.piotr_janczukowicz.gitlab.api.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabPackage(
        @Nullable Long id,
        @Nullable String name,
        @Nullable String conanPackageName,
        @Nullable String version,
        @Nullable GitLabPackageType packageType,
        @Nullable String status,
        @JsonProperty("_links") @Nullable GitLabPackageLinks links,
        @Nullable Instant createdAt,
        @Nullable Instant lastDownloadedAt,
        @Nullable Long creatorId,
        @Nullable Long projectId,
        @Nullable String projectPath,
        @Nullable List<GitLabPackageTag> tags,
        @Nullable GitLabPackagePipeline pipeline,
        @Nullable List<GitLabPackagePipeline> pipelines,
        @Nullable List<GitLabPackageVersion> versions) {}
