package io.github.piotr_janczukowicz.gitlab.api.projects;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectGetApprovalSettingsFilter(
        @Nullable String targetBranch) {
    public static GitLabProjectGetApprovalSettingsFilter empty() {
        return GitLabProjectGetApprovalSettingsFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder().text("target_branch", targetBranch).build();
    }
}
