package io.github.piotr_janczukowicz.gitlab.api.workitems;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMaxLength;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMinLength;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabInstanceWorkItemsCreateNamespacesWorkItemPayload(
        String title,
        @Nullable String workItemTypeName,
        @Nullable Long workItemTypeId,
        @Nullable Boolean confidential,
        @Nullable Instant createdAt,
        @Nullable GitLabInstanceWorkItemsCreateNamespacesWorkItemFeatures features,
        @Nullable String fields) {
    public GitLabInstanceWorkItemsCreateNamespacesWorkItemPayload {
        requireNonNull(title, "title");
        requireMaxLength(requireMinLength(workItemTypeName, 1, "workItemTypeName"), 255, "workItemTypeName");
        if (workItemTypeName == null && workItemTypeId == null) {
            throw new IllegalArgumentException("at least one of workItemTypeName or workItemTypeId is required");
        }
    }
}
