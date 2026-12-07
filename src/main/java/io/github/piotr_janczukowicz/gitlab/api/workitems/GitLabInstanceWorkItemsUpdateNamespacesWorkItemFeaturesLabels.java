package io.github.piotr_janczukowicz.gitlab.api.workitems;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireSizeAtMost;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesLabels(
        @Nullable List<Long> addLabelIds, @Nullable List<Long> removeLabelIds) {
    public GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesLabels {
        addLabelIds = ListUtils.copy(requireSizeAtMost(addLabelIds, 30, "addLabelIds"));
        removeLabelIds = ListUtils.copy(requireSizeAtMost(removeLabelIds, 30, "removeLabelIds"));
    }
}
