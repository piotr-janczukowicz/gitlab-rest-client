package io.github.piotr_janczukowicz.gitlab.api.groups;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.time.LocalDate;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGroupDeleteManageResourceAccessTokenFilter(
        @Nullable LocalDate expiresAt) {
    public static GitLabGroupDeleteManageResourceAccessTokenFilter empty() {
        return GitLabGroupDeleteManageResourceAccessTokenFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder().value("expires_at", expiresAt).build();
    }
}
