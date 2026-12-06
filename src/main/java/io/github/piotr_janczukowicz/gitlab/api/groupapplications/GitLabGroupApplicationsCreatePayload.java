package io.github.piotr_janczukowicz.gitlab.api.groupapplications;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMinLength;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGroupApplicationsCreatePayload(
        String name,
        String redirectUri,
        String scopes,
        @Nullable Boolean confidential) {
    public GitLabGroupApplicationsCreatePayload {
        requireNonNull(name, "name");
        requireNonNull(redirectUri, "redirectUri");
        requireNonNull(scopes, "scopes");
        requireMinLength(scopes, 1, "scopes");
    }
}
