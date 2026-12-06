package io.github.piotr_janczukowicz.gitlab.api.members;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabPendingMember(
        @Nullable Long id,
        @Nullable String name,
        @Nullable String username,
        @Nullable String email,
        @Nullable String webUrl,
        @Nullable Boolean invited,
        @Nullable String avatarUrl,
        @Nullable Boolean approved) {}
