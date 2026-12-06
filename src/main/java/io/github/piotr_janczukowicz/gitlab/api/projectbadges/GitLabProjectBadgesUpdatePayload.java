package io.github.piotr_janczukowicz.gitlab.api.projectbadges;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectBadgesUpdatePayload(
        @Nullable String linkUrl,
        @Nullable String imageUrl,
        @Nullable String name) {}
