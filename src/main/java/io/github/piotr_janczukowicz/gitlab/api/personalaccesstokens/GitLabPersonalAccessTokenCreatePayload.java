package io.github.piotr_janczukowicz.gitlab.api.personalaccesstokens;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.time.LocalDate;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabPersonalAccessTokenCreatePayload(
        String name,
        @Nullable String description,
        @Nullable LocalDate expiresAt,
        @Nullable List<GitLabPersonalAccessTokenCreateGranularScope> granularScopes,
        @Nullable List<GitLabPersonalAccessTokenCreateScope> scopes) {
    public GitLabPersonalAccessTokenCreatePayload {
        requireNonNull(name, "name");
        granularScopes = ListUtils.copy(granularScopes);
        scopes = ListUtils.copy(scopes);
        if ((granularScopes == null && scopes == null) || (granularScopes != null && scopes != null)) {
            throw new IllegalArgumentException("exactly one of granularScopes or scopes is required");
        }
    }
}
