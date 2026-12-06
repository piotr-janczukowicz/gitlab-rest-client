package io.github.piotr_janczukowicz.gitlab.api.environments;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireBetween;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.time.Instant;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectEnvironmentsDeleteReviewAppFilter(
        @Nullable Instant before,
        @Nullable Integer limit,
        @Nullable Boolean dryRun) {
    public GitLabProjectEnvironmentsDeleteReviewAppFilter {
        requireBetween(limit, 1, 1000, "limit");
    }

    public static GitLabProjectEnvironmentsDeleteReviewAppFilter empty() {
        return GitLabProjectEnvironmentsDeleteReviewAppFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .value("before", before)
                .value("limit", limit)
                .value("dry_run", dryRun)
                .build();
    }
}
