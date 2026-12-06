package io.github.piotr_janczukowicz.gitlab.api.serviceaccounts;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectServiceAccountsDeleteFilter(
        @Nullable Boolean hardDelete) {
    public static GitLabProjectServiceAccountsDeleteFilter empty() {
        return GitLabProjectServiceAccountsDeleteFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder().value("hard_delete", hardDelete).build();
    }
}
