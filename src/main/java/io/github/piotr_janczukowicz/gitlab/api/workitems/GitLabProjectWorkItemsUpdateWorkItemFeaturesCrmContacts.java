package io.github.piotr_janczukowicz.gitlab.api.workitems;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectWorkItemsUpdateWorkItemFeaturesCrmContacts(
        List<Long> contactIds,
        @Nullable GitLabProjectWorkItemsUpdateWorkItemFeaturesCrmContactsOperationMode operationMode) {
    public GitLabProjectWorkItemsUpdateWorkItemFeaturesCrmContacts {
        contactIds = ListUtils.copyOf(contactIds, "contactIds");
    }
}
