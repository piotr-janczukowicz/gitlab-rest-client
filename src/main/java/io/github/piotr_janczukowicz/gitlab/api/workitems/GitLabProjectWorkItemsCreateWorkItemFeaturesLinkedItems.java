package io.github.piotr_janczukowicz.gitlab.api.workitems;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireSizeAtMost;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectWorkItemsCreateWorkItemFeaturesLinkedItems(
        List<Long> workItemsIds, @Nullable GitLabProjectWorkItemsCreateWorkItemFeaturesLinkedItemsLinkType linkType) {
    public GitLabProjectWorkItemsCreateWorkItemFeaturesLinkedItems {
        workItemsIds = ListUtils.copyOf(requireSizeAtMost(workItemsIds, 30, "workItemsIds"), "workItemsIds");
    }
}
