package io.github.piotr_janczukowicz.gitlab.api.dependencymanagement;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabDependencyManagementListFilter(String id) {
    public GitLabDependencyManagementListFilter {
        requireNotBlank(id, "id");
    }

    public static GitLabDependencyManagementListFilter of(final String id) {
        return GitLabDependencyManagementListFilterBuilder.builder().id(id).build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder().text("id", id).build();
    }
}
