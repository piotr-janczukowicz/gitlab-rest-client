package io.github.piotr_janczukowicz.gitlab.api.projects;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMatches;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMaxLength;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMinLength;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.gitlab.api.GitLabSchemaPatterns;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectUpdateAiAgentSessionPayload(
        GitLabProjectUpdateAiAgentSessionStatus status,
        @Nullable String jsonlSha256) {
    private static final String PARAM_JSONL_SHA256 = "jsonlSha256";

    public GitLabProjectUpdateAiAgentSessionPayload {
        requireNonNull(status, "status");
        requireMatches(
                requireMaxLength(requireMinLength(jsonlSha256, 1, PARAM_JSONL_SHA256), 64, PARAM_JSONL_SHA256),
                GitLabSchemaPatterns.SHA256_HEX,
                PARAM_JSONL_SHA256);
    }
}
