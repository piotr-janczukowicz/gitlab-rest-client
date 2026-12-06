package io.github.piotr_janczukowicz.gitlab.api.terraformmodules;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectTerraformModulesCallByModuleVersionFilter(
        @JsonProperty("terraform-get") @Nullable GitLabProjectTerraformModulesCallByModuleVersionTerraformGet terraformGet) {
    public static GitLabProjectTerraformModulesCallByModuleVersionFilter empty() {
        return GitLabProjectTerraformModulesCallByModuleVersionFilterBuilder.builder()
                .build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .value(
                        "terraform-get",
                        terraformGet,
                        GitLabProjectTerraformModulesCallByModuleVersionTerraformGet::value)
                .build();
    }
}
