package io.github.piotr_janczukowicz.gitlab.api.users;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabMembership(
        @Nullable String sourceId,
        @Nullable String sourceName,
        @Nullable String sourceType,
        @Nullable String accessLevel) {}
