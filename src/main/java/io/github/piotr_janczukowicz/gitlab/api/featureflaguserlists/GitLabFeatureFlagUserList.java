package io.github.piotr_janczukowicz.gitlab.api.featureflaguserlists;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabFeatureFlagUserList(
        @Nullable Long id,
        @Nullable Long iid,
        @Nullable String name,
        @Nullable String userXids,
        @Nullable Long projectId,
        @Nullable Instant createdAt,
        @Nullable Instant updatedAt,
        @Nullable String path,
        @Nullable String editPath) {}
