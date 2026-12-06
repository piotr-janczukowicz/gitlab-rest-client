package io.github.piotr_janczukowicz.gitlab.api.userapplications;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMinLength;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabUserApplicationsUpdatePayload(
        @Nullable String name, @Nullable String scopes) {
    public GitLabUserApplicationsUpdatePayload {
        requireMinLength(scopes, 1, "scopes");
    }
}
