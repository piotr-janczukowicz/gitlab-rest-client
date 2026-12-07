package io.github.piotr_janczukowicz.gitlab.api.workitems;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGroupWorkItemsUpdateWorkItemFeaturesCrmContacts(
        List<Long> contactIds,
        @Nullable GitLabGroupWorkItemsUpdateWorkItemFeaturesCrmContactsOperationMode operationMode) {
    public GitLabGroupWorkItemsUpdateWorkItemFeaturesCrmContacts {
        contactIds = ListUtils.copyOf(contactIds, "contactIds");
    }
}
