package io.github.piotr_janczukowicz.gitlab.api.nugetpackages;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMatches;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.github.piotr_janczukowicz.gitlab.api.GitLabSchemaPatterns;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectNugetPackagesCallV2PackagesFilter(
        @JsonProperty("$filter") String filter) {
    public GitLabProjectNugetPackagesCallV2PackagesFilter {
        requireNotBlank(filter, "filter");
        requireMatches(filter, GitLabSchemaPatterns.NUGET_ID, "filter");
    }

    public static GitLabProjectNugetPackagesCallV2PackagesFilter of(final String filter) {
        return GitLabProjectNugetPackagesCallV2PackagesFilterBuilder.builder()
                .filter(filter)
                .build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder().text("$filter", filter).build();
    }
}
