package io.github.piotr_janczukowicz.gitlab.api.namespaces;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabNamespacesCreateStorageLimitExclusionPayload(String reason) {
    public GitLabNamespacesCreateStorageLimitExclusionPayload {
        requireNonNull(reason, "reason");
    }
}
