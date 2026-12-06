package io.github.piotr_janczukowicz.gitlab.api.releases;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectReleasesGetFilter(@Nullable Boolean includeHtmlDescription) {
    public static GitLabProjectReleasesGetFilter empty() {
        return GitLabProjectReleasesGetFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .value("include_html_description", includeHtmlDescription)
                .build();
    }
}
