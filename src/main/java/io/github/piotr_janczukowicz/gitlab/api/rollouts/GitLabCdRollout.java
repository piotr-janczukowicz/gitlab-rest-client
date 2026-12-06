package io.github.piotr_janczukowicz.gitlab.api.rollouts;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabCdRollout(
        @Nullable Long id,
        @Nullable Long iid,
        @Nullable String state,
        @Nullable String workflowRef,
        @Nullable Instant startedAt,
        @Nullable Instant finishedAt) {}
