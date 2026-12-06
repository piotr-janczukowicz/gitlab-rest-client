package io.github.piotr_janczukowicz.gitlab.api.projects;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectListUsersFilter(
        @Nullable String search, @Nullable List<Integer> skipUsers) {
    public GitLabProjectListUsersFilter {
        skipUsers = ListUtils.copy(skipUsers);
    }

    public static GitLabProjectListUsersFilter empty() {
        return GitLabProjectListUsersFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .text("search", search)
                .list("skip_users", skipUsers)
                .build();
    }
}
