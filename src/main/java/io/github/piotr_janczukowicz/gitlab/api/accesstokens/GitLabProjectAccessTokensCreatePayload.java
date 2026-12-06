package io.github.piotr_janczukowicz.gitlab.api.accesstokens;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabAccessLevel;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.time.LocalDate;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectAccessTokensCreatePayload(
        String name,
        @Nullable String description,
        @Nullable LocalDate expiresAt,
        List<GitLabAccessTokenScope> scopes,
        @Nullable GitLabAccessLevel accessLevel) {
    public GitLabProjectAccessTokensCreatePayload {
        requireNonNull(name, "name");
        scopes = ListUtils.copyOf(scopes, "scopes");
    }
}
