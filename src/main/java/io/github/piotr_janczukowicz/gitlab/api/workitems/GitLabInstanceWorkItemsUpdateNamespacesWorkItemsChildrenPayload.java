package io.github.piotr_janczukowicz.gitlab.api.workitems;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabInstanceWorkItemsUpdateNamespacesWorkItemsChildrenPayload(
        @Nullable Long moveBeforeId, @Nullable Long moveAfterId) {
    public GitLabInstanceWorkItemsUpdateNamespacesWorkItemsChildrenPayload {
        if (moveBeforeId == null && moveAfterId == null) {
            throw new IllegalArgumentException("at least one of moveBeforeId or moveAfterId is required");
        }
    }
}
