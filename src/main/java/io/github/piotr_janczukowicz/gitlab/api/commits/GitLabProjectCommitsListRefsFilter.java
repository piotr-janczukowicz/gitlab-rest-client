package io.github.piotr_janczukowicz.gitlab.api.commits;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectCommitsListRefsFilter(@Nullable GitLabProjectCommitsListRefsType type) {
    public static GitLabProjectCommitsListRefsFilter empty() {
        return GitLabProjectCommitsListRefsFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .value("type", type, GitLabProjectCommitsListRefsType::value)
                .build();
    }
}
