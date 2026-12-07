package io.github.piotr_janczukowicz.gitlab.api.workitems;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireSizeAtMost;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGroupWorkItemsCreateWorkItemFeaturesLinkedItems(
        List<Long> workItemsIds, @Nullable GitLabGroupWorkItemsCreateWorkItemFeaturesLinkedItemsLinkType linkType) {
    public GitLabGroupWorkItemsCreateWorkItemFeaturesLinkedItems {
        workItemsIds = ListUtils.copyOf(requireSizeAtMost(workItemsIds, 30, "workItemsIds"), "workItemsIds");
    }
}
