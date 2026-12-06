package io.github.piotr_janczukowicz.gitlab.api.deploytokens;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectDeployTokensCreatePayload(
        String name,
        List<GitLabDeployTokenScope> scopes,
        @Nullable Instant expiresAt,
        @Nullable String username) {
    public GitLabProjectDeployTokensCreatePayload {
        requireNonNull(name, "name");
        scopes = ListUtils.copyOf(scopes, "scopes");
    }
}
