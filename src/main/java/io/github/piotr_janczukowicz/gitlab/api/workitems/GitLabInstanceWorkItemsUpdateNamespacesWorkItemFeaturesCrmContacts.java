package io.github.piotr_janczukowicz.gitlab.api.workitems;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesCrmContacts(
        List<Long> contactIds,
        @Nullable GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesCrmContactsOperationMode operationMode) {
    public GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesCrmContacts {
        contactIds = ListUtils.copyOf(contactIds, "contactIds");
    }
}
