package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupWorkItemsUpdateWorkItemFeaturesNotesBuilder {

    private boolean discussionLocked;

    private GitLabGroupWorkItemsUpdateWorkItemFeaturesNotesBuilder() {}

    public static GitLabGroupWorkItemsUpdateWorkItemFeaturesNotesBuilder builder() {
        return new GitLabGroupWorkItemsUpdateWorkItemFeaturesNotesBuilder();
    }

    public static GitLabGroupWorkItemsUpdateWorkItemFeaturesNotesBuilder builder(final GitLabGroupWorkItemsUpdateWorkItemFeaturesNotes from) {
        return new GitLabGroupWorkItemsUpdateWorkItemFeaturesNotesBuilder()
                .discussionLocked(from.discussionLocked());
    }

    public GitLabGroupWorkItemsUpdateWorkItemFeaturesNotesBuilder discussionLocked(final boolean discussionLocked) {
        this.discussionLocked = discussionLocked;
        return this;
    }

    public GitLabGroupWorkItemsUpdateWorkItemFeaturesNotes build() {
        return new GitLabGroupWorkItemsUpdateWorkItemFeaturesNotes(discussionLocked);
    }
}
