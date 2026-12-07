package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesCrmContactsBuilder {

    private List<Long> contactIds;
    private GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesCrmContactsOperationMode operationMode;

    private GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesCrmContactsBuilder() {}

    public static GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesCrmContactsBuilder builder() {
        return new GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesCrmContactsBuilder();
    }

    public static GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesCrmContactsBuilder builder(final GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesCrmContacts from) {
        return new GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesCrmContactsBuilder()
                .contactIds(from.contactIds())
                .operationMode(from.operationMode());
    }

    public GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesCrmContactsBuilder contactIds(final List<Long> contactIds) {
        this.contactIds = contactIds;
        return this;
    }

    public GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesCrmContactsBuilder operationMode(final GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesCrmContactsOperationMode operationMode) {
        this.operationMode = operationMode;
        return this;
    }

    public GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesCrmContacts build() {
        return new GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesCrmContacts(contactIds, operationMode);
    }
}
