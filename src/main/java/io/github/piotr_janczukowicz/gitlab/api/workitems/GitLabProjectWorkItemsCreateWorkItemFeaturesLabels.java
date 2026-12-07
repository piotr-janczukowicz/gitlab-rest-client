package io.github.piotr_janczukowicz.gitlab.api.workitems;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireSizeAtMost;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectWorkItemsCreateWorkItemFeaturesLabels(List<Long> labelIds) {
    public GitLabProjectWorkItemsCreateWorkItemFeaturesLabels {
        labelIds = ListUtils.copyOf(requireSizeAtMost(labelIds, 30, "labelIds"), "labelIds");
    }
}
