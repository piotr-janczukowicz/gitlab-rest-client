package io.github.piotr_janczukowicz.gitlab.api.jobs;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabInstanceJobsGetRuntimeEnvironmentKeyFilter(
        @Nullable String token) {
    /**
     * Describes this record without its secret.
     *
     * @return text with {@code token} redacted
     */
    @Override
    public String toString() {
        return "GitLabInstanceJobsGetRuntimeEnvironmentKeyFilter[token=<redacted>]";
    }

    public static GitLabInstanceJobsGetRuntimeEnvironmentKeyFilter empty() {
        return GitLabInstanceJobsGetRuntimeEnvironmentKeyFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder().text("token", token).build();
    }
}
