package io.github.piotr_janczukowicz.gitlab.api.nugetpackages;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMatches;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.gitlab.api.GitLabSchemaPatterns;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectNugetPackagesCallV2FindpackagesbyidFilter(String id) {
    private static final String PARAM_ID = "id";

    public GitLabProjectNugetPackagesCallV2FindpackagesbyidFilter {
        requireNotBlank(id, PARAM_ID);
        requireMatches(id, GitLabSchemaPatterns.NUGET_ID, PARAM_ID);
    }

    public static GitLabProjectNugetPackagesCallV2FindpackagesbyidFilter of(final String id) {
        return GitLabProjectNugetPackagesCallV2FindpackagesbyidFilterBuilder.builder()
                .id(id)
                .build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder().text(PARAM_ID, id).build();
    }
}
