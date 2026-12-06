package io.github.piotr_janczukowicz.gitlab.api.projects;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabPublicGroupDetails(
        @Nullable Long id,
        @Nullable String webUrl,
        @Nullable String name,
        @Nullable String avatarUrl,
        @Nullable String fullName,
        @Nullable String fullPath) {}
