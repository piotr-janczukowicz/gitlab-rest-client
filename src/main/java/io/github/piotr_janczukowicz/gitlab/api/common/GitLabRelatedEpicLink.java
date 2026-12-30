package io.github.piotr_janczukowicz.gitlab.api.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabRelatedEpicLink(
        @Nullable Long id,
        @Nullable GitLabEpic sourceEpic,
        @Nullable GitLabEpic targetEpic,
        @Nullable String linkType,
        @Nullable Instant createdAt,
        @Nullable Instant updatedAt) {}
