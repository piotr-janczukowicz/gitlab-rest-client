package io.github.piotr_janczukowicz.gitlab.api.terraformstate;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMaxLength;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectTerraformStateDeleteStateLockFilter(
        @JsonProperty("ID") @Nullable String lockId) {
    public GitLabProjectTerraformStateDeleteStateLockFilter {
        requireMaxLength(lockId, 255, "lockId");
    }

    public static GitLabProjectTerraformStateDeleteStateLockFilter empty() {
        return GitLabProjectTerraformStateDeleteStateLockFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder().text("ID", lockId).build();
    }
}
