package io.github.piotr_janczukowicz.gitlab.api.grouplabels;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Deprecated
public record GitLabGroupLabelsDeleteFilter(String name) {
    public GitLabGroupLabelsDeleteFilter {
        requireNotBlank(name, "name");
    }

    public static GitLabGroupLabelsDeleteFilter of(final String name) {
        return GitLabGroupLabelsDeleteFilterBuilder.builder().name(name).build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder().text("name", name).build();
    }
}
