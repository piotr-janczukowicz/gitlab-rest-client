package io.github.piotr_janczukowicz.gitlab.api.workitems;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMinLength;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesStatus(
        @Nullable Long statusId, @Nullable String name) {
    public GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesStatus {
        requireMinLength(name, 1, "name");
    }
}
