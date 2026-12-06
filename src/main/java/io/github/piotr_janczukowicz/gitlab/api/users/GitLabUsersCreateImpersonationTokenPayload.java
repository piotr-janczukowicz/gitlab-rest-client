package io.github.piotr_janczukowicz.gitlab.api.users;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.time.LocalDate;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabUsersCreateImpersonationTokenPayload(
        String name,
        @Nullable String description,
        @Nullable LocalDate expiresAt,
        @Nullable List<String> scopes,
        @Nullable List<GitLabUsersCreateImpersonationTokenGranularScope> granularScopes) {
    public GitLabUsersCreateImpersonationTokenPayload {
        requireNonNull(name, "name");
        scopes = ListUtils.copy(scopes);
        granularScopes = ListUtils.copy(granularScopes);
        if ((scopes == null && granularScopes == null) || (scopes != null && granularScopes != null)) {
            throw new IllegalArgumentException("exactly one of scopes or granularScopes is required");
        }
    }
}
