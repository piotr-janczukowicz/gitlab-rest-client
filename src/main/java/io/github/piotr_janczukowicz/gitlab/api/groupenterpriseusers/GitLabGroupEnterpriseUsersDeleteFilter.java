package io.github.piotr_janczukowicz.gitlab.api.groupenterpriseusers;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGroupEnterpriseUsersDeleteFilter(
        @Nullable Boolean hardDelete) {
    public static GitLabGroupEnterpriseUsersDeleteFilter empty() {
        return GitLabGroupEnterpriseUsersDeleteFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder().value("hard_delete", hardDelete).build();
    }
}
