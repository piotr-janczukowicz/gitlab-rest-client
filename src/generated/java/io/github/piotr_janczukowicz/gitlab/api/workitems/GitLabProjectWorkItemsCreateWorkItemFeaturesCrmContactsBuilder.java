package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabProjectWorkItemsCreateWorkItemFeaturesCrmContactsBuilder {

    private List<Long> contactIds;

    private GitLabProjectWorkItemsCreateWorkItemFeaturesCrmContactsBuilder() {}

    public static GitLabProjectWorkItemsCreateWorkItemFeaturesCrmContactsBuilder builder() {
        return new GitLabProjectWorkItemsCreateWorkItemFeaturesCrmContactsBuilder();
    }

    public static GitLabProjectWorkItemsCreateWorkItemFeaturesCrmContactsBuilder builder(final GitLabProjectWorkItemsCreateWorkItemFeaturesCrmContacts from) {
        return new GitLabProjectWorkItemsCreateWorkItemFeaturesCrmContactsBuilder()
                .contactIds(from.contactIds());
    }

    public GitLabProjectWorkItemsCreateWorkItemFeaturesCrmContactsBuilder contactIds(final List<Long> contactIds) {
        this.contactIds = contactIds;
        return this;
    }

    public GitLabProjectWorkItemsCreateWorkItemFeaturesCrmContacts build() {
        return new GitLabProjectWorkItemsCreateWorkItemFeaturesCrmContacts(contactIds);
    }
}
