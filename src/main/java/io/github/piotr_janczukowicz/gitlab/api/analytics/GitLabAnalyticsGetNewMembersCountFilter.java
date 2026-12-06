package io.github.piotr_janczukowicz.gitlab.api.analytics;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabAnalyticsGetNewMembersCountFilter(String groupPath) {
    public GitLabAnalyticsGetNewMembersCountFilter {
        requireNotBlank(groupPath, "groupPath");
    }

    public static GitLabAnalyticsGetNewMembersCountFilter of(final String groupPath) {
        return GitLabAnalyticsGetNewMembersCountFilterBuilder.builder()
                .groupPath(groupPath)
                .build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder().text("group_path", groupPath).build();
    }
}
