package io.github.piotr_janczukowicz.gitlab.api.planlimits;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabPlanLimitsGetFilter(@Nullable GitLabPlanLimitsGetPlanName planName) {
    public static GitLabPlanLimitsGetFilter empty() {
        return GitLabPlanLimitsGetFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .value("plan_name", planName, GitLabPlanLimitsGetPlanName::value)
                .build();
    }
}
