package io.github.piotr_janczukowicz.gitlab.api.topics;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectTopic(
        @Nullable Long id,
        @Nullable String name,
        @Nullable String title,
        @Nullable String description,
        @Nullable Integer totalProjectsCount,
        @Nullable Long organizationId,
        @Nullable String avatarUrl) {}
