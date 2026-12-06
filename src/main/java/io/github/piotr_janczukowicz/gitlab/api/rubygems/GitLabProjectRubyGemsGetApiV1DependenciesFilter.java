package io.github.piotr_janczukowicz.gitlab.api.rubygems;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectRubyGemsGetApiV1DependenciesFilter(
        @Nullable List<String> gems) {
    public GitLabProjectRubyGemsGetApiV1DependenciesFilter {
        gems = ListUtils.copy(gems);
    }

    public static GitLabProjectRubyGemsGetApiV1DependenciesFilter empty() {
        return GitLabProjectRubyGemsGetApiV1DependenciesFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder().list("gems", gems).build();
    }
}
