package io.github.piotr_janczukowicz.gitlab.api.members;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectMembersDeleteFilter(
        @Nullable Boolean skipSubresources, @Nullable Boolean unassignIssuables) {
    public static GitLabProjectMembersDeleteFilter empty() {
        return GitLabProjectMembersDeleteFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .value("skip_subresources", skipSubresources)
                .value("unassign_issuables", unassignIssuables)
                .build();
    }
}
