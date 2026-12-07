package io.github.piotr_janczukowicz.gitlab.api.workitems;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectWorkItemsUpdateWorkItemFeaturesDescription(String description) {
    public GitLabProjectWorkItemsUpdateWorkItemFeaturesDescription {
        requireNonNull(description, "description");
    }
}
