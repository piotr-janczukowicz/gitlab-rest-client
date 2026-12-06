package io.github.piotr_janczukowicz.gitlab.api.projects;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.time.Instant;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectListAnalyticsDeploymentFrequencyFilter(
        String environment,
        Instant from,
        @Nullable Instant to,
        @Nullable GitLabProjectListAnalyticsDeploymentFrequencyInterval interval) {
    public GitLabProjectListAnalyticsDeploymentFrequencyFilter {
        requireNotBlank(environment, "environment");
        requireNonNull(from, "from");
    }

    public static GitLabProjectListAnalyticsDeploymentFrequencyFilter of(final String environment, final Instant from) {
        return GitLabProjectListAnalyticsDeploymentFrequencyFilterBuilder.builder()
                .environment(environment)
                .from(from)
                .build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .text("environment", environment)
                .value("from", from)
                .value("to", to)
                .value("interval", interval, GitLabProjectListAnalyticsDeploymentFrequencyInterval::value)
                .build();
    }
}
