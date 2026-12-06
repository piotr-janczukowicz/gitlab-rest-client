package io.github.piotr_janczukowicz.gitlab.api.deploytokens;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabDeployToken(
        @Nullable Long id,
        @Nullable String name,
        @Nullable String username,
        @Nullable Instant expiresAt,
        @Nullable List<String> scopes,
        @Nullable Boolean revoked,
        @Nullable Boolean expired) {}
