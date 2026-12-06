package io.github.piotr_janczukowicz.gitlab.api.vulnerabilities;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireBetween;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMatches;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMinLength;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.gitlab.api.GitLabSchemaPatterns;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabVulnerabilitiesAiDetectionFlagPayload(
        int confidenceScore, String description, @Nullable String origin) {
    public GitLabVulnerabilitiesAiDetectionFlagPayload {
        requireBetween(confidenceScore, 0, 100, "confidenceScore");
        requireNonNull(description, "description");
        requireMinLength(description, 1, "description");
        requireMatches(origin, GitLabSchemaPatterns.UNICODE_TEXT_255, "origin");
    }
}
