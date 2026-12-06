package io.github.piotr_janczukowicz.gitlab.api.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabContainerRegistryRepository(
        @Nullable Long id,
        @Nullable String name,
        @Nullable String path,
        @Nullable Long projectId,
        @Nullable String location,
        @Nullable Instant createdAt,
        @Nullable Instant cleanupPolicyStartedAt,
        @Nullable Integer tagsCount,
        @Nullable List<GitLabContainerRegistryTag> tags,
        @Nullable String deleteApiPath,
        @Nullable Long size,
        @Nullable String status) {}
