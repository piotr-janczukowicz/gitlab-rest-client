package io.github.piotr_janczukowicz.gitlab.api.userapplications;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMinLength;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabUserApplicationsUpdatePayload(
        @Nullable String name,
        @Nullable String scopes,
        @Nullable List<GitLabUserApplicationsUpdateGranularScope> granularScopes) {
    public GitLabUserApplicationsUpdatePayload {
        requireMinLength(scopes, 1, "scopes");
        granularScopes = ListUtils.copy(granularScopes);
    }
}
