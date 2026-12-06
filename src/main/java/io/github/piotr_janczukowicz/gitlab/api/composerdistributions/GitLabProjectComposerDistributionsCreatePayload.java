package io.github.piotr_janczukowicz.gitlab.api.composerdistributions;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectComposerDistributionsCreatePayload(
        @Nullable String branch, @Nullable String tag) {
    public GitLabProjectComposerDistributionsCreatePayload {
        if ((branch == null && tag == null) || (branch != null && tag != null)) {
            throw new IllegalArgumentException("exactly one of branch or tag is required");
        }
    }
}
