package io.github.piotr_janczukowicz.gitlab.api.members;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectMembersListFilter(
        @Nullable String query,
        @Nullable List<Long> userIds,
        @Nullable List<Integer> skipUsers,
        @Nullable Boolean showSeatInfo,
        @Nullable Boolean withSamlIdentity) {
    public GitLabProjectMembersListFilter {
        userIds = ListUtils.copy(userIds);
        skipUsers = ListUtils.copy(skipUsers);
    }

    public static GitLabProjectMembersListFilter empty() {
        return GitLabProjectMembersListFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .text("query", query)
                .list("user_ids", userIds)
                .list("skip_users", skipUsers)
                .value("show_seat_info", showSeatInfo)
                .value("with_saml_identity", withSamlIdentity)
                .build();
    }
}
