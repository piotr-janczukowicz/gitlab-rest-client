package io.github.piotr_janczukowicz.gitlab.api.jobs;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireAtLeast;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireBetween;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectJobsGetTraceFilter(
        @Nullable Integer byteOffset, @Nullable Integer byteLimit) {
    public GitLabProjectJobsGetTraceFilter {
        requireAtLeast(byteOffset, 0, "byteOffset");
        requireBetween(byteLimit, 1, 512_000, "byteLimit");
    }

    public static GitLabProjectJobsGetTraceFilter empty() {
        return GitLabProjectJobsGetTraceFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .value("byte_offset", byteOffset)
                .value("byte_limit", byteLimit)
                .build();
    }
}
