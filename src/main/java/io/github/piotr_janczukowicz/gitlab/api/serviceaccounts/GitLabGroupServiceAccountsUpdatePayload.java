package io.github.piotr_janczukowicz.gitlab.api.serviceaccounts;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGroupServiceAccountsUpdatePayload(
        @Nullable String name,
        @Nullable String username,
        @Nullable String email) {}
