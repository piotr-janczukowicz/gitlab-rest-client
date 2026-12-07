package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesNotesBuilder {

    private boolean discussionLocked;

    private GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesNotesBuilder() {}

    public static GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesNotesBuilder builder() {
        return new GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesNotesBuilder();
    }

    public static GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesNotesBuilder builder(final GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesNotes from) {
        return new GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesNotesBuilder()
                .discussionLocked(from.discussionLocked());
    }

    public GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesNotesBuilder discussionLocked(final boolean discussionLocked) {
        this.discussionLocked = discussionLocked;
        return this;
    }

    public GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesNotes build() {
        return new GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesNotes(discussionLocked);
    }
}
