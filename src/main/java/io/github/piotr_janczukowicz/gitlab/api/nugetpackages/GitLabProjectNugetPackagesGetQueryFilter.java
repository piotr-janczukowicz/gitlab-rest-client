package io.github.piotr_janczukowicz.gitlab.api.nugetpackages;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectNugetPackagesGetQueryFilter(
        @Nullable String q,
        @Nullable Integer skip,
        @Nullable Integer take,
        @Nullable Boolean prerelease) {
    public static GitLabProjectNugetPackagesGetQueryFilter empty() {
        return GitLabProjectNugetPackagesGetQueryFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .text("q", q)
                .value("skip", skip)
                .value("take", take)
                .value("prerelease", prerelease)
                .build();
    }
}
