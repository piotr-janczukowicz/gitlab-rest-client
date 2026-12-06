package io.github.piotr_janczukowicz.gitlab.api.repositoryfiles;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectRepositoryFilesHeadFilter(String ref) {
    public GitLabProjectRepositoryFilesHeadFilter {
        requireNotBlank(ref, "ref");
    }

    public static GitLabProjectRepositoryFilesHeadFilter of(final String ref) {
        return GitLabProjectRepositoryFilesHeadFilterBuilder.builder().ref(ref).build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder().text("ref", ref).build();
    }
}
