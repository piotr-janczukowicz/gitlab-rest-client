package io.github.piotr_janczukowicz.gitlab.api.repositoryfiles;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectRepositoryFilesHeadBlameFilter(String ref) {
    public GitLabProjectRepositoryFilesHeadBlameFilter {
        requireNotBlank(ref, "ref");
    }

    public static GitLabProjectRepositoryFilesHeadBlameFilter of(final String ref) {
        return GitLabProjectRepositoryFilesHeadBlameFilterBuilder.builder()
                .ref(ref)
                .build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder().text("ref", ref).build();
    }
}
