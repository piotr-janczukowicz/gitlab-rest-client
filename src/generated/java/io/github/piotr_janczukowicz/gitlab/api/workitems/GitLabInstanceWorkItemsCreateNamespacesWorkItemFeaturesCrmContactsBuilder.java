package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesCrmContactsBuilder {

    private List<Long> contactIds;

    private GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesCrmContactsBuilder() {}

    public static GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesCrmContactsBuilder builder() {
        return new GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesCrmContactsBuilder();
    }

    public static GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesCrmContactsBuilder builder(final GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesCrmContacts from) {
        return new GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesCrmContactsBuilder()
                .contactIds(from.contactIds());
    }

    public GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesCrmContactsBuilder contactIds(final List<Long> contactIds) {
        this.contactIds = contactIds;
        return this;
    }

    public GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesCrmContacts build() {
        return new GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesCrmContacts(contactIds);
    }
}
