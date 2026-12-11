package io.github.piotr_janczukowicz.gitlab.api.workitems;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireBetween;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMaxLength;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMinLength;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectWorkItemsUpdateWorkItemPayload(
        @Nullable String title,
        @Nullable Boolean confidential,
        @Nullable GitLabProjectWorkItemsUpdateWorkItemStateEvent stateEvent,
        @Nullable Integer lockVersion,
        @Nullable String workItemTypeName,
        @Nullable Long workItemTypeId,
        @Nullable GitLabProjectWorkItemsUpdateWorkItemFeatures features,
        @Nullable String fields) {
    public GitLabProjectWorkItemsUpdateWorkItemPayload {
        requireBetween(lockVersion, 0, 2_147_483_647, "lockVersion");
        requireMaxLength(requireMinLength(workItemTypeName, 1, "workItemTypeName"), 255, "workItemTypeName");
    }
}
