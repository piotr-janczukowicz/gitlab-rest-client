package io.github.piotr_janczukowicz.gitlab.api.repositories;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectRepositoriesGetMergeBaseFilter(List<String> refs) {
    public GitLabProjectRepositoriesGetMergeBaseFilter {
        refs = ListUtils.copyOf(refs, "refs");
    }

    public static GitLabProjectRepositoriesGetMergeBaseFilter of(final List<String> refs) {
        return GitLabProjectRepositoriesGetMergeBaseFilterBuilder.builder()
                .refs(refs)
                .build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder().list("refs", refs).build();
    }
}
