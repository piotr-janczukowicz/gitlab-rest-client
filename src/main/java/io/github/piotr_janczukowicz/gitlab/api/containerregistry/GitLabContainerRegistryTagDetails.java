package io.github.piotr_janczukowicz.gitlab.api.containerregistry;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabContainerRegistryTagDetails(
        @Nullable String name,
        @Nullable String path,
        @Nullable String location,
        @Nullable String revision,
        @Nullable String shortRevision,
        @Nullable String digest,
        @Nullable Instant createdAt,
        @Nullable Long totalSize) {}
