package io.github.piotr_janczukowicz.gitlab.api.serviceaccounts;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.time.LocalDate;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectServiceAccountsCreatePersonalAccessTokenPayload(
        String name,
        @Nullable String description,
        @Nullable LocalDate expiresAt,
        List<GitLabProjectServiceAccountsCreatePersonalAccessTokenScope> scopes) {
    public GitLabProjectServiceAccountsCreatePersonalAccessTokenPayload {
        requireNonNull(name, "name");
        scopes = ListUtils.copyOf(scopes, "scopes");
    }
}
