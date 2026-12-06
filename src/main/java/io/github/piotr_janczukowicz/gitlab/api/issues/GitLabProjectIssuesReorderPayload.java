package io.github.piotr_janczukowicz.gitlab.api.issues;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectIssuesReorderPayload(
        @Nullable Long moveAfterId, @Nullable Long moveBeforeId) {
    public GitLabProjectIssuesReorderPayload {
        if (moveAfterId == null && moveBeforeId == null) {
            throw new IllegalArgumentException("at least one of moveAfterId or moveBeforeId is required");
        }
    }
}
