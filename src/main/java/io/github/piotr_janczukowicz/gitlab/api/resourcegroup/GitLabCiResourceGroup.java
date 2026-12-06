package io.github.piotr_janczukowicz.gitlab.api.resourcegroup;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabCiResourceGroup(
        @Nullable Long id,
        @Nullable String key,
        @Nullable String processMode,
        @Nullable Instant createdAt,
        @Nullable Instant updatedAt) {}
