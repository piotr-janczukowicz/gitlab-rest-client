package io.github.piotr_janczukowicz.gitlab.api.members;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectMembersListAllFilter(
        @Nullable String query,
        @Nullable List<Long> userIds,
        @Nullable Boolean showSeatInfo,
        @Nullable GitLabProjectMembersListAllState state) {
    public GitLabProjectMembersListAllFilter {
        userIds = ListUtils.copy(userIds);
    }

    public static GitLabProjectMembersListAllFilter empty() {
        return GitLabProjectMembersListAllFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .text("query", query)
                .list("user_ids", userIds)
                .value("show_seat_info", showSeatInfo)
                .value("state", state, GitLabProjectMembersListAllState::value)
                .build();
    }
}
