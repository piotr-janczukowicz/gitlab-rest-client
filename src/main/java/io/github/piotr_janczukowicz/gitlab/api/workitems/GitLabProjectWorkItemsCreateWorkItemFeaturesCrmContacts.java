package io.github.piotr_janczukowicz.gitlab.api.workitems;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectWorkItemsCreateWorkItemFeaturesCrmContacts(List<Long> contactIds) {
    public GitLabProjectWorkItemsCreateWorkItemFeaturesCrmContacts {
        contactIds = ListUtils.copyOf(contactIds, "contactIds");
    }
}
