package io.github.piotr_janczukowicz.gitlab.api.vulnerabilities;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMaxLength;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabVulnerabilitiesResolvePayload(@Nullable String comment) {
    public GitLabVulnerabilitiesResolvePayload {
        requireMaxLength(comment, 50_000, "comment");
    }
}
