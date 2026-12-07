package io.github.piotr_janczukowicz.gitlab.api.workitems;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireSizeAtMost;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesAssignees(List<Long> assigneeIds) {
    public GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesAssignees {
        assigneeIds = ListUtils.copyOf(requireSizeAtMost(assigneeIds, 30, "assigneeIds"), "assigneeIds");
    }
}
