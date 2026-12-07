package io.github.piotr_janczukowicz.gitlab.api.workitems;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGroupWorkItemsCreateWorkItemFeaturesCrmContacts(List<Long> contactIds) {
    public GitLabGroupWorkItemsCreateWorkItemFeaturesCrmContacts {
        contactIds = ListUtils.copyOf(contactIds, "contactIds");
    }
}
