package io.github.piotr_janczukowicz.gitlab.api.workitems;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMinLength;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectWorkItemsUpdateWorkItemFeaturesStatus(
        @Nullable Long statusId, @Nullable String name) {
    public GitLabProjectWorkItemsUpdateWorkItemFeaturesStatus {
        requireMinLength(name, 1, "name");
    }
}
