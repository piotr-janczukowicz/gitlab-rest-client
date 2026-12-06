package io.github.piotr_janczukowicz.gitlab.api.activecontext;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabActiveContextUpdateCodeEnabledNamespacePayload(
        GitLabActiveContextUpdateCodeEnabledNamespaceId namespaceId,
        GitLabActiveContextUpdateCodeEnabledNamespaceState state,
        @Nullable Long connectionId) {
    public GitLabActiveContextUpdateCodeEnabledNamespacePayload {
        requireNonNull(namespaceId, "namespaceId");
        requireNonNull(state, "state");
    }
}
