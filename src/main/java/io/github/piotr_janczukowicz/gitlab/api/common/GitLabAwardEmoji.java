package io.github.piotr_janczukowicz.gitlab.api.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabAwardEmoji(
        @Nullable Long id,
        @Nullable String name,
        @Nullable GitLabUserBasic user,
        @Nullable Instant createdAt,
        @Nullable Instant updatedAt,
        @Nullable Long awardableId,
        @Nullable String awardableType,
        @Nullable String url) {}
