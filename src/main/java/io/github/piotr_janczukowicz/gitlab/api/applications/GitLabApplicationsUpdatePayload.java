package io.github.piotr_janczukowicz.gitlab.api.applications;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMinLength;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabApplicationsUpdatePayload(
        @Nullable String name,
        @Nullable String scopes,
        @Nullable List<GitLabApplicationsUpdateGranularScope> granularScopes) {
    public GitLabApplicationsUpdatePayload {
        requireMinLength(scopes, 1, "scopes");
        granularScopes = ListUtils.copy(granularScopes);
    }
}
