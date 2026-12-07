package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabGroupWorkItemsUpdateWorkItemFeaturesCrmContactsBuilder {

    private List<Long> contactIds;
    private GitLabGroupWorkItemsUpdateWorkItemFeaturesCrmContactsOperationMode operationMode;

    private GitLabGroupWorkItemsUpdateWorkItemFeaturesCrmContactsBuilder() {}

    public static GitLabGroupWorkItemsUpdateWorkItemFeaturesCrmContactsBuilder builder() {
        return new GitLabGroupWorkItemsUpdateWorkItemFeaturesCrmContactsBuilder();
    }

    public static GitLabGroupWorkItemsUpdateWorkItemFeaturesCrmContactsBuilder builder(final GitLabGroupWorkItemsUpdateWorkItemFeaturesCrmContacts from) {
        return new GitLabGroupWorkItemsUpdateWorkItemFeaturesCrmContactsBuilder()
                .contactIds(from.contactIds())
                .operationMode(from.operationMode());
    }

    public GitLabGroupWorkItemsUpdateWorkItemFeaturesCrmContactsBuilder contactIds(final List<Long> contactIds) {
        this.contactIds = contactIds;
        return this;
    }

    public GitLabGroupWorkItemsUpdateWorkItemFeaturesCrmContactsBuilder operationMode(final GitLabGroupWorkItemsUpdateWorkItemFeaturesCrmContactsOperationMode operationMode) {
        this.operationMode = operationMode;
        return this;
    }

    public GitLabGroupWorkItemsUpdateWorkItemFeaturesCrmContacts build() {
        return new GitLabGroupWorkItemsUpdateWorkItemFeaturesCrmContacts(contactIds, operationMode);
    }
}
