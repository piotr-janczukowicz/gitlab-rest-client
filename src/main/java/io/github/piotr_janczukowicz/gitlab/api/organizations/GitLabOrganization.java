package io.github.piotr_janczukowicz.gitlab.api.organizations;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabOrganization(
        @Nullable Long id,
        @Nullable String uuid,
        @Nullable String name,
        @Nullable String path,
        @Nullable String description,
        @Nullable String visibility,
        @Nullable Instant createdAt,
        @Nullable Instant updatedAt,
        @Nullable String webUrl,
        @Nullable String avatarUrl) {}
