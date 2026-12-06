package io.github.piotr_janczukowicz.gitlab.api.users;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import io.github.piotr_janczukowicz.util.MapUtils;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabUsersGetFilter(
        @Nullable Boolean withCustomAttributes, @Nullable Map<String, Object> customAttributes) {

    public GitLabUsersGetFilter {
        customAttributes = MapUtils.deepCopy(customAttributes);
    }

    public static GitLabUsersGetFilter empty() {
        return GitLabUsersGetFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .value("with_custom_attributes", withCustomAttributes)
                .map("custom_attributes", customAttributes)
                .build();
    }
}
