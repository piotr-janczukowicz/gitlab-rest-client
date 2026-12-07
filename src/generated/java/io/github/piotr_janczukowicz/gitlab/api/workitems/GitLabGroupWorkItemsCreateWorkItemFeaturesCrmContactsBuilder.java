package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabGroupWorkItemsCreateWorkItemFeaturesCrmContactsBuilder {

    private List<Long> contactIds;

    private GitLabGroupWorkItemsCreateWorkItemFeaturesCrmContactsBuilder() {}

    public static GitLabGroupWorkItemsCreateWorkItemFeaturesCrmContactsBuilder builder() {
        return new GitLabGroupWorkItemsCreateWorkItemFeaturesCrmContactsBuilder();
    }

    public static GitLabGroupWorkItemsCreateWorkItemFeaturesCrmContactsBuilder builder(final GitLabGroupWorkItemsCreateWorkItemFeaturesCrmContacts from) {
        return new GitLabGroupWorkItemsCreateWorkItemFeaturesCrmContactsBuilder()
                .contactIds(from.contactIds());
    }

    public GitLabGroupWorkItemsCreateWorkItemFeaturesCrmContactsBuilder contactIds(final List<Long> contactIds) {
        this.contactIds = contactIds;
        return this;
    }

    public GitLabGroupWorkItemsCreateWorkItemFeaturesCrmContacts build() {
        return new GitLabGroupWorkItemsCreateWorkItemFeaturesCrmContacts(contactIds);
    }
}
