package io.github.piotr_janczukowicz.gitlab.api.users;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabUsersListMembershipsFilter(@Nullable GitLabUsersListMembershipsType type) {
    public static GitLabUsersListMembershipsFilter empty() {
        return GitLabUsersListMembershipsFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .value("type", type, GitLabUsersListMembershipsType::value)
                .build();
    }
}
