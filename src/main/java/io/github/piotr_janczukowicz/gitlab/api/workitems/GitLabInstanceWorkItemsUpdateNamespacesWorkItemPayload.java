package io.github.piotr_janczukowicz.gitlab.api.workitems;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireBetween;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabInstanceWorkItemsUpdateNamespacesWorkItemPayload(
        @Nullable String title,
        @Nullable Boolean confidential,
        @Nullable GitLabInstanceWorkItemsUpdateNamespacesWorkItemStateEvent stateEvent,
        @Nullable Integer lockVersion,
        @Nullable GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeatures features,
        @Nullable String fields) {
    public GitLabInstanceWorkItemsUpdateNamespacesWorkItemPayload {
        requireBetween(lockVersion, 0, 2_147_483_647, "lockVersion");
    }
}
