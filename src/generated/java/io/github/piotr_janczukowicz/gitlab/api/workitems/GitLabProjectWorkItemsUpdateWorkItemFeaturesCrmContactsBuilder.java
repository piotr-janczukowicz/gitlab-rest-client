package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabProjectWorkItemsUpdateWorkItemFeaturesCrmContactsBuilder {

    private List<Long> contactIds;
    private GitLabProjectWorkItemsUpdateWorkItemFeaturesCrmContactsOperationMode operationMode;

    private GitLabProjectWorkItemsUpdateWorkItemFeaturesCrmContactsBuilder() {}

    public static GitLabProjectWorkItemsUpdateWorkItemFeaturesCrmContactsBuilder builder() {
        return new GitLabProjectWorkItemsUpdateWorkItemFeaturesCrmContactsBuilder();
    }

    public static GitLabProjectWorkItemsUpdateWorkItemFeaturesCrmContactsBuilder builder(final GitLabProjectWorkItemsUpdateWorkItemFeaturesCrmContacts from) {
        return new GitLabProjectWorkItemsUpdateWorkItemFeaturesCrmContactsBuilder()
                .contactIds(from.contactIds())
                .operationMode(from.operationMode());
    }

    public GitLabProjectWorkItemsUpdateWorkItemFeaturesCrmContactsBuilder contactIds(final List<Long> contactIds) {
        this.contactIds = contactIds;
        return this;
    }

    public GitLabProjectWorkItemsUpdateWorkItemFeaturesCrmContactsBuilder operationMode(final GitLabProjectWorkItemsUpdateWorkItemFeaturesCrmContactsOperationMode operationMode) {
        this.operationMode = operationMode;
        return this;
    }

    public GitLabProjectWorkItemsUpdateWorkItemFeaturesCrmContacts build() {
        return new GitLabProjectWorkItemsUpdateWorkItemFeaturesCrmContacts(contactIds, operationMode);
    }
}
