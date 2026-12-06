package io.github.piotr_janczukowicz.gitlab.api.applications;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMinLength;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabApplicationsCreatePayload(
        String name,
        String redirectUri,
        String scopes,
        @Nullable Boolean confidential,
        @Nullable List<GitLabApplicationsCreateGranularScope> granularScopes) {
    public GitLabApplicationsCreatePayload {
        requireNonNull(name, "name");
        requireNonNull(redirectUri, "redirectUri");
        requireNonNull(scopes, "scopes");
        requireMinLength(scopes, 1, "scopes");
        granularScopes = ListUtils.copy(granularScopes);
    }
}
